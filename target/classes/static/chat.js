let ws;

async function loadUsers() {
  const resp = await fetch("/api/users");
  const users = await resp.json();

  const list = document.getElementById("users");
  list.innerHTML = "";

  users.forEach(u => {
    const li = document.createElement("li");
    li.textContent = u;
    li.style.cursor = "pointer";
    li.onclick = () => {
      document.getElementById("to").value = u;
    };
    list.appendChild(li);
  });
}

function connect(){
  const u=document.getElementById('username').value;
  ws=new WebSocket(`ws://localhost:8080/ws/chat?username=${u}`);
  ws.onmessage=e=>{
    document.getElementById('log').textContent+=e.data+"\n";
    loadUsers();
  };
}
function sendMsg(){
  ws.send(JSON.stringify({
    type:"MESSAGE",
    to:document.getElementById('to').value,
    content:document.getElementById('msg').value

  }));
}
