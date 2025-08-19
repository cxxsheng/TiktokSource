package com.ss.android.ugc.aweme.feed.widget.enterguidearea.handler;

import X.C0B0M;
import X.C0ODU;
import X.C1EWD;
import X.C2329561G0p;
import X.C858630XfW;
import X.C917630ZsU;
import X.C922050Zzc;
import X.InterfaceC917520ZsJ;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS35S0200000_22;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.livesdk.preview.enter.EnterRoomManager;
import com.bytedance.livesdk.preview.viewmodel.PreviewViewHolderType;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.experiments.LivePluginInstallOpt;
import com.ss.android.ugc.aweme.feed.experiments.PreviewLiteEnterWithParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.enterguidearea.handler.LivePluginEnterGuideHandler;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class LivePluginEnterGuideHandler implements InterfaceC917520ZsJ {
    public final VHPreviewContext LIZ;
    public final View LIZIZ;
    public final Function0<Unit> LIZJ;
    public final ILiveOuterService LIZLLL;
    public boolean LJ;
    public final Lazy LJFF;
    public final Lazy LJI;

    @Override // X.InterfaceC917520ZsJ
    public final void LIZ() {
    }

    @Override // X.InterfaceC917520ZsJ
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC917520ZsJ
    public final void LIZJ() {
    }

    @Override // X.InterfaceC917520ZsJ
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC917520ZsJ
    public final void onFirstFrame() {
    }

    @Override // X.InterfaceC917520ZsJ
    public final void onHolderPause() {
        this.LJ = true;
    }

    @Override // X.InterfaceC917520ZsJ
    public final void onHolderResume() {
        this.LJ = false;
    }

    @Override // X.InterfaceC917520ZsJ
    public final void onLoad() {
    }

    @Override // X.InterfaceC917520ZsJ
    public final void unbind() {
        EventBusWrapper.unregister(this);
    }

    @Override // X.InterfaceC917520ZsJ
    public final void unload() {
        EventBusWrapper.unregister(this);
    }

    @Override // X.InterfaceC917520ZsJ
    public final void LJFF() {
        this.LIZ.y1 = false;
    }

    @Override // X.InterfaceC917520ZsJ
    public final String tag() {
        C917630ZsU c917630ZsU = C917630ZsU.LIZ;
        return "LivePluginInstallPresenter_";
    }

    public final C0ODU LJIIIZ() {
        return (C0ODU) this.LJI.getValue();
    }

    @Override // X.InterfaceC917520ZsJ
    public final void LJ() throws Resources.NotFoundException {
        String string;
        Context contextRequireContext;
        Resources resources;
        C0ODU c0oduLJIIIZ = LJIIIZ();
        if (c0oduLJIIIZ != null) {
            Fragment fragment = this.LIZ.z;
            if (fragment != null && (contextRequireContext = fragment.requireContext()) != null && (resources = contextRequireContext.getResources()) != null) {
                string = resources.getString(R.string.__res_0x7f1152d7);
            } else {
                string = null;
            }
            c0oduLJIIIZ.LIZIZ(string);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a5  */
    @Override // X.InterfaceC917520ZsJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ() {
        /*
            r7 = this;
            X.0ZsU r0 = X.C917630ZsU.LIZ
            boolean r0 = X.C917630ZsU.LIZLLL
            if (r0 == 0) goto L14
            com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r0 = r7.LIZ
            com.bytedance.livesdk.preview.viewmodel.PreviewViewHolderType r1 = r0.x1
            com.bytedance.livesdk.preview.viewmodel.PreviewViewHolderType r0 = com.bytedance.livesdk.preview.viewmodel.PreviewViewHolderType.FeedCommonLiveViewHolder
            if (r1 != r0) goto L14
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r7.LIZJ
            r0.invoke()
            return
        L14:
            X.0ODU r1 = r7.LJIIIZ()
            if (r1 == 0) goto L1f
            int r0 = X.C917630ZsU.LIZJ
            r1.LIZLLL(r0)
        L1f:
            X.C917630ZsU.LIZIZ()
            com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r1 = r7.LIZ
            boolean r0 = r1 instanceof X.C920120ZwV
            r5 = 0
            if (r0 == 0) goto La7
            X.0ZwV r1 = (X.C920120ZwV) r1
            if (r1 == 0) goto La7
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r1.x2
            if (r4 == 0) goto La8
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r4.getLiveRoom()
            if (r0 == 0) goto La8
            com.bytedance.android.livesdkapi.depend.model.live.Room r3 = com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt.toRoom(r0)
        L3b:
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            if (r3 == 0) goto La5
            java.lang.String r1 = r3.getOwnerUserIdString()
        L45:
            java.lang.String r0 = "anchor_id"
            r2.appendParam(r0, r1)
            if (r3 == 0) goto La3
            long r0 = r3.getId()
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
        L54:
            java.lang.String r0 = "room_id"
            r2.appendParam(r0, r1)
            com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r0 = r7.LIZ
            if (r0 == 0) goto L5f
            java.lang.String r5 = r0.j
        L5f:
            java.lang.String r0 = "enter_from_merge"
            r2.appendParam(r0, r5)
            java.lang.String r1 = "enter_method"
            java.lang.String r0 = "live_cell"
            r2.appendParam(r1, r0)
            java.lang.String r1 = "action_type"
            java.lang.String r0 = "click"
            r2.appendParam(r1, r0)
            if (r4 == 0) goto L7a
            java.lang.String r1 = r4.getRequestId()
            if (r1 != 0) goto L7f
        L7a:
            r0 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L7f:
            java.lang.String r0 = "request_id"
            r2.appendParam(r0, r1)
            java.util.List<java.lang.String> r0 = com.ss.android.ugc.aweme.feed.widget.LivePreviewCommonMobWidget.V0
            java.util.HashMap r1 = X.C917310Zry.LIZ(r3)
            java.lang.String r0 = "live_type"
            r2.appendParam(r0, r1)
            java.lang.String r0 = "livesdk_live_preview_loading_show"
            java.util.Map r1 = r2.builder()
            java.lang.String r2 = "com.ss.android.ugc.aweme.feed.widget.enterguidearea.handler.LivePluginEnterGuideHandler"
            java.lang.String r3 = "com.ss.android.ugc.aweme.feed.widget.enterguidearea.handler.LivePluginEnterGuideHandler"
            java.lang.String r4 = "onViewHolderSelect"
            java.lang.String r5 = "()V"
            java.lang.String r6 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r0, r1, r2, r3, r4, r5, r6)
            return
        La3:
            r1 = r5
            goto L54
        La5:
            r1 = r5
            goto L45
        La7:
            r4 = r5
        La8:
            r3 = r5
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.enterguidearea.handler.LivePluginEnterGuideHandler.LJIIIIZZ():void");
    }

    @Override // X.InterfaceC917520ZsJ
    public final boolean LJII(Aweme aweme) {
        if (!LiveOuterService.LLLLLLIL().isLiveAvailable()) {
            if (this.LIZ.x1.equals(PreviewViewHolderType.DetailPreviewLiveViewHolder) || LivePluginInstallOpt.LIZ()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Subscribe
    public final void onPluginCallback(C0B0M callback) throws Resources.NotFoundException {
        String string;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!this.LIZ.c) {
            return;
        }
        callback.getClass();
        if (C0B0M.LIZJ) {
            C0ODU c0oduLJIIIZ = LJIIIZ();
            if (c0oduLJIIIZ != null) {
                TextView textView = c0oduLJIIIZ.d;
                Resources resources = c0oduLJIIIZ.getContext().getResources();
                if (resources != null) {
                    string = resources.getString(R.string.__res_0x7f1152dc);
                } else {
                    string = null;
                }
                textView.setText(string);
            }
            C917630ZsU c917630ZsU = C917630ZsU.LIZ;
            C1EWD.LIZJ(4, "LivePluginInstallPresenter_", "加载成功");
            C0ODU c0oduLJIIIZ2 = LJIIIZ();
            if (c0oduLJIIIZ2 != null) {
                TimonTransmit.android_view_View_post(c0oduLJIIIZ2, new Runnable() { // from class: X.0ZsQ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        VHPreviewContext vHPreviewContext = this.a.LIZ;
                        ((InterfaceC1162304Zu) vHPreviewContext.S.LIZ(vHPreviewContext, VHPreviewContext.H1[4])).setValue(Boolean.TRUE);
                        LivePluginEnterGuideHandler livePluginEnterGuideHandler = this.a;
                        livePluginEnterGuideHandler.LIZ.y1 = true;
                        if (!livePluginEnterGuideHandler.LIZLLL.LJLLLL()) {
                            ILiveOuterService iLiveOuterService = this.a.LIZLLL;
                            C917670ZsY c917670ZsY = new C917670ZsY();
                            c917670ZsY.LIZIZ = "plugin_guide_enter";
                            iLiveOuterService.LLJJL(c917670ZsY);
                        }
                        LivePluginEnterGuideHandler livePluginEnterGuideHandler2 = this.a;
                        if (livePluginEnterGuideHandler2.LIZ.x1 == PreviewViewHolderType.FeedCommonLiveViewHolder) {
                            livePluginEnterGuideHandler2.LIZJ.invoke();
                        }
                        C917630ZsU c917630ZsU2 = C917630ZsU.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("isClickWhenPluginInstall = ");
                        sb.append(this.a.LIZ.R);
                        C1EWD.LIZJ(4, "LivePluginInstallPresenter_", StringBuilderCache.release(sb));
                        VHPreviewContext vHPreviewContext2 = this.a.LIZ;
                        if (vHPreviewContext2.R) {
                            vHPreviewContext2.R = false;
                            EnterRoomManager enterRoomManager = vHPreviewContext2.q;
                            enterRoomManager.getClass();
                            EnterRoomManager.ExecuteManager executeManager = new EnterRoomManager.ExecuteManager(enterRoomManager);
                            final LivePluginEnterGuideHandler livePluginEnterGuideHandler3 = this.a;
                            executeManager.LIZIZ(new InterfaceC921980ZzV() { // from class: X.0ZsR
                                @Override // X.InterfaceC921980ZzV
                                public final String tag() {
                                    C917630ZsU c917630ZsU3 = C917630ZsU.LIZ;
                                    return "LivePluginInstallPresenter_";
                                }

                                @Override // X.InterfaceC921980ZzV
                                public final void LIZ(Bundle params) {
                                    Intrinsics.checkNotNullParameter(params, "params");
                                    VHPreviewContext vHPreviewContext3 = livePluginEnterGuideHandler3.LIZ;
                                    if (vHPreviewContext3.y1) {
                                        vHPreviewContext3.y1 = false;
                                        List<String> list = C909400ZfD.LIZ;
                                        HashMap map = new HashMap();
                                        map.put("is_basic_live", ProfileManager.VERSION);
                                        C909400ZfD.LIZIZ(params, map);
                                    }
                                }
                            });
                            executeManager.LIZ(null);
                        }
                    }
                });
            }
            EventBusWrapper.unregister(this);
            return;
        }
        if (C0B0M.LIZLLL) {
            C917630ZsU c917630ZsU2 = C917630ZsU.LIZ;
            C1EWD.LIZJ(4, "LivePluginInstallPresenter_", "pluginListener  加载失败");
            C0ODU c0oduLJIIIZ3 = LJIIIZ();
            if (c0oduLJIIIZ3 == null) {
                return;
            }
            TimonTransmit.android_view_View_postDelayed(c0oduLJIIIZ3, new Runnable() { // from class: com.ss.android.ugc.aweme.feed.widget.enterguidearea.handler.LivePluginEnterGuideHandler.onPluginCallback.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    String string2;
                    LivePluginEnterGuideHandler.this.LIZLLL.LLIILZL();
                    if (!C2329561G0p.LIZ.hasPluginInstalled()) {
                        LivePluginEnterGuideHandler livePluginEnterGuideHandler = LivePluginEnterGuideHandler.this;
                        if (livePluginEnterGuideHandler.LIZ.c && !livePluginEnterGuideHandler.LJ) {
                            C858630XfW.LIZ(R.string.__res_0x7f1152d9);
                        }
                        C917630ZsU c917630ZsU3 = C917630ZsU.LIZ;
                        C1EWD.LIZJ(4, "LivePluginInstallPresenter_", "checkPlugin  加载失败");
                        C0ODU c0oduLJIIIZ4 = LivePluginEnterGuideHandler.this.LJIIIZ();
                        if (c0oduLJIIIZ4 != null) {
                            AFLambdaS320S0000000_22 click = AFLambdaS320S0000000_22.get$arr$(873);
                            Intrinsics.checkNotNullParameter(click, "click");
                            TextView textView2 = c0oduLJIIIZ4.d;
                            Resources resources2 = c0oduLJIIIZ4.getContext().getResources();
                            if (resources2 != null) {
                                string2 = resources2.getString(R.string.__res_0x7f1152d8);
                            } else {
                                string2 = null;
                            }
                            textView2.setText(string2);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0oduLJIIIZ4.d, new ACListenerS16S0200000_2(click, c0oduLJIIIZ4, 556));
                            c0oduLJIIIZ4.d.setClickable(true);
                        }
                    }
                }
            }, 2000L);
            return;
        }
        C0ODU c0oduLJIIIZ4 = LJIIIZ();
        if (c0oduLJIIIZ4 == null) {
            return;
        }
        C917630ZsU c917630ZsU3 = C917630ZsU.LIZ;
        c0oduLJIIIZ4.LIZLLL(C917630ZsU.LIZJ);
    }

    @Override // X.InterfaceC917520ZsJ
    public final void LJI(Aweme data, C922050Zzc c922050Zzc) throws Resources.NotFoundException {
        ViewGroup viewGroup;
        C0ODU c0oduLJIIIZ;
        View viewLJFF;
        Intrinsics.checkNotNullParameter(data, "data");
        if (((Boolean) PreviewLiteEnterWithParams.LIZ.getValue()).booleanValue() && this.LIZ.x1.equals(PreviewViewHolderType.FeedCommonLiveViewHolder) && (c0oduLJIIIZ = LJIIIZ()) != null && (viewLJFF = c0oduLJIIIZ.LJFF(true)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJFF, new ACListenerS35S0200000_22(this, data, 30));
        }
        ViewGroup viewGroup2 = (ViewGroup) this.LJFF.getValue();
        if (viewGroup2 != null && viewGroup2.getChildCount() == 0 && (viewGroup = (ViewGroup) this.LJFF.getValue()) != null) {
            viewGroup.addView(LJIIIZ());
        }
        C0ODU c0oduLJIIIZ2 = LJIIIZ();
        if (c0oduLJIIIZ2 != null) {
            c0oduLJIIIZ2.LJI(c922050Zzc);
        }
        C917630ZsU c917630ZsU = C917630ZsU.LIZ;
        C917630ZsU.LIZIZ();
        EventBusWrapper.register(this);
    }

    public LivePluginEnterGuideHandler(VHPreviewContext previewContext, View view, Function0<Unit> reBindAction) {
        Intrinsics.checkNotNullParameter(previewContext, "previewContext");
        Intrinsics.checkNotNullParameter(reBindAction, "reBindAction");
        this.LIZ = previewContext;
        this.LIZIZ = view;
        this.LIZJ = reBindAction;
        this.LIZLLL = LiveOuterService.LLLLLLIL();
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 726));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 727));
    }
}
