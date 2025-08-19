package com.ss.android.ttvecamera;

import O.O;
import X.C1766340vxN;
import X.C1766350vxO;
import X.C1768800w1L;
import X.C1768810w1M;
import X.C1768840w1P;
import X.C1768880w1T;
import X.InterfaceC1766290vxI;
import X.InterfaceC1768760w1H;
import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Range;
import android.util.Rational;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.entry.api.ve.VEPrivacyCertCheckEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttvecamera.TEXmV2Camera;
import com.ss.android.ttvecamera.framework.TECameraModeBase;
import com.ss.android.ttvecamera.xmv2.MiSDKSingleton;
import com.xiaomi.camera.sdk.MiCamera;
import java.util.List;

/* loaded from: classes30.dex */
public class TEXmV2Camera extends C1768800w1L {
    public final MiCamera LJJJLL;

    @Override // X.C1768800w1L
    public final void LJLZ() {
        this.LJJJJI = new C1768880w1T(this, this.LJFF, this.LJJJI, this.LJ);
    }

    @Override // X.C1768800w1L
    public final void LJZ() {
        this.LJJJJI = new C1768840w1P(this, this.LJFF, this.LJJJI, this.LJ);
    }

    @Override // X.C1768800w1L
    public final boolean LJZL() {
        return !TextUtils.isEmpty(LJLJLJ());
    }

