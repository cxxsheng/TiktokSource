package com.ss.android.ad.splash.utils;

import X.C1571770qtY;
import X.C21360318bm;
import X.InterfaceC21360518bo;
import android.util.Log;
import com.bytedance.android.ad.sdk.api.IALogDepend;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes40.dex */
public enum SplashAdLogger {
    DEFAULT,
    REQUEST,
    PICK,
    SHOW,
    REALTIME_V1;

    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final C21360318bm isDebugMode$delegate = new C21360318bm();

    public final boolean LIZJ() {
        return this.isDebugMode$delegate.LIZ($$delegatedProperties[0]).booleanValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SplashAdLogger.class, "isDebugMode", "isDebugMode()Z", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public final void stackTrace(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        IALogDepend iALogDepend = (IALogDepend) C1571770qtY.a.getService(InterfaceC21360518bo.class, null);
        if (iALogDepend != null) {
            String stackTraceString = Log.getStackTraceString(throwable);
            Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(throwable)");
            iALogDepend.d("SplashAdSdk", LIZIZ(0L, "", stackTraceString));
        }
    }

    SplashAdLogger() {
    }

    public final void e(String from, String str) {
        Intrinsics.checkNotNullParameter(from, "from");
        e(from, str, null);
    }

    public final void d(String from, String str) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (LIZJ()) {
            format$default(this, from, str, 0L, 4, null);
        }
    }

    public final void i(String from, String str) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (LIZJ()) {
            format$default(this, from, str, 0L, 4, null);
        }
    }

    public final void w(String from, String str) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (LIZJ()) {
            format$default(this, from, str, 0L, 4, null);
        }
    }

    public final void aLogE(String from, String str, long j) {
        Intrinsics.checkNotNullParameter(from, "from");
        aLogE(from, str, null, j);
    }

    public final void e(String from, String str, Throwable th) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (LIZJ()) {
            format$default(this, from, str, 0L, 4, null);
        }
    }

    public final void aLogD(String from, String str, long j) {
        IALogDepend iALogDepend;
        Intrinsics.checkNotNullParameter(from, "from");
        if (LIZJ()) {
            d(from, str);
            return;
        }
        String strLIZIZ = LIZIZ(j, from, str);
        if (strLIZIZ == null || (iALogDepend = (IALogDepend) C1571770qtY.a.getService(InterfaceC21360518bo.class, null)) == null) {
            return;
        }
        iALogDepend.d("SplashAdSdk", strLIZIZ);
    }

    public final void aLogI(String from, String str, long j) {
        IALogDepend iALogDepend;
        Intrinsics.checkNotNullParameter(from, "from");
        if (LIZJ()) {
            i(from, str);
            return;
        }
        String strLIZIZ = LIZIZ(j, from, str);
        if (strLIZIZ == null || (iALogDepend = (IALogDepend) C1571770qtY.a.getService(InterfaceC21360518bo.class, null)) == null) {
            return;
        }
        iALogDepend.i("SplashAdSdk", strLIZIZ);
    }

    public final void aLogW(String from, String str, long j) {
        IALogDepend iALogDepend;
        Intrinsics.checkNotNullParameter(from, "from");
        if (LIZJ()) {
            w(from, str);
            return;
        }
        String strLIZIZ = LIZIZ(j, from, str);
        if (strLIZIZ == null || (iALogDepend = (IALogDepend) C1571770qtY.a.getService(InterfaceC21360518bo.class, null)) == null) {
            return;
        }
        iALogDepend.w("SplashAdSdk", strLIZIZ, null);
    }

    public final String LIZIZ(long j, String str, String str2) {
        boolean z;
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("scene: ");
        sb2.append(name());
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(" | from: ");
        sb3.append(str);
        sb.append(StringBuilderCache.release(sb3));
        if (j > 0) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" | adId: ");
            sb4.append(j);
            sb.append(StringBuilderCache.release(sb4));
            z = true;
        } else {
            z = false;
        }
        if (str2 != null && str2.length() != 0) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(" | msg: ");
            sb5.append(str2);
            sb.append(StringBuilderCache.release(sb5));
        } else if (!z) {
            return null;
        }
        return sb.toString();
    }

    public final void aLogE(String from, String str, Throwable th, long j) {
        IALogDepend iALogDepend;
        Intrinsics.checkNotNullParameter(from, "from");
        if (LIZJ()) {
            e(from, str, th);
            return;
        }
        String strLIZIZ = LIZIZ(j, from, str);
        if (strLIZIZ == null || (iALogDepend = (IALogDepend) C1571770qtY.a.getService(InterfaceC21360518bo.class, null)) == null) {
            return;
        }
        iALogDepend.e("SplashAdSdk", strLIZIZ, th);
    }

    public static /* synthetic */ void aLogD$default(SplashAdLogger splashAdLogger, String str, String str2, long j, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                j = 0;
            }
            splashAdLogger.aLogD(str, str2, j);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: aLogD");
    }

    public static /* synthetic */ void aLogE$default(SplashAdLogger splashAdLogger, String str, String str2, long j, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                j = 0;
            }
            splashAdLogger.aLogE(str, str2, j);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: aLogE");
    }

    public static /* synthetic */ void aLogI$default(SplashAdLogger splashAdLogger, String str, String str2, long j, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                j = 0;
            }
            splashAdLogger.aLogI(str, str2, j);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: aLogI");
    }

    public static /* synthetic */ void aLogW$default(SplashAdLogger splashAdLogger, String str, String str2, long j, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                j = 0;
            }
            splashAdLogger.aLogW(str, str2, j);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: aLogW");
    }

    public static /* synthetic */ String format$default(SplashAdLogger splashAdLogger, String str, String str2, long j, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                j = 0;
            }
            return splashAdLogger.LIZIZ(j, str, str2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: format");
    }

    public static /* synthetic */ void aLogE$default(SplashAdLogger splashAdLogger, String str, String str2, Throwable th, long j, int i, Object obj) {
        if (obj == null) {
            if ((i & 8) != 0) {
                j = 0;
            }
            splashAdLogger.aLogE(str, str2, th, j);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: aLogE");
    }
}
