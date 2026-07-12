
Within vs code - open the "code" directory so that can switch between both the react and quarkus projects

Also open 2 terminals in vs code to run quarkus and react separately

Terminal 1
-----------
Quarkus
./mvnw quarkus:dev
Listening on :8080

/* paste following into a broswer to see if quarkus is running

http://localhost:8080/hello
http://localhost:8080/WindmillService
http://localhost:8080/windmill

*/

Terminal 2
-----------
React (Vite)
npm run dev
Listening on :5173

Then if you need another terminal for git etc add a 3rd.