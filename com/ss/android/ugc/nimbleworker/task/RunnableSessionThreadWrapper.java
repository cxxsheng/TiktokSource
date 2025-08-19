package com.ss.android.ugc.nimbleworker.task;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.LocalConfig;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.android.ugc.nimbleworker.debug.DebugFile;
import com.ss.android.ugc.nimbleworker.scheduler.helper.HandlerSessionHelper;
import com.ss.android.ugc.nimbleworker.scheduler.helper.SessionHelper;

/* loaded from: classes21.dex */
public class RunnableSessionThreadWrapper implements RunnableSession, Runnable, Wrapper, Worker, IgnoreSessionWrapper {
    public CallbackRunnable _d_p;
    public final String key;
    public final Runnable runnable;
    public final long sessionKey;
    public final long sessionLevel;
    public final long sessionParent;
    public final long sessionStrategy;

    @Override // com.ss.android.ugc.nimbleworker.task.RunnableSession
    public long getSessionKey() {
        return this.sessionKey;
    }

    @Override // com.ss.android.ugc.nimbleworker.task.RunnableSession
    public long getSessionLevel() {
        return this.sessionLevel;
    }

    @Override // com.ss.android.ugc.nimbleworker.task.RunnableSession
    public long getSessionParent() {
        return this.sessionParent;
    }

    @Override // com.ss.android.ugc.nimbleworker.task.RunnableSession
    public long getSessionStrategy() {
        return this.sessionStrategy;
    }

    public void run() {
        doWork();
    }

    @Override // com.ss.android.ugc.nimbleworker.task.Wrapper
    public Object getOrigin() {
        Runnable runnable = this.runnable;
        if (runnable instanceof Wrapper) {
            return ((Wrapper) runnable).getOrigin();
        }
        return runnable;
    }

    public int hashCode() {
        return getOrigin().hashCode();
    }

