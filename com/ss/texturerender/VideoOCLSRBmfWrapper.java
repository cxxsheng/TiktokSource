package com.ss.texturerender;

import X.C1887110z6A;
import X.C1FA5;
import X.C1FEH;
import X.C1FEI;
import X.C1FEJ;
import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.os.Bundle;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.bmf_mods_lite_api.bean.SRConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.texturerender.modeldownload.ModelDownloadTaskEnum;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;

/* loaded from: classes47.dex */
public class VideoOCLSRBmfWrapper extends VideoOCLSRBaseWrapper {
    public int algType;
    public int bmflogCount;
    public int curr_height;
    public int curr_width;
    public Method mAsyncInitMethod;
    public volatile int mAsyncInitStatus;
    public Method mFreeMethod;
    public Method mGlInitMethod;
    public Method mInitMethod;
    public Method mMultiScaleOesProcessMethod;
    public Method mMultiScaleProcessMethod;
    public MySRInitCallback mMySRInitCallback;
    public Method mProcessMethod;
    public Method mProcessOesMethod;
    public Method mProcessOesMethodWithYUV;
    public float mSRInitStartTime;
    public Object mSRObject;
    public volatile int mSupportSharpness;
    public int mTexType;
    public boolean mUseBmfComponent;
    public int oTextureId;
    public boolean useGL;

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public int GetVideoOclSrOutput() {
        return this.oTextureId;
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public void ReleaseVideoOclSr() {
        Method method;
        Object obj = this.mSRObject;
        if (obj != null && (method = this.mFreeMethod) != null) {
            _invokeMethod(method, obj, new Object[0]);
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "FreeVideoOclSr");
        }
        this.mAsyncInitStatus = 0;
        this.mSRObject = null;
    }

