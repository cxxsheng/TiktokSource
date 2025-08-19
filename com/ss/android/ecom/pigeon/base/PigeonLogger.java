package com.ss.android.ecom.pigeon.base;

import com.ss.android.ecom.pigeon.depend.log.IPigeonLogger;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PigeonLogger {
    public static final PigeonLogger LIZ = new PigeonLogger();
    public static IPigeonLogger LIZIZ;

    @JvmStatic
    public static final void LIZ(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        IPigeonLogger iPigeonLogger = LIZIZ;
        if (iPigeonLogger != null) {
            iPigeonLogger.v("pigeon_imsdk", "tryGetShopInfoCacheData", content);
        }
    }

    @JvmStatic
    public static final void dd(String methodName, String content) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(content, "content");
        IPigeonLogger iPigeonLogger = LIZIZ;
        if (iPigeonLogger != null) {
            iPigeonLogger.d("pigeon_imsdk", methodName, content);
        }
    }

    @JvmStatic
    public static final void ee(String methodName, String content) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(content, "content");
        IPigeonLogger iPigeonLogger = LIZIZ;
        if (iPigeonLogger != null) {
            iPigeonLogger.e("pigeon_imsdk", methodName, content);
        }
    }

    @JvmStatic
    public static final void ii(String methodName, String content) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(content, "content");
        IPigeonLogger iPigeonLogger = LIZIZ;
        if (iPigeonLogger != null) {
            iPigeonLogger.i("pigeon_imsdk", methodName, content);
        }
    }

    @JvmStatic
    public static final void ee(String methodName, Throwable err) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(err, "err");
        IPigeonLogger iPigeonLogger = LIZIZ;
        if (iPigeonLogger != null) {
            iPigeonLogger.e("pigeon_imsdk", methodName, err);
        }
    }

    @JvmStatic
    public static final void ee(String methodName, String content, Throwable err) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(err, "err");
        IPigeonLogger iPigeonLogger = LIZIZ;
        if (iPigeonLogger != null) {
            iPigeonLogger.e("pigeon_imsdk", methodName, content, err);
        }
    }
}
