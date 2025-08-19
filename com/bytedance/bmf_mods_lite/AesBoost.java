package com.bytedance.bmf_mods_lite;

import X.C12QT;
import X.C1FEE;
import X.C2304761F3f;
import X.C2304781F3h;
import X.C2304801F3j;
import X.C459740Hth;
import X.C461620Hwj;
import X.InterfaceC2304771F3g;
import X.InterfaceC2304811F3k;
import android.content.Context;
import com.bytedance.bmf_mods_lite.common.GsonUtils;
import com.bytedance.bmf_mods_lite.downloader.custom.ModelPathCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public final class AesBoost implements InterfaceC2304811F3k {
    public int algType;
    public final Context context;
    public long nativePtr;
    public final Lazy downloader$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(251));
    public final StringBuilder modelPathBuilder = new StringBuilder();
    public final Object initLock = new Object();

    private final com.bytedance.bmf_mods_lite.downloader.custom.b getDownloader() {
        return (com.bytedance.bmf_mods_lite.downloader.custom.b) this.downloader$delegate.getValue();
    }

    private final native String nativeAesBoostGetPerformanceReport(long j);

    private final native int nativeAesBoostGetResultTexture(long j);

    private final native int nativeAesBoostGetResultTextureMix(long j);

    private final native int nativeAesBoostProcess(long j, int i, int i2, int i3, boolean z, int i4, int i5);

    private final native int nativeAesBoostProcessMix(long j, int i, int i2, int i3, boolean z, int i4, int i5);

    private final native int nativeAesBoostProcessOes(long j, int i, int i2, int i3, float[] fArr, boolean z, int i4, int i5);

    private final native int nativeAesBoostProcessOesMix(long j, int i, int i2, int i3, float[] fArr, boolean z, int i4, int i5);

    private final native void nativeConfigPerformanceMeasurement(long j, boolean z, int i, int i2);

    private final native long nativeCreateAesBoost();

    private final native int nativeInitGlRuntime(long j);

    private final native void nativeReleaseAesBoost(long j);

    public final native int nativeInitAesBoost(long j, boolean z, int i, int i2, int i3, int i4, String str, String str2, int i5, String str3, String str4, int i6);

    @Override // X.InterfaceC2304811F3k
    public void Free() {
        Object objCreateFailure;
        try {
            Intrinsics.checkNotNullExpressionValue(C2304801F3j.LIZJ, "SoLoader.getInstance()");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bmf_mods_lite.AesBoost", "Free", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (C2304801F3j.LIZIZ) {
            if (this.nativePtr != 0) {
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
                if (Result.m1873isSuccessimpl(objCreateFailure)) {
                    synchronized (this.initLock) {
                        C461620Hwj.LIZJ("bmf_mods_lite", "AesBoost Free");
                        nativeReleaseAesBoost(this.nativePtr);
                    }
                    this.nativePtr = 0L;
                    return;
                }
                return;
            }
            "Check failed.".toString();
            throw new IllegalStateException("Check failed.");
        }
        "Check failed.".toString();
        throw new IllegalStateException("Check failed.");
    }

    public int GetResultTexture() {
        Object objCreateFailure;
        try {
            Intrinsics.checkNotNullExpressionValue(C2304801F3j.LIZJ, "SoLoader.getInstance()");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bmf_mods_lite.AesBoost", "GetResultTexture", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (C2304801F3j.LIZIZ) {
            if (this.nativePtr != 0) {
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    return -100010;
                }
                return nativeAesBoostGetResultTexture(this.nativePtr);
            }
            "Check failed.".toString();
            throw new IllegalStateException("Check failed.");
        }
        "Check failed.".toString();
        throw new IllegalStateException("Check failed.");
    }

    @Override // X.InterfaceC2304811F3k
    public int GetResultTextureMix() {
        Object objCreateFailure;
        try {
            Intrinsics.checkNotNullExpressionValue(C2304801F3j.LIZJ, "SoLoader.getInstance()");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bmf_mods_lite.AesBoost", "GetResultTextureMix", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (C2304801F3j.LIZIZ) {
            if (this.nativePtr != 0) {
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    return -100010;
                }
                return nativeAesBoostGetResultTextureMix(this.nativePtr);
            }
            "Check failed.".toString();
            throw new IllegalStateException("Check failed.");
        }
        "Check failed.".toString();
        throw new IllegalStateException("Check failed.");
    }

    public C12QT GetPerformanceReport() {
        Object objCreateFailure;
        String strNativeAesBoostGetPerformanceReport;
        try {
            Intrinsics.checkNotNullExpressionValue(C2304801F3j.LIZJ, "SoLoader.getInstance()");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bmf_mods_lite.AesBoost", "GetPerformanceReport", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (C2304801F3j.LIZIZ) {
            if (this.nativePtr != 0) {
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null || (strNativeAesBoostGetPerformanceReport = nativeAesBoostGetPerformanceReport(this.nativePtr)) == null || strNativeAesBoostGetPerformanceReport.length() == 0) {
                    return null;
                }
                Lazy lazy = GsonUtils.LIZ;
                String json = "{\"alg_name\":\"AesBoost_" + this.algType + "\"," + strNativeAesBoostGetPerformanceReport + '}';
                Intrinsics.checkNotNullParameter(json, "json");
                return (C12QT) GsonProtectorUtils.fromJson((Gson) GsonUtils.LIZ.getValue(), json, C12QT.class);
            }
            "Check failed.".toString();
            throw new IllegalStateException("Check failed.");
        }
        "Check failed.".toString();
        throw new IllegalStateException("Check failed.");
    }

    public AesBoost(Context context) {
        this.context = context;
        C461620Hwj.LIZJ("bmf_mods_lite", "New AesBoost");
        C2304801F3j.LIZJ.LIZ = context.getApplicationContext();
    }

    public void PerformanceMeasurementConfig(C2304781F3h c2304781F3h) {
        try {
            Intrinsics.checkNotNullExpressionValue(C2304801F3j.LIZJ, "SoLoader.getInstance()");
            if (C2304801F3j.LIZIZ) {
                if (this.nativePtr != 0) {
                    "config null".toString();
                    throw new IllegalArgumentException("config null");
                }
                "Check failed.".toString();
                throw new IllegalStateException("Check failed.");
            }
            "Check failed.".toString();
            throw new IllegalStateException("Check failed.");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bmf_mods_lite.AesBoost", "PerformanceMeasurementConfig", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                return;
            }
            Intrinsics.checkNotNull(c2304781F3h);
            throw null;
        }
    }

    public int ProcessTexture(int i, int i2, int i3, boolean z, int i4, int i5) {
        boolean z2;
        Object objCreateFailure;
        Object objCreateFailure2;
        if (i2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bmf_mods_lite.AesBoost", "ProcessTexture", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (z2) {
            if (i3 > 0) {
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ProcessTexture error, ");
                    sb.append(thM1869exceptionOrNullimpl.getMessage());
                    C461620Hwj.LIZIZ(StringBuilderCache.release(sb));
                    return -100020;
                }
                try {
                    Intrinsics.checkNotNullExpressionValue(C2304801F3j.LIZJ, "SoLoader.getInstance()");
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.bmf_mods_lite.AesBoost", "ProcessTexture", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                if (C2304801F3j.LIZIZ) {
                    if (this.nativePtr != 0) {
                        objCreateFailure2 = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure2);
                        if (Result.m1869exceptionOrNullimpl(objCreateFailure2) != null) {
                            return -100010;
                        }
                        return nativeAesBoostProcess(this.nativePtr, i, i2, i3, z, i4, i5);
                    }
                    "Check failed.".toString();
                    throw new IllegalStateException("Check failed.");
                }
                "Check failed.".toString();
                throw new IllegalStateException("Check failed.");
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("height ");
            sb2.append(i3);
            sb2.append(" invalid");
            String strRelease = StringBuilderCache.release(sb2);
            strRelease.toString();
            throw new IllegalArgumentException(strRelease);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("width ");
        sb3.append(i2);
        sb3.append(" invalid");
        String strRelease2 = StringBuilderCache.release(sb3);
        strRelease2.toString();
        throw new IllegalArgumentException(strRelease2);
    }

    @Override // X.InterfaceC2304811F3k
    public int ProcessTextureMix(int i, int i2, int i3, boolean z, int i4, int i5) {
        boolean z2;
        Object objCreateFailure;
        Object objCreateFailure2;
        if (i2 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bmf_mods_lite.AesBoost", "ProcessTextureMix", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (z2) {
            if (i3 > 0) {
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ProcessTextureMix error, ");
                    sb.append(thM1869exceptionOrNullimpl.getMessage());
                    C461620Hwj.LIZIZ(StringBuilderCache.release(sb));
                    return -100020;
                }
                try {
                    Intrinsics.checkNotNullExpressionValue(C2304801F3j.LIZJ, "SoLoader.getInstance()");
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.bmf_mods_lite.AesBoost", "ProcessTextureMix", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                if (C2304801F3j.LIZIZ) {
                    if (this.nativePtr != 0) {
                        objCreateFailure2 = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure2);
                        if (Result.m1869exceptionOrNullimpl(objCreateFailure2) != null) {
                            return -100010;
                        }
                        return nativeAesBoostProcessMix(this.nativePtr, i, i2, i3, z, i4, i5);
                    }
                    "Check failed.".toString();
                    throw new IllegalStateException("Check failed.");
                }
                "Check failed.".toString();
                throw new IllegalStateException("Check failed.");
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("height ");
            sb2.append(i3);
            sb2.append(" invalid");
            String strRelease = StringBuilderCache.release(sb2);
            strRelease.toString();
            throw new IllegalArgumentException(strRelease);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("width ");
        sb3.append(i2);
        sb3.append(" invalid");
        String strRelease2 = StringBuilderCache.release(sb3);
        strRelease2.toString();
        throw new IllegalArgumentException(strRelease2);
    }

    public int ProcessOesTexture(int i, int i2, int i3, float[] fArr, boolean z, int i4, int i5) {
        Object objCreateFailure;
        Object objCreateFailure2;
        boolean z2;
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bmf_mods_lite.AesBoost", "ProcessOesTexture", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (fArr != null) {
            if (i2 > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                if (i3 > 0) {
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ProcessOesTexture error, ");
                        sb.append(thM1869exceptionOrNullimpl.getMessage());
                        C461620Hwj.LIZIZ(StringBuilderCache.release(sb));
                        return -100020;
                    }
                    try {
                        Intrinsics.checkNotNullExpressionValue(C2304801F3j.LIZJ, "SoLoader.getInstance()");
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.bmf_mods_lite.AesBoost", "ProcessOesTexture", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure2 = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure2);
                    }
                    if (C2304801F3j.LIZIZ) {
                        if (this.nativePtr != 0) {
                            objCreateFailure2 = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure2);
                            if (Result.m1869exceptionOrNullimpl(objCreateFailure2) != null) {
                                return -100010;
                            }
                            long j = this.nativePtr;
                            Intrinsics.checkNotNull(fArr);
                            return nativeAesBoostProcessOes(j, i, i2, i3, fArr, z, i4, i5);
                        }
                        "Check failed.".toString();
                        throw new IllegalStateException("Check failed.");
                    }
                    "Check failed.".toString();
                    throw new IllegalStateException("Check failed.");
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("height ");
                sb2.append(i3);
                sb2.append(" invalid");
                String strRelease = StringBuilderCache.release(sb2);
                strRelease.toString();
                throw new IllegalArgumentException(strRelease);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("width ");
            sb3.append(i2);
            sb3.append(" invalid");
            String strRelease2 = StringBuilderCache.release(sb3);
            strRelease2.toString();
            throw new IllegalArgumentException(strRelease2);
        }
        "matrix empty".toString();
        throw new IllegalArgumentException("matrix empty");
    }

    @Override // X.InterfaceC2304811F3k
    public int ProcessOesTextureMix(int i, int i2, int i3, float[] fArr, boolean z, int i4, int i5) {
        Object objCreateFailure;
        Object objCreateFailure2;
        boolean z2;
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bmf_mods_lite.AesBoost", "ProcessOesTextureMix", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (fArr != null) {
            if (i2 > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                if (i3 > 0) {
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ProcessOesTextureMix error, ");
                        sb.append(thM1869exceptionOrNullimpl.getMessage());
                        C461620Hwj.LIZIZ(StringBuilderCache.release(sb));
                        return -100020;
                    }
                    try {
                        Intrinsics.checkNotNullExpressionValue(C2304801F3j.LIZJ, "SoLoader.getInstance()");
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.bmf_mods_lite.AesBoost", "ProcessOesTextureMix", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure2 = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure2);
                    }
                    if (C2304801F3j.LIZIZ) {
                        if (this.nativePtr != 0) {
                            objCreateFailure2 = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure2);
                            if (Result.m1869exceptionOrNullimpl(objCreateFailure2) != null) {
                                return -100010;
                            }
                            long j = this.nativePtr;
                            Intrinsics.checkNotNull(fArr);
                            return nativeAesBoostProcessOesMix(j, i, i2, i3, fArr, z, i4, i5);
                        }
                        "Check failed.".toString();
                        throw new IllegalStateException("Check failed.");
                    }
                    "Check failed.".toString();
                    throw new IllegalStateException("Check failed.");
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("height ");
                sb2.append(i3);
                sb2.append(" invalid");
                String strRelease = StringBuilderCache.release(sb2);
                strRelease.toString();
                throw new IllegalArgumentException(strRelease);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("width ");
            sb3.append(i2);
            sb3.append(" invalid");
            String strRelease2 = StringBuilderCache.release(sb3);
            strRelease2.toString();
            throw new IllegalArgumentException(strRelease2);
        }
        "matrix empty".toString();
        throw new IllegalArgumentException("matrix empty");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    @Override // X.InterfaceC2304811F3k
    public int Init(final int i, final int i2, final int i3, final int i4, String str, String str2, final C2304761F3f c2304761F3f, final InterfaceC2304771F3g interfaceC2304771F3g) throws Throwable {
        ?? r7;
        Object objCreateFailure;
        Object objCreateFailure2;
        AesBoost aesBoost;
        int iHashCode;
        AesBoost aesBoost2;
        final String str3 = str2;
        final String str4 = str;
        try {
        } catch (Throwable th) {
            r7 = "c.b.bmf_mods_lite.AesBoost";
            CatcherTrace.reportThrowable(th, "c.b.bmf_mods_lite.AesBoost", "Init", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (i2 > 0) {
            if (i3 > 0) {
                if (c2304761F3f != null) {
                    int[] iArr = c2304761F3f.LIZJ;
                    if (iArr != null) {
                        if (iArr.length == 0) {
                            "config groupIds empty".toString();
                            throw new IllegalArgumentException("config groupIds empty");
                        }
                        if (c2304761F3f.LIZLLL > 0) {
                            Intrinsics.checkNotNullExpressionValue(c2304761F3f.LIZIZ, "config.modelNamePrefix");
                            if (!StringsKt__StringsKt.isBlank(r2)) {
                                objCreateFailure = c2304761F3f.LIZ;
                                if (objCreateFailure != null) {
                                    Result.m1866constructorimpl(objCreateFailure);
                                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                                    if (thM1869exceptionOrNullimpl != null) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("AesBoost Init error, ");
                                        sb.append(thM1869exceptionOrNullimpl.getMessage());
                                        C461620Hwj.LIZIZ(StringBuilderCache.release(sb));
                                        return -100020;
                                    }
                                    try {
                                        aesBoost2 = this;
                                        Intrinsics.checkNotNullExpressionValue(C2304801F3j.LIZJ, "SoLoader.getInstance()");
                                    } catch (Throwable th2) {
                                        CatcherTrace.reportThrowable(th2, "c.b.bmf_mods_lite.AesBoost", "Init", "java/lang/Throwable", ProfileManager.VERSION);
                                        objCreateFailure2 = ResultKt.createFailure(th2);
                                        Result.m1866constructorimpl(objCreateFailure2);
                                        aesBoost = r7;
                                    }
                                    if (C2304801F3j.LIZIZ) {
                                        long jNativeCreateAesBoost = aesBoost2.nativeCreateAesBoost();
                                        aesBoost2.nativePtr = jNativeCreateAesBoost;
                                        if (jNativeCreateAesBoost != 0) {
                                            objCreateFailure2 = Unit.INSTANCE;
                                            Result.m1866constructorimpl(objCreateFailure2);
                                            aesBoost = aesBoost2;
                                            if (Result.m1869exceptionOrNullimpl(objCreateFailure2) != null) {
                                                return -100010;
                                            }
                                            StringBuilder sb2 = new StringBuilder("AesBoost Init, algType ");
                                            sb2.append(i);
                                            sb2.append(", maxWidth ");
                                            sb2.append(i2);
                                            sb2.append(", maxHeight ");
                                            sb2.append(i3);
                                            sb2.append(", poolSize ");
                                            sb2.append(i4);
                                            sb2.append(", licenseModuleName ");
                                            sb2.append(str4);
                                            sb2.append(",programCacheDir ");
                                            sb2.append(str3);
                                            sb2.append(", config ");
                                            sb2.append(String.valueOf(c2304761F3f));
                                            sb2.append(", callback ");
                                            if (interfaceC2304771F3g != null) {
                                                iHashCode = interfaceC2304771F3g.hashCode();
                                            } else {
                                                iHashCode = 0;
                                            }
                                            sb2.append(iHashCode);
                                            C461620Hwj.LIZJ("bmf_mods_lite", sb2.toString());
                                            aesBoost.algType = i;
                                            Intrinsics.checkNotNull(c2304761F3f);
                                            int[] iArr2 = c2304761F3f.LIZJ;
                                            Intrinsics.checkNotNullExpressionValue(iArr2, "config!!.groupIds");
                                            ArrayList arrayList = new ArrayList(iArr2.length);
                                            for (int i5 : iArr2) {
                                                arrayList.add(Integer.valueOf(1 << i5));
                                            }
                                            Iterator it = arrayList.iterator();
                                            if (it.hasNext()) {
                                                Object next = it.next();
                                                while (it.hasNext()) {
                                                    next = Integer.valueOf(((Number) next).intValue() | ((Number) it.next()).intValue());
                                                }
                                                final int iIntValue = ((Number) next).intValue();
                                                int[] iArr3 = c2304761F3f.LIZJ;
                                                Intrinsics.checkNotNullExpressionValue(iArr3, "config.groupIds");
                                                ArrayList arrayList2 = new ArrayList(iArr3.length);
                                                for (int i6 : iArr3) {
                                                    StringBuilder sb3 = StringBuilderCache.get();
                                                    sb3.append(c2304761F3f.LIZIZ);
                                                    sb3.append('_');
                                                    sb3.append(i6);
                                                    arrayList2.add(StringBuilderCache.release(sb3));
                                                }
                                                Object[] array = arrayList2.toArray(new String[0]);
                                                if (array != null) {
                                                    String[] strArr = (String[]) array;
                                                    aesBoost.nativeInitGlRuntime(aesBoost.nativePtr);
                                                    String strLIZ = ModelPathCache.LIZIZ.LIZ(ArraysKt___ArraysKt.joinToString$default(strArr, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
                                                    if (strLIZ != null && strLIZ.length() != 0 && !C459740Hth.LIZIZ(strLIZ)) {
                                                        File file = new File(strLIZ);
                                                        if (file.exists() && file.exists() && file.isDirectory()) {
                                                            for (String str5 : strArr) {
                                                                File fileResolve = FilesKt__UtilsKt.resolve(file, str5);
                                                                String absolutePath = fileResolve.getAbsolutePath();
                                                                Intrinsics.checkNotNullExpressionValue(absolutePath, "modelFile.absolutePath");
                                                                if (!C459740Hth.LIZIZ(absolutePath) && C459740Hth.LJ(fileResolve)) {
                                                                }
                                                            }
                                                            aesBoost.modelPathBuilder.setLength(0);
                                                            aesBoost.modelPathBuilder.append(strLIZ);
                                                            synchronized (aesBoost.initLock) {
                                                                try {
                                                                    long j = aesBoost.nativePtr;
                                                                    if (str4 == null) {
                                                                        str4 = "";
                                                                    }
                                                                    if (str3 == null) {
                                                                        str3 = "";
                                                                    }
                                                                    String string = aesBoost.modelPathBuilder.toString();
                                                                    Intrinsics.checkNotNullExpressionValue(string, "modelPathBuilder.toString()");
                                                                    String str6 = c2304761F3f.LIZIZ;
                                                                    Intrinsics.checkNotNullExpressionValue(str6, "config.modelNamePrefix");
                                                                    try {
                                                                        int iNativeInitAesBoost = aesBoost.nativeInitAesBoost(j, false, i, i2, i3, i4, str4, str3, iIntValue, string, str6, c2304761F3f.LIZLLL);
                                                                        C461620Hwj.LIZJ("bmf_mods_lite", "AesBoost init without downloading, result: " + iNativeInitAesBoost);
                                                                        if (interfaceC2304771F3g != null) {
                                                                            interfaceC2304771F3g.onInitResult(iNativeInitAesBoost);
                                                                        }
                                                                        return iNativeInitAesBoost;
                                                                    } catch (Throwable th3) {
                                                                        th = th3;
                                                                        throw th;
                                                                    }
                                                                } catch (Throwable th4) {
                                                                    th = th4;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    com.bytedance.bmf_mods_lite.downloader.custom.b downloader = aesBoost.getDownloader();
                                                    String str7 = c2304761F3f.LIZIZ + "_dir";
                                                    StringBuilder sb4 = aesBoost.modelPathBuilder;
                                                    Map<String, String> map = c2304761F3f.LIZ;
                                                    Intrinsics.checkNotNullExpressionValue(map, "config.paramMap");
                                                    downloader.LIZIZ(strArr, str7, sb4, map, null, new C1FEE() { // from class: com.bytedance.bmf_mods_lite.AesBoost.Init.7
                                                        @Override // X.C1FEE
                                                        public final void callback(int i7) {
                                                            int iNativeInitAesBoost2;
                                                            if (i7 != 0) {
                                                                C461620Hwj.LIZIZ("AesBoost download failed");
                                                                InterfaceC2304771F3g interfaceC2304771F3g2 = interfaceC2304771F3g;
                                                                if (interfaceC2304771F3g2 != null) {
                                                                    interfaceC2304771F3g2.onInitResult(i7 - 1100000);
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            synchronized (AesBoost.this.initLock) {
                                                                AesBoost aesBoost3 = AesBoost.this;
                                                                long j2 = aesBoost3.nativePtr;
                                                                int i8 = i;
                                                                int i9 = i2;
                                                                int i10 = i3;
                                                                int i11 = i4;
                                                                String str8 = str4;
                                                                if (str8 == null) {
                                                                    str8 = "";
                                                                }
                                                                String str9 = str3;
                                                                if (str9 == null) {
                                                                    str9 = "";
                                                                }
                                                                int i12 = iIntValue;
                                                                String string2 = aesBoost3.modelPathBuilder.toString();
                                                                Intrinsics.checkNotNullExpressionValue(string2, "modelPathBuilder.toString()");
                                                                String str10 = c2304761F3f.LIZIZ;
                                                                Intrinsics.checkNotNullExpressionValue(str10, "config.modelNamePrefix");
                                                                iNativeInitAesBoost2 = aesBoost3.nativeInitAesBoost(j2, true, i8, i9, i10, i11, str8, str9, i12, string2, str10, c2304761F3f.LIZLLL);
                                                            }
                                                            StringBuilder sb5 = StringBuilderCache.get();
                                                            sb5.append("AesBoost init after download, result: ");
                                                            sb5.append(iNativeInitAesBoost2);
                                                            C461620Hwj.LIZJ("bmf_mods_lite", StringBuilderCache.release(sb5));
                                                            InterfaceC2304771F3g interfaceC2304771F3g3 = interfaceC2304771F3g;
                                                            if (interfaceC2304771F3g3 == null) {
                                                                return;
                                                            }
                                                            interfaceC2304771F3g3.onInitResult(iNativeInitAesBoost2);
                                                        }
                                                    });
                                                    return 200010;
                                                }
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                                            }
                                            throw new UnsupportedOperationException("Empty collection can't be reduced.");
                                        }
                                        "Check failed.".toString();
                                        throw new IllegalStateException("Check failed.");
                                    }
                                    "Check failed.".toString();
                                    throw new IllegalStateException("Check failed.");
                                }
                                "config paramMap null".toString();
                                throw new IllegalArgumentException("config paramMap null");
                            }
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("modelName ");
                            sb5.append(c2304761F3f.LIZIZ);
                            String strRelease = StringBuilderCache.release(sb5);
                            strRelease.toString();
                            throw new IllegalArgumentException(strRelease);
                        }
                        "downsample must be greater than 0".toString();
                        throw new IllegalArgumentException("downsample must be greater than 0");
                    }
                    "config groupIds null".toString();
                    throw new IllegalArgumentException("config groupIds null");
                }
                "config null".toString();
                throw new IllegalArgumentException("config null");
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("maxHeight ");
            sb6.append(i3);
            sb6.append(" invalid");
            String strRelease2 = StringBuilderCache.release(sb6);
            strRelease2.toString();
            throw new IllegalArgumentException(strRelease2);
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("maxWidth ");
        sb7.append(i2);
        sb7.append(" invalid");
        String strRelease3 = StringBuilderCache.release(sb7);
        strRelease3.toString();
        throw new IllegalArgumentException(strRelease3);
    }
}
