package com.ss.android.ugc.aweme.pad_impl.feed.autoplay;

import X.C039G;
import X.C0M1D;
import X.C0O4K;
import X.C0YC9;
import X.C1100704Cc;
import X.C1259950imc;
import X.C1BTL;
import X.C20092213cj;
import X.C21626919dg;
import X.C2265751DfW;
import X.C807040VeV;
import X.C807250Veq;
import X.C997103oM;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.plato.business.pad.palycontrol.autoplay.data.PadAutoPlayKeva;
import com.ss.android.ugc.aweme.feed.quick.helper.uisize.FeedRightMenu;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.feed.autoplay.PadMFAutoPlayComponent;
import com.ss.android.ugc.aweme.pad_impl.feed.autoplay.experiment.PadAutoplayOptExperiment;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tetris.ViewBaseComponent;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import kotlin.Lazy;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class PadMFAutoPlayComponent extends ViewBaseComponent<ViewModel> {
    public static boolean h;
    public static final /* synthetic */ Collection i;
    public C0YC9 d;
    public RelativeLayout e;
    public C21626919dg f;
    public Observer<BreakPointUpdate> g;

    static {
        ArrayList arrayList = new ArrayList(4);
        i = arrayList;
        arrayList.add(new C0O4K(201, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(202, 0, State.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(203, 0, State.ON_HANDLE_PAGE_RESUME, false, "handlePageResume"));
        arrayList.add(new C0O4K(204, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return C1100704Cc.LIZ(super.getComponentMessages(), i);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "PadMFAutoPlayComponent";
    }

    public final void LLIIIZ() {
        View view;
        RelativeLayout relativeLayout;
        String strSc = C0M1D.LIZ(getActivity()).sc();
        if (strSc != null && (relativeLayout = this.e) != null) {
            C1BTL.LIZIZ.LIZ(getActivity(), strSc, relativeLayout);
        }
        Fragment fragment = getFragment();
        if (fragment != null && (view = fragment.getView()) != null) {
            C807040VeV c807040VeV = C807040VeV.LIZ;
            FeedRightMenu feedRightMenu = FeedRightMenu.AUTO_PLAY;
            C807250Veq c807250VeqLIZLLL = C2265751DfW.LIZIZ.LIZLLL(getActivity());
            c807040VeV.getClass();
            C807040VeV.LIZ(feedRightMenu, view, null, c807250VeqLIZLLL);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLIIIL() {
        /*
            r8 = this;
            androidx.fragment.app.FragmentActivity r0 = r8.getActivity()
            X.19dg r0 = X.C0M4G.LIZ(r0)
            r8.f = r0
            androidx.fragment.app.Fragment r0 = r8.getFragment()
            r7 = 0
            if (r0 == 0) goto L93
            android.view.View r2 = r0.getView()
            if (r2 == 0) goto L93
            r0 = 2131365115(0x7f0a0cfb, float:1.8350086E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            if (r1 == 0) goto L24
            r0 = 0
            r1.setVisibility(r0)
        L24:
            if (r2 == 0) goto L93
            r0 = 2131365120(0x7f0a0d00, float:1.8350096E38)
            android.view.View r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            android.widget.RelativeLayout r6 = (android.widget.RelativeLayout) r6
        L2f:
            r8.e = r6
            X.19dg r0 = r8.f
            java.lang.String r5 = ""
            if (r0 == 0) goto L3d
            java.lang.String r4 = r0.getEventType()
            if (r4 != 0) goto L3e
        L3d:
            r4 = r5
        L3e:
            com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor r3 = com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl.LJJIIJ()
            androidx.fragment.app.Fragment r2 = r8.getFragment()
            Y.AObjectS151S0100000_13 r1 = new Y.AObjectS151S0100000_13
            r0 = 121(0x79, float:1.7E-43)
            r1.<init>(r8, r0)
            r3.observeNonHolderClean(r2, r4, r1)
            if (r6 == 0) goto L7a
            X.1BTM r0 = new X.1BTM
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r6, r0)
            X.1BTL r2 = X.C1BTL.LIZIZ
            androidx.fragment.app.FragmentActivity r1 = r8.getActivity()
            X.19dg r0 = r8.f
            if (r0 == 0) goto L6b
            java.lang.String r0 = r0.getEventType()
            if (r0 == 0) goto L6b
            r5 = r0
        L6b:
            java.lang.String r0 = "home_page"
            r2.LIZIZ(r1, r5, r0, r6)
            Y.ACListenerS50S0100000_13 r1 = new Y.ACListenerS50S0100000_13
            r0 = 300(0x12c, float:4.2E-43)
            r1.<init>(r8, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r6, r1)
        L7a:
            boolean r0 = com.ss.android.ugc.aweme.feed.pad.exp.FeedLargeScreenAdaption.LIZJ()
            if (r0 == 0) goto L92
            int r0 = com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.managers.v2.LargeScreenRightSizeHelper.LIZ
            androidx.fragment.app.Fragment r0 = r8.getFragment()
            if (r0 == 0) goto L8c
            android.view.View r7 = r0.getView()
        L8c:
            com.ss.android.ugc.aweme.compat.nullable.Observer r0 = com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.managers.v2.LargeScreenRightSizeHelper.LIZ(r7)
            r8.g = r0
        L92:
            return
        L93:
            r6 = r7
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.feed.autoplay.PadMFAutoPlayComponent.LLIIIL():void");
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [X.0YC9, java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i2, State state, Bundle bundle, C039G c039g, boolean z) {
        View view;
        super.run(i2, state, bundle, c039g, z);
        if (i2 == 201) {
            if (this.d == null) {
                ?? r1 = new OnUIPlayListener() { // from class: X.0YC9
                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                        return OnUIPlayListener.CC.$default$getWrapperedListener(this);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onBufferedPercent(String str, long j, int i3) {
                        OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i3);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
                        OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onBuffering(String str, boolean z2) {
                        OnUIPlayListener.CC.$default$onBuffering(this, str, z2);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onBuffering(String str, boolean z2, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onBuffering(this, str, z2, playerEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onBuffering(boolean z2) {
                        OnUIPlayListener.CC.$default$onBuffering(this, z2);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onCompleteLoaded(String str, boolean z2) {
                        OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z2);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onDecoderBuffering(String str, boolean z2) {
                        OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z2);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onDecoderBuffering(String str, boolean z2, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z2, playerEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onDecoderBuffering(boolean z2) {
                        OnUIPlayListener.CC.$default$onDecoderBuffering(this, z2);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onFrameAboutToBeRendered(int i3, long j, long j2, Map map) {
                        OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i3, j, j2, map);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i3) {
                        OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i3);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
                        OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPausePlay(String str) {
                        OnUIPlayListener.CC.$default$onPausePlay(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayCompleted(String str) {
                        OnUIPlayListener.CC.$default$onPlayCompleted(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayCompleted(String str, int i3) {
                        OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i3);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
                        OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                        OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
                        OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayPause(String str) {
                        OnUIPlayListener.CC.$default$onPlayPause(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayPrepare(String str) {
                        OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayPrepared(String str) {
                        OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayProgressChange(float f) {
                        OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2) {
                        OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z2) {
                        OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z2);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayRelease(String str) {
                        OnUIPlayListener.CC.$default$onPlayRelease(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayStop(String str) {
                        OnUIPlayListener.CC.$default$onPlayStop(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
                        OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayStop(String str, boolean z2) {
                        OnUIPlayListener.CC.$default$onPlayStop(this, str, z2);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayerInternalEvent(String str, int i3, JSONObject jSONObject) {
                        OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i3, jSONObject);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlaying(String str) {
                        OnUIPlayListener.CC.$default$onPlaying(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPreRenderSessionMissed(String str) {
                        OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPreparePlay(String str) {
                        OnUIPlayListener.CC.$default$onPreparePlay(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                        OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                        OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onResumePlay(String str) {
                        OnUIPlayListener.CC.$default$onResumePlay(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                        OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
                        OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onSeekEnd(String str, boolean z2) {
                        OnUIPlayListener.CC.$default$onSeekEnd(this, str, z2);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onSeekStart(String str, int i3, float f) {
                        OnUIPlayListener.CC.$default$onSeekStart(this, str, i3, f);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onSpeedChanged(String str, float f) {
                        OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i3) {
                        OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i3);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onVideoSizeChanged(String str, int i3, int i4) {
                        OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i3, i4);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                        if (!PadMFAutoPlayComponent.h && ((Boolean) PadAutoplayOptExperiment.LIZIZ.getValue()).booleanValue()) {
                            PadMFAutoPlayComponent.h = true;
                            this.a.LLIIIL();
                        }
                        C20092213cj.b.LJI(this);
                    }
                };
                this.d = r1;
                C20092213cj.b.LJFF(r1);
            }
            if (h) {
                LLIIIL();
            }
            C1259950imc c1259950imc = C997103oM.LIZ;
            Lazy lazy = PadAutoPlayKeva.LIZ;
            c1259950imc.LIZIZ("is_auto_slide_on", Integer.valueOf(PadAutoPlayKeva.LIZ("pad_auto_play_enable_key", C1BTL.LIZIZ.LJIIIZ()) ? 1 : 0));
            return;
        }
        if (i2 == 202) {
            if (h) {
                LLIIIZ();
                return;
            }
            return;
        }
        if (i2 == 203) {
            Fragment fragment = getFragment();
            if (fragment != null && (view = fragment.getView()) != null && IPadCommonServiceDelegate.INSTANCE.isPad() && C1BTL.LIZIZ.LJ()) {
                C807040VeV c807040VeV = C807040VeV.LIZ;
                FeedRightMenu feedRightMenu = FeedRightMenu.AUTO_PLAY;
                C807250Veq c807250VeqLIZLLL = C2265751DfW.LIZIZ.LIZLLL(getActivity());
                c807040VeV.getClass();
                C807040VeV.LIZ(feedRightMenu, view, null, c807250VeqLIZLLL);
                return;
            }
            return;
        }
        if (i2 == 204 && h) {
            C1BTL.LIZIZ.LJI(getActivity());
            Observer<BreakPointUpdate> observer = this.g;
            if (observer != null) {
                DuxWindowAdaptManager.INSTANCE.getClass();
                DuxWindowAdaptManager.LJIJ(observer);
            }
        }
    }
}
