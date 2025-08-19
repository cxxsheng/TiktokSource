package com.ss.android.ugc.aweme.backflow.mira.opt;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public final class FastClassNotFoundHandler {
    public static volatile boolean LIZ;
    public static final ConcurrentHashMap<String, Status> LIZIZ = new ConcurrentHashMap<>();

    public enum Status {
        STATUS_NOTING,
        STATUS_NEED_CHECK,
        STATUS_EXCEPTION
    }

    public static void LIZIZ(String str) {
        LIZIZ.put(str, Status.STATUS_NOTING);
    }

    public static void LIZJ(String str) {
        LIZIZ.put(str, Status.STATUS_EXCEPTION);
    }

    public static Status LIZ(String str) {
        if (!LIZ) {
            return Status.STATUS_NOTING;
        }
        Status status = LIZIZ.get(str);
        if (status != null && status != Status.STATUS_NOTING) {
            Status status2 = Status.STATUS_NEED_CHECK;
            if (status == status2) {
                return status2;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("can not found ");
            sb.append(str);
            throw new NoStackClassNotFoundException(StringBuilderCache.release(sb));
        }
        return Status.STATUS_NOTING;
    }
}