    @Override // X.C1768800w1L, X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final List<TEFrameSizei> LJJIFFI() {
        TECameraModeBase tECameraModeBase = this.LJJJJI;
        if (tECameraModeBase != null && tECameraModeBase.LIZ != null) {
            if (this.LJJJJLI == null) {
                this.LJJJJLI = C1766340vxN.LJFF(tECameraModeBase.LJJ(256, null));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("facing = ");
                sb.append(this.LIZIZ.d);
                sb.append(" xiaomi picture size = ");
                sb.append(this.LJJJJLI);
                C1766350vxO.LIZ("TEXmV2Camera", StringBuilderCache.release(sb));
            }
            return this.LJJJJLI;
        }
        C1766350vxO.LIZIZ("TEXmV2Camera", "getSupportedPictureSizes: camera is null.");
        this.LIZLLL.LIZLLL(this.LIZIZ.b, -439, "getSupportedPictureSizes: camera is null.", this.LJJJIL);
        return null;
    }

    @Override // X.C1768800w1L, X.AbstractC1768600w11, X.InterfaceC1767730vzc
    public final List<TEFrameSizei> LJJLL() {
        TECameraModeBase tECameraModeBase = this.LJJJJI;
        if (tECameraModeBase != null && tECameraModeBase.LIZ != null) {
            if (this.LJJJJL == null) {
                this.LJJJJL = C1766340vxN.LJFF(tECameraModeBase.LJJI());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("facing = ");
                sb.append(this.LIZIZ.d);
                sb.append(" xiaomi preview size = ");
                sb.append(this.LJJJJL);
                C1766350vxO.LIZ("TEXmV2Camera", StringBuilderCache.release(sb));
            }
            return this.LJJJJL;
        }
        C1766350vxO.LIZIZ("TEXmV2Camera", "getSupportedPreviewSizes: camera is null.");
        this.LIZLLL.LIZLLL(this.LIZIZ.b, -439, "getSupportedPreviewSizes: camera is null.", this.LJJJIL);
        return null;
    }

    @Override // X.AbstractC1768600w11
    public final String LJLJLJ() throws CameraAccessException {
        String cameraIdByType = this.LJJJLL.getCameraIdByType(3);
        if (cameraIdByType == null) {
            int i = 0;
            String[] cameraIdList = new String[0];
            try {
                cameraIdList = ((CameraManager) this.LJFF.getSystemService("camera")).getCameraIdList();
            } catch (CameraAccessException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TEXmV2Camera", "getWideAngleID", "android/hardware/camera2/CameraAccessException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            int length = cameraIdList.length;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str = cameraIdList[i];
                if (this.LJJJLL.getCameraLensType(str) == 3) {
                    cameraIdByType = str;
                    break;
                }
                i++;
            }
        }
        C1766350vxO.LIZLLL("TEXmV2Camera", O.C("getWideAngleID = ", cameraIdByType));
        return cameraIdByType;
    }

    @Override // X.C1768800w1L
    public final String LLD(int i) throws CameraAccessException {
        String cameraIdByType;
        int i2 = 1;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    i2 = 3;
                }
            } else {
                i2 = 2;
            }
        }
        try {
            cameraIdByType = this.LJJJLL.getCameraIdByType(i2);
            if (cameraIdByType == null) {
                cameraIdByType = super.LLD(i);
            } else {
                CameraCharacteristics cameraCharacteristics = this.LJJJI.getCameraCharacteristics(cameraIdByType);
                this.LJJJ = cameraCharacteristics;
                if (cameraCharacteristics != null) {
                    this.LJJJJI.LIZ = cameraCharacteristics;
                    Range range = (Range) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE);
                    Rational rational = (Rational) this.LJJJ.get(CameraCharacteristics.CONTROL_AE_COMPENSATION_STEP);
                    if (range != null && rational != null) {
                        this.LIZIZ.M.LIZJ = ((Integer) range.getLower()).intValue();
                        this.LIZIZ.M.LIZ = ((Integer) range.getUpper()).intValue();
                        this.LIZIZ.M.LIZLLL = (rational.getNumerator() * 1.0f) / rational.getDenominator();
                        this.LIZIZ.M.LIZIZ = 0;
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TEXmV2Camera", "selectCamera", "java/lang/Exception", ProfileManager.VERSION);
            C1766350vxO.LJFF("TEXmV2Camera", "selectCamera exception occurred", e);
            cameraIdByType = "0";
        }
        C1766350vxO.LIZLLL("TEXmV2Camera", O.C("selectCamera camera id = ", cameraIdByType));
        return cameraIdByType;
    }

    @Override // X.C1768800w1L
    public final int LJLL(Object obj) {
        int i;
        if (this.LJJJI == null) {
            CameraManager cameraManager = (CameraManager) this.LJFF.getSystemService("camera");
            this.LJJJI = cameraManager;
            if (cameraManager == null) {
                return -1;
            }
        }
        TECameraSettings tECameraSettings = this.LIZIZ;
        int i2 = tECameraSettings.H;
        if (i2 == 0) {
            this.LJJJJI = new C1768840w1P(this, this.LJFF, this.LJJJI, this.LJ);
        } else if (i2 == 1) {
            if (tECameraSettings.f8351t <= 0 && !tECameraSettings.u) {
                this.LJJJJI = new C1768810w1M(this, this.LJFF, this.LJJJI, this.LJ);
            } else {
                this.LJJJJI = new C1768880w1T(this, this.LJFF, this.LJJJI, this.LJ);
            }
            TECameraModeBase tECameraModeBase = this.LJJJJI;
            tECameraModeBase.LJIJJLI = this.LJIILIIL;
            tECameraModeBase.LJJ = this.LJIILL;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("begin select facing = ");
        sb.append(this.LIZIZ.d);
        C1766350vxO.LIZ("TEXmV2Camera", StringBuilderCache.release(sb));
        this.LJJJJI.LJIL = this.LJIILJJIL;
        TECameraSettings tECameraSettings2 = this.LIZIZ;
        tECameraSettings2.K = LLD(tECameraSettings2.d);
        TECameraSettings tECameraSettings3 = this.LIZIZ;
        String str = tECameraSettings3.K;
        if (str == null) {
            C1766350vxO.LIZIZ("TEXmV2Camera", "Invalid CameraID");
            return -405;
        }
        TECameraModeBase tECameraModeBase2 = this.LJJJJI;
        if (this.LJJJJ) {
            i = tECameraSettings3.I;
        } else {
            i = 0;
        }
        int iLJJIJIIJI = tECameraModeBase2.LJJIJIIJI(i, str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        LJLLLL();
        if (iLJJIJIIJI != 0) {
            return iLJJIJIIJI;
        }
        LJLJJL();
        this.LIZLLL.LJI(1, 0, "TEXmV2Camera features are ready", this.LJJJIL);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("update features before open camera, cost time = ");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb2.append("ms");
        C1766350vxO.LIZLLL("TEXmV2Camera", StringBuilderCache.release(sb2));
        try {
            LJLJI(106, "will start TEXmV2 Camera");
            VEPrivacyCertCheckEntry.Camera.open((Cert) obj, new VEPrivacyCertCheckEntry.ApiInvoker<Object>() { // from class: X.0w1x
                @Override // com.bytedance.bpea.entry.api.ve.VEPrivacyCertCheckEntry.ApiInvoker
                public final Object invoke() throws CameraAccessException {
                    TEXmV2Camera tEXmV2Camera = this.LIZ;
                    tEXmV2Camera.LJJJLL.openCamera(tEXmV2Camera.LIZIZ.K, tEXmV2Camera.LJJJLIIL, tEXmV2Camera.LJ);
                    return null;
                }
            });
            return 0;
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TEXmV2Camera", "_open", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("BPEA error:");
            sb3.append(e.getErrorMsg());
            sb3.append(" errorCode:");
            sb3.append(e.getErrorCode());
            C1766350vxO.LIZIZ("TEXmV2Camera", StringBuilderCache.release(sb3));
            return 0;
        }
    }

    public static TEXmV2Camera create(int i, Context context, InterfaceC1768760w1H interfaceC1768760w1H, Handler handler, InterfaceC1766290vxI interfaceC1766290vxI) {
        if (MiSDKSingleton.getInstance(context).LIZIZ) {
            return new TEXmV2Camera(i, context, interfaceC1768760w1H, handler, interfaceC1766290vxI);
        }
        C1766350vxO.LJ("TEXmV2Camera", "create, MiCamera is not enable.");
        return null;
    }

    public TEXmV2Camera(int i, Context context, InterfaceC1768760w1H interfaceC1768760w1H, Handler handler, InterfaceC1766290vxI interfaceC1766290vxI) {
        super(i, context, interfaceC1768760w1H, handler, interfaceC1766290vxI);
        MiCamera miCamera = MiSDKSingleton.getInstance(context).LIZ;
        this.LJJJLL = miCamera;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Constructor, mMiCamera = ");
        sb.append(miCamera);
        C1766350vxO.LIZLLL("TEXmV2Camera", StringBuilderCache.release(sb));
    }
}
