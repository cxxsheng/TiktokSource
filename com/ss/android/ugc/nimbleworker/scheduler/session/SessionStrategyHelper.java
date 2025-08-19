package com.ss.android.ugc.nimbleworker.scheduler.session;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes21.dex */
public class SessionStrategyHelper {
    public static final ConcurrentHashMap<Long, SessionStrategy> strategyRecord = new ConcurrentHashMap<>();

    public static SessionStrategy get(long j) {
        return strategyRecord.get(Long.valueOf(j));
    }

    public static SessionStrategy remove(long j) {
        return strategyRecord.remove(Long.valueOf(j));
    }

    public static long record(SessionStrategy sessionStrategy) {
        if (sessionStrategy == null) {
            return -1L;
        }
        strategyRecord.put(Long.valueOf(sessionStrategy.id()), sessionStrategy);
        return sessionStrategy.id();
    }
}
