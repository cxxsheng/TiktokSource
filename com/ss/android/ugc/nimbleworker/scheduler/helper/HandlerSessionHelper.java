package com.ss.android.ugc.nimbleworker.scheduler.helper;

import android.os.Message;
import androidx.collection.RenamedLruCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.nimbleworker.LocalConfig;
import com.ss.android.ugc.nimbleworker.debug.DebugFile;
import com.ss.android.ugc.nimbleworker.scheduler.helper.SessionHelper;
import com.ss.android.ugc.nimbleworker.scheduler.session.SessionStrategy;
import com.ss.android.ugc.nimbleworker.scheduler.session.SessionStrategyHelper;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes21.dex */
public final class HandlerSessionHelper {
    public static volatile boolean canHook;
    public static volatile boolean enable;
    public static volatile boolean enableCache;
    public static volatile int levelLimit;
    public static volatile int sessionLimit;
    public static final RenamedLruCache<Integer, SessionRecord> records = new RenamedLruCache<>(1024);
    public static final ThreadLocal<SessionRecord> recordLocal = new ThreadLocal<>();
    public static final ConcurrentLinkedQueue<SessionRecord> recordCache = new ConcurrentLinkedQueue<>();

    public static class SessionRecord {
        public String callable;
        public long sessionParent = -1;
        public long sessionKey = -1;
        public long sessionLevel = -1;
        public long sessionStrategy = -1;
    }

    public static SessionRecord createRecord() {
        SessionRecord sessionRecordPoll = recordCache.poll();
        if (sessionRecordPoll == null) {
            return new SessionRecord();
        }
        return sessionRecordPoll;
    }

    public static void recycleRecord(SessionRecord sessionRecord) {
        if (!enableCache) {
            return;
        }
        sessionRecord.callable = null;
        sessionRecord.sessionParent = -1L;
        sessionRecord.sessionKey = -1L;
        sessionRecord.sessionLevel = -1L;
        sessionRecord.sessionStrategy = -1L;
        ConcurrentLinkedQueue<SessionRecord> concurrentLinkedQueue = recordCache;
        if (concurrentLinkedQueue.size() < 512) {
            concurrentLinkedQueue.offer(sessionRecord);
        }
    }

    public static void dispatchMessageStart(Message message) {
        SessionStrategy sessionStrategy;
        SessionRecord sessionRecordRemove = records.remove(Integer.valueOf(message.hashCode()));
        if (sessionRecordRemove != null) {
            if (sessionRecordRemove.sessionKey >= 0) {
                if (canHook) {
                    long j = sessionRecordRemove.sessionKey;
                    SessionHelper.hookRecord(j, SessionHelper.autoSessionKey(j));
                }
                sessionRecordRemove.sessionLevel++;
                if (sessionRecordRemove.callable != null) {
                    sessionStrategy = ScheduleTaskHelper.getInstance().getSessionStrategy(sessionRecordRemove.callable);
                    if (sessionStrategy != null) {
                        sessionRecordRemove.sessionLevel = 1L;
                    }
                } else {
                    sessionStrategy = null;
                }
                if (LocalConfig.enableDebug) {
                    SessionHelper.recordStart(sessionRecordRemove.sessionKey);
                }
                if (sessionRecordRemove.sessionLevel <= levelLimit) {
                    if (sessionStrategy != null) {
                        SessionStrategyHelper.record(sessionStrategy);
                        sessionRecordRemove.sessionStrategy = sessionStrategy.id();
                    }
                } else {
                    sessionRecordRemove.sessionStrategy = -1L;
                }
                if (sessionRecordRemove.sessionLevel <= sessionLimit) {
                    SessionHelper.sessionStart(sessionRecordRemove.sessionKey, sessionRecordRemove.sessionLevel, sessionRecordRemove.sessionStrategy);
                }
                recordLocal.set(sessionRecordRemove);
                return;
            }
            recycleRecord(sessionRecordRemove);
        }
    }

    public static void dispatchMessageEnd(Message message) {
        long j;
        long j2;
        ThreadLocal<SessionRecord> threadLocal = recordLocal;
        SessionRecord sessionRecord = threadLocal.get();
        if (sessionRecord != null) {
            threadLocal.set(null);
            if (sessionRecord.sessionLevel <= sessionLimit) {
                SessionHelper.recycle(SessionHelper.sessionEnd());
            }
            if (LocalConfig.enableDebug) {
                SessionHelper.RecordPtr recordPtrRecordEnd = SessionHelper.recordEnd();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Dispatch Message(");
                sb.append(message);
                sb.append("), sessionParent(");
                sb.append(sessionRecord.sessionParent);
                sb.append("), sessionKey(");
                sb.append(sessionRecord.sessionKey);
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
            recycleRecord(sessionRecord);
        }
    }

    public static void addMessage(Message message, String str, long j, long j2, long j3, long j4) {
        SessionRecord sessionRecordCreateRecord = createRecord();
        sessionRecordCreateRecord.callable = str;
        sessionRecordCreateRecord.sessionParent = j;
        sessionRecordCreateRecord.sessionKey = j2;
        sessionRecordCreateRecord.sessionLevel = j3;
        sessionRecordCreateRecord.sessionStrategy = j4;
        if (LocalConfig.enableDebug) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Add Message(");
            sb.append(message);
            sb.append("), sessionParent(");
            sb.append(j);
            sb.append("), sessionKey(");
            sb.append(j2);
            sb.append(")");
            DebugFile.d("NimbleLocalSession", StringBuilderCache.release(sb));
            SessionHelper.printSessionStack("NimbleLocalSession", j2);
        }
        SessionRecord sessionRecordPut = records.put(Integer.valueOf(message.hashCode()), sessionRecordCreateRecord);
        if (sessionRecordPut != null) {
            recycleRecord(sessionRecordPut);
        }
        if (canHook && j2 >= 0) {
            SessionHelper.hookRecord(j2, j2);
        }
    }
}
