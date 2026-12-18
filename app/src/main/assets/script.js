
function updateClock() {
    const now = new Date();

    const time = now.toLocaleTimeString([], {
        hour: "2-digit",
        minute: "2-digit",
        hour12: false
    });

    const date = now.toLocaleDateString("en-US", {
        weekday: "long",
        month: "long",
        day: "numeric"
    });

    document.getElementById("clock").textContent = time;
    document.getElementById("time").textContent = time;
    document.getElementById("date").textContent = date;
}

function openApp(app) {

    if (window.AndroidLauncher) {
        window.AndroidLauncher.launchApp(app);
    } else {
        alert("Android connection not available.");
    }
}

updateClock();
setInterval(updateClock, 1000);
