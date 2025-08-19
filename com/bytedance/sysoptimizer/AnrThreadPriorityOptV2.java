package com.bytedance.sysoptimizer;

import android.os.Debug;
import android.os.Process;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class AnrThreadPriorityOptV2 {
    public static final AnrThreadPriorityOptV2 INSTANCE = new AnrThreadPriorityOptV2();
    public Map<String, Integer> mThreadPriorityMapForName = new HashMap();
    public List<ThreadPriorityData> mThreadPriorityDataList = new ArrayList();
    public volatile boolean mInitialized = false;
    public boolean mDebug = false;

    public static AnrThreadPriorityOptV2 getInstance() {
        return INSTANCE;
    }

    public static class ThreadPriorityData {
        public int expectedPriority;
        public String name;
        public int originalPriority;
        public int tid;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ThreadPriorityData{name='");
            sb.append(this.name);
            sb.append('\'');
            sb.append(", tid=");
            sb.append(this.tid);
            sb.append(", expectedPriority=");
            sb.append(this.expectedPriority);
            sb.append(", originalPriority=");
            sb.append(this.originalPriority);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public ThreadPriorityData(String str, int i, int i2, int i3) {
            this.name = str;
            this.tid = i;
            this.expectedPriority = i2;
            this.originalPriority = i3;
        }
    }

    public void restoreThreadPriority() {
        synchronized (this.mThreadPriorityDataList) {
            List<ThreadPriorityData> list = this.mThreadPriorityDataList;
            if (list != null) {
                for (ThreadPriorityData threadPriorityData : list) {
                    try {
                        Process.setThreadPriority(threadPriorityData.tid, threadPriorityData.originalPriority);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.sys2.AnrThreadPriorityOptV2", "res7thpri2", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        }
    }

    public void setThreadPriority() {
        synchronized (this.mThreadPriorityDataList) {
            if (this.mThreadPriorityDataList != null) {
                List<ThreadPriorityData> allThreadPriority = getAllThreadPriority();
                this.mThreadPriorityDataList = allThreadPriority;
                for (ThreadPriorityData threadPriorityData : allThreadPriority) {
                    try {
                        Process.setThreadPriority(threadPriorityData.tid, threadPriorityData.expectedPriority);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.sys2.AnrThreadPriorityOptV2", "sethpri2", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        }
    }

    public List<ThreadPriorityData> getAllThreadPriority() throws IllegalArgumentException {
        File[] fileArrListFiles;
        Debug.threadCpuTimeNanos();
        ArrayList arrayList = new ArrayList();
        File file = new File("/proc/self/task");
        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                try {
                    int i = Integer.parseInt(file2.getName());
                    int threadPriority = Process.getThreadPriority(i);
                    if (threadPriority < 0) {
                        String threadName = getThreadName(i);
                        Integer num = this.mThreadPriorityMapForName.get(threadName.replaceAll("\\d+", "*"));
                        if (num != null) {
                            arrayList.add(new ThreadPriorityData(threadName, i, num.intValue(), threadPriority));
                        }
                    }
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.b.sys2.AnrThreadPriorityOptV2", "getAllThreadPriority", "java/lang/NumberFormatException", ProfileManager.VERSION);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.sys2.AnrThreadPriorityOptV2", "getAllThreadPriority", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        Debug.threadCpuTimeNanos();
        return arrayList;
    }

    private String getThreadName(int i) throws IOException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/proc/self/task/");
        sb.append(i);
        sb.append("/comm");
        File file = new File(StringBuilderCache.release(sb));
        if (file.exists()) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                try {
                    String line = bufferedReader.readLine();
                    bufferedReader.close();
                    return line;
                } finally {
                    th = th;
                }
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.AnrThreadPriorityOptV2", "getThreadName", "java/io/IOException", ProfileManager.VERSION);
                return "Unknown";
            }
        } else {
            return "Unknown";
        }
    }

    public void init(Map<String, Integer> map, boolean z) {
        if (!this.mInitialized) {
            this.mInitialized = true;
            this.mDebug = z;
            if (map != null) {
                this.mThreadPriorityMapForName = new HashMap(map);
            }
        }
    }
}
