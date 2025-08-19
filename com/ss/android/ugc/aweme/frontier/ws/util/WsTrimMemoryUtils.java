package com.ss.android.ugc.aweme.frontier.ws.util;

import X.C18QQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.lang.reflect.Field;
import java.util.Map;

/* loaded from: classes3.dex */
public class WsTrimMemoryUtils {
    public static void clearUserOptGsonCache() {
        clearGsonCache(C18QQ.LIZ(null));
    }

    public static void clearGsonCache(Gson gson) {
        if (gson == null) {
            return;
        }
        try {
            Field declaredField = Gson.class.getDeclaredField("typeTokenCache");
            declaredField.setAccessible(true);
            ((Map) declaredField.get(gson)).clear();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fro.ws.uti.wst", "clegsca", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void trimMemory(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trimMemory : level = ");
        sb.append(i);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        clearUserOptGsonCache();
        if (5 == i || 10 == i) {
            System.gc();
        }
    }
}
