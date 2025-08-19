package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend;

import X.C019E;
import X.C09DR;
import X.C09HA;
import X.C09HI;
import X.C09LB;
import X.C1689170twu;
import X.C1689190tww;
import X.C1689470txO;
import X.C1689490txQ;
import X.C1690910tzi;
import X.C1693080u3D;
import X.C1693090u3E;
import X.C1693280u3X;
import X.C1693430u3m;
import X.C1695330u6q;
import X.C1695730u7U;
import X.C1697760uAl;
import X.C1CZ5;
import X.C1CZH;
import X.C2383109Fi;
import X.C2383509Fm;
import X.C2384009Fr;
import X.C2384309Fu;
import X.C2385209Gd;
import X.C2392609Iz;
import X.C778570UZg;
import X.InterfaceC1684230tow;
import X.InterfaceC1684530tpQ;
import X.InterfaceC1685070tqI;
import X.InterfaceC1685090tqK;
import X.InterfaceC1689750txq;
import Y.ACListenerS18S0200000_4;
import Y.AObjectS170S0100000_33;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.coroutines.CoroutinesUitlsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.RecommendVideoPresenterV2;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.RecommendVideoPresenterV2$tryShowBlurView$1;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntFeedItemType;
import com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDataVM;
import com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDynamicDataVM;
import com.ss.android.ugc.aweme.lvideo.theater.player.LVTBasePlayerPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.player.LVTPlayerViewModel;
import com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.payment.PaymentService;
import com.ss.android.ugc.aweme.payment.api.IPaymentService;
import com.ss.android.ugc.aweme.payment.utils.PaymentStatusMonitorHelper;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.playlet.service.IPlayletActivityStartService;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS300S0300000_26;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class RecommendVideoPresenterV2 extends LVTBasePlayerPresenter<RecommendVideoVHV2> implements InterfaceC1689750txq {
    public static final /* synthetic */ KProperty<Object>[] y;
    public final Fragment h;
    public final C2392609Iz i;
    public final C2392609Iz j;
    public final C2392609Iz k;
    public final C2392609Iz l;

    /* renamed from: m, reason: collision with root package name */
    public final C2392609Iz f11148m;
    public final TransmitHandler n;
    public boolean o;
    public HolderRootVM p;
    public InterfaceC1685090tqK q;
    public InterfaceC1684530tpQ r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public Bitmap f11149t;
    public final C1689170twu u;
    public final C1689190tww v;
    public C2383509Fm w;
    public boolean x;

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
    public final void onPreparePlay(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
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

    @Override // com.ss.android.ugc.aweme.lvideo.theater.player.LVTBasePlayerPresenter
    public final TrackUtils.Module U() {
        return TrackUtils.Module.MAIN_RECOMMEND_V2;
    }

    @Override // X.InterfaceC1689750txq
    public final void onPrepared() {
        T();
    }

    public final Aweme getAweme() {
        C2383509Fm c2383509Fm = this.w;
        if (c2383509Fm != null) {
            return c2383509Fm.b;
        }
        return null;
    }

    public final LVTPlayerViewModel i0() {
        return (LVTPlayerViewModel) this.i.LIZIZ(y[0]);
    }

    public final C09HI k0() {
        return (C09HI) this.j.LIZIZ(y[1]);
    }

    @Override // X.InterfaceC1689750txq
    public final void onPause() {
        MutableLiveData<Boolean> mutableLiveData;
        HolderRootVM holderRootVM = this.p;
        if (holderRootVM != null && (mutableLiveData = holderRootVM.c) != null) {
            mutableLiveData.setValue(Boolean.FALSE);
        }
        b0();
    }

    @Override // X.InterfaceC1689750txq
    public final void onResume() {
        MutableLiveData<Boolean> mutableLiveData;
        HolderRootVM holderRootVM = this.p;
        if (holderRootVM != null && (mutableLiveData = holderRootVM.c) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
        HolderRootVM holderRootVM2 = this.p;
        if (holderRootVM2 != null) {
            holderRootVM2.l.setValue(Boolean.FALSE);
        }
        c0();
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.player.LVTBasePlayerPresenter, com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        InterfaceC1684530tpQ interfaceC1684530tpQ = this.r;
        if (interfaceC1684530tpQ != null) {
            interfaceC1684530tpQ.reset();
        }
        this.r = null;
        InterfaceC1685090tqK interfaceC1685090tqK = this.q;
        if (interfaceC1685090tqK != null) {
            interfaceC1685090tqK.release();
        }
        this.q = null;
        this.s = -1.0f;
        this.f11149t = null;
    }

    public final void pausePlay() {
        MutableLiveData<Boolean> mutableLiveData;
        C09DR player;
        InterfaceC1684230tow interfaceC1684230tow = this.a;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            player.pause();
        }
        HolderRootVM holderRootVM = this.p;
        if (holderRootVM != null && (mutableLiveData = holderRootVM.c) != null) {
            mutableLiveData.setValue(Boolean.FALSE);
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void onPlayStop() {
        MutableLiveData<Boolean> mutableLiveData;
        HolderRootVM holderRootVM = this.p;
        if (holderRootVM != null && (mutableLiveData = holderRootVM.c) != null) {
            mutableLiveData.setValue(Boolean.FALSE);
        }
        d0();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecommendVideoPresenterV2.class, "playerVM", "getPlayerVM()Lcom/ss/android/ugc/aweme/lvideo/theater/player/LVTPlayerViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecommendVideoPresenterV2.class, "trackVM", "getTrackVM()Lcom/ss/android/ugc/aweme/lvideo/theater/LVTTrackFragmentVM;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RecommendVideoPresenterV2.class, "guideVM", "getGuideVM()Lcom/ss/android/ugc/aweme/lvideo/theater/guide/LVTGuideViewModel;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(RecommendVideoPresenterV2.class, "theaterDataVM", "getTheaterDataVM()Lcom/ss/android/ugc/aweme/lvideo/theater/newui/viewmodel/TheaterDataVM;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(RecommendVideoPresenterV2.class, "theaterDynamicDataVM", "getTheaterDynamicDataVM()Lcom/ss/android/ugc/aweme/lvideo/theater/newui/viewmodel/TheaterDynamicDataVM;", 0);
        Reflection.property1(propertyReference1Impl5);
        y = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // X.InterfaceC1689750txq
    public final void onPlayCompleted() {
        String aid;
        StateFlow<Boolean> stateFlow;
        Aweme aweme;
        MutableLiveData<Boolean> mutableLiveData;
        this.x = false;
        HolderRootVM holderRootVM = this.p;
        if (holderRootVM != null && (mutableLiveData = holderRootVM.k) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
        Aweme aweme2 = getAweme();
        if (aweme2 == null || (aid = aweme2.getAid()) == null) {
            aid = "";
        }
        LVTPlayerViewModel lVTPlayerViewModelI0 = i0();
        if (lVTPlayerViewModelI0 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("recommend:");
            sb.append(aid);
            lVTPlayerViewModelI0.dl1(StringBuilderCache.release(sb));
        }
        HolderRootVM holderRootVM2 = this.p;
        if (holderRootVM2 != null && (stateFlow = holderRootVM2.f) != null && stateFlow.getValue().booleanValue() && (aweme = getAweme()) != null) {
            q0(aweme);
        }
    }

    public final void o0() {
        EntFeedItemType entFeedItemType;
        String aid;
        SeriesStructV2 seriesStructV2;
        String str;
        String aid2;
        if (!this.h.isAdded()) {
            return;
        }
        C2383509Fm c2383509Fm = this.w;
        String aid3 = null;
        if (c2383509Fm != null && (entFeedItemType = c2383509Fm.a) != null) {
            int i = C2384009Fr.LIZ[entFeedItemType.ordinal()];
            if (i != 1 && i != 2) {
                if (i == 3) {
                    this.x = true;
                    IPlayletActivityStartService iPlayletActivityStartServiceActivity = PlayletServiceProvider.INSTANCE.activity();
                    Context context = getQContext().context();
                    PlayletVideoParam playletVideoParam = new PlayletVideoParam();
                    Aweme aweme = getAweme();
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    playletVideoParam.setAid(aid);
                    Aweme aweme2 = getAweme();
                    if (aweme2 != null) {
                        seriesStructV2 = aweme2.seriesInfo;
                    } else {
                        seriesStructV2 = null;
                    }
                    playletVideoParam.setSeriesInfo(seriesStructV2);
                    C09HI c09hiK0 = k0();
                    if (c09hiK0 != null) {
                        str = c09hiK0.g;
                    } else {
                        str = null;
                    }
                    playletVideoParam.setPreviousPage(str);
                    RecommendVideoVHV2.s.getClass();
                    playletVideoParam.setEnterSource(RecommendVideoVHV2.u.getValue());
                    playletVideoParam.setFeedPlayletBar(true);
                    Aweme aweme3 = getAweme();
                    if (aweme3 != null) {
                        aid2 = aweme3.getAid();
                    } else {
                        aid2 = null;
                    }
                    playletVideoParam.setFeedGroupIdForPlayletVideo(aid2);
                    Aweme aweme4 = getAweme();
                    if (aweme4 != null) {
                        aid3 = aweme4.getAid();
                    }
                    iPlayletActivityStartServiceActivity.startVideoPlayActivity(context, playletVideoParam, aid3);
                    return;
                }
                return;
            }
            this.x = true;
            Aweme aweme5 = getAweme();
            if (aweme5 != null) {
                IRelatedVideoService.Companion.get().LJJIJIIJIL(C1695730u7U.LJIIZILJ(getAweme()), aweme5, C1695730u7U.LJIJJLI(getAweme()), 0L);
            }
            Context context2 = getQContext().context();
            Fragment fragment = this.h;
            Aweme aweme6 = getAweme();
            boolean zLIZ = C019E.LIZ();
            C2392609Iz c2392609Iz = this.f11148m;
            KProperty<Object>[] kPropertyArr = y;
            C09HA.LIZ(context2, fragment, aweme6, zLIZ, (TheaterDynamicDataVM) c2392609Iz.LIZIZ(kPropertyArr[4]), (TheaterDataVM) this.l.LIZIZ(kPropertyArr[3]), k0(), null, new ALambdaS835S0100000_4(this, 540), 128);
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void onRenderFirstFrame() {
        Aweme aweme;
        IResolution[] iResolutionArrLIZ;
        String string;
        Aweme aweme2;
        IResolution currentResolution;
        String str;
        C09DR player;
        C09DR player2;
        C1689490txQ playInfo;
        C09DR player3;
        C1689490txQ playInfo2;
        IResolution currentResolution2;
        C09DR player4;
        C1689470txO videoInfo;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        a0();
        HolderRootVM holderRootVM = this.p;
        if (holderRootVM != null && (mutableLiveData2 = holderRootVM.c) != null) {
            mutableLiveData2.setValue(Boolean.TRUE);
        }
        HolderRootVM holderRootVM2 = this.p;
        if (holderRootVM2 != null && (mutableLiveData = holderRootVM2.k) != null) {
            mutableLiveData.setValue(Boolean.FALSE);
        }
        HolderRootVM holderRootVM3 = this.p;
        if (holderRootVM3 != null) {
            holderRootVM3.l.setValue(Boolean.FALSE);
        }
        C2383509Fm c2383509Fm = this.w;
        if (c2383509Fm != null && (aweme = c2383509Fm.b) != null && aweme.isCopyRightLongVideo()) {
            IRelatedVideoService.Companion companion = IRelatedVideoService.Companion;
            IRelatedVideoService iRelatedVideoService = companion.get();
            InterfaceC1684230tow interfaceC1684230tow = this.a;
            String str2 = null;
            if (interfaceC1684230tow != null && (player4 = interfaceC1684230tow.getPlayer()) != null && (videoInfo = player4.getVideoInfo()) != null) {
                iResolutionArrLIZ = videoInfo.LIZ();
            } else {
                iResolutionArrLIZ = null;
            }
            IResolution lastSelectResolution = iRelatedVideoService.getLastSelectResolution(iResolutionArrLIZ);
            if (lastSelectResolution != null) {
                InterfaceC1684230tow interfaceC1684230tow2 = this.a;
                if (interfaceC1684230tow2 != null && (player3 = interfaceC1684230tow2.getPlayer()) != null && (playInfo2 = player3.getPlayInfo()) != null && (currentResolution2 = playInfo2.getCurrentResolution()) != null) {
                    string = currentResolution2.toString();
                } else {
                    string = null;
                }
                if (!TextUtils.equals(string, lastSelectResolution.toString())) {
                    IRelatedVideoService iRelatedVideoService2 = companion.get();
                    C2383509Fm c2383509Fm2 = this.w;
                    if (c2383509Fm2 != null) {
                        aweme2 = c2383509Fm2.b;
                    } else {
                        aweme2 = null;
                    }
                    InterfaceC1684230tow interfaceC1684230tow3 = this.a;
                    if (interfaceC1684230tow3 != null && (player2 = interfaceC1684230tow3.getPlayer()) != null && (playInfo = player2.getPlayInfo()) != null) {
                        currentResolution = playInfo.getCurrentResolution();
                    } else {
                        currentResolution = null;
                    }
                    C09HI c09hiK0 = k0();
                    if (c09hiK0 != null) {
                        str = c09hiK0.g;
                    } else {
                        str = null;
                    }
                    C09HI c09hiK02 = k0();
                    if (c09hiK02 != null) {
                        str2 = c09hiK02.h;
                    }
                    iRelatedVideoService2.logChangeResolutionByRecord(aweme2, currentResolution, lastSelectResolution, str, str2);
                    InterfaceC1684230tow interfaceC1684230tow4 = this.a;
                    if (interfaceC1684230tow4 != null && (player = interfaceC1684230tow4.getPlayer()) != null) {
                        player.LJIL(lastSelectResolution);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void Ya(DPlayerState newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(boolean z) {
        OnUIPlayListener.CC.$default$onBuffering(this, z);
        if (z) {
            X();
        } else {
            Y();
        }
        HolderRootVM holderRootVM = this.p;
        if (holderRootVM != null) {
            holderRootVM.l.setValue(Boolean.valueOf(z));
        }
    }

    public final Long n0(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        LVTPlayerViewModel lVTPlayerViewModelI0 = i0();
        if (lVTPlayerViewModelI0 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("recommend:");
            sb.append(aid);
            return lVTPlayerViewModelI0.Zk1(StringBuilderCache.release(sb));
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0twu] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0tww] */
    public RecommendVideoPresenterV2(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.h = fragment;
        this.i = new C2392609Iz(new ALambdaS300S0300000_26(fragment, new ALambdaS835S0100000_4(fragment, 570), (Function0) null, 9));
        this.j = new C2392609Iz(new ALambdaS300S0300000_26(fragment, new ALambdaS835S0100000_4(fragment, 570), (Function0) null, 10));
        this.k = new C2392609Iz(new ALambdaS300S0300000_26(fragment, new ALambdaS835S0100000_4(fragment, 570), (Function0) null, 11));
        this.l = new C2392609Iz(new ALambdaS300S0300000_26(fragment, new ALambdaS835S0100000_4(fragment, 570), (Function0) null, 12));
        this.f11148m = new C2392609Iz(new ALambdaS300S0300000_26(fragment, new ALambdaS835S0100000_4(fragment, 570), (Function0) null, 13));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RecommendVideoPresenterV2_<init>_mainHandler");
        this.n = transmitHandler;
        this.s = -1.0f;
        this.u = new C1CZ5() { // from class: X.0twu
            @Override // X.C1CZ5
            public final void LJI(Long l) {
            }

            @Override // X.C1CZ5
            public final void LJIJI() {
            }

            @Override // X.C1CZ5
            public final void LJLJJI(C1670160tSF params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJJ(C1694230u54 params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJJI(C1694220u53 params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJJJLZIJ(C964790b6Y params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C1CZ5
            public final void LJFF(C1694220u53 params) {
                MutableLiveData<Boolean> mutableLiveData;
                Intrinsics.checkNotNullParameter(params, "params");
                HolderRootVM holderRootVM = this.a.p;
                if (holderRootVM != null && (mutableLiveData = holderRootVM.r) != null) {
                    mutableLiveData.setValue(Boolean.TRUE);
                }
            }

            @Override // X.C1CZ5
            public final void LJII(C960790b06 params) {
                MutableLiveData<Long> mutableLiveData;
                Intrinsics.checkNotNullParameter(params, "params");
                HolderRootVM holderRootVM = this.a.p;
                if (holderRootVM != null && (mutableLiveData = holderRootVM.q) != null) {
                    mutableLiveData.setValue(Long.valueOf(params.LIZ));
                }
            }

            @Override // X.C1CZ5
            public final void LJIIJ(C960800b07 params) {
                MutableLiveData<Long> mutableLiveData;
                Intrinsics.checkNotNullParameter(params, "params");
                HolderRootVM holderRootVM = this.a.p;
                if (holderRootVM != null && (mutableLiveData = holderRootVM.p) != null) {
                    mutableLiveData.setValue(Long.valueOf(params.LIZ));
                }
            }

            @Override // X.C1CZ5
            public final void LJIILJJIL(C1695330u6q paymentData) {
                Aweme aweme;
                Intrinsics.checkNotNullParameter(paymentData, "paymentData");
                C2383509Fm c2383509Fm = this.a.w;
                if (c2383509Fm != null && (aweme = c2383509Fm.b) != null) {
                    C1693430u3m.LIZIZ.LIZIZ(aweme, paymentData);
                }
            }

            @Override // X.C1CZ5
            public final void LJIILIIL(C1684710tpi params) {
                RecommendVideoPresenterV2 recommendVideoPresenterV2;
                Bitmap bitmap;
                MutableLiveData<Pair<C1684710tpi, Bitmap>> mutableLiveData;
                Intrinsics.checkNotNullParameter(params, "params");
                if (this.a.s >= 0.0f && Math.abs(r1 - params.LIZJ) <= 0.001d && (bitmap = (recommendVideoPresenterV2 = this.a).f11149t) != null) {
                    HolderRootVM holderRootVM = recommendVideoPresenterV2.p;
                    if (holderRootVM != null && (mutableLiveData = holderRootVM.s) != null) {
                        mutableLiveData.setValue(new Pair<>(params, bitmap));
                        return;
                    }
                    return;
                }
                RecommendVideoPresenterV2 recommendVideoPresenterV22 = this.a;
                recommendVideoPresenterV22.s = params.LIZJ;
                recommendVideoPresenterV22.n.post(new RecommendVideoPresenterV2$tryShowBlurView$1(recommendVideoPresenterV22, params, 2));
            }
        };
        this.v = new C1CZH() { // from class: X.0tww
            @Override // X.C1CZH
            public final void pause() {
                this.a.pausePlay();
            }

            @Override // X.C1CZH
            public final void play() {
                Aweme aweme;
                RecommendVideoPresenterV2 recommendVideoPresenterV2 = this.a;
                C2383509Fm c2383509Fm = recommendVideoPresenterV2.w;
                if (c2383509Fm != null && (aweme = c2383509Fm.b) != null) {
                    recommendVideoPresenterV2.q0(aweme);
                }
            }
        };
        this.x = true;
    }

    public final void p0(String id) {
        C09DR player;
        C1689490txQ playInfo;
        String aid;
        String str;
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        String str2;
        LVideoBriefStruct lVideoBriefStruct2;
        AlbumInfoStruct albumInfoStruct;
        Intrinsics.checkNotNullParameter(id, "id");
        InterfaceC1684230tow interfaceC1684230tow = this.a;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null && (playInfo = player.getPlayInfo()) != null) {
            long currentPosition = playInfo.getCurrentPosition();
            if (currentPosition > 0) {
                LVTPlayerViewModel lVTPlayerViewModelI0 = i0();
                if (lVTPlayerViewModelI0 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("recommend:");
                    sb.append(id);
                    lVTPlayerViewModelI0.bl1(currentPosition, StringBuilderCache.release(sb));
                }
                if (getAweme() != null && i0() != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("recommend:");
                    sb2.append(id);
                    String strRelease = StringBuilderCache.release(sb2);
                    Aweme aweme = getAweme();
                    Intrinsics.checkNotNull(aweme);
                    Aweme aweme2 = getAweme();
                    String str3 = "";
                    if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                        aid = "";
                    }
                    Aweme aweme3 = getAweme();
                    if (aweme3 == null || (lVideoBriefStruct2 = aweme3.lvideoBrief) == null || (albumInfoStruct = lVideoBriefStruct2.albumInfo) == null || (str = albumInfoStruct.albumId) == null) {
                        str = "";
                    }
                    Aweme aweme4 = getAweme();
                    if (aweme4 != null && (lVideoBriefStruct = aweme4.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null && (str2 = episodeInfoStructNew.episodeId) != null) {
                        str3 = str2;
                    }
                    LVTPlayerViewModel lVTPlayerViewModelI02 = i0();
                    Intrinsics.checkNotNull(lVTPlayerViewModelI02);
                    C1690910tzi.LIZJ(strRelease, aweme, aid, str, str3, currentPosition, false, false, lVTPlayerViewModelI02);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x005a A[PHI: r2
      0x005a: PHI (r2v4 long) = (r2v3 long), (r2v7 long) binds: [B:35:0x0057, B:29:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void q0(com.ss.android.ugc.aweme.feed.model.Aweme r8) {
        /*
            r7 = this;
            X.0tow r0 = r7.a
            r2 = 0
            if (r0 == 0) goto L5d
            X.09DR r0 = r0.getPlayer()
            if (r0 == 0) goto L5d
            com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState r1 = r0.getPlayerState()
        Lf:
            com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState r0 = com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState.STATE_PREPARE
            if (r1 == r0) goto La1
            X.0tow r0 = r7.a
            if (r0 == 0) goto L21
            X.09DR r0 = r0.getPlayer()
            if (r0 == 0) goto L21
            com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState r2 = r0.getPlayerState()
        L21:
            com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState r0 = com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState.STATE_PLAYING
            if (r2 == r0) goto La1
            X.0uAl r4 = X.C1697760uAl.LIZIZ
            boolean r0 = r4.LJI(r8)
            if (r0 == 0) goto L5f
            r5 = 0
            if (r8 == 0) goto L54
            com.ss.ugc.aweme.PreviewConfig r0 = X.C1693090u3E.LIZIZ(r8)
            if (r0 == 0) goto L54
            long r1 = r0.endTime
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 <= 0) goto L54
            if (r8 == 0) goto L54
            com.ss.ugc.aweme.PreviewConfig r0 = X.C1693090u3E.LIZIZ(r8)
            if (r0 == 0) goto L55
            long r2 = r0.endTime
        L47:
            com.ss.ugc.aweme.PreviewConfig r0 = X.C1693090u3E.LIZIZ(r8)
            if (r0 == 0) goto L5a
            long r0 = r0.startTime
        L4f:
            long r2 = r2 - r0
            int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r0 > 0) goto L5f
        L54:
            return
        L55:
            r2 = 0
            if (r8 == 0) goto L5a
            goto L47
        L5a:
            r0 = 0
            goto L4f
        L5d:
            r1 = r2
            goto Lf
        L5f:
            boolean r0 = r4.LIZIZ(r8)
            if (r0 == 0) goto L6c
            boolean r0 = r4.LJI(r8)
            if (r0 != 0) goto L6c
            return
        L6c:
            r0 = 0
            r7.o = r0
            X.0tow r0 = r7.a
            if (r0 == 0) goto La1
            X.09DR r3 = r0.getPlayer()
            if (r3 == 0) goto La1
            X.0txB r2 = X.InterfaceC1685040tqF.LIZIZ
            kotlin.jvm.internal.ALambdaS506S0200000_33 r1 = new kotlin.jvm.internal.ALambdaS506S0200000_33
            r0 = 39
            r1.<init>(r7, r8, r0)
            X.13ez r0 = r2.LIZIZ(r8, r1)
            r3.LJJLJ(r0)
            com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM r0 = r7.p
            if (r0 == 0) goto L96
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r0.f11152m
            if (r1 == 0) goto L96
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.setValue(r0)
        L96:
            com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM r0 = r7.p
            if (r0 == 0) goto La1
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r0.l
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.setValue(r0)
        La1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.RecommendVideoPresenterV2.q0(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.player.LVTBasePlayerPresenter
    public final void Z(final QModel qModel) {
        HolderRootVM holderRootVM;
        StateFlow<C2384309Fu> stateFlow;
        Flow flowOnEach;
        MutableLiveData mutableLiveData;
        PaymentStatusMonitorHelper paymentStatusMonitorHelperLJIIL;
        String str;
        String str2;
        Activity activity;
        String str3;
        String str4;
        InterfaceC1685090tqK interfaceC1685090tqKLJIILIIL;
        String str5;
        C09DR player;
        C09DR player2;
        InterfaceC1684230tow interfaceC1684230tow = this.a;
        if (interfaceC1684230tow != null && (player2 = interfaceC1684230tow.getPlayer()) != null) {
            player2.LJLZ(this);
        }
        if (!(qModel instanceof C2383509Fm)) {
            return;
        }
        C2383509Fm c2383509Fm = (C2383509Fm) qModel;
        C2383109Fi c2383109Fi = c2383509Fm.h;
        if (c2383109Fi != null) {
            try {
                holderRootVM = (HolderRootVM) new ViewModelProvider(c2383109Fi, c2383109Fi.c).get(HolderRootVM.class);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lv.th.new5.fac.blo.rec2.rec137", "gholvm", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            holderRootVM = null;
        }
        this.p = holderRootVM;
        this.w = c2383509Fm;
        final String json = GsonUtil.toJson(c2383509Fm.d);
        InterfaceC1684230tow interfaceC1684230tow2 = this.a;
        if (interfaceC1684230tow2 != null && (player = interfaceC1684230tow2.getPlayer()) != null) {
            player.LJJLIIIJLLLLLLLZ(new InterfaceC1685070tqI() { // from class: X.09H5
                @Override // X.InterfaceC1685070tqI
                public final boolean LIZ() {
                    return true;
                }

                @Override // X.InterfaceC1685070tqI
                public final boolean LIZIZ() {
                    return true;
                }

                @Override // X.InterfaceC1685070tqI
                public final boolean LIZJ() {
                    return true;
                }

                @Override // X.InterfaceC1685070tqI
                public final void LIZLLL() {
                }

                @Override // X.InterfaceC1685070tqI
                public final boolean LJ() {
                    return false;
                }

                @Override // X.InterfaceC1685070tqI
                public final Map<String, Object> onReportVideoPlayEvent() {
                    return null;
                }

                @Override // X.InterfaceC1685070tqI
                public final Map<String, Object> onReportVideoPlayTimeEvent() {
                    return null;
                }

                @Override // X.InterfaceC1685070tqI
                public final Map<String, Object> onReportVideoPlayFinishEvent() {
                    Aweme aweme;
                    C09HI c09hiK0;
                    if (this.h.isAdded() && (aweme = this.getAweme()) != null && (c09hiK0 = this.k0()) != null) {
                        String aid = aweme.getAid();
                        if (aid == null) {
                            aid = String.valueOf(aweme.hashCode());
                        }
                        c09hiK0.onItemEvent(aid, "finish");
                    }
                    return null;
                }

                @Override // X.InterfaceC1685070tqI
                public final Map<String, Object> commonParams() {
                    String str6;
                    String str7;
                    String str8;
                    String aid;
                    String str9;
                    Integer numValueOf;
                    String strLJIIZILJ;
                    String strLJIJJLI;
                    Long lValueOf;
                    Integer numValueOf2;
                    String strLJIIJ;
                    EntertainmentProductStruct entertainmentProductStruct;
                    String str10;
                    Aweme aweme;
                    String strLJIJI;
                    String seriesId;
                    String authorUid;
                    String str11;
                    String str12;
                    String str13;
                    String str14;
                    String str15;
                    String str16;
                    C09HI c09hiK0;
                    Pair[] pairArr = new Pair[22];
                    int i = 0;
                    pairArr[0] = TuplesKt.to("log_pb", json);
                    C09HI c09hiK02 = this.k0();
                    String str17 = null;
                    if (c09hiK02 != null) {
                        str6 = c09hiK02.g;
                    } else {
                        str6 = null;
                    }
                    pairArr[1] = TuplesKt.to("enter_from", str6);
                    this.getClass();
                    pairArr[2] = TuplesKt.to("module", TrackUtils.Module.MAIN_RECOMMEND_V2.getValue());
                    C09HI c09hiK03 = this.k0();
                    if (c09hiK03 != null) {
                        str7 = c09hiK03.h;
                    } else {
                        str7 = null;
                    }
                    pairArr[3] = TuplesKt.to("previous_page", str7);
                    C09HI c09hiK04 = this.k0();
                    if (c09hiK04 != null) {
                        str8 = c09hiK04.a;
                    } else {
                        str8 = null;
                    }
                    pairArr[4] = TuplesKt.to("entrance", str8);
                    Aweme aweme2 = ((C2383509Fm) qModel).b;
                    if (aweme2 != null) {
                        aid = aweme2.getAid();
                    } else {
                        aid = null;
                    }
                    pairArr[5] = TuplesKt.to("group_id", aid);
                    if (this.o) {
                        str9 = LiveAudienceAvatarConfig.DEFAULT;
                    } else {
                        str9 = "auto";
                    }
                    pairArr[6] = TuplesKt.to("play_mode", str9);
                    pairArr[7] = TuplesKt.to("is_landscape_status", 0);
                    Aweme aweme3 = ((C2383509Fm) qModel).b;
                    if (aweme3 != null) {
                        numValueOf = Integer.valueOf(C1695730u7U.LJJIFFI(aweme3));
                    } else {
                        numValueOf = null;
                    }
                    pairArr[8] = TuplesKt.to("group_source", numValueOf);
                    Aweme aweme4 = ((C2383509Fm) qModel).b;
                    if (aweme4 != null) {
                        strLJIIZILJ = C1695730u7U.LJIIZILJ(aweme4);
                    } else {
                        strLJIIZILJ = null;
                    }
                    pairArr[9] = TuplesKt.to("album_id", strLJIIZILJ);
                    RecommendVideoPresenterV2 recommendVideoPresenterV2 = this;
                    Aweme aweme5 = recommendVideoPresenterV2.getAweme();
                    if (aweme5 != null && recommendVideoPresenterV2.h.isAdded() && (c09hiK0 = recommendVideoPresenterV2.k0()) != null) {
                        String aid2 = aweme5.getAid();
                        if (aid2 == null) {
                            aid2 = String.valueOf(aweme5.hashCode());
                        }
                        if (c09hiK0.dl1(aid2, "finish")) {
                            i = 1;
                        }
                    }
                    pairArr[10] = TuplesKt.to("is_replay", Integer.valueOf(i));
                    Aweme aweme6 = ((C2383509Fm) qModel).b;
                    if (aweme6 != null) {
                        strLJIJJLI = C1695730u7U.LJIJJLI(aweme6);
                    } else {
                        strLJIJJLI = null;
                    }
                    pairArr[11] = TuplesKt.to("episode_id", strLJIJJLI);
                    Aweme aweme7 = ((C2383509Fm) qModel).b;
                    if (aweme7 != null) {
                        lValueOf = Long.valueOf(C1695730u7U.LJJ(aweme7));
                    } else {
                        lValueOf = null;
                    }
                    pairArr[12] = TuplesKt.to("episode_type", lValueOf);
                    Aweme aweme8 = ((C2383509Fm) qModel).b;
                    if (aweme8 != null) {
                        numValueOf2 = Integer.valueOf(C1695730u7U.LJIIJJI(aweme8));
                    } else {
                        numValueOf2 = null;
                    }
                    pairArr[13] = TuplesKt.to("payment_type", numValueOf2);
                    Aweme aweme9 = ((C2383509Fm) qModel).b;
                    if (aweme9 != null) {
                        strLJIIJ = C1695730u7U.LJIIJ(aweme9);
                    } else {
                        strLJIIJ = null;
                    }
                    pairArr[14] = TuplesKt.to("lv_payment_status", strLJIIJ);
                    Aweme aweme10 = ((C2383509Fm) qModel).b;
                    if (aweme10 != null) {
                        entertainmentProductStruct = aweme10.entertainmentProductInfo;
                    } else {
                        entertainmentProductStruct = null;
                    }
                    pairArr[15] = TuplesKt.to("free_type", TrackUtils.LIZ(entertainmentProductStruct));
                    C09HI c09hiK05 = this.k0();
                    if (c09hiK05 != null) {
                        str10 = c09hiK05.i;
                    } else {
                        str10 = null;
                    }
                    pairArr[16] = TuplesKt.to("sub_tab_type", str10);
                    C1697760uAl c1697760uAl = C1697760uAl.LIZIZ;
                    C2383509Fm c2383509Fm2 = this.w;
                    if (c2383509Fm2 != null) {
                        aweme = c2383509Fm2.b;
                    } else {
                        aweme = null;
                    }
                    pairArr[17] = TuplesKt.to("is_trailer", Integer.valueOf(c1697760uAl.LIZIZ(aweme) ? 1 : 0));
                    Aweme aweme11 = ((C2383509Fm) qModel).b;
                    if (aweme11 != null) {
                        strLJIJI = C1695730u7U.LJIJI(aweme11);
                    } else {
                        strLJIJI = null;
                    }
                    pairArr[18] = TuplesKt.to("album_type", strLJIJI);
                    Aweme aweme12 = ((C2383509Fm) qModel).b;
                    if (aweme12 != null) {
                        seriesId = aweme12.getSeriesId();
                    } else {
                        seriesId = null;
                    }
                    pairArr[19] = TuplesKt.to("playlet_id", seriesId);
                    Aweme aweme13 = ((C2383509Fm) qModel).b;
                    if (aweme13 != null) {
                        authorUid = aweme13.getAuthorUid();
                    } else {
                        authorUid = null;
                    }
                    pairArr[20] = TuplesKt.to("author_id", authorUid);
                    Aweme aweme14 = ((C2383509Fm) qModel).b;
                    if (aweme14 != null) {
                        str11 = aweme14.respFrom;
                    } else {
                        str11 = null;
                    }
                    pairArr[21] = TuplesKt.to("lvideo_play_action_type", str11);
                    Map<String, Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                    RecommendVideoPresenterV2 recommendVideoPresenterV22 = this;
                    C09HI c09hiK06 = recommendVideoPresenterV22.k0();
                    if (c09hiK06 != null) {
                        str12 = c09hiK06.b;
                    } else {
                        str12 = null;
                    }
                    if (StringUtilsKt.isNonNullOrEmpty(str12)) {
                        mapMutableMapOf.put("parent_group_id", str12);
                    }
                    C09HI c09hiK07 = recommendVideoPresenterV22.k0();
                    if (c09hiK07 != null) {
                        str13 = c09hiK07.c;
                    } else {
                        str13 = null;
                    }
                    if (StringUtilsKt.isNonNullOrEmpty(str13)) {
                        mapMutableMapOf.put("parent_author_id", str13);
                    }
                    C09HI c09hiK08 = recommendVideoPresenterV22.k0();
                    if (c09hiK08 != null) {
                        str14 = c09hiK08.d;
                    } else {
                        str14 = null;
                    }
                    if (StringUtilsKt.isNonNullOrEmpty(str14)) {
                        mapMutableMapOf.put("parent_video_is_following", str14);
                    }
                    C09HI c09hiK09 = recommendVideoPresenterV22.k0();
                    if (c09hiK09 != null) {
                        str15 = c09hiK09.e;
                    } else {
                        str15 = null;
                    }
                    if (StringUtilsKt.isNonNullOrEmpty(str15)) {
                        mapMutableMapOf.put("activity_id", str15);
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
                    C2383509Fm c2383509Fm3 = recommendVideoPresenterV22.w;
                    C09HI c09hiK010 = recommendVideoPresenterV22.k0();
                    if (c09hiK010 != null) {
                        str16 = c09hiK010.g;
                    } else {
                        str16 = null;
                    }
                    C09HI c09hiK011 = recommendVideoPresenterV22.k0();
                    if (c09hiK011 != null) {
                        str17 = c09hiK011.h;
                    }
                    C09G0.LIZLLL(eventMapBuilderNewBuilder, c2383509Fm3, str16, str17);
                    Map<? extends String, ? extends Object> mapBuilder = eventMapBuilderNewBuilder.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                    mapMutableMapOf.putAll(mapBuilder);
                    return mapMutableMapOf;
                }
            });
        }
        Aweme aweme = c2383509Fm.b;
        if (aweme != null && (C1693080u3D.LIZLLL(aweme) || C1693080u3D.LJIIJ(aweme) || (C1693080u3D.LIZLLL(getAweme()) && !C1693090u3E.LJIIJ(getAweme())))) {
            StringBuilder sb = StringBuilderCache.get();
            HolderRootVM holderRootVM2 = this.p;
            if (holderRootVM2 != null) {
                str3 = holderRootVM2.n;
            } else {
                str3 = null;
            }
            sb.append(str3);
            sb.append('_');
            C09HI c09hiK0 = k0();
            if (c09hiK0 != null) {
                str4 = c09hiK0.h;
            } else {
                str4 = null;
            }
            sb.append(str4);
            String strRelease = StringBuilderCache.release(sb);
            C1695330u6q c1695330u6qLIZLLL = C1693430u3m.LIZIZ.LIZLLL(aweme);
            if (c1695330u6qLIZLLL != null) {
                IPaymentService iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL();
                if (iPaymentServiceLJIILJJIL != null) {
                    C1693280u3X c1693280u3X = new C1693280u3X(c1695330u6qLIZLLL, strRelease);
                    c1693280u3X.LIZJ = getQContext().context();
                    c1693280u3X.LIZLLL = this.v;
                    C778570UZg c778570UZg = C778570UZg.LIZIZ;
                    C09HI c09hiK02 = k0();
                    if (c09hiK02 != null) {
                        str5 = c09hiK02.h;
                    } else {
                        str5 = null;
                    }
                    c1693280u3X.LJ = c778570UZg.LIZ(aweme, "theater_feed", str5, null, null, false);
                    interfaceC1685090tqKLJIILIIL = iPaymentServiceLJIILJJIL.LJIILIIL(c1693280u3X.LIZ());
                } else {
                    interfaceC1685090tqKLJIILIIL = null;
                }
                this.q = interfaceC1685090tqKLJIILIIL;
                if (interfaceC1685090tqKLJIILIIL != null) {
                    interfaceC1685090tqKLJIILIIL.LIZLLL(this.u);
                }
            }
        }
        Aweme aweme2 = c2383509Fm.b;
        if (aweme2 != null) {
            IPaymentService iPaymentServiceLJIILJJIL2 = PaymentService.LJIILJJIL();
            if (iPaymentServiceLJIILJJIL2 != null) {
                C1695330u6q c1695330u6qLIZLLL2 = C1693430u3m.LIZIZ.LIZLLL(aweme2);
                HolderRootVM holderRootVM3 = this.p;
                if (holderRootVM3 == null || (str = holderRootVM3.o) == null) {
                    str = "";
                }
                C778570UZg c778570UZg2 = C778570UZg.LIZIZ;
                C09HI c09hiK03 = k0();
                if (c09hiK03 != null) {
                    str2 = c09hiK03.h;
                } else {
                    str2 = null;
                }
                Map mapLIZ = c778570UZg2.LIZ(aweme2, "theater_feed", str2, null, null, false);
                Context context = getQContext().context();
                if (context instanceof Activity) {
                    activity = (Activity) context;
                } else {
                    activity = null;
                }
                paymentStatusMonitorHelperLJIIL = iPaymentServiceLJIILJJIL2.LJIIL(activity, c1695330u6qLIZLLL2, str, mapLIZ);
            } else {
                paymentStatusMonitorHelperLJIIL = null;
            }
            this.r = paymentStatusMonitorHelperLJIIL;
        }
        View view = V().LIZIZ().itemView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4ct_res_0x7f0ac51a);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS18S0200000_4(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 248));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.smu);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS18S0200000_4(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, this, 249));
        LifecycleOwner lifecycleOwner = c2383509Fm.j;
        if (lifecycleOwner != null) {
            HolderRootVM holderRootVM4 = this.p;
            if (holderRootVM4 != null && (mutableLiveData = holderRootVM4.b) != null) {
                mutableLiveData.observe(lifecycleOwner, new C2385209Gd(new ALambdaS888S0100000_4(this, 554)));
            }
            HolderRootVM holderRootVM5 = this.p;
            if (holderRootVM5 != null && (stateFlow = holderRootVM5.e) != null && (flowOnEach = FlowKt.onEach(stateFlow, new RecommendVideoPresenterV2$observeVM$2(c2383509Fm, this, null))) != null) {
                CoroutinesUitlsKt.LIZ(flowOnEach, LifecycleOwnerKt.getLifecycleScope(lifecycleOwner));
            }
            C09LB c09lb = (C09LB) this.k.LIZIZ(y[2]);
            if (c09lb != null) {
                c09lb.Yk1(lifecycleOwner, new AObjectS170S0100000_33(this, 269));
            }
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void LLILZ(long j, long j2) {
        MutableLiveData<Long> mutableLiveData;
        HolderRootVM holderRootVM = this.p;
        if (holderRootVM != null && (mutableLiveData = holderRootVM.j) != null) {
            mutableLiveData.setValue(Long.valueOf(j));
        }
        InterfaceC1685090tqK interfaceC1685090tqK = this.q;
        if (interfaceC1685090tqK != null) {
            interfaceC1685090tqK.LJIIIZ(j / j2, j);
        }
    }

    public final void m0(C2384309Fu c2384309Fu, Aweme aweme) {
        Activity activity;
        Window window;
        MutableLiveData<Boolean> mutableLiveData;
        QLiveData<Boolean> qLiveData;
        Activity activity2;
        Window window2;
        boolean z = c2384309Fu.LIZ;
        CardContextState.TriggerReason triggerReason = null;
        if (z && C1697760uAl.LIZIZ.LJIIL(aweme)) {
            Context context = getQContext().context();
            if ((context instanceof Activity) && (activity2 = (Activity) context) != null && (window2 = activity2.getWindow()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, 8192);
            }
        } else {
            Context context2 = getQContext().context();
            if ((context2 instanceof Activity) && (activity = (Activity) context2) != null && (window = activity.getWindow()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 8192);
            }
        }
        if (z) {
            InterfaceC1685090tqK interfaceC1685090tqK = this.q;
            if (interfaceC1685090tqK != null) {
                interfaceC1685090tqK.onShow();
            }
            InterfaceC1684530tpQ interfaceC1684530tpQ = this.r;
            if (interfaceC1684530tpQ != null) {
                interfaceC1684530tpQ.LIZ();
            }
            C09LB c09lb = (C09LB) this.k.LIZIZ(y[2]);
            if (c09lb == null || (qLiveData = c09lb.c) == null || (!Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE))) {
                q0(aweme);
                return;
            }
            return;
        }
        CardContextState cardContextState = c2384309Fu.LIZIZ;
        if (cardContextState != null) {
            triggerReason = cardContextState.LIZIZ;
        }
        if (triggerReason != CardContextState.TriggerReason.LIFECYCLE) {
            this.x = false;
        } else {
            this.x = true;
        }
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        p0(aid);
        InterfaceC1684530tpQ interfaceC1684530tpQ2 = this.r;
        if (interfaceC1684530tpQ2 != null) {
            interfaceC1684530tpQ2.reset();
        }
        InterfaceC1685090tqK interfaceC1685090tqK2 = this.q;
        if (interfaceC1685090tqK2 != null) {
            interfaceC1685090tqK2.onHide();
        }
        HolderRootVM holderRootVM = this.p;
        if (holderRootVM != null && (mutableLiveData = holderRootVM.r) != null) {
            mutableLiveData.setValue(Boolean.FALSE);
        }
        pausePlay();
    }
}
