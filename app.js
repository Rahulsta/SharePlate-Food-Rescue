// Get DOM Elements
const geoBtn = document.getElementById('geoBtn');
const locationStatus = document.getElementById('locationStatus');
const latInput = document.getElementById('latitude');
const lngInput = document.getElementById('longitude');
const donationForm = document.getElementById('foodDonationForm');

// 1. Capture Browser GPS Location
geoBtn.addEventListener('click', () => {
    if (navigator.geolocation) {
        locationStatus.innerText = "Detecting location...";
        locationStatus.style.color = "#27ae60";

        navigator.geolocation.getCurrentPosition(
            (position) => {
                const lat = position.coords.latitude;
                const lng = position.coords.longitude;

                latInput.value = lat;
                lngInput.value = lng;

                locationStatus.innerText = `📍 Location Captured: (${lat.toFixed(4)}, ${lng.toFixed(4)})`;
            },
            (error) => {
                locationStatus.innerText = "❌ Location permission denied or unavailable.";
                locationStatus.style.color = "#c0392b";
            }
        );
    } else {
        locationStatus.innerText = "Geolocation is not supported by your browser.";
    }
});

// 2. Form Submit Handler
donationForm.addEventListener('submit', (e) => {
    e.preventDefault();

    if (!latInput.value || !lngInput.value) {
        alert("Please click 'Get Current Location' before submitting!");
        return;
    }

    const formData = {
        title: document.getElementById('foodTitle').value,
        type: document.getElementById('foodType').value,
        servings: document.getElementById('servings').value,
        cookedTime: document.getElementById('cookedTime').value,
        latitude: latInput.value,
        longitude: lngInput.value
    };

    console.log("Form Data to be sent to Java Backend:", formData);
    alert("Donation posted successfully! (Logged in Console)");
    
    // Reset form after submit
    donationForm.reset();
    locationStatus.innerText = "Location not captured yet.";
    locationStatus.style.color = "#e67e22";
});

// Gemini AI Analysis Trigger
const aiBtn = document.getElementById('aiCheckBtn');
const aiResult = document.getElementById('aiResult');

if (aiBtn) {
    aiBtn.addEventListener('click', async () => {
        const titleVal = document.getElementById('foodTitle').value;
        if (!titleVal) {
            alert("Please enter a Food Item Name first!");
            return;
        }

        aiResult.innerText = "🤖 Gemini AI is analyzing freshness & shelf life...";
        aiResult.style.color = "#8e44ad";

        try {
            const response = await fetch('http://localhost:8080/api/food/analyze', {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify({ title: titleVal })
            });

            const data = await response.json();
            aiResult.innerText = "💡 AI Insight: " + data.analysis;
            aiResult.style.color = "#27ae60";
        } catch (err) {
            aiResult.innerText = "❌ AI analysis failed. Check backend.";
            aiResult.style.color = "#c0392b";
        }
    });
}