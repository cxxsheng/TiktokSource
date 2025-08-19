package com.ss.android.ttvecamera.cameraalgorithm;

import X.AbstractC1768600w11;
import X.C1764060vth;
import X.C1766350vxO;
import X.C1766650vxs;
import X.C629220OfN;
import X.InterfaceC1766620vxp;
import X.InterfaceC1766630vxq;
import X.InterfaceC1766640vxr;
import X.InterfaceC629420Ofh;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttvecamera.TECameraFrame;
import com.ss.android.ttvecamera.TECameraFrameSetting;
import com.ss.android.ttvecamera.TEFrameSizei;

/* loaded from: classes30.dex */
public class TECameraAlgorithmInterface {
    public static String TAG = "TECameraAlgorithmInterface";
    public boolean isInited;
    public AbstractC1768600w11 mCamera;
    public TECameraFrameSetting mCameraFrameSetting;
    public InterfaceC1766620vxp mErrorListener;
    public long mHandle;
    public InterfaceC1766640vxr mLensCallback;
    public InterfaceC1766630vxq mListener;
    public float[] mMVPMatrix = new float[16];

    public native int nativeAddCameraAlgorithm(long j, Object obj);

    public native int nativeAlgorithmDestroy(long j);

    public native Object nativeAlgorithmGetResult(long j);

    public void nativeCallback_onError(int i, String str) {
    }

    public void nativeCallback_onProcess(float f, boolean z) {
    }

    public native long nativeInit();

    public native TECameraAlgoResult nativeProcessAlgorithm(long j, Object obj);

    public native int nativeRemoveCameraAlgorithm(long j, int i);

    public native int nativeUpdateCameraAlgorithmParam(long j, Object obj);

    public void setErrorListener(InterfaceC1766620vxp interfaceC1766620vxp) {
    }

