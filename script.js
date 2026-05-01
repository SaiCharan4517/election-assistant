async function sendMessage() {
    const input = document.getElementById("user-input");
    const message = input.value;

    const chatBox = document.getElementById("chat-box");

    chatBox.innerHTML += `<div class="user">${message}</div>`;

    const response = await fetch(`http://localhost:8080/api/chat?message=${encodeURIComponent(message)}`);
    const data = await response.text();

    chatBox.innerHTML += `<div class="bot">${data}</div>`;

    input.value = "";
}