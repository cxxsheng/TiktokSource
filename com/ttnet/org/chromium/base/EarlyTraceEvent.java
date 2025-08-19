package com.ttnet.org.chromium.base;

import android.os.Process;
import android.os.StrictMode;
import android.os.SystemClock;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes49.dex */
public class EarlyTraceEvent {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public static List<AsyncEvent> sAsyncEvents;
    public static boolean sCachedBackgroundStartupTracingFlag;
    public static volatile boolean sEnabledInChildProcessBeforeCommandLine;
    public static List<Event> sEvents;
    public static volatile int sState = 0;
    public static final Object sLock = new Object();

    public interface Natives {
        void recordEarlyAsyncBeginEvent(String str, long j, long j2);

        void recordEarlyAsyncEndEvent(String str, long j, long j2);

        void recordEarlyBeginEvent(String str, long j, int i, long j2);

        void recordEarlyEndEvent(String str, long j, int i, long j2);

        void recordEarlyToplevelBeginEvent(String str, long j, int i, long j2);

        void recordEarlyToplevelEndEvent(String str, long j, int i, long j2);
    }

    public static boolean getBackgroundStartupTracingFlag() {
        return sCachedBackgroundStartupTracingFlag;
    }

    public static void earlyEnableInChildWithoutCommandLine() {
        sEnabledInChildProcessBeforeCommandLine = true;
        enable();
    }

    public static boolean enabled() {
        if (sState == 1) {
            return true;
        }
        return false;
    }

    public static void reset() {
        synchronized (sLock) {
            sState = 0;
            sEvents = null;
            sAsyncEvents = null;
        }
    }

    public static void enable() {
        synchronized (sLock) {
            if (sState != 0) {
                return;
            }
            sEvents = new ArrayList();
            sAsyncEvents = new ArrayList();
            sState = 1;
        }
    }

    public static void disable() {
        synchronized (sLock) {
            if (!enabled()) {
                return;
            }
            if (!sEvents.isEmpty()) {
                dumpEvents(sEvents);
                sEvents.clear();
            }
            if (!sAsyncEvents.isEmpty()) {
                dumpAsyncEvents(sAsyncEvents);
                sAsyncEvents.clear();
            }
            sState = 2;
            sEvents = null;
            sAsyncEvents = null;
        }
    }

    public static void onCommandLineAvailableInChildProcess() {
        if (!sEnabledInChildProcessBeforeCommandLine) {
            return;
        }
        synchronized (sLock) {
            if (!CommandLine.getInstance().hasSwitch("trace-early-java-in-child")) {
                reset();
            } else {
                if (sState == 0) {
                    enable();
                }
            }
        }
    }

    public static void maybeEnableInBrowserProcess() {
        boolean zExists;
        ThreadUtils.assertOnUiThread();
        if (sState != 0) {
            return;
        }
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            boolean z = true;
            if (CommandLine.getInstance().hasSwitch("trace-startup")) {
                zExists = true;
            } else {
                try {
                    zExists = new File("/data/local/chrome-trace-config.json").exists();
                } catch (SecurityException unused) {
                    zExists = false;
                }
            }
            if (ContextUtils.getAppSharedPreferences().getBoolean("bg_startup_tracing", false)) {
                if (zExists) {
                    setBackgroundStartupTracingFlag(false);
                    sCachedBackgroundStartupTracingFlag = false;
                    z = zExists;
                } else {
                    sCachedBackgroundStartupTracingFlag = true;
                }
            } else {
                z = zExists;
            }
            if (z) {
                enable();
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }

    public static void setBackgroundStartupTracingFlag(boolean z) {
        ContextUtils.getAppSharedPreferences().edit().putBoolean("bg_startup_tracing", z).apply();
    }

    public static void dumpAsyncEvents(List<AsyncEvent> list) {
        for (AsyncEvent asyncEvent : list) {
            if (asyncEvent.mIsStart) {
                EarlyTraceEventJni.get().recordEarlyAsyncBeginEvent(asyncEvent.mName, asyncEvent.mId, asyncEvent.mTimeNanos);
            } else {
                EarlyTraceEventJni.get().recordEarlyAsyncEndEvent(asyncEvent.mName, asyncEvent.mId, asyncEvent.mTimeNanos);
            }
        }
    }

    public static List<Event> getMatchingCompletedEventsForTesting(String str) {
        ArrayList arrayList;
        synchronized (sLock) {
            arrayList = new ArrayList();
            for (Event event : sEvents) {
                if (event.mName.equals(str)) {
                    arrayList.add(event);
                }
            }
        }
        return arrayList;
    }

    public static void dumpEvents(List<Event> list) {
        for (Event event : list) {
            if (event.mIsStart) {
                if (event.mIsToplevel) {
                    EarlyTraceEventJni.get().recordEarlyToplevelBeginEvent(event.mName, event.mTimeNanos, event.mThreadId, event.mThreadTimeMillis);
                } else {
                    EarlyTraceEventJni.get().recordEarlyBeginEvent(event.mName, event.mTimeNanos, event.mThreadId, event.mThreadTimeMillis);
                }
            } else if (event.mIsToplevel) {
                EarlyTraceEventJni.get().recordEarlyToplevelEndEvent(event.mName, event.mTimeNanos, event.mThreadId, event.mThreadTimeMillis);
            } else {
                EarlyTraceEventJni.get().recordEarlyEndEvent(event.mName, event.mTimeNanos, event.mThreadId, event.mThreadTimeMillis);
            }
        }
    }

    public static void begin(String str, boolean z) {
        if (!enabled()) {
            return;
        }
        Event event = new Event(str, true, z);
        synchronized (sLock) {
            if (!enabled()) {
                return;
            }
            sEvents.add(event);
        }
    }

    public static void end(String str, boolean z) {
        if (!enabled()) {
            return;
        }
        Event event = new Event(str, false, z);
        synchronized (sLock) {
            if (!enabled()) {
                return;
            }
            sEvents.add(event);
        }
    }

    public static void finishAsync(String str, long j) {
        if (!enabled()) {
            return;
        }
        AsyncEvent asyncEvent = new AsyncEvent(str, j, false);
        synchronized (sLock) {
            if (!enabled()) {
                return;
            }
            sAsyncEvents.add(asyncEvent);
        }
    }

    public static void startAsync(String str, long j) {
        if (!enabled()) {
            return;
        }
        AsyncEvent asyncEvent = new AsyncEvent(str, j, true);
        synchronized (sLock) {
            if (!enabled()) {
                return;
            }
            sAsyncEvents.add(asyncEvent);
        }
    }

    public static final class AsyncEvent {
        public final long mId;
        public final boolean mIsStart;
        public final String mName;
        public final long mTimeNanos = System.nanoTime();

        public AsyncEvent(String str, long j, boolean z) {
            this.mName = str;
            this.mId = j;
            this.mIsStart = z;
        }
    }

    public static final class Event {
        public final boolean mIsStart;
        public final boolean mIsToplevel;
        public final String mName;
        public final int mThreadId = Process.myTid();
        public final long mTimeNanos = System.nanoTime();
        public final long mThreadTimeMillis = SystemClock.currentThreadTimeMillis();

        public Event(String str, boolean z, boolean z2) {
            this.mIsStart = z;
            this.mIsToplevel = z2;
            this.mName = str;
        }
    }
}
