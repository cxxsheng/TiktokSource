package com.bytedance.bmf_mods_lite;

import X.C12QT;
import X.C1887110z6A;
import X.C1FA5;
import X.C1FEE;
import X.C1FEF;
import X.C1FEG;
import X.C1FEH;
import X.C1FEI;
import X.C1FEJ;
import X.C1FEK;
import X.C1FEL;
import X.C1FEM;
import X.C2304781F3h;
import X.C2304801F3j;
import X.C461620Hwj;
import android.content.Context;
import android.graphics.Bitmap;
import android.hardware.HardwareBuffer;
import android.text.TextUtils;
import com.bytedance.bmf_mods_lite.common.GsonUtils;
import com.bytedance.bmf_mods_lite.packageHandler.PackageHandler;
import com.bytedance.bmf_mods_lite.packageHandler.Param;
import com.bytedance.bmf_mods_lite.packageHandler.VideoFrame;
import com.bytedance.bmf_mods_lite_api.bean.SRConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class VideoSuperResolution implements C1FEM {
    public int algType;
    public int backend;
    public C1FEF mDownloader;
    public long mNativePtr;
    public C1FEG mPackageSRHandler;
    public int scaleType;
    public final StringBuilder modelPathBuilder = new StringBuilder();
    public boolean enableOvershootReduction = false;
    public float overshootThreshold = Float.MAX_VALUE;
    public float overshootCoefficiency = Float.MAX_VALUE;
    public boolean disableNonIdentityMatrixCvt = false;

    private native void nativeConfigPerformanceMeasurement(long j, boolean z, int i, int i2);

    private native long nativeCreateSuperResolution();

    private native int nativeInitGlRuntime(long j, int i, int i2, int i3, int i4, int i5, int i6);

    private native int nativeInitSuperResolution(long j, int i, int i2, int i3, int i4, int i5, int i6, String str, String str2, String str3, int i7);

    private native int nativeInitSuperResolutionWithSharpness(long j, int i, int i2, int i3, int i4, int i5, int i6, String str, String str2, String str3, int i7, int i8, String str4);

    private native void nativeReleaseSuperResolution(long j);

    private native String nativeSuperResolutionGetPerformanceReport(long j);

    private native int nativeSuperResolutionGetQueuingTaskNum(long j);

    private native int nativeSuperResolutionGetResultTexture(long j);

    private native int nativeSuperResolutionOesProcess(long j, int i, float[] fArr, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j2);

    private native int nativeSuperResolutionOesProcessMultiScale(long j, int i, float[] fArr, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j2, int i9, int i10);

    private native int nativeSuperResolutionOesProcessWithSharpness(long j, int i, float[] fArr, int i2, int i3, int i4);

    private native int nativeSuperResolutionOesYuvProcessWithSharpness(long j, int i, int i2, int i3, float[] fArr, float[] fArr2, float[] fArr3, boolean z, int i4, int i5, int i6, int i7, int i8, int i9, boolean z2, int[] iArr);

    private native int nativeSuperResolutionProcess(long j, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j2);

    private native int nativeSuperResolutionProcessBitmapMultiScale(long j, int i, Bitmap bitmap, Bitmap bitmap2, HardwareBuffer hardwareBuffer, int i2, int i3);

    private native int nativeSuperResolutionProcessMultiScale(long j, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j2, int i9, int i10);

    private native int nativeSuperResolutionProcessWithSharpness(long j, int i, int i2, int i3, int i4, boolean z, int[] iArr);

    private native int nativeSuperResolutionSetOvershootReductionParams(long j, float f, float f2, boolean z);

    public /* bridge */ /* synthetic */ int DisableAlg(int i) {
        return -1;
    }

    public /* bridge */ /* synthetic */ int EnableAlgAsync(C1FEL c1fel, C1FEJ c1fej) {
        return -1;
    }

    @Override // X.C1FEM
    public void Free() {
        long j = this.mNativePtr;
        if (j != 0) {
            nativeReleaseSuperResolution(j);
            this.mNativePtr = 0L;
        }
    }

    public VideoSuperResolution() {
        C461620Hwj.LIZJ("bmf_mods_lite", "New VideoSuperResolution");
    }

    @Override // X.C1FEM
    public int GetQueuingTaskNum() {
        boolean z = C2304801F3j.LIZIZ;
        if (!C2304801F3j.LIZIZ || this.algType != 4 || this.backend != 3) {
            return -1;
        }
        return nativeSuperResolutionGetQueuingTaskNum(this.mNativePtr);
    }

    public C12QT GetPerformanceReport() {
        if (!C2304801F3j.LIZIZ) {
            return null;
        }
        long j = this.mNativePtr;
        if (j == 0) {
            return null;
        }
        String strNativeSuperResolutionGetPerformanceReport = nativeSuperResolutionGetPerformanceReport(j);
        if (TextUtils.isEmpty(strNativeSuperResolutionGetPerformanceReport)) {
            return null;
        }
        Lazy lazy = GsonUtils.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\"alg_name\":\"SR_");
        sb.append(this.algType);
        sb.append("\",");
        sb.append(strNativeSuperResolutionGetPerformanceReport);
        sb.append("}");
        String json = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(json, "json");
        return (C12QT) GsonProtectorUtils.fromJson((Gson) GsonUtils.LIZ.getValue(), json, C12QT.class);
    }

    public void PerformanceMeasurementConfig(C2304781F3h c2304781F3h) {
        boolean z = C2304801F3j.LIZIZ;
        boolean z2 = C2304801F3j.LIZIZ;
    }

    public VideoSuperResolution(Context context) {
        C461620Hwj.LIZJ("bmf_mods_lite", "New VideoSuperResolution with context");
        C2304801F3j.LIZJ.LIZ = context.getApplicationContext();
    }

    public void GiveBackBuffer(int i) {
        C1FEG c1feg = this.mPackageSRHandler;
        if (c1feg != null) {
            VideoFrame videoFrame = (VideoFrame) ((HashMap) c1feg.LJI).get(Integer.valueOf(i));
            if (c1feg.LIZ != null && videoFrame != null) {
                c1feg.LJII.add(videoFrame);
                c1feg.LIZ.LIZIZ(videoFrame);
            }
        }
    }

    public int InitPackage(C1FEK c1fek) {
        boolean z = C2304801F3j.LIZIZ;
        if (!C2304801F3j.LIZIZ) {
            return -100010;
        }
        if (this.mPackageSRHandler == null) {
            C1FEG c1feg = new C1FEG();
            this.mPackageSRHandler = c1feg;
            if (c1feg.LIZIZ == null) {
                c1feg.LIZIZ = new Param();
            }
            if (c1feg.LIZ == null) {
                c1feg.LIZ = new PackageHandler();
            }
            throw null;
        }
        return 0;
    }

    public int EnableAlg(C1FEL c1fel) {
        C1FEG c1feg = this.mPackageSRHandler;
        if (c1feg == null || c1feg.LIZ == null) {
            return -100010;
        }
        if (c1feg.LJFF == null) {
            c1feg.LJFF = new VideoFrame();
        }
        if (c1feg.LIZIZ == null) {
            c1feg.LIZIZ = new Param();
        }
        if (c1feg.LIZLLL == null) {
            c1feg.LIZLLL = new Param();
        }
        if (c1feg.LIZJ == null) {
            c1feg.LIZJ = new Param();
        }
        if (c1feg.LJ == null) {
            c1feg.LJ = new Param();
        }
        if (c1feg.LJII == null) {
            c1feg.LJII = new ArrayList<>();
        }
        if (c1feg.LJI == null) {
            c1feg.LJI = new HashMap();
        }
        c1feg.LIZJ.LIZIZ(0, 1101L);
        throw null;
    }

    public int ProcessTexture(int i, int i2, int i3) {
        return ProcessTexture(i, i2, i3, 0, 0, 0, 0, 0, 0L);
    }

    public int ProcessOesTexture(int i, int i2, int i3, float[] fArr) {
        return ProcessOesTexture(i, i2, i3, fArr, 0, 0, 0, 0, 0, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0067  */
    @Override // X.C1FEM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.graphics.Bitmap ProcessMultiScaleBitmap(android.graphics.Bitmap r26, int r27, X.C1887110z6A r28, X.C1FEH r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bmf_mods_lite.VideoSuperResolution.ProcessMultiScaleBitmap(android.graphics.Bitmap, int, X.0z6A, X.1FEH):android.graphics.Bitmap");
    }

    @Override // X.C1FEM
    public int ProcessTexture(int i, int i2, int i3, C1FEI c1fei, C1887110z6A c1887110z6A, C1FEH c1feh) {
        return ProcessTexture(i, i2, i3, c1fei, c1887110z6A, c1feh, null);
    }

    public int ProcessOesTexture(int i, int i2, int i3, float[] fArr, float[] fArr2, float[] fArr3, boolean z) {
        boolean z2 = C2304801F3j.LIZIZ;
        if (!C2304801F3j.LIZIZ) {
            return -1;
        }
        long j = this.mNativePtr;
        if (j == 0 || nativeSuperResolutionOesYuvProcessWithSharpness(j, i, i2, i3, fArr, fArr2, fArr3, z, 0, 0, 0, 0, 0, 1, false, null) != 0) {
            return -1;
        }
        return nativeSuperResolutionGetResultTexture(this.mNativePtr);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0144 A[ADDED_TO_REGION, REMOVE] */
    @Override // X.C1FEM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int ProcessTexture(int r23, int r24, int r25, X.C1FEI r26, X.C1887110z6A r27, X.C1FEH r28, X.C2272161Dpr r29) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bmf_mods_lite.VideoSuperResolution.ProcessTexture(int, int, int, X.1FEI, X.0z6A, X.1FEH, X.1Dpr):int");
    }

    @Override // X.C1FEM
    public int ProcessOesTexture(int i, int i2, int i3, float[] fArr, C1FEI c1fei, C1887110z6A c1887110z6A, C1FEH c1feh, C1FA5 c1fa5) {
        return ProcessOesTexture(i, i2, i3, fArr, c1fei, c1887110z6A, c1feh, c1fa5, null);
    }

    @Override // X.C1FEM
    public int Init(int i, int i2, int i3, int i4, String str, String str2, String str3, int i5, int i6) {
        return Init(i, i2, i3, i4, str, str2, str3, i5, i6, 0);
    }

    public int ProcessTexture(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j) {
        boolean z = C2304801F3j.LIZIZ;
        if (!C2304801F3j.LIZIZ) {
            return -1;
        }
        long j2 = this.mNativePtr;
        if (j2 == 0 || nativeSuperResolutionProcess(j2, i, i2, i3, i4, i5, i6, i7, i8, j) != 0) {
            return -1;
        }
        return nativeSuperResolutionGetResultTexture(this.mNativePtr);
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x026b A[ADDED_TO_REGION, REMOVE] */
    @Override // X.C1FEM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int ProcessOesTexture(int r37, int r38, int r39, float[] r40, X.C1FEI r41, X.C1887110z6A r42, X.C1FEH r43, X.C1FA5 r44, X.C2272161Dpr r45) {
        /*
            Method dump skipped, instructions count: 652
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bmf_mods_lite.VideoSuperResolution.ProcessOesTexture(int, int, int, float[], X.1FEI, X.0z6A, X.1FEH, X.1FA5, X.1Dpr):int");
    }

    public int ProcessOesTexture(int i, int i2, int i3, float[] fArr, int i4, int i5, int i6, int i7, int i8, long j) {
        boolean z = C2304801F3j.LIZIZ;
        if (!C2304801F3j.LIZIZ) {
            return -1;
        }
        long j2 = this.mNativePtr;
        if (j2 == 0 || nativeSuperResolutionOesProcess(j2, i, fArr, i2, i3, i4, i5, i6, i7, i8, j) != 0) {
            return -1;
        }
        return nativeSuperResolutionGetResultTexture(this.mNativePtr);
    }

    @Override // X.C1FEM
    public int Init(int i, int i2, int i3, int i4, String str, String str2, String str3, int i5, int i6, int i7) {
        String str4 = str2;
        String str5 = str;
        int i8 = i;
        if (!C2304801F3j.LIZIZ) {
            return -1;
        }
        if (i8 >= 0 && i8 <= 29 && i2 >= 0 && i2 <= 4) {
            if (i8 >= 9) {
                if (i8 > 10) {
                    i8 -= 3;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("alg_type ");
                    sb.append(i8);
                    sb.append(" not supported");
                    C461620Hwj.LIZJ("bmf VideoSuperResolution", StringBuilderCache.release(sb));
                    return -1;
                }
            }
            long jNativeCreateSuperResolution = nativeCreateSuperResolution();
            this.mNativePtr = jNativeCreateSuperResolution;
            if (jNativeCreateSuperResolution == 0) {
                return -1;
            }
            this.algType = i8;
            this.scaleType = i3;
            this.backend = i2;
            String str6 = "";
            if (str5 == null) {
                str5 = "";
            }
            if (str4 == null) {
                str4 = "";
            }
            if (str3 != null) {
                str6 = str3;
            }
            return nativeInitSuperResolution(jNativeCreateSuperResolution, i8, i2, i3, i4, i5, i6, str5, str4, str6, i7);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[VideoSuperResolution] alg_type or backend is not supported. check input param  alg_type:");
        sb2.append(i8);
        sb2.append(" backend:");
        sb2.append(i2);
        sb2.append(" scale_type:");
        sb2.append(i3);
        sb2.append(" pool_size:");
        sb2.append(i4);
        sb2.append(" libpath:");
        sb2.append(str5);
        sb2.append(" licenseModuleName:");
        sb2.append(str4);
        sb2.append(" programCacheDir:");
        sb2.append(str3);
        sb2.append(" max_width:");
        sb2.append(i5);
        sb2.append(" max_height:");
        sb2.append(i6);
        C461620Hwj.LIZIZ(StringBuilderCache.release(sb2));
        return -1;
    }

    public int ProcessTextureWithAlgParam(int i, int i2, int i3, int i4, float[] fArr, C1FEI c1fei, C1887110z6A c1887110z6A, C1FEH c1feh, C1FA5 c1fa5, C1FEL c1fel) {
        int i5;
        VideoFrame videoFrame;
        C1FEG c1feg = this.mPackageSRHandler;
        if (c1feg == null || !C2304801F3j.LIZIZ || c1feg.LIZ == null) {
            return -100010;
        }
        if (c1fa5 != null && !c1fa5.LIZJ) {
            i5 = 0;
        } else {
            i5 = 2;
        }
        if (i2 == 1) {
            c1feg.LJFF.LIZIZ(i, 4, i3, i4, i5);
        } else {
            c1feg.LJFF.LIZIZ(i, 3, i3, i4, 0);
        }
        c1feg.LIZLLL.LIZ(1201L, fArr);
        if (c1fa5 != null) {
            c1feg.LIZLLL.LIZ(1202L, c1fa5.LIZ);
            c1feg.LIZLLL.LIZ(1203L, c1fa5.LIZIZ);
        }
        if (c1fei != null) {
            c1feg.LIZLLL.LIZIZ(c1fei.LJ, 1204L);
            c1feg.LIZLLL.LIZIZ(c1fei.LIZLLL, 1208L);
            c1feg.LIZLLL.LIZIZ(c1fei.LIZJ, 1207L);
            c1feg.LIZLLL.LIZIZ(c1fei.LIZIZ, 1206L);
            c1feg.LIZLLL.LIZIZ(c1fei.LIZ, 1205L);
        }
        if (c1887110z6A != null) {
            c1feg.LIZLLL.LIZIZ(c1887110z6A.LIZ, 10201L);
        }
        if (c1feh != null) {
            c1feg.LIZLLL.LIZIZ(c1feh.LIZ, 10202L);
        }
        if (c1feg.LJII.size() > 0) {
            videoFrame = c1feg.LJII.get(0);
            c1feg.LJII.remove(0);
        } else {
            videoFrame = new VideoFrame();
        }
        int iLIZ = c1feg.LIZ.LIZ(c1feg.LJFF, c1feg.LIZLLL, videoFrame, c1feg.LJ);
        if (iLIZ >= 0) {
            int iLIZ2 = videoFrame.LIZ();
            ((HashMap) c1feg.LJI).put(Integer.valueOf(iLIZ2), videoFrame);
            return iLIZ2;
        }
        return iLIZ;
    }

    @Override // X.C1FEM
    public int Init(int i, final int i2, final int i3, final int i4, String str, String str2, final String str3, final int i5, final int i6, final SRConfig sRConfig, final C1FEJ c1fej) {
        final String str4 = str2;
        final String str5 = str;
        if (!C2304801F3j.LIZIZ) {
            return -1;
        }
        if (i != 13 && i != 16 && i != 18 && i != 21 && i != 26 && i != 27) {
            return Init(i, i2, i3, i4, str5, str4, str3, i5, i6);
        }
        if (sRConfig != null && c1fej != null && sRConfig.getParamMap() != null) {
            final int i7 = i - 3;
            long jNativeCreateSuperResolution = nativeCreateSuperResolution();
            this.mNativePtr = jNativeCreateSuperResolution;
            if (jNativeCreateSuperResolution == 0) {
                return -1;
            }
            this.algType = i7;
            this.backend = i2;
            this.scaleType = i3;
            if (i2 == 3) {
                nativeInitGlRuntime(jNativeCreateSuperResolution, i7, i2, i3, i4, i5, i6);
                if (sRConfig.getModelSource() == 0) {
                    long j = this.mNativePtr;
                    String str6 = "";
                    if (str5 == null) {
                        str5 = "";
                    }
                    if (str4 == null) {
                        str4 = "";
                    }
                    if (str3 != null) {
                        str6 = str3;
                    }
                    return nativeInitSuperResolutionWithSharpness(j, i7, i2, i3, i4, i5, i6, str5, str4, str6, sRConfig.getSharpLevels(), sRConfig.getModelSource(), "");
                }
                if (this.mDownloader == null) {
                    if (sRConfig.getModelSource() == 1) {
                        return -100020;
                    }
                    this.mDownloader = new com.bytedance.bmf_mods_lite.downloader.custom.b();
                }
                String modelName = sRConfig.getModelName();
                int i8 = this.algType;
                if (i8 != 15 && i8 != 18) {
                    modelName = "srhpv4_4sharp";
                } else if (TextUtils.isEmpty(modelName)) {
                    return -100020;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(modelName);
                sb.append("_dir");
                final String strRelease = StringBuilderCache.release(sb);
                ((com.bytedance.bmf_mods_lite.downloader.custom.b) this.mDownloader).LIZ(modelName, strRelease, this.modelPathBuilder, sRConfig.getParamMap(), null, new C1FEE() { // from class: com.bytedance.bmf_mods_lite.a
                    @Override // X.C1FEE
                    public final void callback(int i9) throws Throwable {
                        this.LIZ.lambda$Init$0(sRConfig, i7, i2, i3, i4, i5, i6, str5, str4, str3, c1fej, strRelease, i9);
                    }
                });
                return 200010;
            }
        }
        return -100020;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:179:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x00f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0105 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void lambda$Init$0(com.bytedance.bmf_mods_lite_api.bean.SRConfig r39, int r40, int r41, int r42, int r43, int r44, int r45, java.lang.String r46, java.lang.String r47, java.lang.String r48, X.C1FEJ r49, java.lang.String r50, int r51) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 934
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bmf_mods_lite.VideoSuperResolution.lambda$Init$0(com.bytedance.bmf_mods_lite_api.bean.SRConfig, int, int, int, int, int, int, java.lang.String, java.lang.String, java.lang.String, X.1FEJ, java.lang.String, int):void");
    }
}
