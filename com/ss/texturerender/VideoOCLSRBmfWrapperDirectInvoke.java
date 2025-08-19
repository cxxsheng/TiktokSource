package com.ss.texturerender;

import X.C1887110z6A;
import X.C1FA5;
import X.C1FEH;
import X.C1FEI;
import X.C1FEJ;
import X.C1FEM;
import X.C2272161Dpr;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.texturerender.modeldownload.ModelDownloadTaskEnum;
import java.lang.ref.WeakReference;

/* loaded from: classes47.dex */
public class VideoOCLSRBmfWrapperDirectInvoke extends VideoOCLSRBaseWrapper {
    public int algType;
    public int bmflogCount;
    public volatile int mAsyncInitStatus;
    public MySRInitCallback mMySRInitCallback;
    public float mSRInitStartTime;
    public C1FEM mSRObject;
    public int mTexType;
    public int oTextureId = -1;
    public volatile int mSupportSharpness = 1;

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public int GetVideoOclSrOutput() {
        return this.oTextureId;
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public void ReleaseVideoOclSr() {
        C1FEM c1fem = this.mSRObject;
        if (c1fem != null) {
            c1fem.Free();
        }
        this.mAsyncInitStatus = 0;
        this.mSRObject = null;
    }

    private void _initObjAndMethod() {
        try {
            Class<?> clzUsingPluginLoader = TextureRenderHelper.getClzUsingPluginLoader(1, "com.bytedance.bmf_mods_lite.VideoSuperResolution");
            if (clzUsingPluginLoader != null) {
                this.mSRObject = (C1FEM) clzUsingPluginLoader.getConstructor(Context.class).newInstance(TextureRenderManager.getManager().getContext());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.texturerender.VideoOCLSRBmfWrapperDirectInvoke", "_initObjAndMethod", "java/lang/Exception", ProfileManager.VERSION);
            int i = this.mTexType;
            String str = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VideoOCLSR get fail:");
            sb.append(e.toString());
            TextureRenderLog.e(i, str, StringBuilderCache.release(sb));
            this.mSRObject = null;
        }
    }

    public static class MySRInitCallback implements C1FEJ {
        public String LOG_TAG;
        public final WeakReference<VideoOCLSRBmfWrapperDirectInvoke> mRef;

        public MySRInitCallback(VideoOCLSRBmfWrapperDirectInvoke videoOCLSRBmfWrapperDirectInvoke) {
            this.LOG_TAG = videoOCLSRBmfWrapperDirectInvoke.LOG_TAG;
            this.mRef = new WeakReference<>(videoOCLSRBmfWrapperDirectInvoke);
        }

        @Override // X.C1FEJ
        public void onInitResult(int i, int i2) {
            VideoOCLSRBmfWrapperDirectInvoke videoOCLSRBmfWrapperDirectInvoke = this.mRef.get();
            if (videoOCLSRBmfWrapperDirectInvoke == null) {
                TextureRenderLog.i(-1, this.LOG_TAG, "bmf on initResult fail vst is null");
            } else {
                videoOCLSRBmfWrapperDirectInvoke.setSRInitReportInfo(i);
                videoOCLSRBmfWrapperDirectInvoke.onSRAsyncInitResult(i, i2);
            }
        }
    }

    public VideoOCLSRBmfWrapperDirectInvoke(int i) {
        this.mTexType = -1;
        this.mTexType = i;
        TextureRenderLog.d(i, this.LOG_TAG, "new VideoOCLSRBmfWrapperDirectInvoke");
        _initObjAndMethod();
    }

    public void setSRInitReportInfo(int i) {
        int i2;
        TextureRenderManager manager = TextureRenderManager.getManager();
        if (manager != null) {
            if (i == 0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            float fElapsedRealtime = SystemClock.elapsedRealtime() - this.mSRInitStartTime;
            manager.setModelDownloadInfo(ModelDownloadTaskEnum.OCL_SR_BMF, i2, fElapsedRealtime, i);
            int i3 = this.mTexType;
            String str = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setSRInitReportInfo: modelDownloadSuccessRate:");
            sb.append(i2);
            sb.append(", status: ");
            sb.append(i);
            sb.append(", modelDownloadCostTime: ");
            sb.append(fElapsedRealtime);
            TextureRenderLog.i(i3, str, StringBuilderCache.release(sb));
        }
    }

    public void onSRAsyncInitResult(int i, int i2) {
        this.mSupportSharpness = i2;
        if (i != 0) {
            this.mAsyncInitStatus = 3;
            int i3 = this.mTexType;
            String str = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bmf asyncinit fail:");
            sb.append(i);
            TextureRenderLog.i(i3, str, StringBuilderCache.release(sb));
            return;
        }
        int i4 = this.mTexType;
        String str2 = this.LOG_TAG;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("bmf asyncinit success:");
        sb2.append(i2);
        TextureRenderLog.i(i4, str2, StringBuilderCache.release(sb2));
        this.mAsyncInitStatus = 2;
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public boolean InitVideoOclSr(String str, int i, boolean z, int i2, int i3) {
        return InitVideoOclSr(str, i, z, false, i2, i3, "", 0, 0, 0, "", "");
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public int VideoOclSrOesProcess(int i, int i2, int i3, float[] fArr, float[] fArr2, float[] fArr3, boolean z, Bundle bundle) {
        C1FEH c1feh;
        Integer numValueOf;
        if (this.mAsyncInitStatus != 2) {
            return -1;
        }
        if (this.mSRObject == null) {
            _initObjAndMethod();
        }
        C1FA5 c1fa5 = new C1FA5(fArr2, fArr3, z);
        if (bundle != null && bundle.containsKey("sharp_level")) {
            c1feh = new C1FEH(bundle.getInt("sharp_level"));
        } else {
            c1feh = null;
        }
        int i4 = this.algType;
        if ((i4 != 12 && i4 != 14 && i4 != 16) || (numValueOf = Integer.valueOf(this.mSRObject.ProcessOesTexture(i, i2, i3, fArr, null, null, c1feh, c1fa5))) == null) {
            return -1;
        }
        int iIntValue = numValueOf.intValue();
        this.oTextureId = iIntValue;
        int i5 = this.bmflogCount;
        if (i5 >= 100 && iIntValue > 0) {
            TextureRenderLog.d(this.mTexType, this.LOG_TAG, "bmfTextureProcess oes yuv sucess");
            this.bmflogCount = 0;
        } else {
            this.bmflogCount = i5 + 1;
        }
        return numValueOf.intValue();
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public boolean InitVideoOclSr(String str, int i, boolean z, String str2, int i2, int i3, int i4, String str3, String str4) {
        return InitVideoOclSr(str, i, z, false, 4096, 4096, str2, i2, i3, i4, str3, str4);
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public boolean InitVideoOclSr(String str, int i, boolean z, boolean z2, int i2, int i3, String str2, int i4, int i5, int i6, String str3, String str4) {
        Integer numValueOf;
        if (this.mSRObject == null) {
            _initObjAndMethod();
        }
        this.algType = i;
        if (this.mSRObject != null) {
            if (str2 != null && str2.length() > 0) {
                int i7 = this.mTexType;
                String str5 = this.LOG_TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mInitWithLicenseMethod ");
                sb.append(str2);
                TextureRenderLog.i(i7, str5, StringBuilderCache.release(sb));
                numValueOf = Integer.valueOf(this.mSRObject.Init(i, i4, i5, i6, str3, str2, str4, i3, i2));
            } else {
                numValueOf = Integer.valueOf(this.mSRObject.Init(i, i4, i5, i6, str3, "", str4, i3, i2));
            }
        } else {
            numValueOf = null;
        }
        this.mAsyncInitStatus = 2;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public int VideoOclSrDirectDraw(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j, int i9, Bundle bundle, int[] iArr) {
        C1FEH c1feh;
        if (this.mAsyncInitStatus != 2) {
            return -1;
        }
        if (this.mSRObject == null) {
            _initObjAndMethod();
        }
        if (this.mSRObject == null) {
            return -1;
        }
        if (bundle != null && bundle.containsKey("sharp_level")) {
            int i10 = bundle.getInt("sharp_level");
            if (i10 != -1 && (this.mSupportSharpness & i10) == 0) {
                i10 = 1;
            }
            c1feh = new C1FEH(i10);
        } else {
            c1feh = null;
        }
        int iProcessTexture = this.mSRObject.ProcessTexture(i, i2, i3, new C1FEI(i4, i5, i6, i7, i8, j), new C1887110z6A(i9), c1feh, new C2272161Dpr(iArr));
        this.oTextureId = iProcessTexture;
        if (iProcessTexture != 0) {
            int i11 = this.mTexType;
            String str = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Sr DirectDraw return unexpected code: ");
            sb.append(iProcessTexture);
            sb.append(", algType: ");
            sb.append(this.algType);
            sb.append(", scaleType: ");
            sb.append(i9);
            TextureRenderLog.e(i11, str, StringBuilderCache.release(sb));
        }
        int i12 = this.bmflogCount;
        if (i12 >= 100 && iProcessTexture == 0) {
            int i13 = this.mTexType;
            String str2 = this.LOG_TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Sr DirectDraw successful, algType: ");
            sb2.append(this.algType);
            sb2.append(", scaleType: ");
            sb2.append(i9);
            TextureRenderLog.i(i13, str2, StringBuilderCache.release(sb2));
            this.bmflogCount = 0;
            return iProcessTexture;
        }
        this.bmflogCount = i12 + 1;
        return iProcessTexture;
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public int VideoOclSrProcess(int i, int i2, int i3, boolean z, int i4, int i5, int i6, int i7, int i8, long j, int i9, int i10, Bundle bundle) {
        C1FEH c1feh;
        boolean z2;
        Integer numValueOf;
        boolean z3;
        boolean z4;
        if (this.mAsyncInitStatus != 2) {
            return -1;
        }
        if (this.mSRObject == null) {
            _initObjAndMethod();
        }
        C1FEI c1fei = new C1FEI(i4, i5, i6, i7, i8, j);
        if (bundle != null && bundle.containsKey("sharp_level")) {
            int i11 = bundle.getInt("sharp_level");
            if (i11 != -1 && (this.mSupportSharpness & i11) == 0) {
                i11 = 1;
            }
            c1feh = new C1FEH(i11);
        } else {
            c1feh = null;
        }
        int i12 = this.algType;
        if (24 <= i12 && i12 <= 29) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (bundle != null && bundle.containsKey("sharp_level_enable_overshoot_reduction") && z2) {
            if (bundle.getInt("sharp_level_enable_overshoot_reduction", 0) == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            float f = bundle.getFloat("sharp_level_overshoot_threshold", 0.0f);
            float f2 = bundle.getFloat("sharp_level_overshoot_coeff", 0.0f);
            if (bundle.getInt("sharp_level_disable_mvp_cvt", 0) == 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (c1feh == null) {
                c1feh = new C1FEH(f, f2, z3, z4);
            } else {
                c1feh.LIZIZ = z3;
                c1feh.LIZJ = f;
                c1feh.LIZLLL = f2;
                c1feh.LJ = z4;
            }
        }
        if (this.algType < 7) {
            numValueOf = Integer.valueOf(this.mSRObject.ProcessTexture(i, i2, i3, c1fei, null, c1feh));
        } else {
            numValueOf = Integer.valueOf(this.mSRObject.ProcessTexture(i, i2, i3, c1fei, new C1887110z6A(i10), c1feh));
        }
        if (numValueOf == null) {
            return -1;
        }
        int iIntValue = numValueOf.intValue();
        this.oTextureId = iIntValue;
        int i13 = this.bmflogCount;
        if (i13 >= 100 && iIntValue > 0) {
            int i14 = this.mTexType;
            String str = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bmfTextureProcess sucess, scale type: ");
            sb.append(i10);
            TextureRenderLog.d(i14, str, StringBuilderCache.release(sb));
            this.bmflogCount = 0;
        } else {
            this.bmflogCount = i13 + 1;
        }
        return numValueOf.intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00fa A[PHI: r22
      0x00fa: PHI (r22v1 java.lang.Integer) = (r22v0 java.lang.Integer), (r22v5 java.lang.Integer), (r22v5 java.lang.Integer), (r22v5 java.lang.Integer) binds: [B:10:0x001c, B:35:0x0107, B:28:0x00f8, B:26:0x00f2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean InitVideoAsyncOclSr(java.lang.String r25, int r26, boolean r27, boolean r28, int r29, int r30, java.lang.String r31, int r32, int r33, int r34, java.lang.String r35, java.lang.String r36, android.os.Bundle r37) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.VideoOCLSRBmfWrapperDirectInvoke.InitVideoAsyncOclSr(java.lang.String, int, boolean, boolean, int, int, java.lang.String, int, int, int, java.lang.String, java.lang.String, android.os.Bundle):boolean");
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public int VideoOclSrOesProcess(int i, int i2, int i3, float[] fArr, boolean z, int i4, int i5, int i6, int i7, int i8, long j, int i9, int i10, Bundle bundle) {
        C1FEH c1feh;
        Integer numValueOf;
        if (this.mAsyncInitStatus != 2) {
            return -1;
        }
        if (this.mSRObject == null) {
            _initObjAndMethod();
        }
        C1FEI c1fei = new C1FEI(i4, i5, i6, i7, i8, j);
        if (bundle != null && bundle.containsKey("sharp_level")) {
            int i11 = bundle.getInt("sharp_level");
            if (i11 != -1 && (this.mSupportSharpness & i11) == 0) {
                i11 = 1;
            }
            c1feh = new C1FEH(i11);
        } else {
            c1feh = null;
        }
        if (this.algType < 7) {
            numValueOf = Integer.valueOf(this.mSRObject.ProcessOesTexture(i, i2, i3, fArr, c1fei, null, c1feh, null));
        } else {
            numValueOf = Integer.valueOf(this.mSRObject.ProcessOesTexture(i, i2, i3, fArr, c1fei, new C1887110z6A(i10), c1feh, null));
        }
        if (numValueOf == null) {
            return -1;
        }
        int iIntValue = numValueOf.intValue();
        this.oTextureId = iIntValue;
        int i12 = this.bmflogCount;
        if (i12 >= 100 && iIntValue > 0) {
            int i13 = this.mTexType;
            String str = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bmfTextureProcess oes sucess, scale type: ");
            sb.append(i10);
            TextureRenderLog.d(i13, str, StringBuilderCache.release(sb));
            this.bmflogCount = 0;
        } else {
            this.bmflogCount = i12 + 1;
        }
        return numValueOf.intValue();
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public int VideoOclSrOesProcess(int i, int i2, int i3, float[] fArr, float[] fArr2, float[] fArr3, boolean z, int i4, int i5, int i6, int i7, int i8, long j, int i9, Bundle bundle) {
        boolean z2;
        C1FEM c1fem;
        Integer numValueOf;
        boolean z3;
        boolean z4;
        if (this.mAsyncInitStatus != 2) {
            return -1;
        }
        if (this.mSRObject == null) {
            _initObjAndMethod();
        }
        C1FEI c1fei = new C1FEI(i4, i5, i6, i7, i8, j);
        C1FA5 c1fa5 = new C1FA5(fArr2, fArr3, z);
        C1887110z6A c1887110z6A = new C1887110z6A(i9);
        C1FEH c1feh = null;
        if (bundle != null && bundle.containsKey("sharp_level")) {
            c1feh = new C1FEH(bundle.getInt("sharp_level"));
        }
        int i10 = this.algType;
        if (24 <= i10 && i10 <= 29) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (bundle != null && bundle.containsKey("sharp_level_enable_overshoot_reduction") && z2) {
            if (bundle.getInt("sharp_level_enable_overshoot_reduction", 0) == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            float f = bundle.getFloat("sharp_level_overshoot_threshold", 0.0f);
            float f2 = bundle.getFloat("sharp_level_overshoot_coeff", 0.0f);
            if (bundle.getInt("sharp_level_disable_mvp_cvt", 0) == 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (c1feh == null) {
                c1feh = new C1FEH(f, f2, z3, z4);
            } else {
                c1feh.LIZIZ = z3;
                c1feh.LIZJ = f;
                c1feh.LIZLLL = f2;
                c1feh.LJ = z4;
            }
        }
        int i11 = this.algType;
        if ((i11 != 15 && i11 != 17 && i11 != 18 && i11 != 19 && i11 != 20 && i11 != 21 && i11 != 22 && i11 != 23 && !z2) || (c1fem = this.mSRObject) == null || (numValueOf = Integer.valueOf(c1fem.ProcessOesTexture(i, i2, i3, fArr, c1fei, c1887110z6A, c1feh, c1fa5))) == null) {
            return -1;
        }
        int iIntValue = numValueOf.intValue();
        this.oTextureId = iIntValue;
        int i12 = this.bmflogCount;
        if (i12 >= 100 && iIntValue > 0) {
            int i13 = this.mTexType;
            String str = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bmfTextureProcess oes success, algType:");
            sb.append(this.algType);
            TextureRenderLog.d(i13, str, StringBuilderCache.release(sb));
            this.bmflogCount = 0;
        } else {
            this.bmflogCount = i12 + 1;
        }
        return numValueOf.intValue();
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public int VideoOclSrOesDirectDraw(int i, int i2, int i3, float[] fArr, float[] fArr2, float[] fArr3, boolean z, int i4, int i5, int i6, int i7, int i8, long j, int i9, Bundle bundle, int[] iArr) {
        C1FEH c1feh;
        if (this.mAsyncInitStatus != 2) {
            return -1;
        }
        if (this.mSRObject == null) {
            _initObjAndMethod();
        }
        if (this.mSRObject == null) {
            return -1;
        }
        if (bundle != null && bundle.containsKey("sharp_level")) {
            c1feh = new C1FEH(bundle.getInt("sharp_level"));
        } else {
            c1feh = null;
        }
        C1FEI c1fei = new C1FEI(i4, i5, i6, i7, i8, j);
        C1FA5 c1fa5 = new C1FA5(fArr2, fArr3, z);
        int iProcessOesTexture = this.mSRObject.ProcessOesTexture(i, i2, i3, fArr, c1fei, new C1887110z6A(i9), c1feh, c1fa5, new C2272161Dpr(iArr));
        this.oTextureId = iProcessOesTexture;
        int i10 = this.bmflogCount;
        if (i10 >= 100) {
            if (iProcessOesTexture == 0) {
                int i11 = this.mTexType;
                String str = this.LOG_TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Sr OesDirectDraw oes successful, algType: ");
                sb.append(this.algType);
                sb.append(", scaleType: ");
                sb.append(i9);
                TextureRenderLog.i(i11, str, StringBuilderCache.release(sb));
            } else {
                int i12 = this.mTexType;
                String str2 = this.LOG_TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Sr OesDirectDraw return unexpected code: ");
                sb2.append(iProcessOesTexture);
                sb2.append(", algType: ");
                sb2.append(this.algType);
                sb2.append(", scaleType: ");
                sb2.append(i9);
                TextureRenderLog.e(i12, str2, StringBuilderCache.release(sb2));
            }
            this.bmflogCount = 0;
            return iProcessOesTexture;
        }
        this.bmflogCount = i10 + 1;
        return iProcessOesTexture;
    }
}
