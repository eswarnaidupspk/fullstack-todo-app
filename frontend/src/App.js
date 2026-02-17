
import { useEffect, useState } from "react";
import axios from "axios";

const API="http://localhost:8080/api/todos";

function App(){
  const [todos,setTodos]=useState([]);
  const [title,setTitle]=useState("");

  const load=()=>axios.get(API).then(r=>setTodos(r.data));

  useEffect(load,[]);

  const add=()=>{
    axios.post(API,{title,completed:false}).then(load);
    setTitle("");
  };

  return (
    <div>
      <h2>Todo App</h2>
      <input value={title} onChange={e=>setTitle(e.target.value)}/>
      <button onClick={add}>Add</button>
      <ul>
        {todos.map(t=>(
          <li key={t.id} onClick={()=>axios.put(API+"/"+t.id,{...t,completed:!t.completed}).then(load)}>
            {t.completed?"✔ ":""}{t.title}
          </li>
        ))}
      </ul>
    </div>
  )
}

export default App;
