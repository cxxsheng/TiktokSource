package com.bytedance.gamecp.cloudgame_impl.providerv2;

import X.C122K;
import X.C123Y;
import X.C12D8;
import X.C197326122f;
import X.C197339122s;
import X.C197340122t;
import X.C197341122u;
import X.C197347123a;
import X.C197407125i;
import X.C197424125z;
import X.C19758012Bz;
import X.C826900WPd;
import X.InterfaceC197345122y;
import X.InterfaceC197468127r;
import android.util.Size;
import com.bytedance.android.gamecp.host_api.cloudgame.IFeatureService;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.helper.performance.FeatureHelper;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.gamecp.cloudgame_impl.providerv2.base.CloudGameRuntimeProvider;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.nio.ByteBuffer;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

@CloudGameRuntimeProvider(isLazyInit = false)
/* loaded from: classes35.dex */
public final class CGVideoCaptureProvider extends C123Y implements InterfaceC197468127r {
    public final CGVideoCaptureProvider$videoCaptureListener$1 b = new InterfaceC197345122y() { // from class: com.bytedance.gamecp.cloudgame_impl.providerv2.CGVideoCaptureProvider$videoCaptureListener$1
        @Override // X.InterfaceC197345122y
        public final void onEnableVideoCapture(boolean z, final int i, final int i2, final int i3) {
            CGCoreProvider cGCoreProvider;
            IXPlayApiForLive iXPlayApiForLive;
            C197326122f c197326122f;
            String str;
            CGRuntimeContextProvider cGRuntimeContextProvider;
            CloudGameStartParam cloudGameStartParam;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onEnableVideoCapture, enable=");
            sb.append(z);
            sb.append(", cameraId=");
            sb.append(i);
            sb.append(", width=");
            sb.append(i2);
            sb.append(", height=");
            sb.append(i3);
            C197347123a.LIZLLL("CGVideoCaptureProvider", StringBuilderCache.release(sb));
            C197341122u c197341122uLJJJJZI = this.LIZ.LJJJJZI();
            if (c197341122uLJJJJZI != null) {
                C197407125i c197407125i = c197341122uLJJJJZI.a;
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("enable", z);
                    jSONObject2.put("camera_id", i);
                    jSONObject2.put("width", i2);
                    Result.m1866constructorimpl(jSONObject2.put("height", i3));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.mon.CGCameraMonitor", "monitorCameraRequest", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                c197407125i.LJIILIIL("camera", "camera_request", null, null, jSONObject, jSONObject2);
            }
            if (z) {
                final CGVideoCaptureProvider cGVideoCaptureProvider = this.LIZ;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.gamecp.cloudgame_impl.providerv2.CGVideoCaptureProvider$videoCaptureListener$1$onEnableVideoCapture$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
                    /* JADX WARN: Removed duplicated region for block: B:25:0x0053  */
                    /* JADX WARN: Removed duplicated region for block: B:30:0x00a5  */
                    /* JADX WARN: Removed duplicated region for block: B:36:0x00af A[PHI: r8
                      0x00af: PHI (r8v2 int) = (r8v1 int), (r8v6 int) binds: [B:34:0x00ab, B:13:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Removed duplicated region for block: B:39:0x00b4 A[PHI: r7 r8
                      0x00b4: PHI (r7v2 int) = (r7v1 int), (r7v4 int) binds: [B:37:0x00b1, B:16:0x003a] A[DONT_GENERATE, DONT_INLINE]
                      0x00b4: PHI (r8v3 int) = (r8v2 int), (r8v5 int) binds: [B:37:0x00b1, B:16:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // kotlin.jvm.functions.Function0
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                        /*
                            Method dump skipped, instructions count: 293
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gamecp.cloudgame_impl.providerv2.CGVideoCaptureProvider$videoCaptureListener$1$onEnableVideoCapture$1.invoke():java.lang.Object");
                    }
                };
                C19758012Bz c19758012Bz = cGVideoCaptureProvider.a;
                Integer numValueOf = null;
                if (c19758012Bz != null) {
                    c197326122f = (C197326122f) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(C197326122f.class));
                    if (c197326122f != null) {
                        numValueOf = Integer.valueOf(c197326122f.LJJJJZI("android.permission.CAMERA"));
                    }
                } else {
                    c197326122f = null;
                }
                if (numValueOf != null && numValueOf.intValue() == 1) {
                    C19758012Bz c19758012Bz2 = cGVideoCaptureProvider.a;
                    if (c19758012Bz2 == null || (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012Bz2.LIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) == null || (cloudGameStartParam = cGRuntimeContextProvider.b) == null || (str = cloudGameStartParam.LIZIZ) == null) {
                        str = "";
                    }
                    String strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f111078);
                    Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getString(...)");
                    String strLJIIJJI = C826900WPd.LJIIJJI(R.string.__res_0x7f111077, str);
                    Intrinsics.checkNotNullExpressionValue(strLJIIJJI, "getString(...)");
                    c197326122f.LJJLIIIJ("CAMERA", "key_granted_camera_games", strLJIIJ, strLJIIJJI, new ALambdaS512S0200000_39((Function0) function0, (Function0<Unit>) cGVideoCaptureProvider, (CGVideoCaptureProvider) 152));
                    return;
                }
                C197347123a.LIZ("CGVideoCaptureProvider", "fail to get camera permission");
                C197341122u c197341122uLJJJJZI2 = cGVideoCaptureProvider.LJJJJZI();
                if (c197341122uLJJJJZI2 == null) {
                    return;
                }
                c197341122uLJJJJZI2.LJFF("system_permission", "request_stage_capture", false);
                return;
            }
            C19758012Bz c19758012Bz3 = this.LIZ.a;
            if (c19758012Bz3 != null && (cGCoreProvider = (CGCoreProvider) c19758012Bz3.LIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null && (iXPlayApiForLive = cGCoreProvider.c) != null) {
                iXPlayApiForLive.stopVideoCapture();
            }
            C197341122u c197341122uLJJJJZI3 = this.LIZ.LJJJJZI();
            if (c197341122uLJJJJZI3 == null) {
                return;
            }
            c197341122uLJJJJZI3.a.LJIILIIL("camera", "camera_capture_stop", null, null, new JSONObject(), new JSONObject());
        }
    };
    public final C197340122t c = new C12D8() { // from class: X.122t
        @Override // X.C12D8
        public final void onCameraInitialized(Size realCaptureSize) {
            Intrinsics.checkNotNullParameter(realCaptureSize, "realCaptureSize");
            C197341122u c197341122uLJJJJZI = this.LIZ.LJJJJZI();
            if (c197341122uLJJJJZI != null) {
                C197407125i c197407125i = c197341122uLJJJJZI.a;
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("real_capture_width", realCaptureSize.getWidth());
                    jSONObject2.put("real_capture_height", realCaptureSize.getHeight());
                    Result.m1866constructorimpl(jSONObject2.put("is_landscape", C0WPS.LIZ()));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.mon.CGCameraMonitor", "monitorCameraInitialize", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                c197407125i.LJIILIIL("camera", "camera_initialize", null, null, jSONObject, jSONObject2);
            }
        }

        @Override // X.C12D8
        public final void onError(int i, String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            C197341122u c197341122uLJJJJZI = this.LIZ.LJJJJZI();
            if (c197341122uLJJJJZI != null) {
                C197407125i c197407125i = c197341122uLJJJJZI.a;
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("error_code", i);
                    Result.m1866constructorimpl(jSONObject2.put("error_msg", msg));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.mon.CGCameraMonitor", "monitorCameraCaptureError", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                c197407125i.LJIILIIL("camera", "camera_capture_error", Integer.valueOf(i), msg, jSONObject, jSONObject2);
            }
        }
    };

    @Override // X.InterfaceC197468127r
    public final void LJI(int i, String str, IXPlayApiForLive.CloudGameState cloudGameState) {
    }

    @Override // X.InterfaceC197468127r
    public final void LJJIIJ(IXPlayApiForLive.CloudGameState cloudGameState) {
    }

    @Override // X.InterfaceC197468127r
    public final void LJJIJIIJIL() {
    }

    @Override // X.InterfaceC197468127r
    public final void LJJIJIL(int i, String str) {
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onCommonNotify(Map<String, ? extends Object> map) {
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onInitFail(int i, String str) {
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onInitReqSuccess() {
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onLogin() {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onLogin(this);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onPlaySuccess() {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onPlaySuccess(this);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceiveExitGameRequest() {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceiveExitGameRequest(this);
    }

    public final C197341122u LJJJJZI() {
        C197407125i c197407125i;
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (c197407125i = (C197407125i) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(C197407125i.class))) != null) {
            return c197407125i.l;
        }
        return null;
    }

    public final C197339122s LJJJLIIL() {
        String strLJJJJZI;
        CGRuntimeContextProvider cGRuntimeContextProvider;
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz == null || (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) == null || (strLJJJJZI = cGRuntimeContextProvider.LJJJJZI()) == null) {
            strLJJJJZI = "";
        }
        IFeatureService iFeatureService = FeatureHelper.h;
        C197339122s c197339122s = (C197339122s) C197424125z.LIZJ(strLJJJJZI, "cg_camera_capture_config", C197339122s.class, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCaptureConfig, config=");
        sb.append(c197339122s);
        C197347123a.LIZLLL("CGVideoCaptureProvider", StringBuilderCache.release(sb));
        return c197339122s;
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onInitSuccess() {
        CGVideoCaptureProvider$videoCaptureListener$1 cGVideoCaptureProvider$videoCaptureListener$1;
        CGCoreProvider cGCoreProvider;
        IXPlayApiForLive iXPlayApiForLive;
        Boolean boolLIZJ;
        C197347123a.LIZLLL("CGVideoCaptureProvider", "CGVideoCaptureProvider onInitSuccess");
        C197339122s c197339122sLJJJLIIL = LJJJLIIL();
        if (c197339122sLJJJLIIL != null && (boolLIZJ = c197339122sLJJJLIIL.LIZJ()) != null && boolLIZJ.booleanValue()) {
            cGVideoCaptureProvider$videoCaptureListener$1 = this.b;
        } else {
            cGVideoCaptureProvider$videoCaptureListener$1 = null;
        }
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (cGCoreProvider = (CGCoreProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null && (iXPlayApiForLive = cGCoreProvider.c) != null) {
            iXPlayApiForLive.LIZJ(cGVideoCaptureProvider$videoCaptureListener$1);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public void onPlayEvent(IXPlayApiForLive.PlayerEvent playerEvent) {
        C122K.onPlayEvent(this, playerEvent);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceiveCustomMsg(String str) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceiveCustomMsg(this, str);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceivePodInfo(JSONObject jSONObject) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceivePodInfo(this, jSONObject);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public void onCommonBizEvent(int i, Map<String, String> map) {
        C122K.onCommonBizEvent(this, i, map);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onError(String str, String str2) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onError(this, str, str2);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onPlayFail(int i, String str) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onPlayFail(this, i, str);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceiveLoginResult(int i, String str) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceiveLoginResult(this, i, str);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onSwitchResolution(Integer num, String str) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onSwitchResolution(this, num, str);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void LJJIFFI(String action, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(action, "action");
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onFirstFrameCancel(int i, String error) {
        Intrinsics.checkNotNullParameter(error, "error");
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void showShareImageDialog(String imagePath, boolean z) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onAudioFrame(ByteBuffer byteBuffer, int i, int i2, int i3) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onAudioFrame(this, byteBuffer, i, i2, i3);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onVideoFrame(ByteBuffer byteBuffer, String str, int i, int i2, long j) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onVideoFrame(this, byteBuffer, str, i, i2, j);
    }
}
