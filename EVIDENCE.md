# Lab evidence checklist

For each step below capture the full desktop, paste the original capture into Word, add a red outline rectangle over the relevant field or output, and describe the action and visible result in one or two lines.

| Question | Steps to capture individually | What to highlight |
| --- | --- | --- |
| 1 · Installation | Verify JDK, extract debugger, copy JAR into Eclipse plugins, launch Eclipse as administrator, open Run Configurations | Version, JAR location and MPJ Express Application entry |
| 1 · Multicore | Create project, add external mpj.jar, set MPJ home, choose process count and multicore, launch | Build path, configuration and rank output |
| 1 · Debug | Set debug port 8000, add breakpoint, open Debug perspective, step into, over and return | Selected rank thread, stack frame and variable values |
| 1 · Remote | Attach to multicore host/port, select cluster configuration, check a common working directory | Endpoint, rank mapping and path on each node |
| 2 · Native | Create empty DLL project, configure JDK and MPI includes, link MPI, add JNI sources and headers, build and deploy | Target architecture, build result and lib/nativempjdev.dll |
| 2 · Cluster | Create machines file, boot daemons, check status, run job, inspect logs and halt; document cleanup when applicable | Node names, device, process state, heap option, application arguments and logs |
| 3 · Ping-pong | Launch two ranks, inspect a round, capture final reply | Rank 0 sends 9, rank 1 returns 10 and rank 0 receives 10 |
| 4 · Scatter/gather | Launch four ranks, inspect each segment, capture root output | Original array, four elements per rank and sixteen doubled results |

Record the actual configuration and observations. For final submission use the GCR template and semester-section filename. The printed brief specifies Times New Roman, 14 pt bold headings, 12 pt bold subheadings and 12 pt body at 1.15 spacing.
