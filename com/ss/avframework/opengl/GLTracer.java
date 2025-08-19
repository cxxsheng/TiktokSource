package com.ss.avframework.opengl;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.utils.AVLog;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class GLTracer {
    public static volatile GLTracer sGlTracer;
    public static int sGlTracerCount;
    public List<StackInfo> threads = new ArrayList();

    public static void abort() {
        dump();
    }

    public static void checkAndDump() {
        checkAndDump(sGlTracerCount);
    }

    public static void traceStack() {
        traceStack(ThreadMethodProxy.currentThread());
    }

    public static GLTracer getWithLock() {
        if (sGlTracer == null) {
            sGlTracer = new GLTracer();
        }
        return sGlTracer;
    }

    public static int size() {
        int size;
        if (sGlTracerCount > 0) {
            synchronized (GLTracer.class) {
                size = getWithLock().threads.size();
            }
            return size;
        }
        return 0;
    }

    public static class StackInfo {
        public String stack;
        public Thread thread;
        public String time;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("StackInfo{thread=");
            sb.append(this.thread);
            sb.append(", time='");
            sb.append(this.time);
            sb.append(", createStack=");
            sb.append(this.stack);
            sb.append('\'');
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public StackInfo(Thread thread, StackTraceElement[] stackTraceElementArr) {
            this.thread = thread;
            if (stackTraceElementArr != null) {
                StringBuilder sb = new StringBuilder();
                for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("    at ");
                    sb2.append(stackTraceElement.getClassName());
                    sb2.append(".");
                    sb2.append(stackTraceElement.getMethodName());
                    sb2.append("(");
                    sb2.append(stackTraceElement.getFileName());
                    sb2.append(" :");
                    sb2.append(stackTraceElement.getLineNumber());
                    sb2.append(")");
                    sb.append(StringBuilderCache.release(sb2));
                    sb.append("\n");
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("\n");
                sb3.append(sb.toString());
                this.stack = StringBuilderCache.release(sb3);
            } else {
                this.stack = "none";
            }
            this.time = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss").format(new Date());
        }
    }

    public static void dump() {
        if (sGlTracerCount > 0) {
            synchronized (GLTracer.class) {
                Iterator<StackInfo> it = getWithLock().threads.iterator();
                while (it.hasNext()) {
                    AVLog.ioe("GLTracer", it.next().toString());
                }
            }
        }
    }

    public static void removeTraceStack() {
        if (sGlTracerCount > 0) {
            synchronized (GLTracer.class) {
                synchronized (GLTracer.class) {
                    Iterator<StackInfo> it = getWithLock().threads.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        StackInfo next = it.next();
                        if (next.thread == ThreadMethodProxy.currentThread()) {
                            getWithLock().threads.remove(next);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("RemoveTrackStack ");
                            sb.append(next.thread);
                            sb.append(", remain ");
                            sb.append(getWithLock().threads.size());
                            AVLog.iow("GLTracer", StringBuilderCache.release(sb));
                            break;
                        }
                    }
                }
            }
        }
    }

    public static void setGlTracerMaxCount(int i) {
        sGlTracerCount = i;
    }

    public static void checkAndDump(int i) {
        if (sGlTracerCount > 0 && size() > i) {
            dump();
        }
    }

    public static void traceStack(Thread thread) {
        if (sGlTracerCount > 0) {
            synchronized (GLTracer.class) {
                getWithLock().threads.add(new StackInfo(thread, ThreadMethodProxy.currentThread().getStackTrace()));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AddTrackStack with threadName[");
                sb.append(thread.getName());
                sb.append("] current size ");
                sb.append(getWithLock().threads.size());
                AVLog.iow("GLTracer", StringBuilderCache.release(sb));
                int size = size();
                int i = sGlTracerCount;
                if (i > 0 && size > i) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Too more GL thread with ");
                    sb2.append(size);
                    sb2.append(" VS ");
                    sb2.append(sGlTracerCount);
                    AVLog.ioe("GLTracer", StringBuilderCache.release(sb2));
                    abort();
                }
            }
        }
    }
}