    public void setProcessListener(InterfaceC1766630vxq interfaceC1766630vxq) {
    }

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("ttvesdk");
    }

    public int destroy() {
        long j = this.mHandle;
        if (j == 0) {
            return -112;
        }
        int iNativeAlgorithmDestroy = nativeAlgorithmDestroy(j);
        this.mHandle = 0L;
        return iNativeAlgorithmDestroy;
    }

    public C1766650vxs getResult() {
        long j = this.mHandle;
        if (j == 0) {
            return null;
        }
        return (C1766650vxs) nativeAlgorithmGetResult(j);
    }

    public int init() {
        if (!this.isInited) {
            long jNativeInit = nativeInit();
            this.mHandle = jNativeInit;
            if (jNativeInit == 0) {
                C1766350vxO.LIZIZ(TAG, "nativeAlgorithmCreate failed!");
                return -1;
            }
            return 0;
        }
        C1766350vxO.LJ(TAG, "algorithmInterface is inited!");
        return 0;
    }

    public void setLensCallback(InterfaceC1766640vxr interfaceC1766640vxr) {
        this.mLensCallback = interfaceC1766640vxr;
    }

    public TECameraAlgorithmInterface(AbstractC1768600w11 abstractC1768600w11) {
        this.mCamera = abstractC1768600w11;
    }

    public int addCameraAlgorithm(TECameraAlgorithmParam tECameraAlgorithmParam) {
        long j = this.mHandle;
        if (j == 0) {
            return -112;
        }
        return nativeAddCameraAlgorithm(j, tECameraAlgorithmParam);
    }

    public int removeCameraAlgorithm(int i) {
        long j = this.mHandle;
        if (j == 0) {
            return -112;
        }
        return nativeRemoveCameraAlgorithm(j, i);
    }

    public int updateCameraAlgorithmParam(TECameraAlgorithmParam tECameraAlgorithmParam) {
        long j = this.mHandle;
        if (j == 0) {
            return -112;
        }
        return nativeUpdateCameraAlgorithmParam(j, tECameraAlgorithmParam);
    }

    public TECameraFrame processAlgorithm(TECameraFrame tECameraFrame) {
        if (tECameraFrame.LJII.LIZIZ == TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_OpenGL_OES) {
            int iLIZLLL = tECameraFrame.LIZLLL();
            C1764060vth c1764060vth = tECameraFrame.LJII;
            TEFrameSizei tEFrameSizei = c1764060vth.LIZ;
            int i = tEFrameSizei.a;
            int i2 = tEFrameSizei.b;
            int i3 = c1764060vth.LIZLLL;
            float[] fArrLIZIZ = tECameraFrame.LIZIZ();
            C1764060vth c1764060vth2 = tECameraFrame.LJII;
            this.mCameraFrameSetting = new TECameraFrameSetting(iLIZLLL, 0, i, i2, i3, fArrLIZIZ, c1764060vth2.LJ, c1764060vth2.LIZIZ.ordinal(), 0);
        }
        TECameraAlgoResult tECameraAlgoResultNativeProcessAlgorithm = nativeProcessAlgorithm(this.mHandle, this.mCameraFrameSetting);
        if (tECameraAlgoResultNativeProcessAlgorithm != null) {
            TECameraFrame tECameraFrame2 = new TECameraFrame(tECameraAlgoResultNativeProcessAlgorithm.width, tECameraAlgoResultNativeProcessAlgorithm.height, 0L);
            tECameraFrame2.LJFF(tECameraAlgoResultNativeProcessAlgorithm.texID, 0, this.mMVPMatrix, TECameraFrame.ETEPixelFormat.PIXEL_FORMAT_OpenGL_RGBA8, this.mCamera.LJII);
            return tECameraFrame2;
        }
        return null;
    }

    public void nativeCallback_onLensError(int i, int i2, String str) {
        InterfaceC1766640vxr interfaceC1766640vxr = this.mLensCallback;
        if (interfaceC1766640vxr != null) {
            interfaceC1766640vxr.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onError,flag:");
            sb.append(i);
            sb.append(",cameraId");
            sb.append(i2);
            sb.append(",msg");
            sb.append(str);
            ALogger.i("CameraVideoCapturer", StringBuilderCache.release(sb));
        }
    }

    public void nativeCallback_onLensSuccess(int i, float f, int i2) {
        InterfaceC629420Ofh interfaceC629420Ofh;
        InterfaceC1766640vxr interfaceC1766640vxr = this.mLensCallback;
        if (interfaceC1766640vxr != null) {
            C629220OfN c629220OfN = (C629220OfN) interfaceC1766640vxr;
            c629220OfN.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSuccess,flag");
            sb.append(i);
            sb.append(",cameraId");
            sb.append(i2);
            sb.append(",result");
            sb.append(f);
            ALogger.i("CameraVideoCapturer", StringBuilderCache.release(sb));
            if (i == 21 && (interfaceC629420Ofh = c629220OfN.LIZ.n) != null) {
                interfaceC629420Ofh.onSuccess(i, f, i2);
            }
        }
    }

    public static class TECameraAlgoResult {
        public int format;
        public int height;
        public int texID;
        public int width;

        public TECameraAlgoResult(int i, int i2, int i3, int i4) {
            this.texID = i;
            this.format = i2;
            this.width = i3;
            this.height = i4;
        }
    }

    public void nativeCallback_onLensInfo(int i, int i2, int i3, String str) {
        InterfaceC1766640vxr interfaceC1766640vxr = this.mLensCallback;
        if (interfaceC1766640vxr != null) {
            interfaceC1766640vxr.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onInfo,flag:");
            sb.append(i);
            sb.append(",info:");
            sb.append(i2);
            sb.append(",cameraId");
            sb.append(i3);
            sb.append(",msg");
            sb.append(str);
            ALogger.i("CameraVideoCapturer", StringBuilderCache.release(sb));
        }
    }
}