    private void recordEnd() {
        long j;
        long j2;
        SessionHelper.RecordPtr recordPtrRecordEnd = SessionHelper.recordEnd();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Run Runnable(");
        sb.append(this.runnable);
        sb.append("), sessionParent(");
        sb.append(this.sessionParent);
        sb.append("), sessionKey(");
        sb.append(this.sessionKey);
        sb.append("), duration(");
        long j3 = 0;
        if (recordPtrRecordEnd != null) {
            j = recordPtrRecordEnd.duration;
        } else {
            j = 0;
        }
        sb.append(j);
        sb.append("), cpuDuration(");
        if (recordPtrRecordEnd != null) {
            j2 = recordPtrRecordEnd.cpuDuration;
        } else {
            j2 = 0;
        }
        sb.append(j2);
        sb.append("), startTime(");
        if (recordPtrRecordEnd != null) {
            j3 = recordPtrRecordEnd.start;
        }
        sb.append(j3);
        sb.append(")");
        DebugFile.d("NimbleLocalSession", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0075 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.ss.android.ugc.nimbleworker.Worker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.ss.android.ugc.nimbleworker.Worker.Result doWork() {
        /*
            r13 = this;
            long r3 = r13.sessionKey
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            r6 = 0
            if (r0 >= 0) goto Lf
            java.lang.Runnable r0 = r13.runnable
            r0.run()
            return r6
        Lf:
            boolean r0 = com.ss.android.ugc.nimbleworker.scheduler.helper.HandlerSessionHelper.canHook
            if (r0 == 0) goto L1c
            long r2 = r13.sessionKey
            long r0 = com.ss.android.ugc.nimbleworker.scheduler.helper.SessionHelper.autoSessionKey(r2)
            com.ss.android.ugc.nimbleworker.scheduler.helper.SessionHelper.hookRecord(r2, r0)
        L1c:
            long r4 = r13.sessionLevel
            r9 = 1
            long r4 = r4 + r9
            java.lang.String r0 = r13.key
            if (r0 == 0) goto L5c
            com.ss.android.ugc.nimbleworker.scheduler.helper.ScheduleTaskHelper r1 = com.ss.android.ugc.nimbleworker.scheduler.helper.ScheduleTaskHelper.getInstance()
            java.lang.String r0 = r13.key
            com.ss.android.ugc.nimbleworker.scheduler.session.SessionStrategy r3 = r1.getSessionStrategy(r0)
            if (r3 == 0) goto L5d
        L31:
            boolean r0 = com.ss.android.ugc.nimbleworker.LocalConfig.enableDebug
            if (r0 == 0) goto L3a
            long r0 = r13.sessionKey
            com.ss.android.ugc.nimbleworker.scheduler.helper.SessionHelper.recordStart(r0)
        L3a:
            long r11 = r13.sessionStrategy
            int r0 = com.ss.android.ugc.nimbleworker.scheduler.helper.HandlerSessionHelper.levelLimit
            long r1 = (long) r0
            int r0 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r0 > 0) goto L59
            if (r3 == 0) goto L4c
            com.ss.android.ugc.nimbleworker.scheduler.session.SessionStrategyHelper.record(r3)
            long r11 = r3.id()
        L4c:
            int r0 = com.ss.android.ugc.nimbleworker.scheduler.helper.HandlerSessionHelper.sessionLimit
            long r1 = (long) r0
            int r0 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r0 > 0) goto L75
            long r7 = r13.sessionKey
            com.ss.android.ugc.nimbleworker.scheduler.helper.SessionHelper.sessionStart(r7, r9, r11)
            goto L5f
        L59:
            r11 = -1
            goto L4c
        L5c:
            r3 = r6
        L5d:
            r9 = r4
            goto L31
        L5f:
            java.lang.Runnable r0 = r13.runnable     // Catch: java.lang.Throwable -> L65
            r0.run()     // Catch: java.lang.Throwable -> L65
            goto L82
        L65:
            r1 = move-exception
            com.ss.android.ugc.nimbleworker.scheduler.helper.SessionHelper$SessionPtr r0 = com.ss.android.ugc.nimbleworker.scheduler.helper.SessionHelper.sessionEnd()
            com.ss.android.ugc.nimbleworker.scheduler.helper.SessionHelper.recycle(r0)
            boolean r0 = com.ss.android.ugc.nimbleworker.LocalConfig.enableDebug
            if (r0 == 0) goto L74
            r13.recordEnd()
        L74:
            throw r1
        L75:
            java.lang.Runnable r0 = r13.runnable     // Catch: java.lang.Throwable -> L91
            r0.run()     // Catch: java.lang.Throwable -> L91
            boolean r0 = com.ss.android.ugc.nimbleworker.LocalConfig.enableDebug
            if (r0 == 0) goto L90
            r13.recordEnd()
            return r6
        L82:
            com.ss.android.ugc.nimbleworker.scheduler.helper.SessionHelper$SessionPtr r0 = com.ss.android.ugc.nimbleworker.scheduler.helper.SessionHelper.sessionEnd()
            com.ss.android.ugc.nimbleworker.scheduler.helper.SessionHelper.recycle(r0)
            boolean r0 = com.ss.android.ugc.nimbleworker.LocalConfig.enableDebug
            if (r0 == 0) goto L90
            r13.recordEnd()
        L90:
            return r6
        L91:
            r1 = move-exception
            boolean r0 = com.ss.android.ugc.nimbleworker.LocalConfig.enableDebug
            if (r0 == 0) goto L99
            r13.recordEnd()
        L99:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.nimbleworker.task.RunnableSessionThreadWrapper.doWork():com.ss.android.ugc.nimbleworker.Worker$Result");
    }

    public boolean equals(Object obj) {
        if (obj instanceof Wrapper) {
            if (getOrigin() == ((Wrapper) obj).getOrigin()) {
                return true;
            }
            return false;
        }
        if (getOrigin() == obj) {
            return true;
        }
        return false;
    }

    public static boolean findWrappedRunnable(Runnable runnable, Runnable runnable2) {
        if ((runnable2 instanceof Wrapper) && runnable == ((Wrapper) runnable2).getOrigin()) {
            return true;
        }
        return false;
    }

    public RunnableSessionThreadWrapper(String str, Runnable runnable, long j, long j2, long j3, long j4) {
        this.key = str;
        this.runnable = runnable;
        this.sessionParent = j;
        this.sessionKey = j2;
        this.sessionLevel = j3;
        this.sessionStrategy = j4;
        if (LocalConfig.enableDebug && j2 >= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Create Runnable(");
            sb.append(runnable);
            sb.append("), sessionParent(");
            sb.append(j);
            sb.append("), sessionKey(");
            sb.append(j2);
            sb.append(")");
            DebugFile.d("NimbleLocalSession", StringBuilderCache.release(sb));
            SessionHelper.printSessionStack("NimbleLocalSession", j2);
        }
        if (HandlerSessionHelper.canHook && j2 >= 0) {
            SessionHelper.hookRecord(j2, j2);
        }
    }

    public static Runnable get(String str, Runnable runnable, long j, long j2, long j3, long j4, int i) {
        if (i < 0) {
            if (runnable instanceof Comparable) {
                return new RunnableSessionThreadComparable(str, runnable, j, j2, j3, j4);
            }
            return new RunnableSessionThreadWrapper(str, runnable, j, j2, j3, j4);
        }
        if (runnable instanceof Comparable) {
            return new RunnableSessionScheduleComparable(str, runnable, j, j2, j3, j4, i);
        }
        return new RunnableSessionScheduleWrapper(str, runnable, j, j2, j3, j4, i);
    }
}
