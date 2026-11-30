# Run the practice examples

From Windows Command Prompt, open the practice folder. Set MPJ_HOME to the extracted MPJ installation. The commands assume javac is on PATH.

```bat
set "MPJ_HOME=C:\mpj"
set "PATH=%MPJ_HOME%\bin;%PATH%"
javac -cp "%MPJ_HOME%\lib\mpj.jar;." PingPong.java ScatterGather.java
mpjrun.bat -np 2 -dev multicore PingPong
mpjrun.bat -np 4 -dev multicore ScatterGather
```

Expected checks: rank 0 receives 10 after ten round trips. The scatter/gather root collects the sixteen even values from 2 through 32. Repeat PingPong with one rank to exercise the size check. Record actual output separately.

These AI-generated study examples support practice. The course requires independently written code and explanations for submission.
