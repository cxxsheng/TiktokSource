package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter;

import X.AnonymousClass1454;
import X.C09CE;
import X.C09DR;
import X.C0HHR;
import X.C1695730u7U;
import X.C16EO;
import X.C1972707hK;
import X.C2290608rV;
import X.C2307808uH;
import X.C2315108vS;
import X.C817760Vvn;
import X.InterfaceC1684230tow;
import X.InterfaceC1689750txq;
import Y.ACListenerS42S0100000_4;
import android.animation.Animator;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OLandscapePlayPausePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public class OLandscapePlayPausePresenter extends LandscapeFragmentBasePresenter {
    public boolean u;
    public final int v;
    public final int w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    public void LLLIILIL() {
    }

    public int LLLILZ() {
        return this.v;
    }

    public int LLLILZJ() {
        return this.w;
    }

    public final Animator LLLIL() {
        Object value = this.x.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Animator) value;
    }

    public void LLLJ() {
        getQuery().image(R.drawable.__res_0x7f084435);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OLandscapePlayPausePresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.v = R.drawable.__res_0x7f08442a;
        this.w = R.drawable.__res_0x7f08442b;
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 368));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 369));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 367));
    }

    public static void LLLJIL(OLandscapePlayPausePresenter oLandscapePlayPausePresenter) {
        DPlayerState playerState;
        C09DR player;
        FragmentActivity activity;
        Fragment fragment = oLandscapePlayPausePresenter.getQContext().getFragment();
        if (fragment != null && (activity = fragment.getActivity()) != null && activity.isFinishing()) {
            return;
        }
        Pair<Integer, Boolean> value = oLandscapePlayPausePresenter.LLJZIJLIL().f1300X.getValue();
        if (value != null && value.getSecond().booleanValue()) {
            return;
        }
        oLandscapePlayPausePresenter.LLLIILIL();
        InterfaceC1684230tow interfaceC1684230tow = oLandscapePlayPausePresenter.h;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            playerState = player.getPlayerState();
        } else {
            playerState = null;
        }
        if (playerState == DPlayerState.STATE_PLAYING) {
            oLandscapePlayPausePresenter.getQuery().image(oLandscapePlayPausePresenter.LLLILZ());
            AhaUtil.Companion.getClass();
            C0HHR.LIZ(oLandscapePlayPausePresenter.getView(), C817760Vvn.LJFF(R.string.__res_0x7f11556a));
        } else {
            oLandscapePlayPausePresenter.getQuery().image(oLandscapePlayPausePresenter.LLLILZJ());
            AhaUtil.Companion.getClass();
            C0HHR.LIZ(oLandscapePlayPausePresenter.getView(), C817760Vvn.LJFF(R.string.__res_0x7f115579));
        }
        if (!oLandscapePlayPausePresenter.u || !Intrinsics.areEqual(oLandscapePlayPausePresenter.LLJLLL().a.getValue(), Boolean.TRUE)) {
            return;
        }
        oLandscapePlayPausePresenter.u = false;
        oLandscapePlayPausePresenter.getView().sendAccessibilityEvent(32768);
    }

    public final void LLLIZZ(String str) {
        InterfaceC1684230tow interfaceC1684230tow;
        C09DR player;
        DPlayerState playerState;
        Aweme aweme;
        Aweme aweme2;
        C09DR player2;
        Aweme aweme3;
        C09DR player3;
        Pair<Integer, Boolean> value = LLJZIJLIL().f1300X.getValue();
        if ((value == null || !value.getSecond().booleanValue()) && (interfaceC1684230tow = this.h) != null && (player = interfaceC1684230tow.getPlayer()) != null && (playerState = player.getPlayerState()) != null) {
            DPlayerState dPlayerState = DPlayerState.STATE_PLAYING;
            Boolean boolValueOf = null;
            if (playerState == dPlayerState || playerState == DPlayerState.STATE_BUFFERING || playerState == DPlayerState.STATE_PAUSED) {
                AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
                FragmentActivity fragmentActivityActivity = getQContext().activity();
                String str2 = LLJZ().y1;
                LandscapeFeedItem landscapeFeedItem = LLJZ().A;
                if (landscapeFeedItem != null) {
                    aweme = landscapeFeedItem.getAweme();
                } else {
                    aweme = null;
                }
                anonymousClass1454.LJIJJ(fragmentActivityActivity, aweme, str2);
            }
            if (playerState != dPlayerState && playerState != DPlayerState.STATE_BUFFERING) {
                if (playerState == DPlayerState.STATE_PAUSED) {
                    InterfaceC1684230tow interfaceC1684230tow2 = this.h;
                    if (interfaceC1684230tow2 != null && (player3 = interfaceC1684230tow2.getPlayer()) != null) {
                        player3.resume();
                    }
                    LandscapeFeedItem landscapeFeedItem2 = this.l;
                    if (landscapeFeedItem2 != null && (aweme3 = landscapeFeedItem2.getAweme()) != null) {
                        LandscapeFeedItem landscapeFeedItem3 = this.l;
                        String str3 = LLJZ().g1;
                        HashMap<String, String> mapLLJLILLLLZIIL = LLJLILLLLZIIL();
                        EventMapBuilder eventMapBuilder = new EventMapBuilder();
                        eventMapBuilder.appendParam("enter_from", str3);
                        eventMapBuilder.appendParam("group_id", aweme3.getAid());
                        eventMapBuilder.appendParam("author_id", aweme3.getAuthorUid());
                        eventMapBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme3)));
                        eventMapBuilder.appendParam("is_landscape_status", 1);
                        if (landscapeFeedItem3 != null) {
                            boolValueOf = Boolean.valueOf(landscapeFeedItem3.isFirst());
                        }
                        eventMapBuilder.appendParam("is_landscape_first", C2315108vS.LIZJ(boolValueOf));
                        eventMapBuilder.appendParam("enter_method", str);
                        eventMapBuilder.appendParam("album_id", C1695730u7U.LJIIZILJ(aweme3));
                        eventMapBuilder.appendParam("group_source", C1695730u7U.LJJIFFI(aweme3));
                        eventMapBuilder.appendParam("episode_type", C1695730u7U.LJJ(aweme3));
                        eventMapBuilder.appendParam("episode_id", C1695730u7U.LJIJJLI(aweme3));
                        eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) mapLLJLILLLLZIIL);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_video_play", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "logClickVideoPlay", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/longervideo/landscape/model/LandscapeFeedItem;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V", "0");
                        return;
                    }
                    return;
                }
                return;
            }
            InterfaceC1684230tow interfaceC1684230tow3 = this.h;
            if (interfaceC1684230tow3 != null && (player2 = interfaceC1684230tow3.getPlayer()) != null) {
                player2.pause();
            }
            LandscapeFeedItem landscapeFeedItem4 = this.l;
            if (landscapeFeedItem4 == null || (aweme2 = landscapeFeedItem4.getAweme()) == null) {
                return;
            }
            C09CE.LJJIIJ(aweme2, this.l, LLJZ().g1, str, LLJLILLLLZIIL());
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        C09DR player;
        Intrinsics.checkNotNullParameter(view, "view");
        InterfaceC1684230tow interfaceC1684230tow = this.h;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            player.LJLZ(new InterfaceC1689750txq() { // from class: X.0Xwf
                @Override // X.InterfaceC1689750txq
                public final void LJIILL() {
                }

                @Override // X.InterfaceC1689750txq
                public final void LJIJ() {
                }

                @Override // X.InterfaceC1689750txq
                public final void LJJZZIII(boolean z) {
                }

                @Override // X.InterfaceC1689750txq
                public final void LJLLJ(float f) {
                }

                @Override // X.InterfaceC1689750txq
                public final void LJLLLLLL(float f, int i) {
                }

                @Override // X.InterfaceC1689750txq
                public final void LLILZ(long j, long j2) {
                }

                @Override // X.InterfaceC1689750txq
                public final void O0(BarrageMaskData barrageMaskData) {
                }

                @Override // X.InterfaceC1689750txq
                public final void X0() {
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                    return OnUIPlayListener.CC.$default$getWrapperedListener(this);
                }

                @Override // X.InterfaceC1689750txq
                public final void j1() {
                }

                @Override // X.InterfaceC1689750txq
                public final void jr(int i, long j) {
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
                    OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
                    OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onBuffering(String str, boolean z) {
                    OnUIPlayListener.CC.$default$onBuffering(this, str, z);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onBuffering(boolean z) {
                    OnUIPlayListener.CC.$default$onBuffering(this, z);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
                    OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
                    OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onDecoderBuffering(boolean z) {
                    OnUIPlayListener.CC.$default$onDecoderBuffering(this, z);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
                    OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                    OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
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

                @Override // X.InterfaceC1689750txq
                public final void onPlayCompleted() {
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayCompleted(String str) {
                    OnUIPlayListener.CC.$default$onPlayCompleted(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayCompleted(String str, int i) {
                    OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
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
                public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
                    OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayRelease(String str) {
                    OnUIPlayListener.CC.$default$onPlayRelease(this, str);
                }

                @Override // X.InterfaceC1689750txq
                public final void onPlayStop() {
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
                public final /* synthetic */ void onPlayStop(String str, boolean z) {
                    OnUIPlayListener.CC.$default$onPlayStop(this, str, z);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                    OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlaying(String str) {
                    OnUIPlayListener.CC.$default$onPlaying(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
                }

                @Override // X.InterfaceC1689750txq
                public final void onPreRenderReady(String str) {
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

                @Override // X.InterfaceC1689750txq
                public final void onPrepared() {
                }

                @Override // X.InterfaceC1689750txq
                public final void onPreparing() {
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                    OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                    OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                    OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
                }

                @Override // X.InterfaceC1689750txq
                public final void onReplay() {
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
                public final /* synthetic */ void onSeekEnd(String str, boolean z) {
                    OnUIPlayListener.CC.$default$onSeekEnd(this, str, z);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onSeekStart(String str, int i, float f) {
                    OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onSpeedChanged(String str, float f) {
                    OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                    OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
                    OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
                }

                @Override // X.InterfaceC1689750txq
                public final void onPause() {
                    OLandscapePlayPausePresenter.LLLJIL(this.a);
                }

                @Override // X.InterfaceC1689750txq
                public final void onResume() {
                    OLandscapePlayPausePresenter.LLLJIL(this.a);
                }

                @Override // X.InterfaceC1689750txq
                public final void onRenderFirstFrame() {
                    OLandscapePlayPausePresenter.LLLJIL(this.a);
                }

                @Override // X.InterfaceC1689750txq
                public final void Ya(DPlayerState newState) {
                    Intrinsics.checkNotNullParameter(newState, "newState");
                }
            });
        }
        getQuery().clickListener(new ACListenerS42S0100000_4(this, 398));
        LLJZIJLIL().V.observe(getQContext().lifecycleOwner(), new C2290608rV(new ALambdaS888S0100000_4(this, 346)));
        LLJZIJLIL().f1300X.observe(getQContext().lifecycleOwner(), new C2290608rV(new ALambdaS477S0200000_4(this, view, 52)));
        LLJZIJLIL().P2.observe(getQContext().lifecycleOwner(), new C2290608rV(new ALambdaS888S0100000_4(this, 347)));
        LLLJIL(this);
        AhaUtil.Companion.getClass();
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f11556a);
        C2307808uH.LIZ(getQuery(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        C0HHR.LIZ(view, strLJFF);
    }
}
