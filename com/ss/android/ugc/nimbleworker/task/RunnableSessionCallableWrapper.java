package com.ss.android.ugc.nimbleworker.task;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.nimbleworker.LocalConfig;
import com.ss.android.ugc.nimbleworker.debug.DebugFile;
import com.ss.android.ugc.nimbleworker.scheduler.helper.HandlerSessionHelper;
import com.ss.android.ugc.nimbleworker.scheduler.helper.ScheduleTaskHelper;
import com.ss.android.ugc.nimbleworker.scheduler.helper.SessionHelper;
import com.ss.android.ugc.nimbleworker.scheduler.session.SessionStrategy;
import com.ss.android.ugc.nimbleworker.scheduler.session.SessionStrategyHelper;
import java.util.concurrent.Callable;

/* loaded from: classes21.dex */
public class RunnableSessionCallableWrapper<V> implements RunnableSession, Callable<V>, Wrapper, IgnoreSessionWrapper {
    public final Callable<V> callable;
    public final String key;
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

    @Override // com.ss.android.ugc.nimbleworker.task.Wrapper
    public Object getOrigin() {
        Callable<V> callable = this.callable;
        if (callable instanceof Wrapper) {
            return ((Wrapper) callable).getOrigin();
        }
        return callable;
    }

    public int hashCode() {
        return getOrigin().hashCode();
    }

    private void recordEnd() {
        long j;
        long j2;
        SessionHelper.RecordPtr recordPtrRecordEnd = SessionHelper.recordEnd();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Run Callable(");
        sb.append(this.callable);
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

    @Override // java.util.concurrent.Callable
    public V call() {
        SessionStrategy sessionStrategy;
        if (this.sessionKey < 0) {
            return this.callable.call();
        }
        if (HandlerSessionHelper.canHook) {
            long j = this.sessionKey;
            SessionHelper.hookRecord(j, SessionHelper.autoSessionKey(j));
        }
        long j2 = this.sessionLevel + 1;
        if (this.key != null) {
            sessionStrategy = ScheduleTaskHelper.getInstance().getSessionStrategy(this.key);
            if (sessionStrategy != null) {
                j2 = 1;
            }
        } else {
            sessionStrategy = null;
        }
        if (LocalConfig.enableDebug) {
            SessionHelper.recordStart(this.sessionKey);
        }
        long jId = this.sessionStrategy;
        if (j2 <= HandlerSessionHelper.levelLimit) {
            if (sessionStrategy != null) {
                SessionStrategyHelper.record(sessionStrategy);
                jId = sessionStrategy.id();
            }
        } else {
            jId = -1;
        }
        if (j2 <= HandlerSessionHelper.sessionLimit) {
            SessionHelper.sessionStart(this.sessionKey, j2, jId);
            try {
                return this.callable.call();
            } finally {
                SessionHelper.recycle(SessionHelper.sessionEnd());
                if (LocalConfig.enableDebug) {
                    recordEnd();
                }
            }
        }
        try {
            V vCall = this.callable.call();
            if (LocalConfig.enableDebug) {
                recordEnd();
            }
            return vCall;
        } finally {
            if (LocalConfig.enableDebug) {
                recordEnd();
            }
        }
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

    public static <V> Callable<V> get(String str, Callable<V> callable, long j, long j2, long j3, long j4) {
        return new RunnableSessionCallableWrapper(str, callable, j, j2, j3, j4);
    }

    public RunnableSessionCallableWrapper(String str, Callable<V> callable, long j, long j2, long j3, long j4) {
        this.key = str;
        this.callable = callable;
        this.sessionParent = j;
        this.sessionKey = j2;
        this.sessionLevel = j3;
        this.sessionStrategy = j4;
        if (LocalConfig.enableDebug && j2 >= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Create Callable(");
            sb.append(callable);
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
}
