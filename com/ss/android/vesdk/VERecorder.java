package com.ss.android.vesdk;

import X.AbstractC1757240vih;
import X.C1761480vpX;
import X.C1761490vpY;
import X.C1761750vpy;
import X.C1763920vtT;
import X.C1763970vtY;
import X.C1765120vvP;
import X.C1765520vw3;
import X.C1766350vxO;
import X.C1768290w0W;
import X.InterfaceC1756310vhC;
import X.InterfaceC1756330vhE;
import X.InterfaceC1756390vhK;
import X.InterfaceC1761720vpv;
import X.InterfaceC1761730vpw;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.common.TEDefine$TEPublicFilter;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.vesdk.VEConfigCenter;
import com.ss.android.vesdk.VEFileUtils;
import com.ss.android.vesdk.VEGetFrameSettings;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.VEPreviewSettings;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.VEShotScreenSettings;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.algorithm.VEBachAlgorithmParam;
import com.ss.android.vesdk.camera.ICameraCapture;
import com.ss.android.vesdk.camera.ICameraPreview;
import com.ss.android.vesdk.constants.VEClipType;
import com.ss.android.vesdk.effect.IEffect;
import com.ss.android.vesdk.lens.VEAdaptiveSharpenParams;
import com.ss.android.vesdk.lens.VEBaseRecorderLensParams;
import com.ss.android.vesdk.lens.VETaintSceneDetectParams;
import com.ss.android.vesdk.runtime.VERuntime;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class VERecorder {
    public AbstractC1757240vih LIZ;
    public final TERecorder LIZIZ;
    public final VERuntime LIZJ;
    public InterfaceC1761720vpv LIZLLL;

    public interface IBitmapShotScreenCallback {
        void LIZ(int i, Bitmap bitmap);
    }

    public interface IVEFrameShotScreenCallback {
        void onShotScreen(VEFrame vEFrame, int i);
    }

    public interface OnFrameAvailableListenerExt {

        public static class Config {
            public VEFrame.ETEPixelFormat LIZ = VEFrame.ETEPixelFormat.TEPixFmt_OpenGL_RGBA8;
            public ReqFrameStage LIZIZ = ReqFrameStage.REQUEST_FRAME_STAGE_SOURCE;

            public enum ReqFrameStage {
                REQUEST_FRAME_STAGE_SOURCE,
                REQUEST_FRAME_STAGE_RENDERED
            }
        }

        void OnFrameAvailable(VEFrame vEFrame);

        Config config();
    }

    public interface VECameraZoomListener {
        boolean enableSmooth();

        void onChange(int i, float f, boolean z);

        void onZoomSupport(int i, boolean z, boolean z2, float f, List<Integer> list);
    }

    public enum VEMirrorMode {
        NO_MIRROR,
        X_MIRROR,
        Y_MIRROR
    }

    public interface VERecorderLensCallback {
        void onError(int i, int i2, String str);

        void onInfo(int i, int i2, int i3, String str);

        void onSuccess(int i, float f, int i2);
    }

    public final IEffect LIZLLL() {
        return this.LIZIZ.LIZ;
    }

    public final VEVideoEncodeSettings LJI() {
        return this.LIZIZ.getVideoEncodeSettings();
    }

    public void stopPreview() {
        this.LIZIZ.stopPreview(false);
    }

    public void onDestroy() {
        C1765120vvP.LJIIIIZZ("VERecorder", "onDestroy...");
        TERecorder tERecorder = this.LIZIZ;
        if (tERecorder != null) {
            tERecorder.onDestroy();
        }
        AbstractC1757240vih abstractC1757240vih = this.LIZ;
        if (abstractC1757240vih != null) {
            List<String> list = abstractC1757240vih.LIZJ;
            if (list != null) {
                ((ArrayList) list).clear();
                abstractC1757240vih.LIZJ = null;
            }
            List<String> list2 = abstractC1757240vih.LIZLLL;
            if (list2 != null) {
                ((ArrayList) list2).clear();
                abstractC1757240vih.LIZLLL = null;
            }
        }
    }

    public final void LIZJ(boolean z) {
        this.LIZIZ.enableEffect(z);
    }

    public final void LJIIIZ(int i) {
        this.LIZIZ.setComposerMode(i, 0);
    }

    public final void LJIIJJI(VEMulticamMode vEMulticamMode) {
        this.LIZIZ.setMultiCamMode(vEMulticamMode);
    }

    public final void LJIILIIL(ICameraPreview iCameraPreview) {
        this.LIZIZ.startCameraPreview(iCameraPreview, true);
    }

    public void changeSurface(Surface surface) {
        this.LIZIZ.changeSurface(surface);
    }

    public void setCommonCallback(VECommonCallback vECommonCallback) {
        this.LIZIZ.setCommonCallback(vECommonCallback);
    }

    public void stopPreviewAsync(VEListener.VECallListener vECallListener) {
        this.LIZIZ.stopPreviewAsync(vECallListener);
    }

    public final void LJIILLIIL(VEListener.VECallListener vECallListener) {
        C1761490vpY c1761490vpY = new C1761480vpX().LIZ;
        c1761490vpY.LIZ = false;
        this.LIZIZ.stopPrePlay(vECallListener, c1761490vpY);
    }

    public final void LJIIZILJ(final VEListener.VECallListener vECallListener) {
        this.LIZIZ.stopRecord(new VEListener.VECallListener() { // from class: X.0vgs
            @Override // com.ss.android.vesdk.VEListener.VECallListener
            public final void onDone(int i) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, i);
                    if (VEConfigCenter.getInstance().getValue("ve_enable_report_business", false).booleanValue()) {
                        C1765520vw3.onEvent("vesdk_event_recorder_record_finish", jSONObject, "business", false, true);
                    } else {
                        C1765520vw3.onEvent("vesdk_event_recorder_record_finish", jSONObject, "business");
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ve.VERecorder$3", "onDone", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                VEListener.VECallListener vECallListener2 = vECallListener;
                if (vECallListener2 != null) {
                    vECallListener2.onDone(i);
                }
            }
        });
    }

    public final void LJ(final VEGetFrameSettings vEGetFrameSettings) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final InterfaceC1756390vhK interfaceC1756390vhK = vEGetFrameSettings.LJII;
        if (interfaceC1756390vhK != null) {
            vEGetFrameSettings.LJII = new InterfaceC1756390vhK() { // from class: X.0vhI
                @Override // X.InterfaceC1756390vhK
                public final void LIZ(VEFrame vEFrame, int i) throws JSONException {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        VESize vESize = vEGetFrameSettings.LIZIZ;
                        if (vESize != null) {
                            jSONObject.put("width", vESize.width);
                            jSONObject.put("height", vEGetFrameSettings.LIZIZ.height);
                        }
                        if (vEGetFrameSettings.LIZ.equals(VEGetFrameSettings.VEGetFrameType.NORMAL_GET_FRAME_MODE) || vEGetFrameSettings.LIZ.equals(VEGetFrameSettings.VEGetFrameType.HD_GET_FRAME_MODE)) {
                            jSONObject.put("is_effect", vEGetFrameSettings.LJ.equals(VEGetFrameSettings.VEGetFrameEffectType.NO_EFFECT));
                            jSONObject.put("duration", System.currentTimeMillis() - jCurrentTimeMillis);
                        }
                        jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, i);
                        C1765520vw3.onEvent("vesdk_event_recorder_shot_screen", jSONObject, "business");
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ve.VERecorder$22", "ores", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    interfaceC1756390vhK.LIZ(vEFrame, i);
                }

                @Override // X.InterfaceC1756390vhK
                public final void onResult(int[] iArr, int i, int i2) {
                    HashMap<String, String> map = new HashMap<>();
                    map.put("capture_mode", String.valueOf(vEGetFrameSettings.LIZ.ordinal()));
                    map.put("enable_effect", String.valueOf(vEGetFrameSettings.LJ.ordinal()));
                    map.put("camera_photo_size", vEGetFrameSettings.LIZIZ.toString());
                    map.put("total_cost", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    interfaceC1756390vhK.onResult(iArr, i, i2);
                    InterfaceC1756380vhJ interfaceC1756380vhJ = vEGetFrameSettings.LJIIJ;
                    if (interfaceC1756380vhJ != null) {
                        interfaceC1756380vhJ.LIZ(map);
                    }
                }
            };
        }
        if (vEGetFrameSettings.LJIIIZ != null) {
            this.LIZIZ.getPreviewFrameWithOrigin(vEGetFrameSettings);
        } else {
            this.LIZIZ.getPreviewFrame(vEGetFrameSettings);
        }
    }

    public void shotScreen(final VEShotScreenSettings vEShotScreenSettings) {
        final IVEFrameShotScreenCallback iVEFrameShotScreenCallback;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C1763920vtT.LIZ(1L, "ve_use_camera");
        VEShotScreenSettings.Builder builder = new VEShotScreenSettings.Builder(vEShotScreenSettings);
        final InterfaceC1756310vhC interfaceC1756310vhC = vEShotScreenSettings.LJIILL;
        if (interfaceC1756310vhC != null) {
            builder.LJII(new InterfaceC1756310vhC() { // from class: X.0vh9
                @Override // X.InterfaceC1756310vhC
                public final void LIZ(int i) throws JSONException {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        String str = "vesdk_event_recorder_shot_screen";
                        VESize vESize = vEShotScreenSettings.LIZ;
                        if (vESize != null) {
                            jSONObject.put("width", vESize.width);
                            jSONObject.put("height", vEShotScreenSettings.LIZ.height);
                        }
                        jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, i);
                        if (vEShotScreenSettings.LJIIIIZZ) {
                            str = "vesdk_event_recorder_take_picture";
                        }
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        jSONObject.put("is_effect", vEShotScreenSettings.LIZJ);
                        jSONObject.put("duration", jCurrentTimeMillis2);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("VESDK_COST shotScreen0 cost=");
                        sb.append(jCurrentTimeMillis2);
                        C1765120vvP.LJI("VERecorder", StringBuilderCache.release(sb));
                        if (VEConfigCenter.getInstance().getValue("ve_enable_report_business", false).booleanValue()) {
                            C1765520vw3.onEvent(str, jSONObject, "business", false, true);
                        } else {
                            C1765520vw3.onEvent(str, jSONObject, "business");
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ve.VERecorder$10", "onShotScreen", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    HashMap<String, String> map = new HashMap<>();
                    map.put("capture_mode", String.valueOf(vEShotScreenSettings.LJIIIIZZ));
                    map.put("enable_effect", String.valueOf(vEShotScreenSettings.LIZJ));
                    map.put("camera_photo_size", vEShotScreenSettings.LIZ.toString());
                    map.put("total_cost", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    map.put("error_code", String.valueOf(i));
                    InterfaceC1756310vhC interfaceC1756310vhC2 = interfaceC1756310vhC;
                    if (interfaceC1756310vhC2 != null) {
                        interfaceC1756310vhC2.LIZ(i);
                    }
                    InterfaceC1756320vhD interfaceC1756320vhD = vEShotScreenSettings.LJIILLIIL;
                    if (interfaceC1756320vhD != null) {
                        interfaceC1756320vhD.LIZ(map);
                    }
                }
            });
        }
        final IBitmapShotScreenCallback iBitmapShotScreenCallback = vEShotScreenSettings.LJIIZILJ;
        if (iBitmapShotScreenCallback != null) {
            builder.setBitmapCallback(new IBitmapShotScreenCallback() { // from class: X.0vh8
                @Override // com.ss.android.vesdk.VERecorder.IBitmapShotScreenCallback
                public final void LIZ(int i, Bitmap bitmap) throws JSONException {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        String str = "vesdk_event_recorder_shot_screen";
                        VESize vESize = vEShotScreenSettings.LIZ;
                        if (vESize != null) {
                            jSONObject.put("width", vESize.width);
                            jSONObject.put("height", vEShotScreenSettings.LIZ.height);
                        }
                        jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, i);
                        if (vEShotScreenSettings.LJIIIIZZ) {
                            str = "vesdk_event_recorder_take_picture";
                        }
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        jSONObject.put("is_effect", vEShotScreenSettings.LIZJ);
                        jSONObject.put("duration", jCurrentTimeMillis2);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("VESDK_COST shotScreen1 cost=");
                        sb.append(jCurrentTimeMillis2);
                        C1765120vvP.LJI("VERecorder", StringBuilderCache.release(sb));
                        if (VEConfigCenter.getInstance().getValue("ve_enable_report_business", false).booleanValue()) {
                            C1765520vw3.onEvent(str, jSONObject, "business", false, true);
                        } else {
                            C1765520vw3.onEvent(str, jSONObject, "business");
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ve.VERecorder$11", "onShotScreen", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    HashMap<String, String> map = new HashMap<>();
                    map.put("capture_mode", String.valueOf(vEShotScreenSettings.LJIIIIZZ));
                    map.put("enable_effect", String.valueOf(vEShotScreenSettings.LIZJ));
                    map.put("camera_photo_size", vEShotScreenSettings.LIZ.toString());
                    map.put("total_cost", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    map.put("error_code", String.valueOf(i));
                    VERecorder.IBitmapShotScreenCallback iBitmapShotScreenCallback2 = iBitmapShotScreenCallback;
                    if (iBitmapShotScreenCallback2 != null) {
                        iBitmapShotScreenCallback2.LIZ(i, bitmap);
                    }
                    InterfaceC1756320vhD interfaceC1756320vhD = vEShotScreenSettings.LJIILLIIL;
                    if (interfaceC1756320vhD != null) {
                        interfaceC1756320vhD.LIZ(map);
                    }
                }
            });
        }
        if (interfaceC1756310vhC == null && iBitmapShotScreenCallback == null && (iVEFrameShotScreenCallback = vEShotScreenSettings.LJIJ) != null) {
            builder.LIZJ(new IVEFrameShotScreenCallback() { // from class: X.0vhA
                @Override // com.ss.android.vesdk.VERecorder.IVEFrameShotScreenCallback
                public final void onShotScreen(VEFrame vEFrame, int i) throws JSONException {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        String str = "vesdk_event_recorder_shot_screen";
                        VESize vESize = vEShotScreenSettings.LIZ;
                        if (vESize != null) {
                            jSONObject.put("width", vESize.width);
                            jSONObject.put("height", vEShotScreenSettings.LIZ.height);
                        }
                        jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, i);
                        if (vEShotScreenSettings.LJIIIIZZ) {
                            str = "vesdk_event_recorder_take_picture";
                        }
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        jSONObject.put("is_effect", vEShotScreenSettings.LIZJ);
                        jSONObject.put("duration", jCurrentTimeMillis2);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("VESDK_COST shotScreen2 cost=");
                        sb.append(jCurrentTimeMillis2);
                        C1765120vvP.LJI("VERecorder", StringBuilderCache.release(sb));
                        if (VEConfigCenter.getInstance().getValue("ve_enable_report_business", false).booleanValue()) {
                            C1765520vw3.onEvent(str, jSONObject, "business", false, true);
                        } else {
                            C1765520vw3.onEvent(str, jSONObject, "business");
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ve.VERecorder$12", "onShotScreen", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    HashMap<String, String> map = new HashMap<>();
                    map.put("capture_mode", String.valueOf(vEShotScreenSettings.LJIIIIZZ));
                    map.put("enable_effect", String.valueOf(vEShotScreenSettings.LIZJ));
                    map.put("camera_photo_size", vEShotScreenSettings.LIZ.toString());
                    map.put("total_cost", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    map.put("error_code", String.valueOf(i));
                    VERecorder.IVEFrameShotScreenCallback iVEFrameShotScreenCallback2 = iVEFrameShotScreenCallback;
                    if (iVEFrameShotScreenCallback2 != null) {
                        iVEFrameShotScreenCallback2.onShotScreen(vEFrame, i);
                    }
                    InterfaceC1756320vhD interfaceC1756320vhD = vEShotScreenSettings.LJIILLIIL;
                    if (interfaceC1756320vhD != null) {
                        interfaceC1756320vhD.LIZ(map);
                    }
                }
            });
        }
        this.LIZIZ.shotScreen(vEShotScreenSettings);
    }

    public final TERecorder LJFF(final Context context) {
        final AbstractC1757240vih abstractC1757240vih = this.LIZ;
        VEConfigCenter.ValuePkt value = VEConfigCenter.getInstance().getValue("ve_use_titan_recorder_engine");
        if (value != null && value.getValue() != null && (value.getValue() instanceof Boolean) && ((Boolean) value.getValue()).booleanValue()) {
            C1765120vvP.LJI("TERecordFactory", "create TERecorder because of KEY_USE_TITAN_RECORDER_ENGINE");
            C1763970vtY.LJFF(0, 1L, "te_record_instance_type");
            VERuntime.getInstance().enableRefactorRecorder(true);
            return new TERecorder(context, abstractC1757240vih);
        }
        if (VERuntime.getInstance().isEnableRefactorRecorder()) {
            C1763970vtY.LJFF(0, 1L, "te_record_instance_type");
            C1765120vvP.LJI("TERecordFactory", "create TERecorder because of isEnableRefactorRecorder, use pub recorder");
            return new TERecorder(context, abstractC1757240vih) { // from class: X.0vps
                public boolean LJLLLLLL;
                public final Map<Integer, Pair<AbstractC1761770vq0, Integer>> LJLZ = new HashMap();

                @Override // com.ss.android.vesdk.TERecorder
                public final void LJ(float f) {
                    if (this.LJ.LJIIZILJ && this.LJIIIIZZ.isEnableRenderLayer()) {
                        C1761710vpu c1761710vpu = new C1761710vpu();
                        c1761710vpu.LIZIZ = f;
                        C1766810vy8 c1766810vy8 = new C1761470vpW().LIZ;
                        c1766810vy8.LJ = "effect_clip_id_mic_speed";
                        c1766810vy8.LIZIZ = VEClipType.Effect;
                        c1766810vy8.LIZJ = 0L;
                        c1766810vy8.LIZLLL = -1L;
                        c1766810vy8.LJFF = c1761710vpu;
                        if (!this.LJLLLLLL) {
                            getRecorderModelControl().LJJJLIIL(c1766810vy8, "clip_mic", -1L);
                            this.LJLLLLLL = true;
                            return;
                        } else {
                            getRecorderModelControl().LJJLIIIJLLLLLLLZ(c1766810vy8);
                            return;
                        }
                    }
                    super.LJ(f);
                }

                @Override // com.ss.android.vesdk.TERecorder, X.AbstractC1762040vqR
                public final int setMaleMakeupState(boolean z) throws JSONException {
                    C1761700vpt c1761700vpt;
                    int iIntValue;
                    if (this.LJIIIIZZ.isEnablePassEffectWhenNoEffectFilter()) {
                        return 0;
                    }
                    VEPreviewSettings vEPreviewSettings = this.LJIIIIZZ;
                    if (vEPreviewSettings != null && vEPreviewSettings.isEnableRenderLayer()) {
                        Map<Integer, Pair<AbstractC1761770vq0, Integer>> map = this.LJLZ;
                        TEDefine$TEPublicFilter tEDefine$TEPublicFilter = TEDefine$TEPublicFilter.Makeup;
                        Pair pair = (Pair) ((HashMap) map).get(Integer.valueOf(tEDefine$TEPublicFilter.ordinal()));
                        if (pair != null) {
                            c1761700vpt = (C1761700vpt) pair.first;
                            iIntValue = ((Integer) pair.second).intValue();
                        } else {
                            c1761700vpt = new C1761700vpt();
                            iIntValue = -1;
                        }
                        c1761700vpt.LJ = z;
                        C1766810vy8 c1766810vy8 = new C1761470vpW().LIZ;
                        c1766810vy8.LJ = "effect_clip_id_makeup";
                        c1766810vy8.LIZIZ = VEClipType.Effect;
                        c1766810vy8.LJFF = c1761700vpt;
                        c1766810vy8.LIZJ = 0L;
                        c1766810vy8.LIZLLL = -1L;
                        if (iIntValue >= 0) {
                            getRecorderModelControl().LJJLIIIJLLLLLLLZ(c1766810vy8);
                        } else {
                            getRecorderModelControl().LJJJLIIL(c1766810vy8, "clip_camera", -1L);
                        }
                        if (pair == null) {
                            pair = new Pair(c1761700vpt, Integer.valueOf(iIntValue));
                        }
                        ((HashMap) this.LJLZ).put(Integer.valueOf(tEDefine$TEPublicFilter.ordinal()), pair);
                        return 0;
                    }
                    super.setMaleMakeupState(z);
                    return 0;
                }

                @Override // com.ss.android.vesdk.TERecorder, X.AbstractC1762040vqR
                public final int setFaceMakeUp(String str, float f, float f2) throws JSONException {
                    C1761700vpt c1761700vpt;
                    int iIntValue;
                    VEPreviewSettings vEPreviewSettings = this.LJIIIIZZ;
                    if (vEPreviewSettings != null && vEPreviewSettings.isEnableRenderLayer()) {
                        Map<Integer, Pair<AbstractC1761770vq0, Integer>> map = this.LJLZ;
                        TEDefine$TEPublicFilter tEDefine$TEPublicFilter = TEDefine$TEPublicFilter.Makeup;
                        Pair pair = (Pair) ((HashMap) map).get(Integer.valueOf(tEDefine$TEPublicFilter.ordinal()));
                        if (pair != null) {
                            c1761700vpt = (C1761700vpt) pair.first;
                            iIntValue = ((Integer) pair.second).intValue();
                        } else {
                            c1761700vpt = new C1761700vpt();
                            iIntValue = -1;
                        }
                        if (str == null) {
                            str = "";
                        }
                        c1761700vpt.LIZIZ = str;
                        c1761700vpt.LIZJ = f;
                        c1761700vpt.LIZLLL = f2;
                        C1766810vy8 c1766810vy8 = new C1761470vpW().LIZ;
                        c1766810vy8.LJ = "effect_clip_id_makeup";
                        c1766810vy8.LIZIZ = VEClipType.Effect;
                        c1766810vy8.LJFF = c1761700vpt;
                        c1766810vy8.LIZJ = 0L;
                        c1766810vy8.LIZLLL = -1L;
                        if (iIntValue >= 0) {
                            getRecorderModelControl().LJJLIIIJLLLLLLLZ(c1766810vy8);
                        } else {
                            getRecorderModelControl().LJJJLIIL(c1766810vy8, "clip_camera", -1L);
                        }
                        if (pair == null) {
                            pair = new Pair(c1761700vpt, Integer.valueOf(iIntValue));
                        }
                        ((HashMap) this.LJLZ).put(Integer.valueOf(tEDefine$TEPublicFilter.ordinal()), pair);
                        return 0;
                    }
                    super.setFaceMakeUp(str, f, f2);
                    return 0;
                }
            };
        }
        return null;
    }

    public final void LJIILJJIL(ICameraPreview iCameraPreview, boolean z) {
        this.LIZIZ.startCameraPreview(iCameraPreview, z);
    }

    public void enableBachScan(boolean z, VEBachAlgorithmParam vEBachAlgorithmParam) {
        this.LIZIZ.enableBachScan(z, vEBachAlgorithmParam);
    }

    public void startPreviewAsync(Surface surface, final VEListener.VECallListener vECallListener) {
        this.LIZIZ.startPreviewAsync(surface, new VEListener.VECallListener() { // from class: X.0vgr
            @Override // com.ss.android.vesdk.VEListener.VECallListener
            public final void onDone(int i) throws JSONException {
                VEListener.VECallListener vECallListener2 = vECallListener;
                if (vECallListener2 != null) {
                    vECallListener2.onDone(i);
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, i);
                    C1765520vw3.onEvent("vesdk_event_recorder_start_preview_async", jSONObject, "business");
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ve.VERecorder$17", "onDone", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        });
    }

    public VERecorder(AbstractC1757240vih abstractC1757240vih, Context context) {
        this.LIZ = abstractC1757240vih;
        this.LIZJ = VERuntime.getInstance();
        this.LIZIZ = LJFF(context);
    }

    public VERecorder(final String str, Context context) {
        if (!TextUtils.isEmpty(str)) {
            this.LIZ = new AbstractC1757240vih(str) { // from class: X.0vii
                @Override // X.AbstractC1757240vih
                public final String LJ() {
                    if (TextUtils.isEmpty(this.LIZIZ)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.LIZ);
                        sb.append(File.separator);
                        sb.append("segments");
                        this.LIZIZ = StringBuilderCache.release(sb);
                    }
                    return this.LIZIZ;
                }
            };
            this.LIZJ = VERuntime.getInstance();
            this.LIZIZ = LJFF(context);
            return;
        }
        throw new VEException(-100, "workSpace is null");
    }

    public final int LJIILL(String str, float f) {
        C1765120vvP.LJI("VERecorder", "startRecord in mp4 mode...");
        int iStartRecord = this.LIZIZ.startRecord(str, f);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("rate", f);
            jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, iStartRecord);
            if (VEConfigCenter.getInstance().getValue("ve_enable_report_business", false).booleanValue()) {
                C1765520vw3.onEvent("vesdk_event_recorder_start_record_async", jSONObject, "business", false, true);
                return iStartRecord;
            }
            C1765520vw3.onEvent("vesdk_event_recorder_start_record_async", jSONObject, "business");
            return iStartRecord;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VERecorder", "strec", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return iStartRecord;
        }
    }

    public void setLensParams(VEBaseRecorderLensParams vEBaseRecorderLensParams, final VERecorderLensCallback vERecorderLensCallback) {
        int i = vEBaseRecorderLensParams.algorithmFlag;
        if (i != 15) {
            if (i != 21) {
                if (i != 24) {
                    if (i != 27) {
                        if (i != 28) {
                            this.LIZIZ.setLensParams(vEBaseRecorderLensParams, vERecorderLensCallback);
                            return;
                        } else {
                            this.LIZIZ.setLensParams(vEBaseRecorderLensParams, vERecorderLensCallback);
                            return;
                        }
                    }
                } else {
                    VEAdaptiveSharpenParams vEAdaptiveSharpenParams = (VEAdaptiveSharpenParams) vEBaseRecorderLensParams;
                    VEConfigCenter.ValuePkt value = VEConfigCenter.getInstance().getValue("ve_asf_amount");
                    if (value != null && value.getValue() != null && (value.getValue() instanceof Float)) {
                        vEAdaptiveSharpenParams.amount = ((Float) value.getValue()).floatValue();
                    }
                    VEConfigCenter.ValuePkt value2 = VEConfigCenter.getInstance().getValue("ve_asf_over_ratio");
                    if (value2 != null && value2.getValue() != null && (value2.getValue() instanceof Float)) {
                        vEAdaptiveSharpenParams.overRatio = ((Float) value2.getValue()).floatValue();
                    }
                    VEConfigCenter.ValuePkt value3 = VEConfigCenter.getInstance().getValue("ve_asf_gpu_power_level");
                    if (value3 != null && value3.getValue() != null && (value3.getValue() instanceof Integer)) {
                        vEAdaptiveSharpenParams.powerLevelPara = ((Integer) value3.getValue()).intValue();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("powerLevelPara: ");
                        sb.append(value3.getValue());
                        C1765120vvP.LJI("VERecorder", StringBuilderCache.release(sb));
                    }
                    VEConfigCenter.ValuePkt value4 = VEConfigCenter.getInstance().getValue("ve_asf_init_delay_frame_cnt");
                    if (value4 != null && value4.getValue() != null && (value4.getValue() instanceof Integer)) {
                        vEAdaptiveSharpenParams.initDelayFrameCnt = ((Integer) value4.getValue()).intValue();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("initDelayFrameCnt: ");
                        sb2.append(value4.getValue());
                        C1765120vvP.LJI("VERecorder", StringBuilderCache.release(sb2));
                    }
                    VEConfigCenter.ValuePkt value5 = VEConfigCenter.getInstance().getValue("ve_asf_process_delay_frame_cnt");
                    if (value5 != null && value5.getValue() != null && (value5.getValue() instanceof Integer)) {
                        vEAdaptiveSharpenParams.processDelayFrameCnt = ((Integer) value5.getValue()).intValue();
                    }
                    this.LIZIZ.setLensParams(vEBaseRecorderLensParams, vERecorderLensCallback);
                    return;
                }
            } else {
                final VETaintSceneDetectParams vETaintSceneDetectParams = (VETaintSceneDetectParams) vEBaseRecorderLensParams;
                InterfaceC1761720vpv interfaceC1761720vpv = this.LIZLLL;
                if (interfaceC1761720vpv == null) {
                    return;
                }
                ((C1761750vpy) interfaceC1761720vpv).LIZ(new InterfaceC1761730vpw() { // from class: X.0vpe
                    @Override // X.InterfaceC1761730vpw
                    public final void onError() {
                        C1765120vvP.LIZJ("VERecorder", "get model path failure!");
                    }

                    @Override // X.InterfaceC1761730vpw
                    public final void onSuccess(String str) {
                        VETaintSceneDetectParams vETaintSceneDetectParams2 = vETaintSceneDetectParams;
                        vETaintSceneDetectParams2.modelPath = str;
                        this.LIZJ.LIZIZ.setLensParams(vETaintSceneDetectParams2, vERecorderLensCallback);
                    }
                });
                return;
            }
        }
        this.LIZIZ.setLensParams(vEBaseRecorderLensParams, vERecorderLensCallback);
    }

    public final void LIZ(Surface surface, int i, int i2) {
        this.LIZIZ.changeSurface(surface, i, i2);
    }

    public final int LJIJ(String str, String str2, float f) {
        int iUpdateComposerNode = this.LIZIZ.updateComposerNode(str, str2, f);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
            jSONObject.put("nodeTag", str2);
            jSONObject.put("nodeValue", String.valueOf(f));
            jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, String.valueOf(iUpdateComposerNode));
            C1765520vw3.onEvent("vesdk_event_recorder_composer", jSONObject, "business", false, true);
            return iUpdateComposerNode;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VERecorder", "updateComposerNode", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return iUpdateComposerNode;
        }
    }

    public final void LIZIZ(String str, String str2, final InterfaceC1756330vhE interfaceC1756330vhE) {
        try {
            this.LIZ.LIZIZ();
            this.LIZ.LIZ();
            final String strLIZLLL = this.LIZ.LIZLLL();
            final String strLIZJ = this.LIZ.LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZLLL);
            sb.append(".tmp");
            final String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strLIZJ);
            sb2.append(".tmp");
            final String strRelease2 = StringBuilderCache.release(sb2);
            VEFileUtils.deleteFile(strRelease);
            VEFileUtils.deleteFile(strRelease2);
            VEFileUtils.renameFile(strLIZLLL, strRelease);
            VEFileUtils.renameFile(strLIZJ, strRelease2);
            if (this.LIZIZ.getCurRecordMode() != VERecordMode.DUET) {
                this.LIZIZ.getCurRecordMode();
            }
            this.LIZIZ.concatAsync(strLIZLLL, strLIZJ, 0, str, str2, new VEListener.VECallListener() { // from class: X.0vhe
                @Override // com.ss.android.vesdk.VEListener.VECallListener
                public final void onDone(int i) {
                    if (!VEFileUtils.exists(strLIZLLL) && VEFileUtils.exists(strRelease)) {
                        VEFileUtils.renameFile(strRelease, strLIZLLL);
                        if (!VEFileUtils.exists(strLIZJ) && VEFileUtils.exists(strRelease2)) {
                            VEFileUtils.renameFile(strRelease2, strLIZJ);
                        }
                        C1766350vxO.LIZLLL("VERecorder", "Concat failed. Restore concat file.");
                    }
                    InterfaceC1756330vhE interfaceC1756330vhE2 = interfaceC1756330vhE;
                    if (interfaceC1756330vhE2 != null) {
                        interfaceC1756330vhE2.LIZ(i, strLIZLLL, strLIZJ);
                    }
                }
            }, -1);
        } catch (VEException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VERecorder", "concatAsync", "com/ss/android/vesdk/VEException", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("No need to concat because: ");
            sb3.append(e.getMsgDes());
            C1766350vxO.LIZIZ("VERecorder", StringBuilderCache.release(sb3));
            interfaceC1756330vhE.LIZ(-108, "", "");
        }
    }

    public final void LJIIJ(String[] strArr, int i, String[] strArr2) {
        String string;
        VEEffectParams vEEffectParams = new VEEffectParams();
        vEEffectParams.TYPE = VEEffectParams.EFFECT_TYPE_SET_COMPOSER_WITH_TAG;
        vEEffectParams.intValueOne = i;
        vEEffectParams.stringArrayOne = new ArrayList<>(Arrays.asList(strArr));
        vEEffectParams.stringArrayTwo = new ArrayList<>(Arrays.asList(strArr2));
        C1765120vvP.LJIIIIZZ("VERecorder", "setComposerNodesWithTag...");
        if (vEEffectParams.stringArrayOne.size() == i && vEEffectParams.stringArrayTwo.size() == i) {
            int vEEffectParams2 = this.LIZIZ.setVEEffectParams(vEEffectParams);
            try {
                JSONObject jSONObject = new JSONObject();
                String string2 = null;
                if (strArr != null) {
                    string = Arrays.toString(strArr);
                } else {
                    string = null;
                }
                jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, string);
                if (strArr2 != null) {
                    string2 = Arrays.toString(strArr2);
                }
                jSONObject.put("nodeTag", string2);
                jSONObject.put("nodeValue", String.valueOf(i));
                jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, String.valueOf(vEEffectParams2));
                C1765520vw3.onEvent("vesdk_event_recorder_composer", jSONObject, "business", false, true);
                return;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ve.VERecorder", "setComposerNodesWithTag", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Nodes size=");
        sb.append(vEEffectParams.stringArrayOne.size());
        sb.append(", tags size=");
        sb.append(vEEffectParams.stringArrayTwo.size());
        sb.append(", but nodeNum=");
        sb.append(i);
        C1765120vvP.LIZJ("VERecorder", StringBuilderCache.release(sb));
    }

    public int init(ICameraCapture iCameraCapture, VEVideoEncodeSettings vEVideoEncodeSettings, VEAudioEncodeSettings vEAudioEncodeSettings, VEPreviewSettings vEPreviewSettings) {
        return LJII(iCameraCapture, vEVideoEncodeSettings, vEAudioEncodeSettings, vEPreviewSettings, false);
    }

    public final void LJIIIIZZ(String[] strArr, int i, String[] strArr2, int i2, String[] strArr3) {
        VEEffectParams vEEffectParams = new VEEffectParams();
        vEEffectParams.TYPE = VEEffectParams.EFFECT_TYPE_REPLACE_COMPOSER_WITH_TAG;
        vEEffectParams.intValueOne = i;
        vEEffectParams.intValueTwo = i2;
        vEEffectParams.stringArrayOne = new ArrayList<>(Arrays.asList(strArr));
        vEEffectParams.stringArrayTwo = new ArrayList<>(Arrays.asList(strArr2));
        vEEffectParams.stringArrayThree = new ArrayList<>(Arrays.asList(strArr3));
        C1765120vvP.LJIIIIZZ("VERecorder", "replaceComposerNodes...");
        this.LIZIZ.setVEEffectParams(vEEffectParams);
    }

    public final int LJII(ICameraCapture iCameraCapture, VEVideoEncodeSettings vEVideoEncodeSettings, VEAudioEncodeSettings vEAudioEncodeSettings, VEPreviewSettings vEPreviewSettings, boolean z) {
        C1768290w0W.LIZ("VECamera-VERecorder-init");
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = -1;
        try {
            try {
                try {
                    int iInit = this.LIZIZ.init(iCameraCapture, vEVideoEncodeSettings, vEAudioEncodeSettings, vEPreviewSettings, this.LIZ.LJ(), this.LIZJ.getEnv().LIZ(), z);
                    try {
                        if (!C1763970vtY.LIZJ) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("duration", System.currentTimeMillis() - jCurrentTimeMillis);
                            C1765520vw3.onEvent("vesdk_event_recorder_init", jSONObject, "performance");
                        }
                        return iInit;
                    } catch (JSONException e) {
                        e = e;
                        i = iInit;
                        CatcherTrace.reportThrowable(e, "c.s.a.ve.VERecorder", "in", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return i;
                    }
                } finally {
                    C1768290w0W.LIZIZ();
                }
            } catch (JSONException e2) {
                e = e2;
            }
        } catch (NullPointerException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.ve.VERecorder", "in", "java/lang/NullPointerException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init failed: VESDK need to be init: ");
            sb.append(Log.getStackTraceString(e3));
            throw new VEException(-1, StringBuilderCache.release(sb));
        }
    }

    public final void LJIIL(final int i, final int i2, final IBitmapShotScreenCallback iBitmapShotScreenCallback, boolean z, final boolean z2, final boolean z3) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C1763920vtT.LIZ(1L, "ve_use_camera");
        this.LIZIZ.shotScreen(i, i2, z, z2, new IBitmapShotScreenCallback() { // from class: X.0vh6
            @Override // com.ss.android.vesdk.VERecorder.IBitmapShotScreenCallback
            public final void LIZ(int i3, Bitmap bitmap) throws JSONException {
                try {
                    JSONObject jSONObject = new JSONObject();
                    String str = "vesdk_event_recorder_shot_screen";
                    jSONObject.put("width", i);
                    jSONObject.put("height", i2);
                    jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, i3);
                    if (z3) {
                        str = "vesdk_event_recorder_take_picture";
                    }
                    jSONObject.put("is_effect", z2);
                    jSONObject.put("duration", System.currentTimeMillis() - jCurrentTimeMillis);
                    if (VEConfigCenter.getInstance().getValue("ve_enable_report_business", false).booleanValue()) {
                        C1765520vw3.onEvent(str, jSONObject, "business", false, true);
                    } else {
                        C1765520vw3.onEvent(str, jSONObject, "business");
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ve.VERecorder$7", "onShotScreen", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                iBitmapShotScreenCallback.LIZ(i3, bitmap);
            }
        });
    }
}
