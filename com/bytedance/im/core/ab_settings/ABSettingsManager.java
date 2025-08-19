package com.bytedance.im.core.ab_settings;

import X.InterfaceC20412614nJ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.mi.IIMSdkClientInternal;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ABSettingsManager {
    public static final ABSettingsManager LIZ = new ABSettingsManager();

    public static long LIZJ(IMSdkContext context, String key, long j) {
        long jLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            ABSettingsValueMemoryCache aBSettingsCache = context.getABSettingsCache();
            aBSettingsCache.getClass();
            Long l = aBSettingsCache.LJFF.get(key);
            if (l != null) {
                return l.longValue();
            }
            InterfaceC20412614nJ aBSettingsDepend = context.getABSettingsDepend();
            if (aBSettingsDepend != null) {
                jLIZ = aBSettingsDepend.LIZ(j, key);
            } else {
                jLIZ = j;
            }
            ABSettingsValueMemoryCache aBSettingsCache2 = context.getABSettingsCache();
            aBSettingsCache2.getClass();
            aBSettingsCache2.LJFF.put(key, Long.valueOf(jLIZ));
            return jLIZ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.ab_.abs9", "glonva", "java/lang/Throwable", ProfileManager.VERSION);
            return j;
        }
    }

    public static boolean LIZ(IIMSdkClientInternal context, String key, boolean z, boolean z2) {
        boolean booleanValue;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            ABSettingsValueMemoryCache aBSettingsCache = context.getABSettingsCache();
            aBSettingsCache.getClass();
            Boolean bool = aBSettingsCache.LIZIZ.get(key);
            if (bool != null) {
                return bool.booleanValue();
            }
            InterfaceC20412614nJ aBSettingsDepend = context.getABSettingsDepend();
            if (aBSettingsDepend != null) {
                booleanValue = aBSettingsDepend.getBooleanValue(key, z, z2);
            } else {
                booleanValue = z;
            }
            ABSettingsValueMemoryCache aBSettingsCache2 = context.getABSettingsCache();
            aBSettingsCache2.getClass();
            aBSettingsCache2.LIZIZ.put(key, Boolean.valueOf(booleanValue));
            return booleanValue;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.ab_.abs9", "gboova", "java/lang/Throwable", ProfileManager.VERSION);
            return z;
        }
    }

    public static int LIZIZ(IIMSdkClientInternal context, String key, int i, boolean z) {
        int iLIZJ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            ABSettingsValueMemoryCache aBSettingsCache = context.getABSettingsCache();
            aBSettingsCache.getClass();
            Integer num = aBSettingsCache.LIZ.get(key);
            if (num != null) {
                return num.intValue();
            }
            InterfaceC20412614nJ aBSettingsDepend = context.getABSettingsDepend();
            if (aBSettingsDepend != null) {
                iLIZJ = aBSettingsDepend.LIZJ(i, key, z);
            } else {
                iLIZJ = i;
            }
            ABSettingsValueMemoryCache aBSettingsCache2 = context.getABSettingsCache();
            aBSettingsCache2.getClass();
            aBSettingsCache2.LIZ.put(key, Integer.valueOf(iLIZJ));
            return iLIZJ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.ab_.abs9", "gint3va", "java/lang/Throwable", ProfileManager.VERSION);
            return i;
        }
    }

    public static Object LIZLLL(IIMSdkClientInternal context, String key, Object obj, boolean z) {
        Object value;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            ABSettingsValueMemoryCache aBSettingsCache = context.getABSettingsCache();
            aBSettingsCache.getClass();
            Object obj2 = aBSettingsCache.LIZLLL.get(key);
            if (obj2 != null) {
                return obj2;
            }
            InterfaceC20412614nJ aBSettingsDepend = context.getABSettingsDepend();
            if (aBSettingsDepend == null || (value = aBSettingsDepend.getValue(key, obj, z)) == null) {
                value = obj;
            }
            ABSettingsValueMemoryCache aBSettingsCache2 = context.getABSettingsCache();
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Any");
            aBSettingsCache2.getClass();
            Intrinsics.checkNotNullParameter(value, "value");
            aBSettingsCache2.LIZLLL.put(key, value);
            return value;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.ab_.abs9", "gva", "java/lang/Throwable", ProfileManager.VERSION);
            return obj;
        }
    }
}
