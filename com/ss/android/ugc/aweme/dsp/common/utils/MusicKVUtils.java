package com.ss.android.ugc.aweme.dsp.common.utils;

import X.C559401zx;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.services.apm.api.EnsureManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MusicKVUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MusicKVUtils$keva$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils$keva$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(AppContextManager.INSTANCE.getApplicationContext(), "music_dsp", 0);
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((MusicKVUtils$feedKeva$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils$feedKeva$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1);
        }
    });

    public static Keva LIZ() {
        return (Keva) LIZIZ.getValue();
    }

    public static Keva LIZIZ() {
        return (Keva) LIZ.getValue();
    }

    public static void LJFF(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        LIZIZ().storeString(key, C559401zx.LIZIZ(obj));
    }

    public static Object LIZJ(Class clazz, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        String string = LIZIZ().getString(key, "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Object objLIZ = C559401zx.LIZ(clazz, string);
        if (objLIZ == null) {
            return null;
        }
        return objLIZ;
    }

    public static Object LIZLLL(String key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj instanceof Boolean) {
            return Boolean.valueOf(LIZIZ().getBoolean(key, ((Boolean) obj).booleanValue()));
        }
        if (obj instanceof String) {
            return LIZIZ().getString(key, (String) obj);
        }
        if (obj instanceof Integer) {
            return Integer.valueOf(LIZIZ().getInt(key, ((Number) obj).intValue()));
        }
        if (obj instanceof Long) {
            return Long.valueOf(LIZIZ().getLong(key, ((Number) obj).longValue()));
        }
        if (obj instanceof Float) {
            return Float.valueOf(LIZIZ().getFloat(key, ((Number) obj).floatValue()));
        }
        EnsureManager.ensureNotReachHere(new UnsupportedOperationException("Unsupported class"));
        return obj;
    }

    public static Object LJ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj instanceof Boolean) {
            return Boolean.valueOf(LIZ().getBoolean(key, ((Boolean) obj).booleanValue()));
        }
        if (obj instanceof String) {
            return LIZ().getString(key, (String) obj);
        }
        if (obj instanceof Integer) {
            return Integer.valueOf(LIZ().getInt(key, ((Number) obj).intValue()));
        }
        if (obj instanceof Long) {
            return Long.valueOf(LIZ().getLong(key, ((Number) obj).longValue()));
        }
        if (obj instanceof Float) {
            return Float.valueOf(LIZ().getFloat(key, ((Number) obj).floatValue()));
        }
        EnsureManager.ensureNotReachHere(new UnsupportedOperationException("Unsupported class"));
        return obj;
    }

    public static void LJI(Object value, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (value instanceof Boolean) {
            LIZIZ().storeBoolean(key, ((Boolean) value).booleanValue());
            return;
        }
        if (value instanceof String) {
            LIZIZ().storeString(key, (String) value);
            return;
        }
        if (value instanceof Integer) {
            LIZIZ().storeInt(key, ((Number) value).intValue());
            return;
        }
        if (value instanceof Long) {
            LIZIZ().storeLong(key, ((Number) value).longValue());
        } else if (value instanceof Float) {
            LIZIZ().storeFloat(key, ((Number) value).floatValue());
        } else {
            EnsureManager.ensureNotReachHere(new UnsupportedOperationException("Unsupported value"));
        }
    }

    public static void LJII(Object value, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (value instanceof Boolean) {
            LIZ().storeBoolean(key, ((Boolean) value).booleanValue());
            return;
        }
        if (value instanceof String) {
            LIZ().storeString(key, (String) value);
            return;
        }
        if (value instanceof Integer) {
            LIZ().storeInt(key, ((Number) value).intValue());
            return;
        }
        if (value instanceof Long) {
            LIZ().storeLong(key, ((Number) value).longValue());
        } else if (value instanceof Float) {
            LIZ().storeFloat(key, ((Number) value).floatValue());
        } else {
            EnsureManager.ensureNotReachHere(new UnsupportedOperationException("Unsupported value"));
        }
    }
}
