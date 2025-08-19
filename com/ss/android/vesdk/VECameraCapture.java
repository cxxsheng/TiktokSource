package com.ss.android.vesdk;

import X.C0RM2;
import X.C1763180vsH;
import X.C1763460vsj;
import X.C1763750vtC;
import X.C1763920vtT;
import X.C1763970vtY;
import X.C1764030vte;
import X.C1764710vuk;
import X.C1765120vvP;
import X.C1765520vw3;
import X.C1766270vxG;
import X.C1766340vxN;
import X.C1766350vxO;
import X.C1767280vyt;
import X.C1767360vz1;
import X.C1767400vz5;
import X.C1767410vz6;
import X.C1767420vz7;
import X.C1767700vzZ;
import X.C1768290w0W;
import X.C1768850w1Q;
import X.C1787420wVN;
import X.C1791950wcg;
import X.C632030Oju;
import X.InterfaceC1758550vko;
import X.InterfaceC1764050vtg;
import X.InterfaceC1764150vtq;
import X.InterfaceC1765820vwX;
import X.InterfaceC1766140vx3;
import X.InterfaceC1767380vz3;
import X.InterfaceC1767460vzB;
import X.InterfaceC1767470vzC;
import X.InterfaceC1767530vzI;
import X.InterfaceC1768100w0D;
import X.InterfaceC1768140w0H;
import X.InterfaceC1768430w0k;
import X.InterfaceC1768770w1I;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ttve.nativePort.TELogcat;
import com.ss.android.ttvecamera.TECameraFrame;
import com.ss.android.ttvecamera.TECameraServer;
import com.ss.android.ttvecamera.TECameraSettings;
import com.ss.android.ttvecamera.TECameraSettings$PictureCallback$CC;
import com.ss.android.ttvecamera.TEFocusSettings;
import com.ss.android.ttvecamera.TEFrameRateRange;
import com.ss.android.ttvecamera.TEFrameSizei;
import com.ss.android.ttvecamera.provider.TECameraProviderManager;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.camera.ICameraCapture;
import com.ss.android.vesdk.camera.ICameraPreview;
import com.ss.android.vesdk.frame.TETextureCapturePipeline;
import com.ss.android.vesdk.utils.TEFrameUtils;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class VECameraCapture implements ICameraCapture, InterfaceC1768100w0D, InterfaceC1768770w1I, InterfaceC1767470vzC {
    public VECameraSettings a;
    public TECameraSettings b;
    public TECameraSettings c;
    public Context d;
    public VERecorder.VECameraZoomListener g;
    public VEListener.VECameraStateExtListener h;
    public InterfaceC1758550vko i;
    public C1763750vtC<C1764030vte> j;
    public final C1767280vyt k;

    /* renamed from: m, reason: collision with root package name */
    public C1764030vte f14107m;

    /* renamed from: t, reason: collision with root package name */
    public C1767410vz6 f14108t;
    public final VESize e = new VESize(OpenOptimizeTakePhotoMaxH.OPTION_H, OpenOptimizeTakePhotoMaxW.OPTION_W);
    public VESize f = null;
    public final AtomicBoolean l = new AtomicBoolean(false);
    public long n = 0;
    public long o = 0;
    public long p = 0;
    public boolean q = false;
    public boolean r = false;
    public final Object s = new Object();

    @Override // com.ss.android.vesdk.camera.ICameraCapture
    public final void LJIIJJI() {
    }

    @Override // com.ss.android.vesdk.camera.ICameraPreview
    public final /* synthetic */ boolean LJIILLIIL() {
        return ICameraPreview.CC.$default$isMockCapture(this);
    }

    @Override // com.ss.android.vesdk.camera.ICameraPreview
    public final VECameraSettings LIZ() {
        return this.a;
    }

    @Override // com.ss.android.vesdk.camera.ICameraPreview
    public final VESize LJIILJJIL() {
        return this.e;
    }

    @Override // com.ss.android.vesdk.camera.ICameraPreview
    public final boolean LJIIZILJ() {
        return this.r;
    }

    @Override // com.ss.android.vesdk.camera.ICameraPreview
    public final TECameraSettings getCameraParams() {
        return this.b;
    }

    @Override // com.ss.android.vesdk.camera.ICameraCapture
    public final int LIZLLL() {
        return queryZoomAbility(false);
    }

    @Override // com.ss.android.vesdk.camera.ICameraCapture
    public VECameraSettings.CAMERA_FACING_ID getCameraFacing() {
        return this.a.getCameraFacing();
    }

    public int open() {
        return LJJIJ(null);
    }

    @Override // com.ss.android.vesdk.camera.ICameraCapture
    public final int stopPreview() {
        return LJJIL(false);
    }

    public void switchToNormalCamera() {
        LJJJIL(null);
    }

    @Override // com.ss.android.vesdk.camera.ICameraCapture
    public final boolean LIZIZ() {
        C1767280vyt c1767280vyt = this.k;
        c1767280vyt.getClass();
        return TECameraServer.INSTANCE.isSupportedExposureCompensation(c1767280vyt);
    }

    @Override // com.ss.android.vesdk.camera.ICameraCapture
    public final float LIZJ() {
        C1767280vyt c1767280vyt = this.k;
        c1767280vyt.getClass();
        return TECameraServer.INSTANCE.queryShaderZoomStep(c1767280vyt, this);
    }

    @Override // com.ss.android.vesdk.camera.ICameraCapture
    public final void LJI() {
        C1767280vyt c1767280vyt = this.k;
        c1767280vyt.getClass();
        TECameraServer.INSTANCE.downExposureCompensation(c1767280vyt);
    }

    @Override // com.ss.android.vesdk.camera.ICameraCapture
    public final int LJIIJ() {
        C1767280vyt c1767280vyt = this.k;
        c1767280vyt.getClass();
        return TECameraServer.INSTANCE.stopZoom(c1767280vyt, this);
    }

    @Override // com.ss.android.vesdk.camera.ICameraCapture
    public final void LJIIL() {
        C1767280vyt c1767280vyt = this.k;
        c1767280vyt.getClass();
        TECameraServer.INSTANCE.upExposureCompensation(c1767280vyt);
    }

    public final int LJJIIJ() {
        this.k.getClass();
        return C1767280vyt.LIZLLL();
    }

    public final void LJJIIZI() {
        C1765120vvP.LJI("VECameraCapture", "newSurfaceTexture...");
        this.q = true;
    }

    @Override // X.InterfaceC1768770w1I
    public final boolean enableSmooth() {
        VERecorder.VECameraZoomListener vECameraZoomListener = this.g;
        if (vECameraZoomListener != null && vECameraZoomListener.enableSmooth()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.vesdk.camera.ICameraCapture
    public final C632030Oju getCameraECInfo() {
        C1767280vyt c1767280vyt = this.k;
        c1767280vyt.getClass();
        return TECameraServer.INSTANCE.getCameraECInfo(c1767280vyt);
    }

    public final void LJJIII() throws JSONException {
        C1767280vyt c1767280vyt = this.k;
        if (c1767280vyt != null) {
            C1767400vz5 c1767400vz5 = new C1767400vz5(this);
            c1767280vyt.getClass();
            JSONObject cameraCapbilitiesForBytebench = TECameraServer.INSTANCE.getCameraCapbilitiesForBytebench(c1767280vyt, c1767400vz5);
            if (cameraCapbilitiesForBytebench != null && cameraCapbilitiesForBytebench.length() > 0) {
                LJJIJIIJIL(cameraCapbilitiesForBytebench);
            }
        }
    }

    public int close() {
        C1768290w0W.LIZ("VECameraCapture-close(cert)");
        this.l.set(false);
        C1767280vyt c1767280vyt = this.k;
        c1767280vyt.getClass();
        TECameraServer tECameraServer = TECameraServer.INSTANCE;
        tECameraServer.registerFpsConfigListener(null);
        int iDisConnect = tECameraServer.disConnect(c1767280vyt, null);
        C1768290w0W.LIZIZ();
        return iDisConnect;
    }

    @Override // com.ss.android.vesdk.camera.ICameraCapture
    public int switchCamera() {
        VECameraSettings.CAMERA_FACING_ID camera_facing_id;
        if (this.b.d == 0) {
            camera_facing_id = VECameraSettings.CAMERA_FACING_ID.FACING_FRONT;
        } else {
            camera_facing_id = VECameraSettings.CAMERA_FACING_ID.FACING_BACK;
        }
        return LJJIZ(camera_facing_id, null);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0vz6] */
    public VECameraCapture() {
        C1766270vxG c1766270vxG = new C1766270vxG(this);
        this.f14108t = new InterfaceC1767460vzB() { // from class: X.0vz6
        };
        this.k = new C1767280vyt(this, c1766270vxG);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    public static int LJJIIZ() {
        boolean zBooleanValue = VEConfigCenter.getInstance().getValue("ve_support_camera1_zsl", false).booleanValue();
        boolean zBooleanValue2 = VEConfigCenter.getInstance().getValue("ve_support_camera2_zsl", false).booleanValue();
        boolean zBooleanValue3 = VEConfigCenter.getInstance().getValue("ve_support_camera2_zsl_v2", false).booleanValue();
        ?? r3 = zBooleanValue;
        if (zBooleanValue2) {
            r3 = (zBooleanValue ? 1 : 0) | 2;
        }
        if (zBooleanValue3) {
            return r3 | 4;
        }
        return r3;
    }

    public void destroy() {
        C1768290w0W.LIZ("VECameraCapture-destroy");
        this.g = null;
        this.f14108t = null;
        this.h = null;
        this.d = null;
        TECameraSettings tECameraSettings = this.b;
        if (tECameraSettings != null) {
            tECameraSettings.a = null;
            tECameraSettings.f8346J.clear();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[destroy] clean camera params: ");
            sb.append(this.b);
            C1765120vvP.LJI("VECameraCapture", StringBuilderCache.release(sb));
            this.b = null;
        }
        TECameraSettings tECameraSettings2 = this.c;
        if (tECameraSettings2 != null) {
            tECameraSettings2.a = null;
            tECameraSettings2.f8346J.clear();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[destroy] clean temp camera params: ");
            sb2.append(this.c);
            C1765120vvP.LJI("VECameraCapture", StringBuilderCache.release(sb2));
            this.c = null;
        }
        C1767280vyt.LJFF(C1765120vvP.LIZIZ, null);
        C1767280vyt.LJI(null);
        C1767360vz1.LIZ = null;
        C1768290w0W.LIZIZ();
    }

    public final Bundle LJJII() {
        Bundle bundle = new Bundle();
        bundle.putInt("device_support_wide_angle_mode", VEConfigCenter.getInstance().getValue("ve_camera_wide_angle", -1));
        bundle.putInt("device_support_antishake_mode", VEConfigCenter.getInstance().getValue("ve_camera_stablization", -1));
        bundle.putInt("device_support_ai_night_video", VEConfigCenter.getInstance().getValue("ve_camera_ai_augmentation", 0));
        bundle.putBoolean("device_support_multicamera_zoom", VEConfigCenter.getInstance().getValue("ve_support_camera_multicam_zoom", false).booleanValue());
        bundle.putInt("support_video_sizes", LJJIIZ());
        C1767280vyt c1767280vyt = this.k;
        synchronized (c1767280vyt) {
            if (c1767280vyt.LIZ != null) {
                Map<String, Bundle> map = c1767280vyt.LJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c1767280vyt.LIZ.b);
                sb.append("_");
                sb.append(c1767280vyt.LIZ.d);
                if (((HashMap) map).containsKey(StringBuilderCache.release(sb))) {
                    Map<String, Bundle> map2 = c1767280vyt.LJ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(c1767280vyt.LIZ.b);
                    sb2.append("_");
                    sb2.append(c1767280vyt.LIZ.d);
                    Bundle bundle2 = (Bundle) ((HashMap) map2).get(StringBuilderCache.release(sb2));
                    if (bundle2 != null) {
                        bundle.putAll(bundle2);
                    }
                } else {
                    int i = c1767280vyt.LIZ.b;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("getCameraAllFeatures, type = ");
                    sb3.append(i);
                    sb3.append(", features = ");
                    sb3.append(bundle);
                    C1766350vxO.LIZLLL("TECameraCapture", StringBuilderCache.release(sb3));
                    Map<String, Bundle> map3 = c1767280vyt.LJ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(c1767280vyt.LIZ.b);
                    sb4.append("_");
                    sb4.append(c1767280vyt.LIZ.d);
                    ((HashMap) map3).put(StringBuilderCache.release(sb4), bundle);
                }
            }
        }
        return bundle;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0142  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJJIJLIJ() {
        /*
            Method dump skipped, instructions count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.vesdk.VECameraCapture.LJJIJLIJ():int");
    }

    @Override // com.ss.android.vesdk.camera.ICameraCapture
    public void setCameraStateListener(VEListener.VECameraStateExtListener vECameraStateExtListener) {
        this.h = vECameraStateExtListener;
    }

    @Override // com.ss.android.vesdk.camera.ICameraCapture
    public void setZoomListener(VERecorder.VECameraZoomListener vECameraZoomListener) {
        this.g = vECameraZoomListener;
    }

    @Override // com.ss.android.vesdk.camera.ICameraCapture
    public final int LJIIIIZZ(VECameraSettings.CAMERA_FACING_ID camera_facing_id) {
        return LJJIZ(camera_facing_id, null);
    }

    public int close(boolean z) {
        return close(z, null);
    }

    public void switchToARMode(TECameraSettings.ARConfig aRConfig) {
        LJJJI(aRConfig, null);
    }

    @Override // com.ss.android.vesdk.camera.ICameraCapture
    public final int LJII(int i) {
        C1767280vyt c1767280vyt = this.k;
        c1767280vyt.getClass();
        return TECameraServer.INSTANCE.switchCameraMode(c1767280vyt, i);
    }

    @Override // com.ss.android.vesdk.camera.ICameraPreview
    public final void LJIILL(SurfaceTexture surfaceTexture) {
        this.k.getClass();
        TECameraServer.INSTANCE.updateSurfaceTexture(surfaceTexture);
    }

    public final TECameraSettings LJJIFFI(VECameraSettings vECameraSettings) {
        if (vECameraSettings == null) {
            return null;
        }
        TECameraSettings tECameraSettings = new TECameraSettings(this.d);
        LJJJJIZL(tECameraSettings, vECameraSettings);
        return tECameraSettings;
    }

    @Override // com.ss.android.vesdk.camera.ICameraCapture
    public final void LLIIZ(C0RM2 c0rm2) {
        if (this.k != null) {
            TECameraServer.INSTANCE.setSATZoomCallback(this.f14108t);
        }
    }

    public int queryZoomAbility(boolean z) {
        C1767280vyt c1767280vyt = this.k;
        c1767280vyt.getClass();
        return TECameraServer.INSTANCE.queryZoomAbility(c1767280vyt, this, z);
    }

    @Override // com.ss.android.vesdk.camera.ICameraCapture
    public final void setExposureCompensation(int i) {
        C1767280vyt c1767280vyt = this.k;
        c1767280vyt.getClass();
        TECameraServer.INSTANCE.setExposureCompensation(c1767280vyt, i);
    }

    @Override // com.ss.android.vesdk.camera.ICameraCapture
    public int startZoom(float f) {
        C1767280vyt c1767280vyt = this.k;
        c1767280vyt.getClass();
        return TECameraServer.INSTANCE.startZoom(c1767280vyt, f, this);
    }

    @Override // com.ss.android.vesdk.camera.ICameraCapture
    public int switchTorch(boolean z) {
        C1767280vyt c1767280vyt = this.k;
        c1767280vyt.getClass();
        return TECameraServer.INSTANCE.toggleTorch(c1767280vyt, z);
    }

    @Override // com.ss.android.vesdk.camera.ICameraCapture
    public final void LJ(C1763180vsH c1763180vsH) {
        C1767280vyt c1767280vyt = this.k;
        C1767420vz7 c1767420vz7 = new C1767420vz7(2);
        c1767280vyt.getClass();
        TECameraServer.INSTANCE.process(c1767280vyt, c1767420vz7);
    }

    @Override // com.ss.android.vesdk.camera.ICameraCapture
    public final int LJFF(final InterfaceC1764150vtq interfaceC1764150vtq) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.r = true;
        C1767280vyt c1767280vyt = this.k;
        InterfaceC1768430w0k interfaceC1768430w0k = new InterfaceC1768430w0k() { // from class: X.0vtm
            @Override // X.InterfaceC1768430w0k
            public final /* synthetic */ void onShutter() {
                TECameraSettings$PictureCallback$CC.$default$onShutter(this);
            }

            @Override // X.InterfaceC1768430w0k
            public final void LIZ(Exception exc) throws JSONException {
                InterfaceC1764150vtq interfaceC1764150vtq2 = interfaceC1764150vtq;
                if (interfaceC1764150vtq2 != null) {
                    interfaceC1764150vtq2.LIZ(exc);
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, -1);
                    jSONObject.put("duration", System.currentTimeMillis() - jCurrentTimeMillis);
                    C1765520vw3.onEvent("vesdk_event_recorder_take_picture", jSONObject, "business");
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ve.VECameraCapture$4", "onTakenFail", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }

            @Override // X.InterfaceC1768430w0k
            public final void LIZJ(int i, Exception exc) throws JSONException {
                InterfaceC1764150vtq interfaceC1764150vtq2 = interfaceC1764150vtq;
                if (interfaceC1764150vtq2 != null) {
                    interfaceC1764150vtq2.LIZIZ(exc, VECameraSettings.CAMERA_FACING_ID.values()[i]);
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, -2);
                    jSONObject.put("duration", System.currentTimeMillis() - jCurrentTimeMillis);
                    C1765520vw3.onEvent("vesdk_event_recorder_take_picture", jSONObject, "business");
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ve.VECameraCapture$4", "onTakenFail", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }

            @Override // X.InterfaceC1768430w0k
            public final void LIZIZ(TECameraFrame tECameraFrame, AbstractC1768600w11 abstractC1768600w11) throws JSONException {
                if (interfaceC1764150vtq != null) {
                    VEFrame vEFrameTEImageFrame2VEFrame = TEFrameUtils.TEImageFrame2VEFrame(tECameraFrame);
                    if (vEFrameTEImageFrame2VEFrame != null) {
                        C1766350vxO.LIZLLL("VECameraCapture", "takePicture success size=" + vEFrameTEImageFrame2VEFrame.getWidth() + "x" + vEFrameTEImageFrame2VEFrame.getHeight() + ", rotation=" + vEFrameTEImageFrame2VEFrame.getRotation());
                    }
                    interfaceC1764150vtq.LIZJ(vEFrameTEImageFrame2VEFrame);
                }
                try {
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, 0);
                    jSONObject.put("cost", jCurrentTimeMillis2);
                    jSONObject.put("duration", jCurrentTimeMillis2);
                    jSONObject.put("cameraFacing", tECameraFrame.LJII.LJ);
                    C1766350vxO.LIZLLL("VECameraCapture", "takePicture success cost: " + jCurrentTimeMillis2 + ", rotation=" + tECameraFrame.LJII.LIZLLL);
                    C1765520vw3.onEvent("vesdk_event_recorder_take_picture", jSONObject, "business");
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ve.VECameraCapture$4", "onPictureTaken", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        };
        c1767280vyt.getClass();
        return TECameraServer.INSTANCE.takePicture(c1767280vyt, interfaceC1768430w0k);
    }

    public static int LJJI(VECameraSettings.CAMERA_FACING_ID camera_facing_id) {
        switch (C1764710vuk.LIZ[camera_facing_id.ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            case 7:
                return 6;
            case 8:
                return 7;
            default:
                return 8;
        }
    }

    public static String LJJIIJZLJL(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 8) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unknown_camera_");
                    sb.append(i);
                    return StringBuilderCache.release(sb);
                }
                return "xiaomi_camera";
            }
            return "camera2";
        }
        return "camera1";
    }

    public static void LJJIJIL(String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, 0);
            C1765520vw3.onEvent(str, jSONObject, "behavior");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.vec", "secamapp3", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.ss.android.vesdk.camera.ICameraCapture
    public final int LJIIIZ(VECameraSettings.CAMERA_FLASH_MODE camera_flash_mode) {
        int i;
        if (camera_flash_mode == VECameraSettings.CAMERA_FLASH_MODE.CAMERA_FLASH_OFF) {
            i = 0;
        } else if (camera_flash_mode == VECameraSettings.CAMERA_FLASH_MODE.CAMERA_FLASH_ON) {
            i = 1;
        } else if (camera_flash_mode == VECameraSettings.CAMERA_FLASH_MODE.CAMERA_FLASH_AUTO) {
            i = 3;
        } else if (camera_flash_mode == VECameraSettings.CAMERA_FLASH_MODE.CAMERA_FLASH_TORCH) {
            i = 2;
        } else if (camera_flash_mode == VECameraSettings.CAMERA_FLASH_MODE.CAMERA_FLASH_RED_EYE) {
            i = 4;
        } else {
            return -100;
        }
        C1767280vyt c1767280vyt = this.k;
        c1767280vyt.getClass();
        return TECameraServer.INSTANCE.switchFlashMode(c1767280vyt, i);
    }

    @Override // com.ss.android.vesdk.camera.ICameraPreview
    public final int LJIJI(C1763750vtC<C1764030vte> c1763750vtC) {
        this.j = c1763750vtC;
        if (c1763750vtC != null && !c1763750vtC.LIZLLL()) {
            C1765120vvP.LIZ("VECameraCapture", "start with TECapturePipeline list");
            C1768290w0W.LIZ("VECamera-VECameraCapture-start");
            int iLJJIJLIJ = LJJIJLIJ();
            C1768290w0W.LIZIZ();
            return iLJJIJLIJ;
        }
        C1765120vvP.LIZJ("VECameraCapture", "start with empty TECapturePipeline list");
        return -100;
    }

    public final void LJJ(VECameraSettings vECameraSettings) {
        TECameraSettings tECameraSettings = this.b;
        if (tECameraSettings != null && vECameraSettings != null) {
            this.a = vECameraSettings;
            LJJJJIZL(tECameraSettings, vECameraSettings);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("changePreview, preview size = ");
            sb.append(vECameraSettings.getPreviewSize());
            C1765120vvP.LJI("VECameraCapture", StringBuilderCache.release(sb));
            LJIILIIL(vECameraSettings.getPreviewSize());
        }
    }

    public final int LJJIL(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VECameraCapture-stopPreview sync=");
        sb.append(z);
        C1768290w0W.LIZ(StringBuilderCache.release(sb));
        C1767280vyt c1767280vyt = this.k;
        c1767280vyt.getClass();
        int iStop = TECameraServer.INSTANCE.stop(c1767280vyt, z);
        C1768290w0W.LIZIZ();
        return iStop;
    }

    public final void LJJJJI(TETextureCapturePipeline tETextureCapturePipeline) {
        C1767700vzZ c1767700vzZ = new C1767700vzZ(tETextureCapturePipeline.LIZJ, tETextureCapturePipeline.LJII, tETextureCapturePipeline.LJI, tETextureCapturePipeline.LJIIIIZZ, TECameraProviderManager.SURFACE_OPERATION.values()[tETextureCapturePipeline.LJIIIZ.ordinal()]);
        C1767280vyt c1767280vyt = this.k;
        c1767280vyt.getClass();
        TECameraServer.INSTANCE.updateCameraProvider(c1767280vyt, c1767700vzZ);
    }

    @Override // X.InterfaceC1768100w0D
    public final void onCaptureStopped(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCaptureStopped, ret = ");
        sb.append(0);
        C1765120vvP.LJI("VECameraCapture", StringBuilderCache.release(sb));
        VEListener.VECameraStateExtListener vECameraStateExtListener = this.h;
        if (vECameraStateExtListener != null) {
            vECameraStateExtListener.onInfo(5, 0, "Camera is closed!");
        }
    }

    public final void LJIILIIL(VESize vESize) {
        boolean z;
        if (this.a.isBindSurfaceLifecycleToCamera() && this.a.getCameraType() != VECameraSettings.CAMERA_TYPE.TYPE1) {
            z = true;
            C1767280vyt c1767280vyt = this.k;
            if (c1767280vyt != null) {
                c1767280vyt.getClass();
                TECameraServer.INSTANCE.abortSession(c1767280vyt);
            }
            stopPreview();
        } else {
            z = false;
            LJJIL(true);
        }
        LJJIJL(vESize);
        if (!z || this.b.P2) {
            LJJIIZI();
        }
        LJJIJLIJ();
        this.a.setPreviewSize(vESize.width, vESize.height);
    }

    public final int LJJIJ(Cert cert) {
        TECameraSettings tECameraSettings = this.c;
        if (tECameraSettings != null && this.a != null) {
            TEFrameSizei tEFrameSizei = tECameraSettings.v;
            if (tEFrameSizei.a > 0 && tEFrameSizei.b > 0) {
                if (!this.l.get()) {
                    C1763460vsj.LIZ = System.currentTimeMillis();
                }
                this.l.set(true);
                if (this.c.b != this.a.getCameraType().value) {
                    this.c = LJJIFFI(this.a);
                }
                C1765120vvP.LJI("VECameraCapture", "CAMERA_COST VECameraCapture open");
                C1768290w0W.LIZ("VECamera-VECameraCapture-open");
                int iLIZJ = this.k.LIZJ(this.c, cert);
                if (iLIZJ == 0) {
                    this.b = this.c;
                }
                C1768290w0W.LIZIZ();
                return iLIZJ;
            }
            return -100;
        }
        C1766350vxO.LIZIZ("VECameraCapture", "mCameraParams == null, please init VECameraCapture!");
        return -105;
    }

    public final void LJJIJIIJI(Bundle bundle) {
        ArrayList parcelableArrayList;
        VESize vESize;
        TECameraSettings tECameraSettings = this.k.LIZ;
        if (tECameraSettings == null) {
            C1766350vxO.LIZIZ("TECameraCapture", "query features failed, maybe not connet");
        } else {
            TECameraServer.INSTANCE.queryFeatures(tECameraSettings.K, bundle);
        }
        if (bundle.containsKey("camera_preview_size")) {
            TEFrameSizei tEFrameSizei = (TEFrameSizei) bundle.getParcelable("camera_preview_size");
            if (tEFrameSizei != null) {
                vESize = new VESize(tEFrameSizei.a, tEFrameSizei.b);
            } else {
                vESize = null;
            }
            bundle.putParcelable("camera_preview_size", vESize);
        }
        if (!bundle.containsKey("support_video_sizes") || (parcelableArrayList = bundle.getParcelableArrayList("support_video_sizes")) == null) {
            return;
        }
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        Iterator it = parcelableArrayList.iterator();
        while (it.hasNext()) {
            TEFrameSizei tEFrameSizei2 = (TEFrameSizei) it.next();
            arrayList.add(new VESize(tEFrameSizei2.b, tEFrameSizei2.a));
        }
        bundle.putParcelableArrayList("support_video_sizes", arrayList);
    }

    public final void LJJIJIIJIL(JSONObject jSONObject) throws JSONException {
        try {
            jSONObject.putOpt("camera_type", Integer.valueOf(this.b.b));
            jSONObject.putOpt("camera_facing", Integer.valueOf(this.b.d));
            jSONObject.putOpt("camera_wide_angle", Integer.valueOf(VEConfigCenter.getInstance().getValue("ve_camera_wide_angle", -1)));
            jSONObject.putOpt("camera_ai_night_video", Integer.valueOf(VEConfigCenter.getInstance().getValue("ve_camera_ai_augmentation", 0)));
            jSONObject.putOpt("camera_multicamera_zoom", Boolean.valueOf(VEConfigCenter.getInstance().getValue("ve_support_camera_multicam_zoom", false).booleanValue()));
            C1787420wVN.LIZJ().getClass();
            C1791950wcg.onEvent("bytebench_camera", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.vec", "rtbytben1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final boolean LJJIJL(VESize vESize) {
        C1763750vtC<C1764030vte> c1763750vtC = this.j;
        if (c1763750vtC != null) {
            Iterator<C1764030vte> it = c1763750vtC.LIZJ().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C1764030vte next = it.next();
                if (next.LIZLLL) {
                    next.LIZIZ = new TEFrameSizei(vESize.height, vESize.width);
                    break;
                }
            }
        }
        TECameraSettings tECameraSettings = this.b;
        if (tECameraSettings != null) {
            VESize vESize2 = this.e;
            vESize2.width = vESize.height;
            int i = vESize.width;
            vESize2.height = i;
            TEFrameSizei tEFrameSizei = tECameraSettings.v;
            tEFrameSizei.a = vESize.height;
            tEFrameSizei.b = i;
            return true;
        }
        C1765120vvP.LIZJ("VECameraCapture", "setPreviewSize failed: params is null!");
        return false;
    }

    public final void LJJJIL(TokenCert tokenCert) {
        if (!this.l.get()) {
            C1765120vvP.LIZJ("VECameraCapture", "Camera server is not connected now!!");
            return;
        }
        this.k.getClass();
        int iLIZLLL = C1767280vyt.LIZLLL();
        if (iLIZLLL != 3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("click to switch normal camera, camera state = ");
            sb.append(iLIZLLL);
            C1765120vvP.LIZJ("VECameraCapture", StringBuilderCache.release(sb));
        }
        TECameraSettings tECameraSettings = this.b;
        tECameraSettings.f8347O = true;
        LJJJJ(tECameraSettings);
        LJJIIZI();
        C1767280vyt c1767280vyt = this.k;
        TECameraSettings tECameraSettings2 = this.b;
        c1767280vyt.getClass();
        if (TECameraServer.INSTANCE.switchCamera(c1767280vyt, tECameraSettings2, tokenCert) == 0) {
            c1767280vyt.LIZ = tECameraSettings2;
        }
    }

    public final void LJJJJ(TECameraSettings tECameraSettings) {
        this.k.getClass();
        int iLIZLLL = C1767280vyt.LIZLLL();
        boolean z = false;
        if (iLIZLLL != 3) {
            boolean z2 = tECameraSettings.f8347O;
            tECameraSettings.f8347O = false;
            z = z2;
        }
        C1766350vxO.LIZIZ("VECameraCapture", "tryWaitSwitchTask, state: " + iLIZLLL);
        if (z) {
            synchronized (this.s) {
                int i = 10;
                while (this.k != null && C1767280vyt.LIZLLL() != 3 && i > 0) {
                    i--;
                    try {
                        this.s.wait(100);
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ve.vec", "trwaswta", "java/lang/InterruptedException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    C1766350vxO.LJ("VECameraCapture", "wait switch task, to mode: " + tECameraSettings.H + ", try block...count:" + i);
                }
            }
        }
    }

    @Override // com.ss.android.vesdk.camera.ICameraCapture
    public final boolean LLILL(VESize vESize) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VECameraCapture-changePreviewSize(w");
        sb.append(vESize.width);
        sb.append(",h");
        sb.append(vESize.height);
        sb.append(")");
        C1768290w0W.LIZ(StringBuilderCache.release(sb));
        if (!this.a.getPreviewSize().equals(vESize)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("changePreviewSize, size = ");
            sb2.append(vESize);
            C1765120vvP.LJI("VECameraCapture", StringBuilderCache.release(sb2));
            LJIILIIL(vESize);
            C1768290w0W.LIZIZ();
            return true;
        }
        C1768290w0W.LIZIZ();
        return false;
    }

    @Override // com.ss.android.vesdk.camera.ICameraCapture
    public int focusAtPoint(final VEFocusSettings vEFocusSettings) {
        TEFocusSettings tEFocusSettings;
        if (vEFocusSettings == null) {
            tEFocusSettings = null;
        } else {
            tEFocusSettings = new TEFocusSettings(vEFocusSettings.getWidth(), vEFocusSettings.getHeight(), vEFocusSettings.getX(), vEFocusSettings.getY(), vEFocusSettings.getDisplayDensity());
            tEFocusSettings.LJI = vEFocusSettings.isNeedFocus();
            tEFocusSettings.LJII = vEFocusSettings.isNeedMetering();
            tEFocusSettings.LJIIIIZZ = vEFocusSettings.isLock();
            tEFocusSettings.LJIIIZ = vEFocusSettings.isFromUser();
            tEFocusSettings.LJIIJ = vEFocusSettings.getCoordinatesMode();
            vEFocusSettings.getCameraFocusArea();
            vEFocusSettings.getCameraMeteringArea();
            if (vEFocusSettings.getFocusCallback() != null) {
                tEFocusSettings.LJIIJJI = new InterfaceC1768140w0H() { // from class: X.0vuv
                    @Override // X.InterfaceC1768140w0H
                    public final void LIZ(int i, int i2, String str) {
                        vEFocusSettings.getFocusCallback().LIZ(i, i2);
                    }
                };
            }
        }
        C1767280vyt c1767280vyt = this.k;
        c1767280vyt.getClass();
        tEFocusSettings.getClass();
        tEFocusSettings.LJFF = System.currentTimeMillis();
        return TECameraServer.INSTANCE.focusAtPoint(c1767280vyt, tEFocusSettings);
    }

    @Override // com.ss.android.vesdk.camera.ICameraPreview
    public final void LJIJ(Object obj, int i) {
        this.k.getClass();
        TECameraServer.INSTANCE.updateTextureId(obj, i);
    }

    public static JSONObject LJIL(long j, Integer num) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("time", j);
            jSONObject.put("state", num);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.vec", "buwiljsonob", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public int close(boolean z, Cert cert) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VECameraCapture-close(async=");
        sb.append(z);
        sb.append(",cert)");
        C1768290w0W.LIZ(StringBuilderCache.release(sb));
        this.l.set(false);
        C1767280vyt c1767280vyt = this.k;
        c1767280vyt.getClass();
        TECameraServer tECameraServer = TECameraServer.INSTANCE;
        tECameraServer.registerFpsConfigListener(null);
        int iDisConnect = tECameraServer.disConnect(c1767280vyt, !z, cert);
        C1768290w0W.LIZIZ();
        return iDisConnect;
    }

    public boolean isARCoreSupported(Context context, VECameraSettings vECameraSettings) {
        if (vECameraSettings.getCameraType() == VECameraSettings.CAMERA_TYPE.TYPE2) {
            this.k.getClass();
            C1768850w1Q.LIZIZ(2, context);
            C1766350vxO.LIZLLL("TECameraHardware2Proxy", "not support arcore");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isARCoreSupported : ");
            sb.append(false);
            C1766350vxO.LIZLLL("VECameraCapture", StringBuilderCache.release(sb));
            return false;
        }
        C1766350vxO.LIZLLL("VECameraCapture", "isARCoreSupported : false ");
        return false;
    }

    public final int LJJIZ(VECameraSettings.CAMERA_FACING_ID camera_facing_id, Cert cert) throws JSONException {
        C1768290w0W.LIZ("VECameraCapture-switchCamera(facing, cert)");
        C1765120vvP.LJI("VECameraCapture", "switchCamera...");
        C1763460vsj.LIZIZ = System.currentTimeMillis();
        if (!this.l.get()) {
            C1765120vvP.LIZJ("VECameraCapture", "Camera server is not connected now!!");
            C1768290w0W.LIZIZ();
            return -105;
        }
        TECameraSettings tECameraSettings = this.b;
        if (tECameraSettings != null && tECameraSettings.H2) {
            LJJIIZI();
        }
        this.l.set(false);
        C1767280vyt c1767280vyt = this.k;
        int iLJJI = LJJI(camera_facing_id);
        c1767280vyt.getClass();
        int iSwitchCamera = TECameraServer.INSTANCE.switchCamera(c1767280vyt, iLJJI, cert);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("switchTime", (System.currentTimeMillis() - C1763460vsj.LIZIZ) / 1000.0f);
            jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, iSwitchCamera);
            C1765520vw3.onEvent("vesdk_event_recorder_change_camera", jSONObject, "behavior");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.vec", "swcam", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C1768290w0W.LIZIZ();
        return iSwitchCamera;
    }

    public final void LJJJ(VECameraSettings vECameraSettings, Cert cert) {
        C1768290w0W.LIZ("VECameraCapture-switchCamera(setting, cert)");
        TECameraSettings tECameraSettings = this.b;
        if (tECameraSettings != null && tECameraSettings.H == 2) {
            LJJIIZI();
        }
        C1763460vsj.LIZIZ = System.currentTimeMillis();
        VEConfigCenter.getInstance().getValue("ve_distinguish_camera_type_for_rdhw");
        this.a = vECameraSettings;
        TECameraSettings tECameraSettingsLJJIFFI = LJJIFFI(vECameraSettings);
        this.c = tECameraSettingsLJJIFFI;
        if (tECameraSettingsLJJIFFI != null && tECameraSettingsLJJIFFI.H2) {
            LJJIIZI();
        }
        C1767280vyt c1767280vyt = this.k;
        TECameraSettings tECameraSettings2 = this.c;
        c1767280vyt.getClass();
        int iSwitchCamera = TECameraServer.INSTANCE.switchCamera(c1767280vyt, tECameraSettings2, cert);
        if (iSwitchCamera == 0) {
            c1767280vyt.LIZ = tECameraSettings2;
            this.b = this.c;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("switchTime", (System.currentTimeMillis() - C1763460vsj.LIZIZ) / 1000.0f);
            jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, iSwitchCamera);
            C1765520vw3.onEvent("vesdk_event_recorder_change_camera", jSONObject, "behavior");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.vec", "swcam", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C1768290w0W.LIZIZ();
    }

    public int init(Context context, VECameraSettings vECameraSettings) {
        C1768290w0W.LIZ("VECamera-VECameraCapture-init");
        this.d = context;
        VEConfigCenter.getInstance().getValue("ve_distinguish_camera_type_for_rdhw");
        this.a = vECameraSettings;
        TECameraSettings tECameraSettingsLJJIFFI = LJJIFFI(vECameraSettings);
        TECameraSettings tECameraSettings = this.b;
        if (tECameraSettings != null && tECameraSettingsLJJIFFI != null && tECameraSettings.H == 2) {
            if (tECameraSettingsLJJIFFI.b != 2) {
                tECameraSettingsLJJIFFI.b = 2;
            }
            tECameraSettingsLJJIFFI.H = 2;
            tECameraSettingsLJJIFFI.V3 = tECameraSettings.V3;
            tECameraSettingsLJJIFFI.n = true;
            tECameraSettingsLJJIFFI.f8347O = true;
        }
        this.c = tECameraSettingsLJJIFFI;
        C1767280vyt.LJFF(C1765120vvP.LIZIZ, new InterfaceC1766140vx3() { // from class: X.0vwz
            @Override // X.InterfaceC1766140vx3
            public final void Log(byte b, String str, String str2) {
                TELogcat.Log(b, str, str2);
            }
        });
        if (!C1763970vtY.LIZJ) {
            C1767280vyt.LJI(new InterfaceC1767530vzI() { // from class: X.0vta
                @Override // X.InterfaceC1767530vzI
                public final void LIZJ(double d, String str) {
                    C1763970vtY.LJ(str, d);
                }

                @Override // X.InterfaceC1767530vzI
                public final void LIZ(String str, String str2) {
                    C1763970vtY.LJI(0, str, str2);
                }

                @Override // X.InterfaceC1767530vzI
                public final void LIZIZ(long j, String str) {
                    C1763970vtY.LJFF(0, j, str);
                }
            });
        }
        C1767360vz1.LIZ = new WeakReference<>(new InterfaceC1767380vz3() { // from class: X.0vtR
            @Override // X.InterfaceC1767380vz3
            public final void onException(Throwable th) {
                InterfaceC1757450vj2 interfaceC1757450vj2;
                WeakReference<InterfaceC1757450vj2> weakReference = C1763890vtQ.LIZ;
                if (weakReference != null && (interfaceC1757450vj2 = weakReference.get()) != null) {
                    interfaceC1757450vj2.onException(th);
                }
            }
        });
        C1768290w0W.LIZIZ();
        return 0;
    }

    @Override // X.InterfaceC1768100w0D
    public final void onError(int i, String str) throws JSONException {
        VEListener.VECameraStateExtListener vECameraStateExtListener = this.h;
        if (vECameraStateExtListener != null) {
            if (this.a.getCameraFacing().ordinal() == 7) {
                if (i != -409 && i != 3) {
                    if (i == -410 || i == -402) {
                        LJIJJ(i, this.a.getCameraType().value, "vesdk_event_recorder_dual_camera_preview_ret");
                    }
                } else {
                    LJIJJ(i, this.a.getCameraType().value, "vesdk_event_recorder_dual_camera_open_ret");
                }
            }
            vECameraStateExtListener.onError(i, str);
        }
    }

    public final void LJJJI(TECameraSettings.ARConfig aRConfig, TokenCert tokenCert) {
        if (!this.l.get()) {
            C1765120vvP.LIZJ("VECameraCapture", "Camera server is not connected now!!");
            return;
        }
        TECameraSettings tECameraSettingsLJJIFFI = LJJIFFI(this.a);
        this.c = tECameraSettingsLJJIFFI;
        if (tECameraSettingsLJJIFFI == null) {
            C1765120vvP.LIZJ("VECameraCapture", "click to switch ar camera failed, cameraParams is null");
            return;
        }
        if (tECameraSettingsLJJIFFI.b == 1) {
            C1765120vvP.LIZJ("VECameraCapture", "click to switch ar camera failed, not support camera type");
            return;
        }
        this.k.getClass();
        int iLIZLLL = C1767280vyt.LIZLLL();
        if (iLIZLLL != 3) {
            C1765120vvP.LIZJ("VECameraCapture", "click to switch ar camera, camera state = " + iLIZLLL);
        }
        LJJIIZI();
        TECameraSettings tECameraSettings = this.c;
        if (tECameraSettings.b != 2) {
            tECameraSettings.b = 2;
        }
        tECameraSettings.H = 2;
        tECameraSettings.V3 = aRConfig;
        tECameraSettings.n = true;
        tECameraSettings.f8347O = true;
        LJJJJ(tECameraSettings);
        C1767280vyt c1767280vyt = this.k;
        TECameraSettings tECameraSettings2 = this.c;
        c1767280vyt.getClass();
        int iSwitchCamera = TECameraServer.INSTANCE.switchCamera(c1767280vyt, tECameraSettings2, tokenCert);
        if (iSwitchCamera == 0) {
            c1767280vyt.LIZ = tECameraSettings2;
            this.b = this.c;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, iSwitchCamera);
            C1765520vw3.onEvent("vesdk_event_camera_arcore", jSONObject, "behavior");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.vec", "swtarmod1", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.InterfaceC1768100w0D
    public final void onCaptureStarted(int i, int i2) throws JSONException {
        VECameraSettings.CAMERA_TYPE camera_type;
        VECameraSettings.CAMERA_FACING_ID camera_facing_id;
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCaptureStarted, ret = ");
        sb.append(i2);
        C1765120vvP.LJI("VECameraCapture", StringBuilderCache.release(sb));
        C1768290w0W.LIZ("VECameraCapture-onCaptureStarted");
        synchronized (this) {
            TECameraSettings tECameraSettings = this.b;
            if (tECameraSettings != null) {
                VECameraSettings vECameraSettings = this.a;
                int i3 = tECameraSettings.d;
                if (i3 == 0) {
                    camera_facing_id = VECameraSettings.CAMERA_FACING_ID.FACING_BACK;
                } else if (i3 == 1) {
                    camera_facing_id = VECameraSettings.CAMERA_FACING_ID.FACING_FRONT;
                } else if (i3 == 2) {
                    camera_facing_id = VECameraSettings.CAMERA_FACING_ID.FACING_WIDE_ANGLE;
                } else if (i3 == 3) {
                    camera_facing_id = VECameraSettings.CAMERA_FACING_ID.FACING_TELEPHOTO;
                } else if (i3 == 5) {
                    camera_facing_id = VECameraSettings.CAMERA_FACING_ID.FACING_REAR_MAIN_REAR_WIDE;
                } else if (i3 == 7) {
                    camera_facing_id = VECameraSettings.CAMERA_FACING_ID.FACING_REAR_MAIN_FRONT_MAIN;
                } else {
                    camera_facing_id = VECameraSettings.CAMERA_FACING_ID.FACING_BACK;
                }
                vECameraSettings.setCameraFacing(camera_facing_id);
                if (i == 2) {
                    str = "cameraAPI2";
                } else if (i == 1) {
                    str = "cameraAPI1";
                } else {
                    str = "Private API";
                }
                C1763920vtT.LIZIZ("te_camera_api", str);
                if (tECameraSettings.w != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("width = ");
                    sb2.append(tECameraSettings.w.a);
                    sb2.append(", height = ");
                    sb2.append(tECameraSettings.w.b);
                    C1763920vtT.LIZIZ("te_camera_texture_size", StringBuilderCache.release(sb2));
                }
                if (tECameraSettings.v != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("width = ");
                    sb3.append(tECameraSettings.v.a);
                    sb3.append(", height = ");
                    sb3.append(tECameraSettings.v.b);
                    C1763920vtT.LIZIZ("te_camera_preview_size", StringBuilderCache.release(sb3));
                }
            }
        }
        VEListener.VECameraStateExtListener vECameraStateExtListener = this.h;
        if (i2 == 0) {
            this.l.set(true);
            if (i != 1) {
                if (i == 2 || i != 8) {
                    camera_type = VECameraSettings.CAMERA_TYPE.TYPE2;
                } else {
                    camera_type = VECameraSettings.CAMERA_TYPE.TYPE_OGXM_V2;
                }
            } else {
                camera_type = VECameraSettings.CAMERA_TYPE.TYPE1;
            }
            this.a.setCameraType(camera_type);
            this.a.setConfigCameraType(camera_type);
            LJJIJLIJ();
            if (vECameraStateExtListener != null) {
                vECameraStateExtListener.cameraOpenSuccess();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("Camera type: ");
                sb4.append(i);
                vECameraStateExtListener.onInfo(2, i, StringBuilderCache.release(sb4));
            }
            try {
                TECameraSettings tECameraSettings2 = this.b;
                if (tECameraSettings2 == null || !tECameraSettings2.H2) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("cameraType", i);
                    C1765520vw3.onEvent("vesdk_event_camera_type", jSONObject, "performance");
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ve.vec", "ocapsta7", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else if (vECameraStateExtListener != null) {
            vECameraStateExtListener.cameraOpenFailed(i);
        }
        if (this.a.getCameraFacing().ordinal() == 7) {
            LJIJJ(i2, i, "vesdk_event_recorder_dual_camera_open_ret");
        }
        C1768290w0W.LIZIZ();
    }

    public final void LJJJJIZL(TECameraSettings tECameraSettings, VECameraSettings vECameraSettings) {
        boolean z;
        vECameraSettings.getCameraFaceDetect();
        vECameraSettings.getCameraVideoModeTemplate();
        tECameraSettings.b = vECameraSettings.getCameraType().value;
        tECameraSettings.d = LJJI(vECameraSettings.getCameraFacing());
        tECameraSettings.L = vECameraSettings.getCameraHardwareID();
        tECameraSettings.I = vECameraSettings.getHwLevel().ordinal();
        tECameraSettings.v.a = vECameraSettings.getPreviewSize().height;
        tECameraSettings.v.b = vECameraSettings.getPreviewSize().width;
        tECameraSettings.P = vECameraSettings.getFps();
        tECameraSettings.f8348X = vECameraSettings.getCameraAntiShake();
        tECameraSettings.f8349Y = vECameraSettings.getCameraAntiShakeMode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createInternalSettings settings.mEnableStabilization = ");
        sb.append(tECameraSettings.f8348X);
        sb.append(" , mode = ");
        sb.append(tECameraSettings.f8349Y);
        C1765120vvP.LJI("VECameraCapture", StringBuilderCache.release(sb));
        tECameraSettings.E = vECameraSettings.isUseMaxWidthTakePicture();
        tECameraSettings.D = vECameraSettings.getMaxWidthTakePictureSizeAccuracy();
        tECameraSettings.x = vECameraSettings.getMaxWidth();
        tECameraSettings.H = vECameraSettings.getCamera2OutputMode().ordinal();
        VESize vESize = this.e;
        TEFrameSizei tEFrameSizei = tECameraSettings.v;
        vESize.width = tEFrameSizei.a;
        vESize.height = tEFrameSizei.b;
        tECameraSettings.N = vECameraSettings.getEnableFallback();
        tECameraSettings.y = vECameraSettings.getRetryCnt();
        tECameraSettings.z = vECameraSettings.getmRetryStartPreviewCnt();
        tECameraSettings.A = vECameraSettings.getCamera2RetryCnt();
        tECameraSettings.B = vECameraSettings.getEnableHDR10BitRecord();
        tECameraSettings.C = vECameraSettings.getDynamicRangeProfile();
        tECameraSettings.Q = vECameraSettings.getCameraFrameRateStrategy().ordinal();
        tECameraSettings.f8346J = vECameraSettings.getExtParameters();
        tECameraSettings.b1 = vECameraSettings.getCaptureFlashStrategy().ordinal();
        C1766340vxN.LJIIIIZZ = vECameraSettings.getOptionFlag();
        tECameraSettings.R = vECameraSettings.getIsUseHint();
        tECameraSettings.S = vECameraSettings.getEnableSurfaceSharing();
        tECameraSettings.T = vECameraSettings.getIsCameraOpenCloseSync();
        tECameraSettings.U = vECameraSettings.getIsForceCloseCamera();
        tECameraSettings.V = vECameraSettings.getEnableVBoost();
        tECameraSettings.W = vECameraSettings.getVBoostTimeout();
        vECameraSettings.getFocusTimeout();
        tECameraSettings.Z = vECameraSettings.getEnableGcForCameraMetadataThreshold();
        tECameraSettings.H0 = vECameraSettings.getFpsMaxLimit();
        tECameraSettings.L0 = vECameraSettings.isOptCameraSceneFps();
        tECameraSettings.f8350m = vECameraSettings.getEnableManualReleaseCaptureResult();
        tECameraSettings.n = vECameraSettings.isSyncModeOnCamera2();
        tECameraSettings.p = vECameraSettings.isEnableRefactorFocusAndMeter();
        tECameraSettings.q = vECameraSettings.isEnableGyroFocusAndMeter();
        tECameraSettings.r = VEConfigCenter.getInstance().getValue("ve_camera_need_proxy_camera_device", false).booleanValue();
        tECameraSettings.H3 = VEConfigCenter.getInstance().getValue("ve_enable_cam_close_anr_opt", 0);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("updateTECameraSettings, mbNeedProxyCameraDevice = ");
        sb2.append(tECameraSettings.r);
        sb2.append(", mbEnableCamCloseANROpt=");
        sb2.append(tECameraSettings.H3);
        C1765120vvP.LJI("VECameraCapture", StringBuilderCache.release(sb2));
        tECameraSettings.s = vECameraSettings.getCameraZoomLimitFactor();
        tECameraSettings.o = vECameraSettings.getWideFOV();
        tECameraSettings.u = vECameraSettings.getCameraCaptureHdrFromCenter();
        if (vECameraSettings.getCameraType() == VECameraSettings.CAMERA_TYPE.TYPE_OGXM_V2) {
            tECameraSettings.f8351t = vECameraSettings.getCameraCaptureMFNRFromCenter();
        }
        tECameraSettings.x1 = vECameraSettings.isPreferOpenCameraByCameraId();
        if (vECameraSettings.isEnablePreviewingFallback()) {
            tECameraSettings.g1 = true;
        } else {
            tECameraSettings.g1 = VEConfigCenter.getInstance().getValue("ve_camera_enable_previewing_fallback", tECameraSettings.g1).booleanValue();
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("camera previewing fallback enabled: ");
        sb3.append(tECameraSettings.g1);
        C1765120vvP.LIZ("VECameraCapture", StringBuilderCache.release(sb3));
        if (vECameraSettings.isEnableBackGroundStrategy()) {
            tECameraSettings.p1 = true;
        } else {
            tECameraSettings.p1 = VEConfigCenter.getInstance().getValue("ve_enable_background_strategy", tECameraSettings.p1).booleanValue();
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("KEY_ENABLE_BACKGROUND_STRATEGY : ");
        sb4.append(tECameraSettings.p1);
        C1765120vvP.LIZ("VECameraCapture", StringBuilderCache.release(sb4));
        tECameraSettings.G = vECameraSettings.getDualCameraExtensionScheme();
        if (vECameraSettings.isEnableOpenCamera1Opt()) {
            tECameraSettings.u1 = true;
        } else {
            tECameraSettings.u1 = VEConfigCenter.getInstance().getValue("ve_enable_open_camera1_optimize", false).booleanValue();
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("enable open camera1 opt : ");
        sb5.append(tECameraSettings.u1);
        C1765120vvP.LIZ("VECameraCapture", StringBuilderCache.release(sb5));
        if (vECameraSettings.isEnableOpenCamera1Crs()) {
            tECameraSettings.v1 = true;
        } else {
            tECameraSettings.v1 = VEConfigCenter.getInstance().getValue("ve_enable_open_camera1_crs", false).booleanValue();
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("enable open camera1 crs : ");
        sb6.append(tECameraSettings.v1);
        C1765120vvP.LIZ("VECameraCapture", StringBuilderCache.release(sb6));
        tECameraSettings.P0 = vECameraSettings.getEnableRecordStream();
        vECameraSettings.getEnableRecord60Fps();
        vECameraSettings.getRecordStreamFolderPath();
        int[] fpsRange = vECameraSettings.getFpsRange();
        tECameraSettings.c = new TEFrameRateRange(fpsRange[0], fpsRange[1]);
        tECameraSettings.y1 = vECameraSettings.isEnableForceRestartWhenCameraError();
        tECameraSettings.b2 = vECameraSettings.isBindSurfaceLifecycleToCamera();
        tECameraSettings.f8346J.putBoolean("ve_enable_camera_devices_cache", VEConfigCenter.getInstance().getValue("ve_enable_camera_devices_cache", false).booleanValue());
        tECameraSettings.g2 = vECameraSettings.getCameraCaptureYuvStrategy().ordinal();
        tECameraSettings.l = vECameraSettings.getEnableZsl();
        tECameraSettings.h = vECameraSettings.getCameraZslStrategy();
        tECameraSettings.i = VEConfigCenter.getInstance().getValue("ve_camera_zsl_strategy_focus_timeout", 300);
        tECameraSettings.j = vECameraSettings.getEnableCameraZsl();
        tECameraSettings.k = VEConfigCenter.getInstance().getValue("ve_enable_fix_camera_open_repeat", false).booleanValue();
        if (!tECameraSettings.l && vECameraSettings.getCameraZslStrategy() != 1) {
            z = false;
        } else {
            z = true;
        }
        tECameraSettings.l = z;
        tECameraSettings.P3 = vECameraSettings.isEnablePreviewMetadataCallback();
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("mCameraZslStrategy = ");
        sb7.append(tECameraSettings.h);
        sb7.append(", mEnableZsl = ");
        sb7.append(tECameraSettings.l);
        sb7.append(", mbEnableCamera2Zsl = ");
        sb7.append(tECameraSettings.j);
        sb7.append(", mCameraZslStrategyFocusTimeout=");
        sb7.append(tECameraSettings.i);
        sb7.append(", mUseMaxWidthTakePicture=");
        sb7.append(tECameraSettings.E);
        sb7.append(", mMaxWidth=");
        sb7.append(tECameraSettings.x);
        sb7.append(", MetadataCallback=");
        sb7.append(tECameraSettings.P3);
        C1766350vxO.LIZLLL("VECameraCapture", StringBuilderCache.release(sb7));
        tECameraSettings.p2 = VEConfigCenter.getInstance().getValue("ve_enable_camera_api2_detect", false).booleanValue();
        tECameraSettings.u2 = VEConfigCenter.getInstance().getValue("ve_camera_zoom_ratio_max", -1.0f);
        tECameraSettings.v2 = VEConfigCenter.getInstance().getValue("ve_camera_zoom_ratio_min", -1.0f);
        tECameraSettings.C1 = vECameraSettings.getMetadataConfig();
        tECameraSettings.L1 = VEConfigCenter.getInstance().getValue("ve_enable_camera2_deferred_surface", false).booleanValue();
        tECameraSettings.x2 = VEConfigCenter.getInstance().getValue("ve_enable_collect_camera_capbilities", false).booleanValue();
        tECameraSettings.y2 = vECameraSettings.isEnableCameraFpsDoubleCheckInImageMode();
        tECameraSettings.C2 = vECameraSettings.getDefaultZoomRatio();
        tECameraSettings.G2 = vECameraSettings.getDefaultZoomUsingZoomV2();
        tECameraSettings.H2 = VEConfigCenter.getInstance().getValue("ve_enable_camera_switch_camera1_optimize", false).booleanValue();
        tECameraSettings.P2 = VEConfigCenter.getInstance().getValue("ve_enable_preview_size_change_opt1", false).booleanValue();
        tECameraSettings.T1 = VEConfigCenter.getInstance().getValue("ve_enable_force_close_camera_opt", false).booleanValue();
        tECameraSettings.P1 = VEConfigCenter.getInstance().getValue("ve_enable_camera2_abort_session_capture", false).booleanValue();
        tECameraSettings.mEnableMonitorRuntimeInfo = vECameraSettings.isEnableMonitorRuntimeInfo();
        tECameraSettings.mRuntimeInfoMonitorPeriod = vECameraSettings.getMonitorRuntimeInfoPeriod();
        tECameraSettings.T2 = VEConfigCenter.getInstance().getValue("ve_camera_prop_cache", false).booleanValue();
        tECameraSettings.k4 = vECameraSettings.getCameraPrivacyCertMap();
        tECameraSettings.l4 = TECameraSettings.TEPreviewSizeStrategy.values()[vECameraSettings.getPreviewSizeStrategy().ordinal()];
        tECameraSettings.V1 = VEConfigCenter.getInstance().getValue("ve_enable_camera2_session_close", true).booleanValue();
        tECameraSettings.V2 = VEConfigCenter.getInstance().getValue("ve_enable_stop_cam_repeating_before_capture", false).booleanValue();
        tECameraSettings.o3 = VEConfigCenter.getInstance().getValue("ve_fix_get_picture_size", false).booleanValue();
        tECameraSettings.C3 = vECameraSettings.isEnableTakePicture4VideoMode();
        tECameraSettings.G3 = vECameraSettings.isEnableDynamicSwitch();
    }

    @Override // X.InterfaceC1768770w1I
    public final void onChange(int i, float f, boolean z) {
        VERecorder.VECameraZoomListener vECameraZoomListener = this.g;
        if (vECameraZoomListener != null) {
            vECameraZoomListener.onChange(i, f, z);
        }
    }

    public static void LJIJJ(int i, int i2, String str) throws JSONException {
        if (C1763970vtY.LIZJ) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, i);
            jSONObject.put("cameraType", i2);
            C1765520vw3.onEvent(str, jSONObject, "behavior");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.vec", "app3no", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static JSONObject LJIJJLI(long j, long j2, Integer num) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("time", j);
            jSONObject.put("state", num);
            jSONObject.put("duration", j2 - j);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.vec", "budidjsonob", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    @Override // X.InterfaceC1768100w0D
    public final void onInfo(int i, int i2, String str) throws JSONException {
        int i3;
        int i4;
        boolean z;
        String[] strArrSplit;
        InterfaceC1764050vtg interfaceC1764050vtg;
        int i5;
        VEListener.VECameraStateExtListener vECameraStateExtListener = this.h;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onInfo, infoType = ");
        sb.append(i);
        sb.append(", ext = ");
        sb.append(i2);
        sb.append(", msg = ");
        sb.append(str);
        sb.append(", listener = ");
        sb.append(vECameraStateExtListener);
        C1765120vvP.LIZ("VECameraCapture", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("VECameraCapture: onInfo, infoType = ");
        sb2.append(i);
        C1768290w0W.LIZ(StringBuilderCache.release(sb2));
        if (123 == i) {
            C1763750vtC<C1764030vte> c1763750vtC = this.j;
            if (c1763750vtC != null && !c1763750vtC.LIZLLL()) {
                C1765120vvP.LJI("VECameraCapture", "onInfo, camera is starting preview, can not release SurfaceTexture.");
                Iterator<C1764030vte> it = this.j.LIZJ().iterator();
                while (it.hasNext()) {
                    InterfaceC1764050vtg interfaceC1764050vtg2 = it.next().LIZJ;
                    if (interfaceC1764050vtg2 instanceof InterfaceC1765820vwX) {
                        ((InterfaceC1765820vwX) interfaceC1764050vtg2).LJ(false);
                    }
                }
                return;
            }
        } else if (124 == i) {
            C1763750vtC<C1764030vte> c1763750vtC2 = this.j;
            if (c1763750vtC2 != null && !c1763750vtC2.LIZLLL()) {
                C1765120vvP.LJI("VECameraCapture", "onInfo, camera finished starting preview, can release SurfaceTexture.");
                Iterator<C1764030vte> it2 = this.j.LIZJ().iterator();
                while (it2.hasNext()) {
                    InterfaceC1764050vtg interfaceC1764050vtg3 = it2.next().LIZJ;
                    if (interfaceC1764050vtg3 instanceof InterfaceC1765820vwX) {
                        ((InterfaceC1765820vwX) interfaceC1764050vtg3).LJ(true);
                    }
                }
                return;
            }
        } else if (1 == i) {
            Bundle bundle = new Bundle();
            bundle.putInt("device_support_wide_angle_mode", VEConfigCenter.getInstance().getValue("ve_camera_wide_angle", -1));
            bundle.putInt("device_support_antishake_mode", VEConfigCenter.getInstance().getValue("ve_camera_stablization", -1));
            bundle.putInt("device_support_ai_night_video", VEConfigCenter.getInstance().getValue("ve_camera_ai_augmentation", 0));
            bundle.putBoolean("device_support_multicamera_zoom", VEConfigCenter.getInstance().getValue("ve_support_camera_multicam_zoom", false).booleanValue());
            bundle.putInt("support_video_sizes", LJJIIZ());
            C1767280vyt c1767280vyt = this.k;
            TECameraSettings tECameraSettings = c1767280vyt.LIZ;
            if (tECameraSettings != null) {
                int i6 = tECameraSettings.b;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("updateAllCameraFeatures with camera type: ");
                sb3.append(i6);
                C1766350vxO.LIZLLL("TECameraCapture", StringBuilderCache.release(sb3));
                Bundle bundle2 = new Bundle();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(c1767280vyt.LIZ.b);
                sb4.append("_");
                sb4.append(c1767280vyt.LIZ.d);
                String strRelease = StringBuilderCache.release(sb4);
                if (2 == i6) {
                    i3 = 0;
                    bundle2.putBoolean("device_support_multicamera_zoom", false);
                } else {
                    i3 = 0;
                }
                bundle2.putInt("device_support_wide_angle_mode", i3);
                TECameraServer tECameraServer = TECameraServer.INSTANCE;
                tECameraServer.queryFeatures(strRelease, bundle2);
                int i7 = bundle2.getInt("device_support_wide_angle_mode");
                int i8 = bundle.getInt("device_support_wide_angle_mode");
                if (i7 > 0 && i8 > 0) {
                    i4 = 1;
                } else {
                    i4 = 0;
                }
                bundle.putInt("device_support_wide_angle_mode", i4);
                if (2 == i6) {
                    boolean z2 = bundle2.getBoolean("device_support_multicamera_zoom");
                    boolean z3 = bundle.getBoolean("device_support_multicamera_zoom");
                    if (z2 && z3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    bundle.putBoolean("device_support_multicamera_zoom", z);
                }
                List<TEFrameSizei> supportedPreviewSizes = tECameraServer.getSupportedPreviewSizes(c1767280vyt);
                List<TEFrameSizei> supportedPictureSizes = tECameraServer.getSupportedPictureSizes(c1767280vyt);
                if (supportedPreviewSizes != null) {
                    bundle.putParcelableArrayList("support_preview_sizes", (ArrayList) supportedPreviewSizes);
                }
                if (supportedPictureSizes != null) {
                    bundle.putParcelableArrayList("support_picture_sizes", (ArrayList) supportedPictureSizes);
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("updateAllCameraFeatures, feature bundle = ");
                sb5.append(bundle);
                C1766350vxO.LIZLLL("TECameraCapture", StringBuilderCache.release(sb5));
                Map<String, Bundle> map = c1767280vyt.LJ;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(c1767280vyt.LIZ.b);
                sb6.append("_");
                sb6.append(c1767280vyt.LIZ.d);
                if (((HashMap) map).containsKey(StringBuilderCache.release(sb6))) {
                    Map<String, Bundle> map2 = c1767280vyt.LJ;
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append(c1767280vyt.LIZ.b);
                    sb7.append("_");
                    sb7.append(c1767280vyt.LIZ.d);
                    Bundle bundle3 = (Bundle) ((HashMap) map2).get(StringBuilderCache.release(sb7));
                    if (bundle3 != null) {
                        bundle3.putAll(bundle);
                    }
                } else {
                    Map<String, Bundle> map3 = c1767280vyt.LJ;
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append(c1767280vyt.LIZ.b);
                    sb8.append("_");
                    sb8.append(c1767280vyt.LIZ.d);
                    ((HashMap) map3).put(StringBuilderCache.release(sb8), bundle);
                }
            }
            if (!VEConfigCenter.getInstance().getValueIgnoreByteBench("veabtest_delay_report_camera_capacity", false).booleanValue()) {
                LJJIII();
            }
        }
        if (vECameraStateExtListener != null) {
            if (i != 6) {
                i5 = i;
            } else {
                i5 = 6;
            }
            vECameraStateExtListener.onInfo(i5, i2, str);
        }
        if (i != 0) {
            if (i == 50) {
                if (str != null && (strArrSplit = str.split("x")) != null && strArrSplit.length == 2) {
                    TEFrameSizei tEFrameSizei = new TEFrameSizei(Integer.valueOf(strArrSplit[0]).intValue(), Integer.valueOf(strArrSplit[1]).intValue());
                    C1764030vte c1764030vte = this.f14107m;
                    if (c1764030vte != null && (interfaceC1764050vtg = c1764030vte.LIZJ) != null) {
                        interfaceC1764050vtg.LJII(tEFrameSizei);
                    }
                    this.f = new VESize(tEFrameSizei.b, tEFrameSizei.a);
                }
            } else if (i == 6) {
                if (i2 == 2) {
                    System.currentTimeMillis();
                }
            } else if (i == 51) {
                LJJIIZI();
            }
        }
        if (i != 3) {
            if (i != 108) {
                if (i != 126) {
                    if (i != 127) {
                        switch (i) {
                            case 104:
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                this.p = jCurrentTimeMillis;
                                C1765520vw3.onEvent("vesdk_event_will_change_flash_mode", LJIL(jCurrentTimeMillis, Integer.valueOf(i2)), "behavior");
                                break;
                            case 105:
                                JSONObject jSONObjectLJIJJLI = LJIJJLI(this.p, System.currentTimeMillis(), Integer.valueOf(i2));
                                if (VEConfigCenter.getInstance().getValue("ve_enable_report_business", false).booleanValue()) {
                                    C1765520vw3.onEvent("vesdk_event_did_change_flash_mode", jSONObjectLJIJJLI, "behavior", false, true);
                                    break;
                                } else {
                                    C1765520vw3.onEvent("vesdk_event_did_change_flash_mode", jSONObjectLJIJJLI, "behavior");
                                    break;
                                }
                            case 106:
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                this.n = jCurrentTimeMillis2;
                                C1765520vw3.onEvent("vesdk_event_will_start_camera", LJIL(jCurrentTimeMillis2, Integer.valueOf(i2)), "behavior");
                                break;
                            default:
                                switch (i) {
                                    case 112:
                                        LJJIJIL("vesdk_event_camera_wide_angle");
                                        break;
                                    case 113:
                                        LJJIJIL("vesdk_event_camera_stablization");
                                        break;
                                    case 114:
                                        LJJIJIL("vesdk_event_camera_zoom");
                                        break;
                                    case 115:
                                        LJJIJIL("vesdk_event_camera_exposure_compensation");
                                        break;
                                }
                        }
                    } else {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("HDRProfiles", str);
                            jSONObject.put("ret", i2);
                            StringBuilder sb9 = StringBuilderCache.get();
                            sb9.append("HDRProfiles is ");
                            sb9.append(str);
                            C1765120vvP.LJI("VECameraCapture", StringBuilderCache.release(sb9));
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.ve.vec", "oi", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        C1765520vw3.onEvent("vesdk_event_camera_hdr_profiles", jSONObject, "performance", false, true);
                    }
                } else {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("isSupportHDR10Bit", i2);
                        StringBuilder sb10 = StringBuilderCache.get();
                        sb10.append("isSupportHDR10Bit is ");
                        sb10.append(i2);
                        C1765120vvP.LJI("VECameraCapture", StringBuilderCache.release(sb10));
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.ve.vec", "oi", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                    C1765520vw3.onEvent("vesdk_event_camera_hdr10bit", jSONObject2, "performance", false, true);
                }
            } else {
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                this.o = jCurrentTimeMillis3;
                C1765520vw3.onEvent("vesdk_event_will_stop_camera", LJIL(jCurrentTimeMillis3, Integer.valueOf(i2)), "behavior");
            }
        } else if (!C1763970vtY.LIZJ) {
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("duration", i2);
            } catch (JSONException e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.ve.vec", "oi", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            }
            C1765520vw3.onEvent("vesdk_event_recorder_first_frame_capture", jSONObject3, "performance");
        }
        C1768290w0W.LIZIZ();
    }

    @Override // X.InterfaceC1768100w0D
    public final void onInfoForTrack(int i, int i2, String str, long j) throws JSONException {
        if (i != 107) {
            if (i == 109) {
                JSONObject jSONObjectLJIJJLI = LJIJJLI(this.o, j, Integer.valueOf(i2));
                if (VEConfigCenter.getInstance().getValue("ve_enable_report_business", false).booleanValue()) {
                    C1765520vw3.onEvent("vesdk_event_did_stop_camera", jSONObjectLJIJJLI, "behavior", false, true);
                } else {
                    C1765520vw3.onEvent("vesdk_event_did_stop_camera", jSONObjectLJIJJLI, "behavior");
                }
            }
        } else {
            JSONObject jSONObjectLJIJJLI2 = LJIJJLI(this.n, j, Integer.valueOf(i2));
            if (VEConfigCenter.getInstance().getValue("ve_enable_report_business", false).booleanValue()) {
                C1765520vw3.onEvent("vesdk_event_did_start_camera", jSONObjectLJIJJLI2, "behavior", false, true);
            } else {
                C1765520vw3.onEvent("vesdk_event_did_start_camera", jSONObjectLJIJJLI2, "behavior");
            }
        }
        VEListener.VECameraStateExtListener vECameraStateExtListener = this.h;
        if (vECameraStateExtListener != null) {
            vECameraStateExtListener.onInfoForTrack(i, i2, str, j);
        }
    }

    @Override // X.InterfaceC1768770w1I
    public final void onZoomSupport(int i, boolean z, boolean z2, float f, List<Integer> list) {
        VERecorder.VECameraZoomListener vECameraZoomListener = this.g;
        if (vECameraZoomListener != null) {
            vECameraZoomListener.onZoomSupport(i, z, z2, f, list);
        }
    }
}