    private void _initObjAndMethod() throws NoSuchMethodException, SecurityException {
        Class<?> clzUsingPluginLoader;
        try {
            if (this.mUseBmfComponent) {
                clzUsingPluginLoader = TextureRenderHelper.getClzUsingPluginLoader(1, "com.bytedance.bmf_mods_lite.VideoSuperResolution");
            } else if (this.useGL) {
                clzUsingPluginLoader = TextureRenderHelper.getClzUsingPluginLoader(1, "com.bytedance.bmf_mods.VideoSRLut");
            } else {
                clzUsingPluginLoader = TextureRenderHelper.getClzUsingPluginLoader(1, "com.bytedance.bmf_mods.VideoSuperResolution");
            }
            if (clzUsingPluginLoader != null) {
                if (this.useGL) {
                    Class<?> cls = Integer.TYPE;
                    Class<?> cls2 = Boolean.TYPE;
                    this.mGlInitMethod = clzUsingPluginLoader.getDeclaredMethod("GlSrInit", String.class, cls, cls2, cls, cls);
                    this.mProcessMethod = clzUsingPluginLoader.getDeclaredMethod("Process", cls, cls, cls, cls, cls2);
                } else {
                    Class<?> cls3 = Integer.TYPE;
                    this.mInitMethod = clzUsingPluginLoader.getDeclaredMethod("Init", cls3, cls3, cls3, cls3, String.class, String.class, String.class, cls3, cls3);
                    if (this.mUseBmfComponent) {
                        this.mProcessMethod = clzUsingPluginLoader.getDeclaredMethod("ProcessTexture", cls3, cls3, cls3, C1FEI.class, C1887110z6A.class, C1FEH.class);
                        this.mAsyncInitMethod = clzUsingPluginLoader.getDeclaredMethod("Init", cls3, cls3, cls3, cls3, String.class, String.class, String.class, cls3, cls3, SRConfig.class, C1FEJ.class);
                    } else {
                        this.mProcessMethod = clzUsingPluginLoader.getDeclaredMethod("ProcessTexture", cls3, cls3, cls3, cls3, cls3, cls3, cls3, cls3, Long.TYPE);
                        this.mAsyncInitMethod = null;
                    }
                }
                if (!this.useGL) {
                    if (!this.mUseBmfComponent) {
                        Class<?> cls4 = Integer.TYPE;
                        this.mProcessOesMethod = clzUsingPluginLoader.getDeclaredMethod("ProcessOesTexture", cls4, cls4, cls4, float[].class, cls4, cls4, cls4, cls4, cls4, Long.TYPE);
                        try {
                            this.mProcessOesMethodWithYUV = clzUsingPluginLoader.getDeclaredMethod("ProcessOesTexture", cls4, cls4, cls4, float[].class, float[].class, float[].class, Boolean.TYPE);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.texturerender.VideoOCLSRBmfWrapper", "_initObjAndMethod", "java/lang/Exception", ProfileManager.VERSION);
                            int i = this.mTexType;
                            String str = this.LOG_TAG;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("getmethod error:");
                            sb.append(e.toString());
                            sb.append(", old bmf version maybe");
                            TextureRenderLog.e(i, str, StringBuilderCache.release(sb));
                        }
                        try {
                            Class<?> cls5 = Integer.TYPE;
                            this.mMultiScaleProcessMethod = clzUsingPluginLoader.getDeclaredMethod("ProcessMultiScaleTexture", cls5, cls5, cls5, cls5, cls5, cls5, cls5, cls5, Long.TYPE, cls5, cls5);
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.texturerender.VideoOCLSRBmfWrapper", "_initObjAndMethod", "java/lang/Exception", ProfileManager.VERSION);
                            int i2 = this.mTexType;
                            String str2 = this.LOG_TAG;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("getmethod error:");
                            sb2.append(e2.toString());
                            sb2.append(", old bmf version maybe");
                            TextureRenderLog.e(i2, str2, StringBuilderCache.release(sb2));
                        }
                        try {
                            Class<?> cls6 = Integer.TYPE;
                            this.mMultiScaleOesProcessMethod = clzUsingPluginLoader.getDeclaredMethod("ProcessMultiScaleOesTexture", cls6, cls6, cls6, float[].class, cls6, cls6, cls6, cls6, cls6, Long.TYPE, cls6, cls6);
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.s.texturerender.VideoOCLSRBmfWrapper", "_initObjAndMethod", "java/lang/Exception", ProfileManager.VERSION);
                            int i3 = this.mTexType;
                            String str3 = this.LOG_TAG;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("getmethod error:");
                            sb3.append(e3.toString());
                            sb3.append(", old bmf version maybe");
                            TextureRenderLog.e(i3, str3, StringBuilderCache.release(sb3));
                        }
                    } else {
                        Class<?> cls7 = Integer.TYPE;
                        Method declaredMethod = clzUsingPluginLoader.getDeclaredMethod("ProcessOesTexture", cls7, cls7, cls7, float[].class, C1FEI.class, C1887110z6A.class, C1FEH.class, C1FA5.class);
                        this.mProcessOesMethod = declaredMethod;
                        this.mProcessOesMethodWithYUV = declaredMethod;
                        this.mMultiScaleOesProcessMethod = declaredMethod;
                        this.mMultiScaleProcessMethod = this.mProcessMethod;
                    }
                }
                this.mFreeMethod = clzUsingPluginLoader.getDeclaredMethod("Free", new Class[0]);
                if (this.useGL) {
                    this.mSRObject = clzUsingPluginLoader.newInstance();
                } else {
                    this.mSRObject = clzUsingPluginLoader.getConstructor(Context.class).newInstance(TextureRenderManager.getManager().getContext());
                }
            }
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.s.texturerender.VideoOCLSRBmfWrapper", "_initObjAndMethod", "java/lang/Exception", ProfileManager.VERSION);
            int i4 = this.mTexType;
            String str4 = this.LOG_TAG;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("VideoOCLSR get fail:");
            sb4.append(e4.toString());
            TextureRenderLog.e(i4, str4, StringBuilderCache.release(sb4));
            this.mSRObject = null;
            this.mInitMethod = null;
            this.mGlInitMethod = null;
            this.mFreeMethod = null;
            this.mProcessMethod = null;
            this.mProcessOesMethod = null;
        }
    }

    public VideoOCLSRBmfWrapper(int i) {
        this(i, false);
    }

    public static class MySRInitCallback implements C1FEJ {
        public final String LOG_TAG;
        public final WeakReference<VideoOCLSRBmfWrapper> mRef;

        public MySRInitCallback(VideoOCLSRBmfWrapper videoOCLSRBmfWrapper) {
            this.LOG_TAG = videoOCLSRBmfWrapper.LOG_TAG;
            this.mRef = new WeakReference<>(videoOCLSRBmfWrapper);
        }

        @Override // X.C1FEJ
        public void onInitResult(int i, int i2) {
            VideoOCLSRBmfWrapper videoOCLSRBmfWrapper = this.mRef.get();
            if (videoOCLSRBmfWrapper == null) {
                TextureRenderLog.i(-1, this.LOG_TAG, "bmf on initResult fail vst is null");
            } else {
                videoOCLSRBmfWrapper.setSRInitReportInfo(i);
                videoOCLSRBmfWrapper.onSRAsyncInitResult(i, i2);
            }
        }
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

