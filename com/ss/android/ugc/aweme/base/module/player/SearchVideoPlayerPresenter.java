package com.ss.android.ugc.aweme.base.module.player;

import X.C012D;
import X.C098S;
import X.C0LOC;
import X.C0M4G;
import X.C0Y11;
import X.C0Y16;
import X.C0Y1B;
import X.C0Y1L;
import X.C0Y4Z;
import X.C0Y5E;
import X.C0Y5K;
import X.C0YVD;
import X.C0YWY;
import X.C0Z1W;
import X.C1181120gjT;
import X.C1299460joL;
import X.C13S7;
import X.C1683800toF;
import X.C1693360u3f;
import X.C20058113Tk;
import X.C2266291DgO;
import X.C2380391I0c;
import X.C2380421I0f;
import X.C2380511I0o;
import X.C281380Ath;
import X.C281400Atj;
import X.C3265018i;
import X.C507590Jog;
import X.C778560UZf;
import X.C845103Bu;
import X.C860660Xin;
import X.C860980XjJ;
import X.C860990XjK;
import X.C861040XjP;
import X.C861150Xja;
import X.C861490Xk8;
import X.C861520XkB;
import X.C861530XkC;
import X.C861540XkD;
import X.C861550XkE;
import X.C862390Xla;
import X.C863720Xnj;
import X.C864690XpI;
import X.C865370XqO;
import X.C865420XqT;
import X.C865460XqX;
import X.C865720Xqx;
import X.C868020Xuf;
import X.C868030Xug;
import X.C868170Xuu;
import X.C868180Xuv;
import X.C868190Xuw;
import X.C869110XwQ;
import X.C870700Xyz;
import X.C870990XzS;
import X.C871930Y2i;
import X.C872240Y3n;
import X.C878690YSi;
import X.C879910YXa;
import X.C880740Ya5;
import X.C883320YeF;
import X.C890720YqB;
import X.InterfaceC1181330gjo;
import X.InterfaceC20093313cu;
import X.InterfaceC20176913qO;
import X.InterfaceC862100Xl7;
import X.InterfaceC867960XuZ;
import X.InterfaceC872300Y3t;
import X.InterfaceC873680Y9b;
import Y.AObjectS159S0100000_21;
import android.app.Activity;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.CardLifeCycle;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.experiment.OppoCrossTalkOptimize;
import com.ss.android.ugc.aweme.base.module.player.SearchVideoPlayer;
import com.ss.android.ugc.aweme.base.module.player.SearchVideoPlayerPresenter;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commercialize.search.service.CommercialFlowFeedService;
import com.ss.android.ugc.aweme.discover.absettings.PlayInfoMemoryLeakOpt;
import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumOuterSilence;
import com.ss.android.ugc.aweme.discover.absettings.SearchTextureViewSizeSettings;
import com.ss.android.ugc.aweme.discover.absettings.SearchVideoAutoPlayFixExperiment;
import com.ss.android.ugc.aweme.feed.adapter.FeedRecallHelper;
import com.ss.android.ugc.aweme.feed.bl.PlayStatusHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.flowfeed.adapter.FlowFeedPlayerHolder;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.flowfeed.vh.ab.SearchVideoCardObserveEarPhoneFix;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.player.ab.abs.FlowFeedPlayOptUseSingletonExperiment;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.absettings.SearchPaymentSegmentDistribute;
import com.ss.android.ugc.aweme.search.abtest.experiment.NewHubbleHomePageSearchPlan;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchVideoBusinessDataPlayOptExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchVideoPlayWayWithAutoAfterAllDataExp;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.AutoPlayConfig;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.SearchColumnDynamicAddViewExp;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCommandManager;
import com.ss.android.ugc.aweme.search.monitor.TraceType;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import com.ss.ugc.aweme.ImageAlbumMusicInfo;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchVideoPlayerPresenter extends SearchBasePresenter implements OnUIPlayListener, WeakHandler.IHandler, InterfaceC872300Y3t, InterfaceC873680Y9b, InterfaceC20176913qO {
    public ViewGroup l;

    /* renamed from: m, reason: collision with root package name */
    public KeepSurfaceTextureView f8639m;
    public FrameLayout n;
    public boolean o;
    public SearchVideoPlayer p;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f8640t;
    public boolean u;
    public int v;
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 84));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 83));
    public final C865720Xqx k = new InterfaceC867960XuZ() { // from class: X.0Xqx
        @Override // X.InterfaceC867960XuZ
        public final void LIZ(IPlayerManager iPlayerManager) {
            IPlayerManager iPlayerManager2;
            C865370XqO c865370XqOU;
            QLiveData<Unit> qLiveData;
            SearchVideoPlayer searchVideoPlayer = this.LIZ.p;
            if (searchVideoPlayer != null) {
                iPlayerManager2 = searchVideoPlayer.LJIIIIZZ;
            } else {
                iPlayerManager2 = null;
            }
            if (Intrinsics.areEqual(iPlayerManager2, iPlayerManager) && (c865370XqOU = this.LIZ.U()) != null && (qLiveData = c865370XqOU.r) != null) {
                qLiveData.postValue(null);
            }
        }
    };
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 79));
    public final AObjectS159S0100000_21 r = new AObjectS159S0100000_21(this, 57);
    public final boolean w = C012D.LIZ;
    public final Lazy x = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 80));
    public final AObjectS159S0100000_21 y = new AObjectS159S0100000_21(this, 62);
    public final AObjectS159S0100000_21 z = new AObjectS159S0100000_21(this, 59);
    public final AObjectS159S0100000_21 A = new AObjectS159S0100000_21(this, 58);
    public final C845103Bu B = C845103Bu.a;
    public final AObjectS159S0100000_21 C = new AObjectS159S0100000_21(this, 60);
    public final AObjectS159S0100000_21 D = new AObjectS159S0100000_21(this, 56);
    public final AObjectS159S0100000_21 E = new AObjectS159S0100000_21(this, 55);
    public final AObjectS159S0100000_21 F = new AObjectS159S0100000_21(this, 61);
    public final AObjectS159S0100000_21 G = new AObjectS159S0100000_21(this, 53);
    public final AObjectS159S0100000_21 H = new AObjectS159S0100000_21(this, 54);
    public C281400Atj I = new C281400Atj(new ALambdaS852S0100000_21(this, 77), new ALambdaS852S0100000_21(this, 78));

    /* renamed from: J, reason: collision with root package name */
    public final Function1<String, Unit> f8638J = new ALambdaS905S0100000_21(this, 7);
    public long K = -1;

    @Override // X.InterfaceC873680Y9b
    public final void LLIFFJFJJ() {
    }

    @Override // X.InterfaceC872300Y3t
    public final /* synthetic */ Object getAdapter() {
        return null;
    }

    @Override // X.InterfaceC872300Y3t
    public final /* synthetic */ Fragment getContainerFragment() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
        return OnUIPlayListener.CC.$default$getWrapperedListener(this);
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
    public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompleted(String str, int i) {
        OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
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
    public final /* synthetic */ void onPlayPrepared(String str) {
        OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayProgressChange(float f) {
        OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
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
    public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
        OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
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

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
    }

    @Override // X.InterfaceC20176913qO
    public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
        OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
    }

    @Override // X.InterfaceC873680Y9b
    public final View LJJLIIIJLLLLLLLZ() {
        return this.l;
    }

    @Override // X.InterfaceC873680Y9b
    public final String M1() {
        return T(getAweme());
    }

    public final WeakHandler e0() {
        return (WeakHandler) this.x.getValue();
    }

    @Override // X.InterfaceC872300Y3t
    public final Context getContext() {
        return getQContext().context();
    }

    @Override // X.InterfaceC872300Y3t
    public final boolean M() {
        InterfaceC872300Y3t interfaceC872300Y3t = (InterfaceC872300Y3t) this.q.getValue();
        if (interfaceC872300Y3t == null || !interfaceC872300Y3t.M()) {
            return false;
        }
        return true;
    }

    public final boolean c0() {
        String eventType;
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null) {
            eventType = searchCardParams.getEventType();
        } else {
            eventType = null;
        }
        if (Intrinsics.areEqual(eventType, "homepage_search_result") && NewHubbleHomePageSearchPlan.LIZ()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC872300Y3t
    public final String getIdentifier() {
        String identifier;
        InterfaceC862100Xl7 interfaceC862100Xl7;
        InterfaceC872300Y3t interfaceC872300Y3tLJIJI;
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null && (interfaceC862100Xl7 = searchCardParams.a) != null && (interfaceC872300Y3tLJIJI = interfaceC862100Xl7.LJIJI()) != null) {
            identifier = interfaceC872300Y3tLJIJI.getIdentifier();
        } else {
            identifier = null;
        }
        Intrinsics.checkNotNull(identifier);
        return identifier;
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceDestroyed() {
        QLiveData<Unit> qLiveData;
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null && (qLiveData = c865370XqOU.v) != null) {
            qLiveData.postValue(null);
        }
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC873680Y9b
    public final void releaseMedia() {
        QLiveData<C868190Xuw> qLiveData;
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null && (qLiveData = c865370XqOU.p) != 0) {
            qLiveData.postValue(new C860990XjK() { // from class: X.0Xuw
            });
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[pauseMedia] form media center ");
        sb.append(T(getAweme()));
        C1181120gjT.LIZ("SearchPlayerPresenter", StringBuilderCache.release(sb));
        pauseVideo();
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLIIIJLJLI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[playMedia] context play media ");
        sb.append(T(getAweme()));
        C1181120gjT.LIZ("SearchPlayerPresenter", StringBuilderCache.release(sb));
        m0(getAweme(), new ALambdaS905S0100000_21(this, 11));
    }

    public final boolean f0() {
        C863720Xnj c863720Xnj;
        if (SearchColumnDynamicAddViewExp.LIZ()) {
            SearchCardParams searchCardParams = this.h;
            String str = null;
            if (searchCardParams != null && (c863720Xnj = searchCardParams.V) != null && c863720Xnj.LIZ() != null) {
                SearchCardParams searchCardParams2 = this.h;
                if (searchCardParams2 != null) {
                    str = searchCardParams2.q;
                }
                if (Intrinsics.areEqual(str, "dual")) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC872300Y3t
    public final boolean isActive() {
        CardLifeCycle.CARD_LIFE_STATE value;
        SearchCardParams searchCardParams;
        InterfaceC862100Xl7 interfaceC862100Xl7;
        InterfaceC872300Y3t interfaceC872300Y3tLJIJI;
        QArchLiveData<CardLifeCycle.CARD_LIFE_STATE> qArchLiveData;
        CardLifeCycle cardLifeCycle = (CardLifeCycle) this.b.getValue();
        if (cardLifeCycle != null && (qArchLiveData = cardLifeCycle.a) != null) {
            value = qArchLiveData.getValue();
        } else {
            value = null;
        }
        if (value != CardLifeCycle.CARD_LIFE_STATE.CARD_ATTACH || (searchCardParams = this.h) == null || (interfaceC862100Xl7 = searchCardParams.a) == null || (interfaceC872300Y3tLJIJI = interfaceC862100Xl7.LJIJI()) == null || !interfaceC872300Y3tLJIJI.isActive()) {
            return false;
        }
        return true;
    }

    public final void r0() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[playVideoImmediately] ");
        sb.append(T(getAweme()));
        C1181120gjT.LIZ("SearchPlayerPresenter", StringBuilderCache.release(sb));
        QmiHandler.removeMessages2(e0(), 16);
        Message message = new Message();
        message.what = 16;
        message.obj = getAweme();
        e0().sendMessage(message);
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Z() {
        C863720Xnj c863720Xnj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onCardViewAttach] ");
        sb.append(T(getAweme()));
        C1181120gjT.LIZ("SearchPlayerPresenter", StringBuilderCache.release(sb));
        this.o = true;
        SearchMediaCenter.LIZ.LJIILJJIL(this);
        SearchVideoPlayer searchVideoPlayer = this.p;
        if (searchVideoPlayer != null) {
            searchVideoPlayer.LIZ(this);
        }
        SearchCardParams searchCardParams = this.h;
        String str = null;
        if (searchCardParams != null && (c863720Xnj = searchCardParams.V) != null && c863720Xnj.LIZ() != null) {
            SearchCardParams searchCardParams2 = this.h;
            if (searchCardParams2 != null) {
                str = searchCardParams2.q;
            }
            if (Intrinsics.areEqual(str, "dual")) {
                return;
            }
        }
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0Xl0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC862100Xl7 interfaceC862100Xl7;
                a0 scrollStateManager;
                SearchCardParams searchCardParams3 = this.a.h;
                if (searchCardParams3 != null && (interfaceC862100Xl7 = searchCardParams3.a) != null && (scrollStateManager = interfaceC862100Xl7.getScrollStateManager()) != null) {
                    scrollStateManager.LJII();
                }
            }
        });
    }

    public final void k0() {
        String simpleName;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if ((currentActivity instanceof FragmentActivity) && ((currentActivity instanceof InterfaceC1181330gjo) || !SearchVideoCardObserveEarPhoneFix.getEnable())) {
            FragmentActivity fragmentActivity = (FragmentActivity) currentActivity;
            C0M4G.LIZ(fragmentActivity).g.observe(fragmentActivity, new C507590Jog(this.f8638J));
            return;
        }
        Throwable th = new Throwable("Current Activity is Not SearchResultActivity");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Current Activity is");
        if (currentActivity != null) {
            simpleName = currentActivity.getClass().getSimpleName();
        } else {
            simpleName = "null";
        }
        sb.append(simpleName);
        EnsureManager.ensureNotReachHere(th, StringBuilderCache.release(sb));
    }

    public final void n0() {
        final String str;
        ConcurrentHashMap<String, QLiveData<Boolean>> concurrentHashMap;
        C863720Xnj c863720Xnj;
        SearchVideoPlayer searchVideoPlayer = this.p;
        if (searchVideoPlayer != null) {
            searchVideoPlayer.LJFF();
        }
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams == null || (c863720Xnj = searchCardParams.V) == null || (str = c863720Xnj.LIZJ) == null) {
            str = "";
        }
        C862390Xla c862390XlaV = V();
        if (c862390XlaV != null && (concurrentHashMap = c862390XlaV.c) != null) {
            if (!concurrentHashMap.contains(str)) {
                concurrentHashMap.put(str, C0Y5K.LIZ());
            }
            QLiveData<Boolean> qLiveData = concurrentHashMap.get(str);
            if (qLiveData != null) {
                qLiveData.postValue(Boolean.FALSE);
            }
        }
        e0().post(new Runnable() { // from class: X.0XlY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                QLiveData<Integer> qLiveData2;
                IPlayerManager iPlayerManager;
                float fLongValue;
                ConcurrentHashMap<String, Long> concurrentHashMap2;
                Long l;
                SearchVideoPlayerPresenter searchVideoPlayerPresenter = this.a;
                SearchVideoPlayer searchVideoPlayer2 = searchVideoPlayerPresenter.p;
                if (searchVideoPlayer2 != null && (iPlayerManager = searchVideoPlayer2.LJIIIIZZ) != null) {
                    C862390Xla c862390XlaV2 = searchVideoPlayerPresenter.V();
                    if (c862390XlaV2 != null && (concurrentHashMap2 = c862390XlaV2.d) != null && (l = concurrentHashMap2.get(str)) != null) {
                        fLongValue = l.longValue();
                    } else {
                        fLongValue = 0.0f;
                    }
                    iPlayerManager.seek(fLongValue);
                }
                C862390Xla c862390XlaV3 = this.a.V();
                if (c862390XlaV3 != null && (qLiveData2 = c862390XlaV3.a) != null) {
                    qLiveData2.postValue(0);
                }
            }
        });
    }

    public final void pauseVideo() {
        SearchVideoPlayer searchVideoPlayer;
        final C880740Ya5 c880740Ya5;
        QmiHandler.removeMessages2(e0(), 16);
        SearchCardParams searchCardParams = this.h;
        C0Y11 c0y11LIZLLL = null;
        if (searchCardParams != null) {
            c0y11LIZLLL = searchCardParams.LIZLLL();
        }
        if ((c0y11LIZLLL instanceof C880740Ya5) && (c880740Ya5 = (C880740Ya5) c0y11LIZLLL) != null) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0Xut
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c880740Ya5.jb();
                }
            });
        }
        CommentService.LIZ.getClass();
        if (!CommentServiceImpl.LLLL().LJZI(getQContext().context()) && (searchVideoPlayer = this.p) != null) {
            searchVideoPlayer.LJFF();
        }
    }

    public final void q0() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[playVideoDelayed] ");
        sb.append(T(getAweme()));
        C1181120gjT.LIZ("SearchPlayerPresenter", StringBuilderCache.release(sb));
        if (f0()) {
            d0();
        }
        QmiHandler.removeMessages2(e0(), 16);
        Message message = new Message();
        message.what = 16;
        message.obj = getAweme();
        e0().sendMessageDelayed(message, 50L);
    }

    public final void s0() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[removePlayShareInfo] hasRecordPlayTime:");
        sb.append(false);
        sb.append(' ');
        sb.append(T(getAweme()));
        C1181120gjT.LIZ("SearchPlayerPresenter", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[removePlayShareInfo] failed ");
        sb2.append(T(getAweme()));
        C1181120gjT.LIZ("SearchPlayerPresenter", StringBuilderCache.release(sb2));
    }

    public final void u0() {
        p pVar;
        IPlayerManager iPlayerManager;
        SearchVideoPlayer searchVideoPlayer = this.p;
        Integer numValueOf = null;
        if (searchVideoPlayer != null && (pVar = searchVideoPlayer.LJIIIZ) != null && (iPlayerManager = pVar.LJI) != null) {
            C865460XqX c865460XqX = (C865460XqX) getQContext().vmOfManager(C865460XqX.class);
            long currentPosition = iPlayerManager.getCurrentPosition();
            if (c865460XqX != null) {
                c865460XqX.Yk1(currentPosition);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[setIaaProgress] position:");
            sb.append(currentPosition);
            sb.append(" iaaVm:");
            if (c865460XqX != null) {
                numValueOf = Integer.valueOf(c865460XqX.hashCode());
            }
            sb.append(numValueOf);
            sb.append(' ');
            sb.append(T(getAweme()));
            C1181120gjT.LIZ("SearchPlayerPresenter", StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
    @Override // X.InterfaceC873680Y9b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ() {
        /*
            r6 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[contextPause] "
            r1.append(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.getAweme()
            java.lang.String r0 = r6.T(r0)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r4 = "SearchPlayerPresenter"
            X.C1181120gjT.LIZ(r4, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.getAweme()
            java.lang.String r5 = ""
            if (r0 == 0) goto L2b
            java.lang.String r2 = r0.getAid()
            if (r2 != 0) goto L2c
        L2b:
            r2 = r5
        L2c:
            com.ss.android.ugc.aweme.discover.metrics.video.SearchVideoPlayExperienceState r1 = com.ss.android.ugc.aweme.discover.metrics.video.SearchVideoPlayExperienceState.OUTER_SCROLL_PLAY_STOP
            r0 = 0
            X.C431801fN.LIZJ(r2, r1, r0)
            com.ss.android.ugc.aweme.base.SearchCardParams r2 = r6.h
            r3 = 1
            r1 = 0
            if (r2 == 0) goto L3f
            boolean r0 = r2.G
            if (r0 != r3) goto L3f
            r2.G = r1
        L3e:
            return
        L3f:
            X.1IUN r2 = X.C1IUN.LIZJ
            android.content.Context r1 = r6.getContext()
            java.lang.String r0 = "null cannot be cast to non-null type android.app.Activity"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            android.app.Activity r1 = (android.app.Activity) r1
            boolean r0 = r2.LJLLJ(r1)
            if (r0 == 0) goto L71
            com.ss.android.ugc.aweme.base.SearchCardParams r0 = r6.h
            if (r0 == 0) goto L5d
            java.lang.String r0 = r0.getEventType()
            if (r0 == 0) goto L5d
            r5 = r0
        L5d:
            android.content.Context r1 = r6.getContext()
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L71
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            if (r1 == 0) goto L71
            X.0XiO r0 = X.C865590Xqk.LIZ(r1, r5)
            boolean r0 = r0.a
            if (r0 != 0) goto L78
        L71:
            java.lang.String r0 = "[onPause] set isContainerPaused true"
            X.C1181120gjT.LIZ(r4, r0)
            r6.s = r3
        L78:
            com.ss.android.ugc.aweme.base.module.player.SearchVideoPlayer r0 = r6.p
            if (r0 == 0) goto L8b
            com.ss.android.ugc.aweme.flowfeed.utils.p r0 = r0.LJIIIZ
            if (r0 == 0) goto L8b
            X.0Y1C r1 = r0.LIZJ
            r0 = 16777216(0x1000000, float:2.3509887E-38)
            boolean r0 = r1.LIZ(r0)
            if (r0 == 0) goto L8b
            return
        L8b:
            r6.pauseVideo()
            boolean r0 = com.ss.android.ugc.aweme.player.ab.abs.FlowFeedPlayOptPreloadExperiment.LIZ()
            if (r0 != 0) goto L3e
            com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager r0 = X.C13J7.LIZ()
            r0.cancelAll()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.module.player.SearchVideoPlayerPresenter.LJIIIIZZ():void");
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLI() {
        String desc;
        Long lValueOf;
        p pVar;
        IPlayerManager iPlayerManager;
        QLiveData<C860980XjJ> qLiveData;
        C870990XzS c870990XzS;
        p pVar2;
        IPlayerManager iPlayerManager2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[contextResume] ");
        sb.append(T(getAweme()));
        C1181120gjT.LIZ("SearchPlayerPresenter", StringBuilderCache.release(sb));
        this.s = false;
        if (SearchPaymentSegmentDistribute.LIZIZ() && C0Y4Z.LJ(getAweme())) {
            StringBuilder sb2 = StringBuilderCache.get();
            Aweme aweme = getAweme();
            String aid = null;
            if (aweme != null) {
                desc = aweme.getDesc();
            } else {
                desc = null;
            }
            sb2.append(desc);
            sb2.append(" contextResume currentPosition:");
            SearchVideoPlayer searchVideoPlayer = this.p;
            if (searchVideoPlayer != null && (pVar2 = searchVideoPlayer.LJIIIZ) != null && (iPlayerManager2 = pVar2.LJI) != null) {
                lValueOf = Long.valueOf(iPlayerManager2.getCurrentPosition());
            } else {
                lValueOf = null;
            }
            sb2.append(lValueOf);
            C1181120gjT.LIZ("SearchPlayerPresenter", StringBuilderCache.release(sb2));
            SearchVideoPlayer searchVideoPlayer2 = this.p;
            if (searchVideoPlayer2 != null && (pVar = searchVideoPlayer2.LJIIIZ) != null && (iPlayerManager = pVar.LJI) != null) {
                SearchCardParams searchCardParams = this.h;
                if (searchCardParams != null && (c870990XzS = searchCardParams.C) != null) {
                    c870990XzS.LJ(iPlayerManager.getCurrentPosition(), null);
                }
                C865370XqO c865370XqOU = U();
                if (c865370XqOU != null && (qLiveData = c865370XqOU.g) != null) {
                    Aweme aweme2 = getAweme();
                    if (aweme2 != null) {
                        aid = aweme2.getAid();
                    }
                    qLiveData.postValue(new C860980XjJ(aid, iPlayerManager.getCurrentPosition(), iPlayerManager.getDuration()));
                }
            }
        }
        u0();
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void a0() {
        C0YWY c0ywy;
        C0YWY c0ywy2;
        C0YWY c0ywy3;
        QLiveData<Boolean> qLiveData;
        Aweme aweme;
        Aweme aweme2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onCardViewDetach] ");
        sb.append(T(getAweme()));
        C1181120gjT.LIZ("SearchPlayerPresenter", StringBuilderCache.release(sb));
        this.o = false;
        if (getAweme() != null && (aweme = getAweme()) != null && aweme.getSearchRecalled() && (aweme2 = getAweme()) != null) {
            aweme2.setAwemeType(-1);
        }
        QmiHandler.removeMessages2(e0(), 16);
        o0();
        this.f8640t = false;
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null && (qLiveData = c865370XqOU.y) != null) {
            qLiveData.setValue(Boolean.FALSE);
        }
        SearchVideoPlayer searchVideoPlayer = this.p;
        IPlayerManager iPlayerManager = null;
        if (searchVideoPlayer != null && (c0ywy3 = searchVideoPlayer.LJI) != null && c0ywy3.LJI != null && getAweme() != null) {
            C13S7.LJ(getAweme());
        }
        SearchVideoPlayer searchVideoPlayer2 = this.p;
        if (searchVideoPlayer2 != null && (c0ywy = searchVideoPlayer2.LJI) != null && c0ywy.LJI != null) {
            if (!FlowFeedPlayOptUseSingletonExperiment.LIZ()) {
                int i = C0YVD.LIZJ;
                C0YVD c0yvd = C0LOC.LIZ;
                SearchVideoPlayer searchVideoPlayer3 = this.p;
                if (searchVideoPlayer3 != null && (c0ywy2 = searchVideoPlayer3.LJI) != null) {
                    iPlayerManager = c0ywy2.LJI;
                }
                c0yvd.LIZIZ(iPlayerManager);
            }
            SearchVideoPlayer searchVideoPlayer4 = this.p;
            if (searchVideoPlayer4 != null) {
                C0Y5E c0y5e = searchVideoPlayer4.LJFF;
                c0y5e.getClass();
                c0y5e.a.remove(this);
            }
            SearchVideoPlayer searchVideoPlayer5 = this.p;
            if (searchVideoPlayer5 != null) {
                searchVideoPlayer5.LJII(false);
            }
            s0();
        }
        SearchMediaCenter.LIZ.LJIJ(this);
    }

    public final void d0() {
        ViewParent parent;
        boolean z;
        VideoSurfaceHolderImpl videoSurfaceHolderImpl;
        C865370XqO c865370XqOU;
        QLiveData<Unit> qLiveData;
        QLiveData<Unit> qLiveData2;
        String eventType = null;
        if (this.f8639m == null) {
            KeepSurfaceTextureView keepSurfaceTextureView = new KeepSurfaceTextureView(getQContext().context(), null);
            this.f8639m = keepSurfaceTextureView;
            keepSurfaceTextureView.setId(R.id._0ff_res_0x7f0aac3f);
            SceneContextHookUtil.setViewInvokePoint(keepSurfaceTextureView, "com.ss.android.ugc.aweme.base.module.player.SearchVideoPlayerPresenter.createSearchVideoPlayer()");
        }
        KeepSurfaceTextureView keepSurfaceTextureView2 = this.f8639m;
        if (keepSurfaceTextureView2 != null) {
            parent = keepSurfaceTextureView2.getParent();
        } else {
            parent = null;
        }
        if (parent == null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            FrameLayout frameLayout = this.n;
            if (frameLayout != null) {
                frameLayout.addView(this.f8639m, layoutParams);
            }
            FrameLayout frameLayout2 = this.n;
            if (frameLayout2 != null) {
                frameLayout2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0603d9));
            }
            C860660Xin c860660Xin = (C860660Xin) this.j.getValue();
            if (c860660Xin != null && (qLiveData2 = c860660Xin.h) != null) {
                qLiveData2.postValue(null);
            }
            z = false;
        } else {
            z = true;
        }
        KeepSurfaceTextureView keepSurfaceTextureView3 = this.f8639m;
        if (keepSurfaceTextureView3 != null && this.p == null) {
            this.p = C872240Y3n.LIZ(getQContext().activity()).Yk1(getQContext().getUiManager(), getQContext().context(), this, keepSurfaceTextureView3);
        }
        if (!z && (c865370XqOU = U()) != null && (qLiveData = c865370XqOU.q) != null) {
            qLiveData.postValue(Unit.INSTANCE);
        }
        if (!this.u) {
            this.u = true;
            SearchVideoPlayer searchVideoPlayer = this.p;
            if (searchVideoPlayer != null && (videoSurfaceHolderImpl = searchVideoPlayer.LJIIL) != null) {
                videoSurfaceHolderImpl.LJ(this);
            }
            SearchVideoPlayer searchVideoPlayer2 = this.p;
            if (searchVideoPlayer2 != null) {
                searchVideoPlayer2.LIZ(this);
            }
            SearchVideoPlayer searchVideoPlayer3 = this.p;
            if (searchVideoPlayer3 != null) {
                Aweme aweme = getAweme();
                Intrinsics.checkNotNull(aweme);
                SearchCardParams searchCardParams = this.h;
                if (searchCardParams != null) {
                    eventType = searchCardParams.getEventType();
                }
                Intrinsics.checkNotNull(eventType);
                searchVideoPlayer3.LIZIZ(aweme, eventType);
            }
        }
    }

    public final void o0() {
        String aid;
        if (FlowFeedPlayOptUseSingletonExperiment.LIZ()) {
            if (FlowFeedPlayerHolder.instance.getFlowFeedPlayer(getContext()) == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[pauseVideoWhenUseSharedPlayer] player released. ");
                sb.append(T(getAweme()));
                C1181120gjT.LIZ("SearchPlayerPresenter", StringBuilderCache.release(sb));
                return;
            }
            if (FlowFeedPlayerHolder.instance.getFlowFeedPlayer(getContext()).LJJII() != null && getAweme() != null) {
                String sourceId = FlowFeedPlayerHolder.instance.getFlowFeedPlayer(getContext()).LJJII().getSourceId();
                Aweme aweme = getAweme();
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (!TextUtils.equals(sourceId, aid)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[pauseVideoWhenUseSharedPlayer] media change. ");
                    sb2.append(T(getAweme()));
                    C1181120gjT.LIZ("SearchPlayerPresenter", StringBuilderCache.release(sb2));
                    return;
                }
            }
            pauseVideo();
            return;
        }
        pauseVideo();
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        String str;
        ConcurrentHashMap<String, Long> concurrentHashMap;
        C863720Xnj c863720Xnj;
        SearchCardParams searchCardParams;
        C863720Xnj c863720Xnj2;
        VideoSurfaceHolderImpl videoSurfaceHolderImpl;
        FragmentActivity fragmentActivity;
        super.onUnBind();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onUnBind] ");
        sb.append(T(getAweme()));
        C1181120gjT.LIZ("SearchPlayerPresenter", StringBuilderCache.release(sb));
        this.I = null;
        SearchVideoPlayer searchVideoPlayer = this.p;
        if (searchVideoPlayer != null) {
            searchVideoPlayer.LJFF();
        }
        SearchVideoPlayer searchVideoPlayer2 = this.p;
        if (searchVideoPlayer2 != null) {
            searchVideoPlayer2.LJII(false);
        }
        if (((Boolean) PlayInfoMemoryLeakOpt.LIZ.getValue()).booleanValue()) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
                C0M4G.LIZ(fragmentActivity).g.removeObserver(new C507590Jog(this.f8638J));
            }
        }
        s0();
        SearchVideoPlayer searchVideoPlayer3 = this.p;
        if (searchVideoPlayer3 != null && (videoSurfaceHolderImpl = searchVideoPlayer3.LJIIL) != null) {
            videoSurfaceHolderImpl.LJII(this);
        }
        if (c0() || ((searchCardParams = this.h) != null && (c863720Xnj2 = searchCardParams.V) != null && c863720Xnj2.LIZ() != null)) {
            SearchCardParams searchCardParams2 = this.h;
            if (searchCardParams2 == null || (c863720Xnj = searchCardParams2.V) == null || (str = c863720Xnj.LIZJ) == null) {
                str = "";
            }
            int i = C0YVD.LIZJ;
            C0LOC.LIZ.LIZLLL(this.k);
            C862390Xla c862390XlaV = V();
            if (c862390XlaV != null && (concurrentHashMap = c862390XlaV.f) != null) {
                concurrentHashMap.put(str, 0L);
            }
        }
        if (f0()) {
            FrameLayout frameLayout = this.n;
            if (frameLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            }
            this.u = false;
            this.v = 0;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void X() {
        ConcurrentHashMap<String, QLiveData<Boolean>> concurrentHashMap;
        String str;
        C863720Xnj c863720Xnj;
        QLiveData<Aweme> qLiveData;
        C281380Ath c281380Ath;
        C865370XqO c865370XqOU;
        QLiveData<C860990XjK> qLiveData2;
        QLiveData<Float> qLiveData3;
        QLiveData<Unit> qLiveData4;
        QLiveData<Unit> qLiveData5;
        QLiveData<Unit> qLiveData6;
        QLiveData<Integer> qLiveData7;
        QLiveData<Unit> qLiveData8;
        QLiveData<Unit> qLiveData9;
        QLiveData<Integer> qLiveData10;
        QLiveData<Integer> qLiveData11;
        super.X();
        C861490Xk8 c861490Xk8 = (C861490Xk8) this.i.getValue();
        if (c861490Xk8 != null && (qLiveData11 = c861490Xk8.c) != null) {
            qLiveData11.observe(getQContext().lifecycleOwner(), this.y);
        }
        C861490Xk8 c861490Xk82 = (C861490Xk8) this.i.getValue();
        if (c861490Xk82 != null && (qLiveData10 = c861490Xk82.d) != null) {
            qLiveData10.observe(getQContext().lifecycleOwner(), this.z);
        }
        C861490Xk8 c861490Xk83 = (C861490Xk8) this.i.getValue();
        if (c861490Xk83 != null && (qLiveData9 = c861490Xk83.i) != null) {
            qLiveData9.observe(getQContext().lifecycleOwner(), this.B);
        }
        C861490Xk8 c861490Xk84 = (C861490Xk8) this.i.getValue();
        if (c861490Xk84 != null && (qLiveData8 = c861490Xk84.h) != null) {
            qLiveData8.observe(getQContext().lifecycleOwner(), this.A);
        }
        C861490Xk8 c861490Xk85 = (C861490Xk8) this.i.getValue();
        if (c861490Xk85 != null && (qLiveData7 = c861490Xk85.b) != null) {
            qLiveData7.observe(getQContext().lifecycleOwner(), this.C);
        }
        C865370XqO c865370XqOU2 = U();
        if (c865370XqOU2 != null && (qLiveData6 = c865370XqOU2.x) != null) {
            qLiveData6.observe(getQContext().lifecycleOwner(), this.D);
        }
        C865370XqO c865370XqO = (C865370XqO) getQContext().vmOfManager(C865370XqO.class);
        if (c865370XqO != null && (qLiveData5 = c865370XqO.A) != null) {
            qLiveData5.observe(getQContext().lifecycleOwner(), this.r);
        }
        C865370XqO c865370XqOU3 = U();
        if (c865370XqOU3 != null && (qLiveData4 = c865370XqOU3.B) != null) {
            qLiveData4.observe(getQContext().lifecycleOwner(), this.E);
        }
        C865370XqO c865370XqOU4 = U();
        if (c865370XqOU4 != null && (qLiveData3 = c865370XqOU4.D) != null) {
            qLiveData3.observe(getQContext().lifecycleOwner(), this.F);
        }
        C281400Atj c281400Atj = this.I;
        if (c281400Atj != null && (c281380Ath = c281400Atj.LIZIZ) != null && (c865370XqOU = U()) != null && (qLiveData2 = c865370XqOU.k) != null) {
            qLiveData2.observe(getQContext().lifecycleOwner(), c281380Ath);
        }
        C861150Xja c861150Xja = (C861150Xja) this.e.getValue();
        if (c861150Xja != null && (qLiveData = c861150Xja.b) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), this.G);
        }
        C862390Xla c862390XlaV = V();
        if (c862390XlaV != null && (concurrentHashMap = c862390XlaV.c) != null) {
            SearchCardParams searchCardParams = this.h;
            if (searchCardParams != null && (c863720Xnj = searchCardParams.V) != null) {
                str = c863720Xnj.LIZJ;
            } else {
                str = null;
            }
            QLiveData<Boolean> qLiveData12 = concurrentHashMap.get(str);
            if (qLiveData12 != null) {
                qLiveData12.observe(getQContext().lifecycleOwner(), this.H);
            }
        }
    }

    public final void v0(C871930Y2i c871930Y2i) {
        QLiveData<C871930Y2i> qLiveData;
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null && (qLiveData = c865370XqOU.z) != null) {
            qLiveData.postValue(c871930Y2i);
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.what == 16) {
            Object obj = msg.obj;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.Aweme");
            m0((Aweme) obj, new ALambdaS905S0100000_21(this, 8));
        }
    }

    @Subscribe
    public final void onPauseFollowVideoEvent(C0Y1B c0y1b) {
        PlayStatusHelper playStatusHelper;
        SearchVideoPlayer searchVideoPlayer = this.p;
        if (searchVideoPlayer != null && (playStatusHelper = searchVideoPlayer.LJII) != null && playStatusHelper.LIZ == 3) {
            return;
        }
        pauseVideo();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPause(String str) {
        QLiveData<C860990XjK> qLiveData;
        OnUIPlayListener.CC.$default$onPlayPause(this, str);
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null && (qLiveData = c865370XqOU.i) != null) {
            qLiveData.postValue(new C860990XjK(str));
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPrepare(String str) {
        QLiveData<C860990XjK> qLiveData;
        OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null && (qLiveData = c865370XqOU.c) != null) {
            qLiveData.postValue(new C860990XjK(str));
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlaying(String str) {
        QLiveData<C860990XjK> qLiveData;
        C0YWY c0ywy;
        IPlayerManager iPlayerManager;
        OnUIPlayListener.CC.$default$onPlaying(this, str);
        SearchVideoPlayer searchVideoPlayer = this.p;
        if (searchVideoPlayer != null && (c0ywy = searchVideoPlayer.LJI) != null && (iPlayerManager = c0ywy.LJI) != null) {
            iPlayerManager.startSamplePlayProgress();
        }
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null && (qLiveData = c865370XqOU.h) != null) {
            qLiveData.postValue(new C860990XjK(str));
        }
    }

    public final void i0(Aweme aweme) {
        C0YWY c0ywy;
        SearchCardParams searchCardParams;
        C0YWY c0ywy2;
        ImageAlbumMusicInfo imageAlbumMusicInfo;
        C863720Xnj c863720Xnj;
        AutoPlayConfig autoPlayConfigLIZ;
        if (C1683800toF.LIZ(aweme) || !SearchAlbumOuterSilence.LIZ(aweme) || (((searchCardParams = this.h) != null && (c863720Xnj = searchCardParams.V) != null && (autoPlayConfigLIZ = c863720Xnj.LIZ()) != null && autoPlayConfigLIZ.needMute()) || (((Boolean) SearchSlidesNeedMuteV2.LIZ.getValue()).booleanValue() && aweme.getAwemeType() == 68 && (imageAlbumMusicInfo = aweme.imageAlbumMusicInfo) != null && imageAlbumMusicInfo.volume == 0))) {
            SearchVideoPlayer searchVideoPlayer = this.p;
            if (searchVideoPlayer != null && (c0ywy = searchVideoPlayer.LJI) != null) {
                c0ywy.LJII();
                return;
            }
            return;
        }
        SearchVideoPlayer searchVideoPlayer2 = this.p;
        if (searchVideoPlayer2 == null || (c0ywy2 = searchVideoPlayer2.LJI) == null) {
            return;
        }
        c0ywy2.LJIILL();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str) {
        QLiveData<C860990XjK> qLiveData;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onPlayCompletedFirstTime] sourceId:");
        sb.append(str);
        sb.append(' ');
        sb.append(T(getAweme()));
        C1181120gjT.LIZ("SearchPlayerPresenter", StringBuilderCache.release(sb));
        OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null && (qLiveData = c865370XqOU.f2463m) != null) {
            qLiveData.postValue(new C860990XjK(str));
        }
        v0(new C871930Y2i(6));
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
        C0YWY c0ywy;
        QLiveData<Integer> qLiveData;
        QLiveData<C860990XjK> qLiveData2;
        PlayStatusHelper playStatusHelper;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onResumePlay] sourceId:");
        sb.append(str);
        sb.append(' ');
        sb.append(T(getAweme()));
        C1181120gjT.LIZ("SearchPlayerPresenter", StringBuilderCache.release(sb));
        OnUIPlayListener.CC.$default$onResumePlay(this, str);
        KeepSurfaceTextureView keepSurfaceTextureView = this.f8639m;
        if (keepSurfaceTextureView != null) {
            keepSurfaceTextureView.setKeepScreenOn(true);
        }
        SearchVideoPlayer searchVideoPlayer = this.p;
        if (searchVideoPlayer != null && (playStatusHelper = searchVideoPlayer.LJII) != null) {
            playStatusHelper.LIZ = 2;
        }
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null && (qLiveData2 = c865370XqOU.d) != null) {
            qLiveData2.postValue(new C860990XjK(str));
        }
        C865370XqO c865370XqOU2 = U();
        if (c865370XqOU2 != null && (qLiveData = c865370XqOU2.w) != null) {
            qLiveData.postValue(1);
        }
        SearchVideoPlayer searchVideoPlayer2 = this.p;
        if (searchVideoPlayer2 != null && (c0ywy = searchVideoPlayer2.LJI) != null) {
            v0(new C871930Y2i(11, c0ywy.LJI(), c0ywy.LIZLLL()));
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str) {
        C2380391I0c c2380391I0cLJFF;
        QLiveData<C860990XjK> qLiveData;
        PlayStatusHelper playStatusHelper;
        QLiveData<Integer> qLiveData2;
        C0YWY c0ywy;
        IPlayerManager iPlayerManager;
        long jUptimeMillis = SystemClock.uptimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onPausePlay] sourceId:");
        sb.append(str);
        sb.append(' ');
        sb.append(T(getAweme()));
        C1181120gjT.LIZ("SearchPlayerPresenter", StringBuilderCache.release(sb));
        OnUIPlayListener.CC.$default$onPausePlay(this, str);
        KeepSurfaceTextureView keepSurfaceTextureView = this.f8639m;
        if (keepSurfaceTextureView != null) {
            keepSurfaceTextureView.setKeepScreenOn(false);
        }
        SearchVideoPlayer searchVideoPlayer = this.p;
        if (searchVideoPlayer != null && (c0ywy = searchVideoPlayer.LJI) != null && (iPlayerManager = c0ywy.LJI) != null) {
            iPlayerManager.stopSamplePlayProgress();
        }
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null && (qLiveData2 = c865370XqOU.w) != null) {
            qLiveData2.postValue(2);
        }
        v0(new C871930Y2i(4));
        SearchVideoPlayer searchVideoPlayer2 = this.p;
        if (searchVideoPlayer2 != null && (playStatusHelper = searchVideoPlayer2.LJII) != null) {
            playStatusHelper.LIZ = 3;
        }
        C865370XqO c865370XqOU2 = U();
        if (c865370XqOU2 != null && (qLiveData = c865370XqOU2.e) != null) {
            qLiveData.postValue(new C860990XjK(str));
        }
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null && (c2380391I0cLJFF = searchCardParams.LJFF()) != null) {
            c2380391I0cLJFF.Yk1(new C2380511I0o(new C2380421I0f(SystemClock.uptimeMillis() - jUptimeMillis, jUptimeMillis), TraceType.PAUSE_VIDEO));
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str) {
        Long lValueOf;
        C863720Xnj c863720Xnj;
        AutoPlayConfig autoPlayConfigLIZ;
        IPlayerManager iPlayerManager;
        QLiveData<C860990XjK> qLiveData;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onPlayCompleted] sourceId:");
        sb.append(str);
        sb.append(' ');
        sb.append(T(getAweme()));
        C1181120gjT.LIZ("SearchPlayerPresenter", StringBuilderCache.release(sb));
        OnUIPlayListener.CC.$default$onPlayCompleted(this, str);
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null && (qLiveData = c865370XqOU.k) != null) {
            qLiveData.postValue(new C860990XjK(str));
        }
        v0(new C871930Y2i(7));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("videoPartPlayVM,play onPlayCompleted player:");
        SearchVideoPlayer searchVideoPlayer = this.p;
        if (searchVideoPlayer != null && (iPlayerManager = searchVideoPlayer.LJIIIIZZ) != null) {
            lValueOf = Long.valueOf(iPlayerManager.getDuration());
        } else {
            lValueOf = null;
        }
        sb2.append(lValueOf);
        StringBuilderCache.release(sb2);
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null && (c863720Xnj = searchCardParams.V) != null && (autoPlayConfigLIZ = c863720Xnj.LIZ()) != null && autoPlayConfigLIZ.needPartPlay()) {
            n0();
        }
        EventBusWrapper.post(new C883320YeF(4, "SearchVideoPlayerPresenter", 0));
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderReady(PlayerEvent playerEvent) {
        int i;
        Integer numValueOf;
        QLiveData<Integer> qLiveData;
        QLiveData<PlayerEvent> qLiveData2;
        PlayStatusHelper playStatusHelper;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onRenderReady] isContainerPaused:");
        sb.append(this.s);
        sb.append(' ');
        sb.append(T(getAweme()));
        C1181120gjT.LIZ("SearchPlayerPresenter", StringBuilderCache.release(sb));
        OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
        if (this.s) {
            return;
        }
        C20058113Tk.LIZJ();
        KeepSurfaceTextureView keepSurfaceTextureView = this.f8639m;
        if (keepSurfaceTextureView != null) {
            keepSurfaceTextureView.setKeepScreenOn(true);
        }
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null) {
            i = searchCardParams.c;
        } else {
            i = 0;
        }
        Intrinsics.checkNotNull(playerEvent);
        String str = playerEvent.LIZ;
        Aweme aweme = getAweme();
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getAwemeType());
        } else {
            numValueOf = null;
        }
        Intrinsics.checkNotNull(numValueOf);
        C2266291DgO.LIZIZ(str, i, numValueOf.intValue(), getAweme());
        SearchVideoPlayer searchVideoPlayer = this.p;
        if (searchVideoPlayer != null && (playStatusHelper = searchVideoPlayer.LJII) != null) {
            playStatusHelper.LIZ = 2;
        }
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null && (qLiveData2 = c865370XqOU.a) != null) {
            qLiveData2.postValue(playerEvent);
        }
        C865370XqO c865370XqOU2 = U();
        if (c865370XqOU2 != null && (qLiveData = c865370XqOU2.w) != null) {
            qLiveData.postValue(1);
        }
        EventBusWrapper.post(new C0Y16(getAweme()));
        v0(new C871930Y2i(0, playerEvent.LIZJ));
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01e5  */
    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Y(final com.ss.android.ugc.aweme.base.SearchCardParams r9) {
        /*
            Method dump skipped, instructions count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.module.player.SearchVideoPlayerPresenter.Y(com.ss.android.ugc.aweme.base.SearchCardParams):void");
    }

    public final void p0(Aweme aweme) {
        p pVar;
        QLiveData<Boolean> qLiveData;
        QLiveData<String> qLiveData2;
        String aid;
        PlayStatusHelper playStatusHelper;
        C870990XzS c870990XzS;
        QLiveData<String> qLiveData3;
        C0Y11 c0y11LIZLLL;
        C0YWY c0ywy;
        C0YWY c0ywy2;
        SearchVideoPlayer searchVideoPlayer;
        C865370XqO c865370XqOU;
        QLiveData<Aweme> qLiveData4;
        QLiveData<String> qLiveData5;
        QLiveData<Integer> qLiveData6;
        QLiveData<String> qLiveData7;
        String str;
        AutoPlayConfig autoPlayConfigLIZ;
        float fLongValue;
        long currentPosition;
        C862390Xla c862390XlaV;
        ConcurrentHashMap<String, QLiveData<Boolean>> concurrentHashMap;
        QLiveData<Boolean> qLiveData8;
        IPlayerManager iPlayerManager;
        ConcurrentHashMap<String, Long> concurrentHashMap2;
        Long l;
        IPlayerManager iPlayerManager2;
        ConcurrentHashMap<String, Long> concurrentHashMap3;
        Long l2;
        QLiveData<String> qLiveData9;
        QLiveData<String> qLiveData10;
        QLiveData<String> qLiveData11;
        QLiveData<Integer> qLiveData12;
        SearchVideoPlayer searchVideoPlayer2;
        C0YWY c0ywy3;
        C863720Xnj c863720Xnj;
        AutoPlayConfig autoPlayConfigLIZ2;
        QArchLiveData<C864690XpI> qArchLiveData;
        C864690XpI value;
        QLiveData<String> qLiveData13;
        QLiveData<String> qLiveData14;
        QLiveData<String> qLiveData15;
        if (f0()) {
            d0();
            KeepSurfaceTextureView keepSurfaceTextureView = this.f8639m;
            if (keepSurfaceTextureView != null && !keepSurfaceTextureView.c && this.v < 10) {
                q0();
                SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
                SearchMediaCenter.LIZLLL(this);
                this.v++;
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[playVideo] ");
        sb.append(T(aweme));
        C1181120gjT.LIZ("SearchPlayerPresenter", StringBuilderCache.release(sb));
        if (SearchMediaCommandManager.LIZLLL()) {
            C1181120gjT.LIZ("SearchPlayerPresenter", "[playVideo] pause command exists.");
            C865370XqO c865370XqOU2 = U();
            if (c865370XqOU2 != null && (qLiveData15 = c865370XqOU2.F) != null) {
                qLiveData15.postValue("pause command exists.");
                return;
            }
            return;
        }
        if (C0Y4Z.LIZLLL(aweme)) {
            C1181120gjT.LIZ("SearchPlayerPresenter", "[playVideo] unpaid video and unable to preview, do not play.");
            C865370XqO c865370XqOU3 = U();
            if (c865370XqOU3 != null && (qLiveData14 = c865370XqOU3.F) != null) {
                qLiveData14.postValue("unpaid video and unable to preview, do not play.");
                return;
            }
            return;
        }
        if (C868020Xuf.LIZJ(aweme) instanceof C868030Xug) {
            C1181120gjT.LIZ("SearchPlayerPresenter", "[playVideo] iaaType is IaaType.NotPreview, do not play.");
            C865370XqO c865370XqOU4 = U();
            if (c865370XqOU4 != null && (qLiveData13 = c865370XqOU4.F) != null) {
                qLiveData13.postValue("iaaType is IaaType.NotPreview, do not play.");
                return;
            }
            return;
        }
        if (C861040XjP.LIZ(aweme)) {
            C1181120gjT.LIZ("SearchPlayerPresenter", "[playVideo] use new photo album style, do not play.");
            return;
        }
        C860660Xin c860660Xin = (C860660Xin) this.j.getValue();
        if (c860660Xin != null && (qArchLiveData = c860660Xin.a) != null && (value = qArchLiveData.getValue()) != null && !value.LIZ) {
            C1181120gjT.LIZ("SearchPlayerPresenter", "[playVideo] photo album status can not play, do not play.");
            return;
        }
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null && (c863720Xnj = searchCardParams.V) != null && (autoPlayConfigLIZ2 = c863720Xnj.LIZ()) != null && autoPlayConfigLIZ2.needPartPlay()) {
            SearchVideoPlayer searchVideoPlayer3 = this.p;
            if (searchVideoPlayer3 != null) {
                searchVideoPlayer3.LJ = true;
            }
        } else {
            SearchVideoPlayer searchVideoPlayer4 = this.p;
            if (searchVideoPlayer4 != null) {
                searchVideoPlayer4.LJ = false;
            }
        }
        if (!SearchAlbumOuterSilence.LIZ(aweme) && (searchVideoPlayer2 = this.p) != null && (c0ywy3 = searchVideoPlayer2.LJI) != null) {
            c0ywy3.LJII();
        }
        SearchVideoPlayer searchVideoPlayer5 = this.p;
        Integer numValueOf = null;
        if (searchVideoPlayer5 != null) {
            pVar = searchVideoPlayer5.LJIIIZ;
        } else {
            pVar = null;
        }
        if (pVar != null && pVar.LIZIZ == 3) {
            pVar.LIZIZ = 4;
        }
        C865370XqO c865370XqOU5 = U();
        if (c865370XqOU5 != null && (qLiveData12 = c865370XqOU5.w) != null) {
            qLiveData12.postValue(0);
        }
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            DmtToast.makeNegativeToast(getQContext().context(), R.string.__res_0x7f11787f).show();
            C865370XqO c865370XqOU6 = U();
            if (c865370XqOU6 != null && (qLiveData11 = c865370XqOU6.F) != null) {
                qLiveData11.postValue("network_error");
                return;
            }
            return;
        }
        if (!aweme.getSearchRecalled()) {
            FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
            String aid2 = aweme.getAid();
            feedRecallHelper.getClass();
            if (!FeedRecallHelper.LIZIZ(aid2)) {
                if (!this.o) {
                    C1181120gjT.LIZ("SearchPlayerPresenter", "[playVideo] is detached, don't play");
                    C865370XqO c865370XqOU7 = U();
                    if (c865370XqOU7 != null && (qLiveData10 = c865370XqOU7.F) != null) {
                        qLiveData10.postValue("playVideo: is detached, don't play");
                        return;
                    }
                    return;
                }
                if (isActive() && M()) {
                    String aid3 = aweme.getAid();
                    Aweme aweme2 = getAweme();
                    if (aweme2 != null) {
                        aid = aweme2.getAid();
                    } else {
                        aid = null;
                    }
                    if (!TextUtils.equals(aid3, aid)) {
                        C1181120gjT.LIZ("SearchPlayerPresenter", "[playVideo] item is changed, don't play");
                        C865370XqO c865370XqOU8 = U();
                        if (c865370XqOU8 != null && (qLiveData9 = c865370XqOU8.F) != null) {
                            qLiveData9.postValue("playVideo: item is changed, don't play");
                            return;
                        }
                        return;
                    }
                    SearchCardParams searchCardParams2 = this.h;
                    if (searchCardParams2 != null) {
                        C863720Xnj c863720Xnj2 = searchCardParams2.V;
                        if (c863720Xnj2 != null) {
                            str = c863720Xnj2.LIZJ;
                        } else {
                            str = null;
                            if (searchCardParams2 != null) {
                            }
                        }
                        C863720Xnj c863720Xnj3 = searchCardParams2.V;
                        if (c863720Xnj3 != null && (autoPlayConfigLIZ = c863720Xnj3.LIZ()) != null) {
                            C862390Xla c862390XlaV2 = V();
                            float fLongValue2 = 0.0f;
                            if (c862390XlaV2 != null && (concurrentHashMap3 = c862390XlaV2.e) != null && (l2 = concurrentHashMap3.get(str)) != null) {
                                fLongValue = l2.longValue();
                            } else {
                                fLongValue = 0.0f;
                            }
                            if (autoPlayConfigLIZ.needPartPlay()) {
                                SearchVideoPlayer searchVideoPlayer6 = this.p;
                                if (searchVideoPlayer6 != null && (iPlayerManager2 = searchVideoPlayer6.LJIIIIZZ) != null) {
                                    currentPosition = iPlayerManager2.getCurrentPosition();
                                } else {
                                    currentPosition = 0;
                                }
                                if (currentPosition >= fLongValue && (c862390XlaV = V()) != null && (concurrentHashMap = c862390XlaV.c) != null && (qLiveData8 = concurrentHashMap.get(str)) != null && Intrinsics.areEqual(qLiveData8.getValue(), Boolean.TRUE)) {
                                    C862390Xla c862390XlaV3 = V();
                                    if (c862390XlaV3 != null && (concurrentHashMap2 = c862390XlaV3.d) != null && (l = concurrentHashMap2.get(str)) != null) {
                                        fLongValue2 = l.longValue();
                                    }
                                    SearchVideoPlayer searchVideoPlayer7 = this.p;
                                    if (searchVideoPlayer7 != null && (iPlayerManager = searchVideoPlayer7.LJIIIIZZ) != null) {
                                        iPlayerManager.seek(fLongValue2);
                                    }
                                }
                            }
                        }
                    }
                    if (pVar != null) {
                        pVar.LJ();
                        if (pVar.LIZJ.LIZ(ViewCompat.MEASURED_STATE_TOO_SMALL)) {
                            C1181120gjT.LIZ("SearchPlayerPresenter", "[playVideo] playVideoShareInfo contains PLAY_MODE_FULL_SCREEN");
                            C865370XqO c865370XqOU9 = U();
                            if (c865370XqOU9 != null && (qLiveData7 = c865370XqOU9.F) != null) {
                                qLiveData7.postValue("playVideo: playVideoShareInfo contains PLAY_MODE_FULL_SCREEN");
                                return;
                            }
                            return;
                        }
                        if (pVar.LIZIZ == 3 && !C0Y1L.LIZIZ().LJ) {
                            SearchVideoPlayer searchVideoPlayer8 = this.p;
                            if (searchVideoPlayer8 != null) {
                                searchVideoPlayer8.LJI(aweme);
                            }
                            i0(aweme);
                            pauseVideo();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("[playVideo] player.play 从详情页回来，详情页里是暂停状态，暂停视频... ");
                            sb2.append(T(aweme));
                            C1181120gjT.LIZ("SearchPlayerPresenter", StringBuilderCache.release(sb2));
                            C865370XqO c865370XqOU10 = U();
                            if (c865370XqOU10 != null && (qLiveData6 = c865370XqOU10.w) != null) {
                                qLiveData6.postValue(2);
                            }
                            SearchVideoPlayer searchVideoPlayer9 = this.p;
                            if (searchVideoPlayer9 != null) {
                                PlayStatusHelper playStatusHelper2 = searchVideoPlayer9.LJII;
                                if (playStatusHelper2 != null) {
                                    playStatusHelper2.LIZ = 3;
                                }
                                C0YWY c0ywy4 = searchVideoPlayer9.LJI;
                                if (c0ywy4 != null) {
                                    v0(new C871930Y2i(12, c0ywy4.LJI(), c0ywy4.LIZLLL()));
                                }
                            }
                            C865370XqO c865370XqOU11 = U();
                            if (c865370XqOU11 != null && (qLiveData5 = c865370XqOU11.F) != null) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("[playVideo] 从详情页回来，详情页里是暂停状态，暂停视频... ");
                                sb3.append(T(aweme));
                                qLiveData5.postValue(StringBuilderCache.release(sb3));
                                return;
                            }
                            return;
                        }
                        if (C0Y1L.LIZIZ().LJ) {
                            C0Y1L.LIZIZ().LJ = false;
                        }
                        if (pVar.LJI != null && (((searchVideoPlayer = this.p) == null || !searchVideoPlayer.LJ) && (c865370XqOU = U()) != null && (qLiveData4 = c865370XqOU.s) != null)) {
                            qLiveData4.postValue(aweme);
                        }
                    } else {
                        SearchVideoPlayer searchVideoPlayer10 = this.p;
                        if (searchVideoPlayer10 != null && (playStatusHelper = searchVideoPlayer10.LJII) != null) {
                            playStatusHelper.LIZ = 4;
                        }
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("[playVideo] player.play player:");
                    SearchVideoPlayer searchVideoPlayer11 = this.p;
                    if (searchVideoPlayer11 != null) {
                        numValueOf = Integer.valueOf(searchVideoPlayer11.hashCode());
                    }
                    sb4.append(numValueOf);
                    sb4.append(' ');
                    sb4.append(T(aweme));
                    C1181120gjT.LIZ("SearchPlayerPresenter", StringBuilderCache.release(sb4));
                    if (C3265018i.LIZ) {
                        SearchVideoPlayer searchVideoPlayer12 = this.p;
                        if (searchVideoPlayer12 != null && (c0ywy2 = searchVideoPlayer12.LJI) != null) {
                            c0ywy2.LJIIIZ = C869110XwQ.LIZIZ(aweme);
                        }
                        SearchVideoPlayer searchVideoPlayer13 = this.p;
                        if (searchVideoPlayer13 != null && (c0ywy = searchVideoPlayer13.LJI) != null) {
                            c0ywy.LJIIJ = C869110XwQ.LIZ(aweme);
                        }
                    }
                    SearchVideoPlayer searchVideoPlayer14 = this.p;
                    if (searchVideoPlayer14 != null) {
                        searchVideoPlayer14.LJI(aweme);
                    }
                    i0(aweme);
                    SearchMediaCenter searchMediaCenter2 = SearchMediaCenter.LIZ;
                    SearchMediaCenter.LIZLLL(this);
                    SearchCardParams searchCardParams3 = this.h;
                    if (searchCardParams3 != null && (c0y11LIZLLL = searchCardParams3.LIZLLL()) != null) {
                        c0y11LIZLLL.IU(aweme);
                    }
                    C879910YXa.a.LIZ();
                    C865370XqO c865370XqOU12 = U();
                    if (c865370XqOU12 != null && (qLiveData3 = c865370XqOU12.E) != null) {
                        qLiveData3.postValue("play success");
                    }
                    SearchCardParams searchCardParams4 = this.h;
                    if (searchCardParams4 != null && (c870990XzS = searchCardParams4.C) != null && c870990XzS.LJII && SearchPaymentSegmentDistribute.LIZ()) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("[playVideo] preview end and block play, pause. ");
                        sb5.append(T(aweme));
                        C1181120gjT.LIZ("SearchPlayerPresenter", StringBuilderCache.release(sb5));
                        SearchVideoPlayer searchVideoPlayer15 = this.p;
                        if (searchVideoPlayer15 != null) {
                            searchVideoPlayer15.LJFF();
                            return;
                        }
                        return;
                    }
                    return;
                }
                C1181120gjT.LIZ("SearchPlayerPresenter", "[playVideo] is not active or not fragment resume, don't play");
                C865370XqO c865370XqOU13 = U();
                if (c865370XqOU13 != null && (qLiveData2 = c865370XqOU13.F) != null) {
                    qLiveData2.postValue("playVideo: container is paused, abort play");
                    return;
                }
                return;
            }
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("[playVideo] searchRecalled ");
        sb6.append(T(aweme));
        C1181120gjT.LIZ("SearchPlayerPresenter", StringBuilderCache.release(sb6));
        pauseVideo();
        aweme.setSearchRecalled(true);
        C865370XqO c865370XqOU14 = U();
        if (c865370XqOU14 != null && (qLiveData = c865370XqOU14.C) != null) {
            qLiveData.postValue(Boolean.TRUE);
        }
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
        onSurfaceDestroyed();
    }

    public final void m0(final Aweme aweme, final Function1<? super Aweme, ? extends Object> function1) {
        C2380391I0c c2380391I0cLJFF;
        Runnable runnable = new Runnable() { // from class: X.0Xjp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                Aweme aweme2;
                QLiveData<String> qLiveData;
                C0Y9S c0y9s;
                Aweme aweme3 = aweme;
                if (aweme3 != null && aweme3.isBrief) {
                    z = true;
                } else {
                    z = false;
                }
                Aweme aweme4 = null;
                if (z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[onLazyPlay] isBrief:true aweme:");
                    sb.append(this.T(aweme));
                    sb.append(" \nmodel.aweme:");
                    SearchVideoPlayerPresenter searchVideoPlayerPresenter = this;
                    SearchCardParams searchCardParams = searchVideoPlayerPresenter.h;
                    if (searchCardParams != null) {
                        aweme4 = searchCardParams.f8617m;
                    }
                    sb.append(searchVideoPlayerPresenter.T(aweme4));
                    C1181120gjT.LIZ("SearchPlayerPresenter", StringBuilderCache.release(sb));
                    C860880Xj9 c860880Xj9LIZ = C860940XjF.LIZ(this.getQContext().getUiManager());
                    if (c860880Xj9LIZ != null) {
                        c860880Xj9LIZ.a = true;
                    }
                    View viewRootView = this.getQContext().getUiManager().rootView();
                    C861320Xjr c861320XjrLIZ = C861310Xjq.LIZ(this.getQContext().context());
                    if (c861320XjrLIZ != null && (c0y9s = c861320XjrLIZ.a) != null) {
                        String str = aweme.fp;
                        final SearchVideoPlayerPresenter searchVideoPlayerPresenter2 = this;
                        final Function1<Aweme, Object> function12 = function1;
                        c0y9s.LIZJ(viewRootView, new InterfaceC872350Y3y<Aweme>() { // from class: X.0Xjo
                            @Override // X.InterfaceC872350Y3y
                            public final void LJI(Aweme aweme5) {
                                Integer numValueOf;
                                Integer numValueOf2;
                                InterfaceC862100Xl7 interfaceC862100Xl7;
                                InterfaceC862100Xl7 interfaceC862100Xl72;
                                a0 scrollStateManager;
                                C0YWY c0ywy;
                                InterfaceC862100Xl7 interfaceC862100Xl73;
                                Aweme aweme6;
                                Aweme data = aweme5;
                                Intrinsics.checkNotNullParameter(data, "data");
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("[onLazyPlay][onReceived] isBrief:");
                                sb2.append(data.isBrief);
                                sb2.append(" searchPosition:");
                                SearchCardParams searchCardParams2 = searchVideoPlayerPresenter2.h;
                                Aweme aweme7 = null;
                                if (searchCardParams2 != null && (aweme6 = searchCardParams2.f8617m) != null) {
                                    numValueOf = Integer.valueOf(aweme6.getSearchPosition());
                                } else {
                                    numValueOf = null;
                                }
                                sb2.append(numValueOf);
                                sb2.append(" displayPosition:");
                                SearchCardParams searchCardParams3 = searchVideoPlayerPresenter2.h;
                                if (searchCardParams3 != null && (interfaceC862100Xl73 = searchCardParams3.a) != null) {
                                    numValueOf2 = Integer.valueOf(interfaceC862100Xl73.getDisplayPosition());
                                } else {
                                    numValueOf2 = null;
                                }
                                sb2.append(numValueOf2);
                                sb2.append(" data:");
                                sb2.append(searchVideoPlayerPresenter2.T(data));
                                sb2.append(" \nmodel.aweme:");
                                SearchVideoPlayerPresenter searchVideoPlayerPresenter3 = searchVideoPlayerPresenter2;
                                SearchCardParams searchCardParams4 = searchVideoPlayerPresenter3.h;
                                if (searchCardParams4 != null) {
                                    aweme7 = searchCardParams4.f8617m;
                                }
                                sb2.append(searchVideoPlayerPresenter3.T(aweme7));
                                C1181120gjT.LIZ("SearchPlayerPresenter", StringBuilderCache.release(sb2));
                                SearchCardParams searchCardParams5 = searchVideoPlayerPresenter2.h;
                                if (searchCardParams5 != null) {
                                    searchCardParams5.LJI(data);
                                }
                                SearchVideoPlayer searchVideoPlayer = searchVideoPlayerPresenter2.p;
                                if (searchVideoPlayer != null && (c0ywy = searchVideoPlayer.LJI) != null) {
                                    c0ywy.LJIILIIL(data);
                                }
                                C860880Xj9 c860880Xj9LIZ2 = C860940XjF.LIZ(searchVideoPlayerPresenter2.getQContext().getUiManager());
                                if (c860880Xj9LIZ2 != null) {
                                    c860880Xj9LIZ2.a = false;
                                }
                                if (SearchVideoBusinessDataPlayOptExp.isEnable()) {
                                    if (SearchVideoPlayWayWithAutoAfterAllDataExp.isEnable()) {
                                        SearchCardParams searchCardParams6 = searchVideoPlayerPresenter2.h;
                                        if (searchCardParams6 != null && (interfaceC862100Xl72 = searchCardParams6.a) != null && (scrollStateManager = interfaceC862100Xl72.getScrollStateManager()) != null) {
                                            scrollStateManager.LJI(true);
                                            return;
                                        }
                                        return;
                                    }
                                    SearchCardParams searchCardParams7 = searchVideoPlayerPresenter2.h;
                                    if (searchCardParams7 == null || (interfaceC862100Xl7 = searchCardParams7.a) == null || interfaceC862100Xl7.getDisplayPosition() != 0) {
                                        return;
                                    }
                                    function12.invoke(data);
                                    return;
                                }
                                function12.invoke(data);
                            }
                        }, str);
                    }
                    SearchVideoPlayerPresenter searchVideoPlayerPresenter3 = this;
                    SearchCardParams searchCardParams2 = searchVideoPlayerPresenter3.h;
                    if (searchCardParams2 != null && (aweme2 = searchCardParams2.f8617m) != null) {
                        Function1<Aweme, Object> function13 = function1;
                        if (!aweme2.isBrief && ((Boolean) SearchVideoAutoPlayFixExperiment.LIZ.getValue()).booleanValue()) {
                            C1181120gjT.LIZ("SearchPlayerPresenter", "[onLazyPlay] not brief, fix to play");
                            function13.invoke(aweme2);
                            return;
                        }
                        C865370XqO c865370XqOU = searchVideoPlayerPresenter3.U();
                        if (c865370XqOU == null || (qLiveData = c865370XqOU.F) == null) {
                            return;
                        }
                        qLiveData.postValue("UI分离返回");
                        return;
                    }
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[onLazyPlay] isBrief:false aweme:");
                sb2.append(this.T(aweme));
                sb2.append(" \nmodel.aweme:");
                SearchVideoPlayerPresenter searchVideoPlayerPresenter4 = this;
                SearchCardParams searchCardParams3 = searchVideoPlayerPresenter4.h;
                if (searchCardParams3 != null) {
                    aweme4 = searchCardParams3.f8617m;
                }
                sb2.append(searchVideoPlayerPresenter4.T(aweme4));
                C1181120gjT.LIZ("SearchPlayerPresenter", StringBuilderCache.release(sb2));
                function1.invoke(aweme);
            }
        };
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null && (c2380391I0cLJFF = searchCardParams.LJFF()) != null) {
            c2380391I0cLJFF.Zk1(TraceType.PLAY_VIDEO, runnable);
        } else {
            runnable.run();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, X.InterfaceC862420Xld
    public final void LLLFZ(View view, SearchCardParams searchCardParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (searchCardParams != null) {
            searchCardParams.w = this;
        }
        this.l = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lk0);
        if (!f0()) {
            this.f8639m = (KeepSurfaceTextureView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0ff_res_0x7f0aac3f);
        }
        this.n = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0fg_res_0x7f0aac40);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(String str, boolean z) {
        QLiveData<C861540XkD> qLiveData;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onDecoderBuffering] sourceId:");
        sb.append(str);
        sb.append(' ');
        sb.append(T(getAweme()));
        C1181120gjT.LIZ("SearchPlayerPresenter", StringBuilderCache.release(sb));
        OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null && (qLiveData = c865370XqOU.n) != null) {
            qLiveData.postValue(new C861540XkD(str, z));
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str, JSONObject jSONObject) {
        QLiveData<C861520XkB> qLiveData;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onPlayStop] sourceId:");
        sb.append(str);
        sb.append(' ');
        sb.append(T(getAweme()));
        C1181120gjT.LIZ("SearchPlayerPresenter", StringBuilderCache.release(sb));
        OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null && (qLiveData = c865370XqOU.o) != null) {
            qLiveData.postValue(new C861520XkB(str, jSONObject));
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(String str, boolean z) {
        QLiveData<Integer> qLiveData;
        int i;
        QLiveData<C861530XkC> qLiveData2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onBuffering] sourceId:");
        sb.append(str);
        sb.append(' ');
        sb.append(T(getAweme()));
        C1181120gjT.LIZ("SearchPlayerPresenter", StringBuilderCache.release(sb));
        OnUIPlayListener.CC.$default$onBuffering(this, str, z);
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null && (qLiveData2 = c865370XqOU.j) != null) {
            qLiveData2.postValue(new C861530XkC(str, z));
        }
        C865370XqO c865370XqOU2 = U();
        if (c865370XqOU2 != null && (qLiveData = c865370XqOU2.w) != null) {
            if (z) {
                i = 3;
            } else {
                i = 1;
            }
            qLiveData.postValue(Integer.valueOf(i));
        }
        v0(new C871930Y2i(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreparePlay(final String str, PlayerEvent playerEvent) {
        QLiveData<Integer> qLiveData;
        QLiveData<C868180Xuv> qLiveData2;
        PlayStatusHelper playStatusHelper;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onPreparePlay] ");
        sb.append(T(getAweme()));
        C1181120gjT.LIZ("SearchPlayerPresenter", StringBuilderCache.release(sb));
        OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
        if (((Boolean) OppoCrossTalkOptimize.LIZ.getValue()).booleanValue() && (!isActive() || !M())) {
            C1181120gjT.LIZ("SearchPlayerPresenter", "[onPreparePlay]  is not active or not fragment resume,  don't play");
            pauseVideo();
            return;
        }
        SearchVideoPlayer searchVideoPlayer = this.p;
        if (searchVideoPlayer != null && (playStatusHelper = searchVideoPlayer.LJII) != null) {
            playStatusHelper.LIZ = 1;
        }
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null && (qLiveData2 = c865370XqOU.b) != 0) {
            qLiveData2.postValue(new C860990XjK(str) { // from class: X.0Xuv
            });
        }
        C865370XqO c865370XqOU2 = U();
        if (c865370XqOU2 != null && (qLiveData = c865370XqOU2.w) != null) {
            qLiveData.postValue(3);
        }
        v0(new C871930Y2i(2));
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        String eventType;
        QLiveData<C868170Xuu> qLiveData;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onRenderFirstFrame] sourceId:");
        sb.append(str);
        sb.append(' ');
        sb.append(T(getAweme()));
        C1181120gjT.LIZ("SearchPlayerPresenter", StringBuilderCache.release(sb));
        OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
        C0Z1W.LIZ().setVideoId(str);
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null) {
            eventType = searchCardParams.getEventType();
        } else {
            eventType = null;
        }
        if (TextUtils.equals(eventType, "homepage_follow") && (getContext() instanceof FragmentActivity)) {
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            C1299460joL.Zk1((FragmentActivity) context).al1();
        }
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null && (qLiveData = c865370XqOU.f) != null) {
            qLiveData.postValue(new C868170Xuu(str, playerFirstFrameEvent));
        }
        v0(new C871930Y2i(5));
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceTextureSizeChanged(int i, int i2) {
        Integer numValueOf;
        QLiveData<Pair<Integer, Integer>> qLiveData;
        Video video;
        Video video2;
        C098S.LIZIZ(Boolean.valueOf(C870700Xyz.LJIIJ(getAweme())));
        Aweme aweme = getAweme();
        Integer numValueOf2 = null;
        if (aweme != null && (video2 = aweme.getVideo()) != null) {
            numValueOf = Integer.valueOf(video2.getHeight());
        } else {
            numValueOf = null;
        }
        Aweme aweme2 = getAweme();
        if (aweme2 != null && (video = aweme2.getVideo()) != null) {
            numValueOf2 = Integer.valueOf(video.getWidth());
        }
        if (numValueOf != null && numValueOf2 != null && numValueOf2.intValue() != 0) {
            w0(numValueOf.intValue() / numValueOf2.intValue(), i, i2, this.f8639m);
        }
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null && (qLiveData = c865370XqOU.u) != null) {
            qLiveData.postValue(new Pair<>(Integer.valueOf(i), Integer.valueOf(i2)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0170  */
    @Override // X.InterfaceC20176913qO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSurfaceAvailable(int r9, int r10) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.module.player.SearchVideoPlayerPresenter.onSurfaceAvailable(int, int):void");
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
        QLiveData<Integer> qLiveData;
        QLiveData<C861550XkE> qLiveData2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onPlayFailed] sourceId:");
        sb.append(str);
        sb.append(' ');
        sb.append(T(getAweme()));
        C1181120gjT.LIZ("SearchPlayerPresenter", StringBuilderCache.release(sb));
        OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null && (qLiveData2 = c865370XqOU.l) != null) {
            qLiveData2.postValue(new C861550XkE(str, mediaError));
        }
        C865370XqO c865370XqOU2 = U();
        if (c865370XqOU2 != null && (qLiveData = c865370XqOU2.w) != null) {
            qLiveData.postValue(2);
        }
        v0(new C871930Y2i(1));
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(String str, long j, long j2) {
        String str2;
        long jLongValue;
        String eventType;
        Aweme aweme;
        C863720Xnj c863720Xnj;
        AutoPlayConfig autoPlayConfigLIZ;
        ConcurrentHashMap<String, Long> concurrentHashMap;
        ConcurrentHashMap<String, Long> concurrentHashMap2;
        Long l;
        ConcurrentHashMap<String, Long> concurrentHashMap3;
        Long l2;
        C863720Xnj c863720Xnj2;
        QLiveData<C860980XjJ> qLiveData;
        String nickname;
        User author;
        C870990XzS c870990XzS;
        Video video;
        String aid;
        if (SystemClock.elapsedRealtime() - this.K > PageSessionHandleDelay.DEFAULT) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[onPlayProgressChange] sourceId:");
            sb.append(str);
            sb.append(' ');
            sb.append(T(getAweme()));
            C1181120gjT.LIZ("SearchPlayerPresenter", StringBuilderCache.release(sb));
            this.K = SystemClock.elapsedRealtime();
        }
        OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
        Aweme aweme2 = getAweme();
        String aid2 = null;
        if (aweme2 != null && (video = aweme2.getVideo()) != null) {
            int videoLength = video.getVideoLength();
            C890720YqB c890720YqBLJIIJJI = CommercialFlowFeedService.LIZ().LJIIJJI();
            if (c890720YqBLJIIJJI != null) {
                Aweme aweme3 = getAweme();
                if (aweme3 != null) {
                    aid = aweme3.getAid();
                } else {
                    aid = null;
                }
                c890720YqBLJIIJJI.LJII(videoLength, j, aid);
            }
        }
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null && (c870990XzS = searchCardParams.C) != null) {
            c870990XzS.LJ(j, new ALambdaS905S0100000_21(this, 9));
        }
        if (SearchPaymentSegmentDistribute.LIZIZ()) {
            C778560UZf c778560UZf = C778560UZf.LIZIZ;
            if (c778560UZf.LIZIZ(getAweme(), new ALambdaS905S0100000_21(this, 10))) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[onPlayProgressChange] verifyPaidVideo name:");
                Aweme aweme4 = getAweme();
                if (aweme4 != null && (author = aweme4.getAuthor()) != null) {
                    nickname = author.getNickname();
                } else {
                    nickname = null;
                }
                sb2.append(nickname);
                sb2.append(" position:");
                sb2.append(j);
                sb2.append(' ');
                sb2.append(T(getAweme()));
                C1181120gjT.LIZ("SearchPlayerPresenter", StringBuilderCache.release(sb2));
                c778560UZf.LIZ(getAweme(), j);
            }
        }
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null && (qLiveData = c865370XqOU.g) != null) {
            qLiveData.postValue(new C860980XjJ(str, j, j2));
        }
        C865460XqX c865460XqX = (C865460XqX) getQContext().vmOfManager(C865460XqX.class);
        if (c865460XqX != null) {
            c865460XqX.Yk1(j);
        }
        SearchCardParams searchCardParams2 = this.h;
        if (searchCardParams2 == null || (c863720Xnj2 = searchCardParams2.V) == null || (str2 = c863720Xnj2.LIZJ) == null) {
            str2 = "";
        }
        C862390Xla c862390XlaV = V();
        long jLongValue2 = 0;
        if (c862390XlaV != null && (concurrentHashMap3 = c862390XlaV.e) != null && (l2 = concurrentHashMap3.get(str2)) != null) {
            jLongValue = l2.longValue();
        } else {
            jLongValue = 0;
        }
        C862390Xla c862390XlaV2 = V();
        if (c862390XlaV2 != null && (concurrentHashMap2 = c862390XlaV2.f) != null && (l = concurrentHashMap2.get(str2)) != null) {
            jLongValue2 = l.longValue();
        }
        SearchCardParams searchCardParams3 = this.h;
        if (searchCardParams3 != null && (c863720Xnj = searchCardParams3.V) != null && (autoPlayConfigLIZ = c863720Xnj.LIZ()) != null) {
            if (autoPlayConfigLIZ.needPartPlay() && (j >= jLongValue || (j2 < jLongValue && jLongValue2 > j))) {
                n0();
                EventBusWrapper.post(new C883320YeF(4, "SearchVideoPlayerPresenter", 0));
            } else {
                C862390Xla c862390XlaV3 = V();
                if (c862390XlaV3 != null && (concurrentHashMap = c862390XlaV3.f) != null) {
                    concurrentHashMap.put(str2, Long.valueOf(j));
                }
            }
        }
        Aweme aweme5 = getAweme();
        SearchCardParams searchCardParams4 = this.h;
        if (searchCardParams4 != null) {
            eventType = searchCardParams4.getEventType();
        } else {
            eventType = null;
        }
        C1693360u3f.LJIIJ(eventType, aweme5, null, j);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("save  continuePlayTime : ");
        sb3.append(j);
        sb3.append(" , awemeid : ");
        SearchCardParams searchCardParams5 = this.h;
        if (searchCardParams5 != null && (aweme = searchCardParams5.f8617m) != null) {
            aid2 = aweme.getAid();
        }
        sb3.append(aid2);
        StringBuilderCache.release(sb3);
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
        onSurfaceAvailable(i, i2);
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
        onSurfaceTextureSizeChanged(i, i2);
    }

    public final void w0(float f, int i, int i2, KeepSurfaceTextureView keepSurfaceTextureView) {
        C863720Xnj c863720Xnj;
        int iIntValue;
        Aweme aweme;
        Video video;
        Video video2;
        float f2;
        QLiveData<Integer> qLiveData;
        Integer value;
        if (SearchTextureViewSizeSettings.LIZIZ && C865420XqT.LIZLLL(getAweme())) {
            C865420XqT.LJ(f, i, i2, keepSurfaceTextureView, getAweme());
            return;
        }
        SearchCardParams searchCardParams = this.h;
        String str = null;
        if (searchCardParams != null && (c863720Xnj = searchCardParams.V) != null && c863720Xnj.LIZ() != null) {
            SearchCardParams searchCardParams2 = this.h;
            if (searchCardParams2 != null) {
                str = searchCardParams2.q;
            }
            if (Intrinsics.areEqual(str, "dual")) {
                C862390Xla c862390XlaV = V();
                if (c862390XlaV != null && (qLiveData = c862390XlaV.b) != null && (value = qLiveData.getValue()) != null) {
                    iIntValue = value.intValue();
                } else {
                    iIntValue = 0;
                }
                if (i <= 0 || i2 <= 0 || keepSurfaceTextureView == null || (aweme = getAweme()) == null || (video = aweme.getVideo()) == null) {
                    return;
                }
                int width = video.getWidth();
                Aweme aweme2 = getAweme();
                if (aweme2 == null || (video2 = aweme2.getVideo()) == null) {
                    return;
                }
                int height = video2.getHeight();
                if (width <= 0 || height <= 0) {
                    return;
                }
                float f3 = height / width;
                if (iIntValue == 0) {
                    C878690YSi.LIZIZ(f3, i, i2, keepSurfaceTextureView);
                    return;
                }
                float f4 = i2 / i;
                float f5 = 1.0f;
                if (f4 > f3) {
                    f2 = f3 / f4;
                } else {
                    float f6 = f4 / f3;
                    f2 = 1.0f;
                    f5 = f6;
                }
                Matrix matrix = new Matrix();
                matrix.setScale(f5, f2, i / 2, i2 / 2);
                keepSurfaceTextureView.setTransform(matrix);
                return;
            }
        }
        C878690YSi.LIZIZ(f, i, i2, keepSurfaceTextureView);
    }
}
