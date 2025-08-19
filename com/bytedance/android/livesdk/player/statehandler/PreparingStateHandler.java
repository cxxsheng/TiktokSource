package com.bytedance.android.livesdk.player.statehandler;

import X.C0ZXY;
import X.C905480ZXj;
import X.C905890ZYy;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.LivePlayerStateMachine;
import com.bytedance.android.livesdk.player.api.ITTLivePlayer;
import com.bytedance.android.livesdk.player.model.LiveStreamData;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.view.SurfaceRenderView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class PreparingStateHandler implements C0ZXY {
    public final C905480ZXj LIZ;
    public final LivePlayerStateMachine LIZIZ;
    public final BindRenderViewStateHandler LIZJ;
    public final Lazy LIZLLL;

    public final void LIZ(boolean z) {
        boolean zAreEqual;
        ITTLivePlayer iTTLivePlayer;
        C905480ZXj c905480ZXj;
        LiveRequest liveRequest;
        C905480ZXj c905480ZXj2;
        ITTLivePlayer iTTLivePlayer2;
        LiveRequest liveRequest2;
        JSONObject jSONObject;
        if (z && (iTTLivePlayer2 = (c905480ZXj2 = this.LIZ).f2671m) != null && (liveRequest2 = c905480ZXj2.i) != null && (jSONObject = liveRequest2.LJJIIZ) != null) {
            iTTLivePlayer2.updatePicoInfo(jSONObject);
        }
        ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService();
        boolean z2 = false;
        if (iLivePlayerHostServiceHostService != null) {
            zAreEqual = Intrinsics.areEqual(iLivePlayerHostServiceHostService.getSettingsValueForKey("live_player_remove_double_set_stream_data", Boolean.FALSE), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (!zAreEqual && (liveRequest = (c905480ZXj = this.LIZ).i) != null) {
            c905480ZXj.y = new LiveStreamData(liveRequest.LIZ, liveRequest.LIZIZ);
            LiveStreamData liveStreamData = this.LIZ.y;
            if (liveStreamData != null) {
                if (liveRequest.LJJI == 3) {
                    z2 = true;
                }
                liveStreamData.LJFF = z2;
            }
        }
        C905480ZXj c905480ZXj3 = this.LIZ;
        LiveRequest liveRequest3 = c905480ZXj3.i;
        if (liveRequest3 != null && (iTTLivePlayer = c905480ZXj3.f2671m) != null) {
            iTTLivePlayer.setPreviewFlag(liveRequest3.LJI);
            if (this.LIZ.LIZ() instanceof SurfaceRenderView) {
                C905480ZXj c905480ZXj4 = this.LIZ;
                SurfaceHolder surfaceHolder = c905480ZXj4.x;
                if (surfaceHolder != null) {
                    c905480ZXj4.LIZIZ("surfaceView setDisPlay when createPlayer", true);
                    this.LIZ.g.setDisplay(surfaceHolder);
                }
            } else {
                C905480ZXj c905480ZXj5 = this.LIZ;
                Surface surface = c905480ZXj5.d;
                if (surface != null) {
                    c905480ZXj5.g.setSurfaceDisplay(surface);
                }
            }
            C905890ZYy audioProcessorProxy = this.LIZ.g.getAudioProcessorProxy();
            audioProcessorProxy.getClass();
            audioProcessorProxy.h = iTTLivePlayer;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0586  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0589  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0599  */
    /* JADX WARN: Type inference failed for: r10v11, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v17, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C0ZYG r29) {
        /*
            Method dump skipped, instructions count: 1612
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.statehandler.PreparingStateHandler.LIZIZ(X.0ZYG):void");
    }

    public PreparingStateHandler(C905480ZXj context, LivePlayerStateMachine stateMachine, BindRenderViewStateHandler bindRenderViewHandler) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        Intrinsics.checkNotNullParameter(bindRenderViewHandler, "bindRenderViewHandler");
        this.LIZ = context;
        this.LIZIZ = stateMachine;
        this.LIZJ = bindRenderViewHandler;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(572));
    }
}
