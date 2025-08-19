package com.bytedance.platform.horae.java_impl.async;

import X.C02TB;
import X.C654302aA;
import android.os.Handler;
import android.os.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.platform.horae.common.Logger;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class AsyncMessageHandleUtils {
    public static final Object LOCK;
    public static final Set<String> sIgnoreTokens;
    public static Set<String> sNoScheduleList;
    public static Set<Integer> ASYNC_MESSAGE_IDS = new HashSet();
    public static Set<Integer> MESSAGE_NEED_BE_LOCKED_ID = new HashSet();
    public static final Object LOCK_FOR_SERVICES_IN_ACTIVITY_THREAD = new Object();

    static {
        ASYNC_MESSAGE_IDS.add(113);
        ASYNC_MESSAGE_IDS.add(114);
        ASYNC_MESSAGE_IDS.add(115);
        ASYNC_MESSAGE_IDS.add(116);
        Set<Integer> set = ASYNC_MESSAGE_IDS;
        Integer numValueOf = Integer.valueOf(BuildConfig.VERSION_CODE);
        set.add(numValueOf);
        ASYNC_MESSAGE_IDS.add(122);
        ASYNC_MESSAGE_IDS.add(123);
        MESSAGE_NEED_BE_LOCKED_ID.add(140);
        MESSAGE_NEED_BE_LOCKED_ID.add(118);
        MESSAGE_NEED_BE_LOCKED_ID.add(113);
        MESSAGE_NEED_BE_LOCKED_ID.add(114);
        MESSAGE_NEED_BE_LOCKED_ID.add(115);
        MESSAGE_NEED_BE_LOCKED_ID.add(116);
        MESSAGE_NEED_BE_LOCKED_ID.add(numValueOf);
        MESSAGE_NEED_BE_LOCKED_ID.add(122);
        MESSAGE_NEED_BE_LOCKED_ID.add(123);
        sIgnoreTokens = new HashSet();
        LOCK = new Object();
    }

    public static void setNoOptList(Set<String> set) {
        sNoScheduleList = set;
    }

    public static boolean isMessageNeedBeLocked(Message message) {
        if (message.getTarget() != C02TB.LIZJ()) {
            return false;
        }
        return MESSAGE_NEED_BE_LOCKED_ID.contains(Integer.valueOf(message.what));
    }

    public static void handleMessage(Message message) {
        if (message == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Success handle delay message ");
        sb.append(message.what);
        sb.append("!");
        StringBuilderCache.release(sb);
        Logger.LIZ();
        Handler handler = (Handler) C02TB.LIZJ();
        synchronized (LOCK_FOR_SERVICES_IN_ACTIVITY_THREAD) {
            message.arg2 = 1000089;
            handler.dispatchMessage(message);
        }
    }

    public static boolean isServiceOrReceiverMessage(Message message) {
        if (message.getTarget() != C02TB.LIZJ() || !ASYNC_MESSAGE_IDS.contains(Integer.valueOf(message.what)) || hintNoScheduleList(message)) {
            return false;
        }
        return true;
    }

    public static boolean hintNoScheduleList(Message message) {
        if (message != null) {
            Set<String> set = sNoScheduleList;
            boolean z = false;
            if (set == null || set.isEmpty()) {
                return false;
            }
            C654302aA c654302aALIZ = C654302aA.LIZ(message);
            synchronized (LOCK) {
                if (message.what == 114 && sNoScheduleList.contains(c654302aALIZ.LIZ)) {
                    sIgnoreTokens.add(c654302aALIZ.LIZLLL);
                }
                if (sNoScheduleList.contains(c654302aALIZ.LIZ) || sIgnoreTokens.contains(c654302aALIZ.LIZLLL)) {
                    z = true;
                }
            }
            return z;
        }
        throw new RuntimeException("Argument can not be null");
    }
}