    public VideoOCLSRBmfWrapper(int i, boolean z) throws NoSuchMethodException, SecurityException {
        this.oTextureId = -1;
        this.mTexType = -1;
        this.mSupportSharpness = 1;
        this.mTexType = i;
        this.mUseBmfComponent = z;
        if (DeviceManager.isVRDevice()) {
            this.useGL = true;
        }
        TextureRenderLog.d(this.mTexType, this.LOG_TAG, "new VideoOCLSRBmfWrapper");
        _initObjAndMethod();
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

    private Object _invokeMethod(Method method, Object obj, Object... objArr) {
        if (method != null && obj != null) {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, objArr);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.texturerender.VideoOCLSRBmfWrapper", "_invokeMethod", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                TextureRenderLog.e(this.mTexType, this.LOG_TAG, e.toString());
                return null;
            }
        }
        return null;
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public int VideoOclSrProcess(int i, int i2, int i3, boolean z) throws NoSuchMethodException, SecurityException {
        double d;
        if (this.mSRObject == null || this.mProcessMethod == null) {
            _initObjAndMethod();
        }
        if (this.curr_width != i2 || this.curr_height != i3) {
            TexGLUtils.deleteTexture(this.oTextureId);
            this.curr_width = i2;
            this.curr_height = i3;
            if (this.algType == 0) {
                d = 2.0d;
            } else {
                d = 1.5d;
            }
            int i4 = (int) (i2 * d);
            int i5 = (int) (d * i3);
            if (DeviceManager.isVRDevice()) {
                this.oTextureId = TexGLUtils.genTexture(3553, 9728);
            } else {
                this.oTextureId = TexGLUtils.genTexture(3553);
            }
            GLES20.glBindTexture(3553, this.oTextureId);
            if (this.useGL) {
                GLES30.glTexStorage2D(3553, 1, 32856, i4, i5);
            } else {
                GLES20.glTexImage2D(3553, 0, 6408, i4, i5, 0, 6408, 5121, null);
            }
        }
        try {
            Object obj_invokeMethod = _invokeMethod(this.mProcessMethod, this.mSRObject, Integer.valueOf(i), Integer.valueOf(this.oTextureId), Integer.valueOf(i2), Integer.valueOf(i3), Boolean.valueOf(z));
            if (obj_invokeMethod != null) {
                int i6 = this.bmflogCount;
                if (i6 >= 100) {
                    TextureRenderLog.d(this.mTexType, this.LOG_TAG, "bmfTextureProcess sucess");
                    this.bmflogCount = 0;
                } else {
                    this.bmflogCount = i6 + 1;
                }
                return ((Integer) obj_invokeMethod).intValue();
            }
            return -1;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.texturerender.VideoOCLSRBmfWrapper", "VideoOclSrProcess", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            TextureRenderLog.d(this.mTexType, this.LOG_TAG, "fatal bmf sr");
            return -1;
        }
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public boolean InitVideoOclSr(String str, int i, boolean z, int i2, int i3) {
        return InitVideoOclSr(str, i, z, false, i2, i3, "", 0, 0, 0, "", "");
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public boolean glSrInit(String str, int i, boolean z, int i2, int i3) throws NoSuchMethodException, SecurityException {
        Method method;
        Object obj_invokeMethod;
        this.bmflogCount = 0;
        if (this.mSRObject == null) {
            _initObjAndMethod();
        }
        this.algType = i;
        Object obj = this.mSRObject;
        if (obj == null || (method = this.mGlInitMethod) == null || (obj_invokeMethod = _invokeMethod(method, obj, "", Integer.valueOf(i), Boolean.valueOf(z), 4096, 4096)) == null || !((Boolean) obj_invokeMethod).booleanValue()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public int videoOclSrProcess(int i, int i2, int i3, boolean z, int i4) throws NoSuchMethodException, SecurityException {
        if (this.mSRObject == null || this.mProcessMethod == null) {
            _initObjAndMethod();
        }
        try {
            Object obj_invokeMethod = _invokeMethod(this.mProcessMethod, this.mSRObject, Integer.valueOf(i), Integer.valueOf(i4), Integer.valueOf(i2), Integer.valueOf(i3), Boolean.valueOf(z));
            if (obj_invokeMethod != null) {
                int i5 = this.bmflogCount;
                if (i5 >= 100) {
                    TextureRenderLog.d(this.mTexType, this.LOG_TAG, "bmfTextureProcess sucess");
                    this.bmflogCount = 0;
                } else {
                    this.bmflogCount = i5 + 1;
                }
                return ((Integer) obj_invokeMethod).intValue();
            }
            return -1;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.texturerender.VideoOCLSRBmfWrapper", "videoOclSrProcess", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            TextureRenderLog.d(this.mTexType, this.LOG_TAG, "fatal bmf sr");
            return -1;
        }
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public int VideoOclSrOesProcess(int i, int i2, int i3, float[] fArr, float[] fArr2, float[] fArr3, boolean z, Bundle bundle) throws NoSuchMethodException, SecurityException {
        C1FEH c1feh;
        Object obj_invokeMethod;
        if (this.mAsyncInitStatus != 2) {
            return -1;
        }
        if (this.mSRObject == null || this.mProcessOesMethodWithYUV == null) {
            _initObjAndMethod();
        }
        C1FA5 c1fa5 = new C1FA5(fArr2, fArr3, z);
        if (bundle != null && bundle.containsKey("sharp_level")) {
            c1feh = new C1FEH(bundle.getInt("sharp_level"));
        } else {
            c1feh = null;
        }
        int i4 = this.algType;
        if (i4 == 12 || i4 == 14 || i4 == 16) {
            if (this.mUseBmfComponent) {
                obj_invokeMethod = _invokeMethod(this.mProcessOesMethodWithYUV, this.mSRObject, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fArr, null, null, c1feh, c1fa5);
            } else {
                obj_invokeMethod = _invokeMethod(this.mProcessOesMethodWithYUV, this.mSRObject, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fArr2, fArr3, fArr, Boolean.valueOf(z));
            }
            if (obj_invokeMethod != null) {
                int iIntValue = ((Integer) obj_invokeMethod).intValue();
                this.oTextureId = iIntValue;
                int i5 = this.bmflogCount;
                if (i5 >= 100 && iIntValue > 0) {
                    TextureRenderLog.d(this.mTexType, this.LOG_TAG, "bmfTextureProcess oes yuv sucess");
                    this.bmflogCount = 0;
                } else {
                    this.bmflogCount = i5 + 1;
                }
                return ((Integer) obj_invokeMethod).intValue();
            }
            return -1;
        }
        return -1;
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public boolean InitVideoOclSr(String str, int i, boolean z, String str2, int i2, int i3, int i4, String str3, String str4) {
        return InitVideoOclSr(str, i, z, false, 4096, 4096, str2, i2, i3, i4, str3, str4);
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public boolean InitVideoOclSr(String str, int i, boolean z, boolean z2, int i2, int i3, String str2, int i4, int i5, int i6, String str3, String str4) throws NoSuchMethodException, SecurityException {
        Object obj_invokeMethod;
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
                obj_invokeMethod = _invokeMethod(this.mInitMethod, this.mSRObject, Integer.valueOf(i), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), str3, str2, str4, Integer.valueOf(i3), Integer.valueOf(i2));
            } else {
                obj_invokeMethod = _invokeMethod(this.mInitMethod, this.mSRObject, Integer.valueOf(i), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), str3, "", str4, Integer.valueOf(i3), Integer.valueOf(i2));
            }
        } else {
            obj_invokeMethod = null;
        }
        this.mAsyncInitStatus = 2;
        if (obj_invokeMethod != null && ((Integer) obj_invokeMethod).intValue() == 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x012a A[PHI: r4
      0x012a: PHI (r4v1 java.lang.Object) = (r4v0 java.lang.Object), (r4v6 java.lang.Object), (r4v6 java.lang.Object), (r4v6 java.lang.Object) binds: [B:13:0x0021, B:38:0x0138, B:31:0x0128, B:29:0x011f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean InitVideoAsyncOclSr(java.lang.String r18, int r19, boolean r20, boolean r21, int r22, int r23, java.lang.String r24, int r25, int r26, int r27, java.lang.String r28, java.lang.String r29, android.os.Bundle r30) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.VideoOCLSRBmfWrapper.InitVideoAsyncOclSr(java.lang.String, int, boolean, boolean, int, int, java.lang.String, int, int, int, java.lang.String, java.lang.String, android.os.Bundle):boolean");
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public int VideoOclSrProcess(int i, int i2, int i3, boolean z, int i4, int i5, int i6, int i7, int i8, long j, int i9, int i10, Bundle bundle) throws NoSuchMethodException, SecurityException {
        C1FEH c1feh;
        boolean z2;
        Object obj_invokeMethod;
        boolean z3;
        boolean z4;
        if (this.mAsyncInitStatus != 2) {
            return -1;
        }
        if (this.mSRObject == null || this.mProcessMethod == null) {
            _initObjAndMethod();
        }
        Object c1fei = new C1FEI(i4, i5, i6, i7, i8, j);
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
            if (this.mUseBmfComponent) {
                obj_invokeMethod = _invokeMethod(this.mProcessMethod, this.mSRObject, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), c1fei, null, c1feh);
            } else {
                obj_invokeMethod = _invokeMethod(this.mProcessMethod, this.mSRObject, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8), Long.valueOf(j));
            }
        } else {
            Object c1887110z6A = new C1887110z6A(i10);
            if (this.mUseBmfComponent) {
                obj_invokeMethod = _invokeMethod(this.mMultiScaleProcessMethod, this.mSRObject, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), c1fei, c1887110z6A, c1feh);
            } else {
                obj_invokeMethod = _invokeMethod(this.mMultiScaleProcessMethod, this.mSRObject, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8), Long.valueOf(j), Integer.valueOf(i9), Integer.valueOf(i10));
            }
        }
        if (obj_invokeMethod == null) {
            return -1;
        }
        int iIntValue = ((Integer) obj_invokeMethod).intValue();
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
        return ((Integer) obj_invokeMethod).intValue();
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public int VideoOclSrOesProcess(int i, int i2, int i3, float[] fArr, boolean z, int i4, int i5, int i6, int i7, int i8, long j, int i9, int i10, Bundle bundle) throws NoSuchMethodException, SecurityException {
        C1FEH c1feh;
        Object obj_invokeMethod;
        if (this.mAsyncInitStatus != 2) {
            return -1;
        }
        if (this.mSRObject == null || this.mProcessOesMethod == null) {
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
            if (this.mUseBmfComponent) {
                obj_invokeMethod = _invokeMethod(this.mProcessOesMethod, this.mSRObject, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fArr, c1fei, null, c1feh, null);
            } else {
                obj_invokeMethod = _invokeMethod(this.mProcessOesMethod, this.mSRObject, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fArr, Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8), Long.valueOf(j));
            }
        } else {
            C1887110z6A c1887110z6A = new C1887110z6A(i10);
            if (this.mUseBmfComponent) {
                obj_invokeMethod = _invokeMethod(this.mMultiScaleOesProcessMethod, this.mSRObject, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fArr, c1fei, c1887110z6A, c1feh, null);
            } else {
                obj_invokeMethod = _invokeMethod(this.mMultiScaleOesProcessMethod, this.mSRObject, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fArr, Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8), Long.valueOf(j), Integer.valueOf(i9), Integer.valueOf(i10));
            }
        }
        if (obj_invokeMethod != null) {
            int iIntValue = ((Integer) obj_invokeMethod).intValue();
            this.oTextureId = iIntValue;
            if (iIntValue > 0) {
                int i12 = this.mTexType;
                String str = this.LOG_TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bmfTextureProcess oes sucess, scale type: ");
                sb.append(i10);
                TextureRenderLog.d(i12, str, StringBuilderCache.release(sb));
            }
            return ((Integer) obj_invokeMethod).intValue();
        }
        return -1;
    }

    @Override // com.ss.texturerender.VideoOCLSRBaseWrapper
    public int VideoOclSrOesProcess(int i, int i2, int i3, float[] fArr, float[] fArr2, float[] fArr3, boolean z, int i4, int i5, int i6, int i7, int i8, long j, int i9, Bundle bundle) throws NoSuchMethodException, SecurityException {
        boolean z2;
        Method method;
        Object obj_invokeMethod;
        boolean z3;
        boolean z4;
        if (this.mAsyncInitStatus != 2) {
            return -1;
        }
        if (this.mSRObject == null || this.mProcessOesMethod == null) {
            _initObjAndMethod();
        }
        Object c1fei = new C1FEI(i4, i5, i6, i7, i8, j);
        Object c1fa5 = new C1FA5(fArr2, fArr3, z);
        Object c1887110z6A = new C1887110z6A(i9);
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
        if ((i11 != 15 && i11 != 17 && i11 != 18 && i11 != 19 && i11 != 20 && i11 != 21 && i11 != 22 && i11 != 23 && !z2) || !this.mUseBmfComponent || (method = this.mProcessOesMethod) == null || (obj_invokeMethod = _invokeMethod(method, this.mSRObject, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fArr, c1fei, c1887110z6A, c1feh, c1fa5)) == null) {
            return -1;
        }
        int iIntValue = ((Integer) obj_invokeMethod).intValue();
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
        return ((Integer) obj_invokeMethod).intValue();
    }
}
