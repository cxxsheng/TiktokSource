package com.bytedance.gamecp.cloudgame_impl.providerv2;

import X.AnonymousClass1258;
import X.C0X5S;
import X.C122K;
import X.C123Y;
import X.C124W;
import X.C129P;
import X.C1904840zYl;
import X.C192183100k;
import X.C192198100z;
import X.C197347123a;
import X.C197407125i;
import X.C19756012Bf;
import X.C19758012Bz;
import X.InterfaceC197466127p;
import X.InterfaceC197468127r;
import Y.ACListenerS76S0100000_39;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseReason;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.gamecp.cloudgame_impl.api.LoadingPageResponse;
import com.bytedance.gamecp.cloudgame_impl.helper.CGMapJumpEditorTool;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGamePlayType;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.gamecp.cloudgame_impl.model.XPlaySyncState;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGLoadingProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.base.CloudGameRuntimeProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.monitor.CGCoreMonitor;
import com.bytedance.gamecp.cloudgame_impl.view.CGMapUploadVideoView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.nio.ByteBuffer;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

@CloudGameRuntimeProvider(isLazyInit = false)
/* loaded from: classes35.dex */
public final class CGLoadingProvider extends C123Y implements C0X5S, C129P, InterfaceC197468127r {
    public C19756012Bf d;
    public boolean g;
    public final /* synthetic */ C1904840zYl b = new C1904840zYl();
    public final String c = "CGLoadingProvider";
    public final MutableLiveData<LoadingPageResponse> e = new MutableLiveData<>();
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 329));

    @Override // X.C0X5S
    public final void LIZJ() {
    }

    @Override // X.C0X5S
    public final void LJ() {
    }

    @Override // X.InterfaceC197468127r
    public final void LJI(int i, String str, IXPlayApiForLive.CloudGameState cloudGameState) {
    }

    @Override // X.C0X5S
    public final void LJIIL() {
    }

    @Override // X.C0X5S
    public final void LJJI(Bundle bundle) {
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

    @Override // X.C0X5S
    public final void LJJJJLL() {
    }

    @Override // X.C0X5S
    public final void LJJJJZ() {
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
    public final void onInitSuccess() {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onInitSuccess(this);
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

    @Override // X.C123Y, com.bytedance.gamecp.cloudgame_impl.providerv2.base.ICloudGameRuntimeProvider
    public final void onRemove() {
        this.a = null;
        this.b.LIZIZ();
    }

    @Override // X.C0X5S
    public final void LJJIIZI() {
        final AnonymousClass1258 anonymousClass1258LJJIJL;
        CGRuntimeProvider cGRuntimeProvider;
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null) {
            anonymousClass1258LJJIJL = cGRuntimeProvider.LJJIJL();
        } else {
            anonymousClass1258LJJIJL = null;
        }
        C19756012Bf c19756012Bf = this.d;
        if (c19756012Bf != null) {
            TimonTransmit.android_view_View_post(c19756012Bf, new Runnable() { // from class: X.1259
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C126I c126i;
                    AnonymousClass1258 anonymousClass1258 = anonymousClass1258LJJIJL;
                    if (anonymousClass1258 != null && (c126i = anonymousClass1258.LJIIIIZZ) != null && c126i.e != null) {
                        anonymousClass1258.LJIIIIZZ.LJIIJ();
                    }
                }
            });
        }
        this.d = null;
    }

    public final CGMapUploadVideoView LJJJLL() {
        C19758012Bz c19758012Bz;
        InterfaceC197466127p interfaceC197466127p;
        FrameLayout container;
        if (C192183100k.LIZ.getValue().booleanValue() || (c19758012Bz = this.a) == null || (interfaceC197466127p = c19758012Bz.LIZ) == null || (container = interfaceC197466127p.getContainer()) == null) {
            return null;
        }
        return (CGMapUploadVideoView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id._4th_res_0x7f0ac7bb);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0044 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0045 A[PHI: r4
      0x0045: PHI (r4v2 java.lang.String) = (r4v0 java.lang.String), (r4v3 java.lang.String) binds: [B:14:0x0022, B:12:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJZI() {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gamecp.cloudgame_impl.providerv2.CGLoadingProvider.LJJJJZI():void");
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceiveCustomMsg(String str) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceiveCustomMsg(this, str);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceivePodInfo(JSONObject jSONObject) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceivePodInfo(this, jSONObject);
    }

    @Override // X.C0X5S
    public final void LJIILLIIL(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // X.C129P
    public final void LJJJIL(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    @Override // X.C0X5S
    public final void LJJJJ(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.C0X5S
    public final void dg(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
    }

    @Override // X.C129P
    public final void onGameClose(CloudGameCloseReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    @Override // X.C129P
    public final void LJJIZ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.g = true;
        CGMapUploadVideoView cGMapUploadVideoViewLJJJLL = LJJJLL();
        if (cGMapUploadVideoViewLJJJLL != null) {
            cGMapUploadVideoViewLJJJLL.setVisibility(8);
        }
        LJJJJZI();
    }

    @Override // X.C123Y, X.C123Z
    public final void LIZIZ(C19758012Bz runtime) throws IllegalAccessException, JSONException, NoSuchMethodException, Resources.NotFoundException, InstantiationException, SecurityException {
        CGRuntimeContextProvider cGRuntimeContextProvider;
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        super.LIZIZ(runtime);
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null) {
            ALambdaS870S0100000_39 aLambdaS870S0100000_39 = new ALambdaS870S0100000_39(this, 328);
            if (cGRuntimeContextProvider.b != null) {
                aLambdaS870S0100000_39.invoke();
            } else {
                cGRuntimeContextProvider.d.add(aLambdaS870S0100000_39);
            }
        }
    }

    public final void LJJJLZIJ(final Function0<Unit> block) {
        CloudGameStartParam cloudGameStartParam;
        final AnonymousClass1258 anonymousClass1258LJJIJL;
        final IXPlayApiForLive iXPlayApiForLive;
        C197407125i c197407125i;
        C19756012Bf c19756012Bf;
        CGCoreProvider cGCoreProvider;
        CGRuntimeProvider cGRuntimeProvider;
        CGRuntimeContextProvider cGRuntimeContextProvider;
        Intrinsics.checkNotNullParameter(block, "block");
        C197347123a.LIZLLL(this.c, "resetContainer");
        C19758012Bz c19758012Bz = this.a;
        XPlaySyncState xPlaySyncState = null;
        if (c19758012Bz != null && (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null) {
            cloudGameStartParam = cGRuntimeContextProvider.b;
        } else {
            cloudGameStartParam = null;
        }
        C19758012Bz c19758012Bz2 = this.a;
        if (c19758012Bz2 != null && (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz2.LIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null) {
            anonymousClass1258LJJIJL = cGRuntimeProvider.LJJIJL();
        } else {
            anonymousClass1258LJJIJL = null;
        }
        C19758012Bz c19758012Bz3 = this.a;
        if (c19758012Bz3 != null && (cGCoreProvider = (CGCoreProvider) c19758012Bz3.LIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null) {
            iXPlayApiForLive = cGCoreProvider.c;
        } else {
            iXPlayApiForLive = null;
        }
        if (cloudGameStartParam != null) {
            xPlaySyncState = cloudGameStartParam.LJJJLZIJ;
        }
        if (xPlaySyncState == XPlaySyncState.BOOT && (c19756012Bf = this.d) != null) {
            c19756012Bf.hideLoading();
        }
        C19758012Bz c19758012Bz4 = this.a;
        if (c19758012Bz4 != null && (c197407125i = (C197407125i) c19758012Bz4.LIZIZ(Reflection.getOrCreateKotlinClass(C197407125i.class))) != null) {
            c197407125i.LJJLIIIJLLLLLLLZ(CGCoreMonitor.LaunchStage.RESET_CONTAINER_START);
        }
        C19756012Bf c19756012Bf2 = this.d;
        if (c19756012Bf2 != null) {
            TimonTransmit.android_view_View_post(c19756012Bf2, new Runnable() { // from class: X.125A
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C197407125i c197407125i2;
                    C126I c126i;
                    AnonymousClass1258 anonymousClass1258 = anonymousClass1258LJJIJL;
                    if (anonymousClass1258 != null && (c126i = anonymousClass1258.LJIIIIZZ) != null && c126i.e != null) {
                        IXPlayApiForLive iXPlayApiForLive2 = iXPlayApiForLive;
                        if (iXPlayApiForLive2 != null) {
                            iXPlayApiForLive2.stop(true);
                        }
                        anonymousClass1258LJJIJL.LJIIIIZZ.LJIIJ();
                        final CGLoadingProvider cGLoadingProvider = this;
                        C19756012Bf c19756012Bf3 = cGLoadingProvider.d;
                        if (c19756012Bf3 != null) {
                            final Function0<Unit> function0 = block;
                            TimonTransmit.android_view_View_post(c19756012Bf3, new Runnable() { // from class: X.125B
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C197407125i c197407125i3;
                                    C19758012Bz c19758012Bz5 = cGLoadingProvider.a;
                                    if (c19758012Bz5 != null && (c197407125i3 = (C197407125i) c19758012Bz5.LIZIZ(Reflection.getOrCreateKotlinClass(C197407125i.class))) != null) {
                                        c197407125i3.LJJLIIIJLLLLLLLZ(CGCoreMonitor.LaunchStage.RESET_CONTAINER_END);
                                    }
                                    function0.invoke();
                                }
                            });
                            return;
                        }
                        return;
                    }
                    C19758012Bz c19758012Bz5 = this.a;
                    if (c19758012Bz5 != null && (c197407125i2 = (C197407125i) c19758012Bz5.LIZIZ(Reflection.getOrCreateKotlinClass(C197407125i.class))) != null) {
                        c197407125i2.LJJLIIIJLLLLLLLZ(CGCoreMonitor.LaunchStage.RESET_CONTAINER_END);
                    }
                    block.invoke();
                }
            });
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public void onPlayEvent(IXPlayApiForLive.PlayerEvent event) {
        String str;
        C19758012Bz c19758012Bz;
        CGRuntimeProvider cGRuntimeProvider;
        CGMapJumpEditorTool cGMapJumpEditorTool;
        CGMapUploadVideoView cGMapUploadVideoViewLJJJLL;
        C124W c124w;
        CGRuntimeContextProvider cGRuntimeContextProvider;
        CloudGameStartParam cloudGameStartParam;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getCode() == 8) {
            C19758012Bz c19758012Bz2 = this.a;
            if (c19758012Bz2 != null && (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012Bz2.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null && (cloudGameStartParam = cGRuntimeContextProvider.b) != null) {
                str = cloudGameStartParam.LJIJJ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "same_style") && (c19758012Bz = this.a) != null && (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null && (cGMapJumpEditorTool = cGRuntimeProvider.LJJIJL().LJIILLIIL) != null && cGMapJumpEditorTool.LJIIL() && !this.g && (cGMapUploadVideoViewLJJJLL = LJJJLL()) != null) {
                cGMapUploadVideoViewLJJJLL.setVisibility(0);
                C19758012Bz c19758012Bz3 = this.a;
                if (c19758012Bz3 != null && (c124w = (C124W) c19758012Bz3.LIZIZ(Reflection.getOrCreateKotlinClass(C124W.class))) != null) {
                    c124w.j.LIZ.LJL("livesdk_cg_start_upload_video_show", MapsKt__MapsKt.emptyMap());
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(cGMapUploadVideoViewLJJJLL, new ACListenerS76S0100000_39(this, 16));
            }
        }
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

    public final String LJJJLIIL(String str, String str2) {
        CloudGamePlayType.Companion.getClass();
        CloudGamePlayType cloudGamePlayTypeLIZ = C192198100z.LIZ(str2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_cloud_game_loading_config_");
        sb.append(str);
        sb.append('_');
        sb.append(cloudGamePlayTypeLIZ.getType());
        return StringBuilderCache.release(sb);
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
