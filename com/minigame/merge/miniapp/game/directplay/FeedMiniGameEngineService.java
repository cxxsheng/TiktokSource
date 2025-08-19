package com.minigame.merge.miniapp.game.directplay;

import X.C484670Iso;
import X.InterfaceC484260Is9;
import android.view.Surface;
import android.view.SurfaceView;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class FeedMiniGameEngineService extends ContextService<C484670Iso> implements InterfaceC484260Is9 {
    public final String a;
    public final Lazy b;
    public final Lazy c;
    public TMGRuntime d;

    @Override // X.InterfaceC484260Is9
    public void onCreateContainerActivity(boolean z) {
    }

    @Override // X.InterfaceC484260Is9
    public void startLaunch() {
    }

    @Override // X.InterfaceC484260Is9
    public void setMetaReady() {
        LIZ();
    }

    public final JsRuntimeService LIZIZ() {
        return (JsRuntimeService) this.c.getValue();
    }

    @Override // X.InterfaceC484260Is9
    public SurfaceView getGameSurfaceView() {
        LIZ();
        TMGRuntime tMGRuntime = this.d;
        if (tMGRuntime != null) {
            return tMGRuntime.LJIIIIZZ();
        }
        return null;
    }

    @Override // X.InterfaceC484260Is9
    public void preBootGame() {
        LIZIZ().sendMsgToJsCore("onGamePreBoot", null);
    }

    @Override // X.InterfaceC484260Is9
    public void realShowGame() {
        LIZIZ().sendMsgToJsCore("onGameRealShow", null);
    }

    @Override // X.InterfaceC484260Is9
    public void unbindSurface() {
        IMglGameEngineAbility iMglGameEngineAbility;
        LIZ();
        TMGRuntime tMGRuntime = this.d;
        if (tMGRuntime != null && (iMglGameEngineAbility = tMGRuntime.LJFF) != null) {
            iMglGameEngineAbility.removeFrameSurface();
        }
    }

    @Override // X.InterfaceC484260Is9
    public void notifyEnterFromFeedDirectPlay() {
        JsRuntimeService jsRuntimeServiceLIZIZ = LIZIZ();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "feedEnter");
        jsRuntimeServiceLIZIZ.sendJsonDataToJsCore("onFeedStatusChange", jSONObject).start();
    }

    @Override // X.InterfaceC484260Is9
    public void notifyExitToFeedFeedDirectPlay() {
        JsRuntimeService jsRuntimeServiceLIZIZ = LIZIZ();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "feedExit");
        jsRuntimeServiceLIZIZ.sendJsonDataToJsCore("onFeedStatusChange", jSONObject).start();
    }

    public final void LIZ() {
        if (this.d != null) {
            return;
        }
        try {
            JsRuntime orThrow = LIZIZ().loadJsRuntime().getOrThrow();
            Intrinsics.checkNotNull(orThrow, "null cannot be cast to non-null type com.minigame.merge.miniapp.jsbridge.TMGRuntime");
            this.d = (TMGRuntime) orThrow;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.gam.dir.fee144", "createJsRuntime", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e(this.a, "unbindSurface, loadJsRuntime error", th);
        }
    }

    @Override // X.InterfaceC484260Is9
    public void changeEngineState(boolean z) {
        ((MiniGameActivityProxyHelper) this.b.getValue()).updateEngineStatus(z);
    }

    @Override // X.InterfaceC484260Is9
    public void muteAudio(boolean z) {
        if (z) {
            LIZIZ().sendMsgToJsCore("onGameAudioMute", null);
        } else {
            LIZIZ().sendMsgToJsCore("onGameAudioResume", null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedMiniGameEngineService(C484670Iso context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "FeedMiniGameEngineService";
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 398));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 399));
    }

    @Override // X.InterfaceC484260Is9
    public void bindSurface(Surface surface, Integer num, Integer num2, Integer num3, Integer num4) {
        IMglGameEngineAbility iMglGameEngineAbility;
        LIZ();
        TMGRuntime tMGRuntime = this.d;
        if (tMGRuntime != null && (iMglGameEngineAbility = tMGRuntime.LJFF) != null) {
            iMglGameEngineAbility.addFrameSurface(surface, num, num2, num3, num4);
        }
    }
}
