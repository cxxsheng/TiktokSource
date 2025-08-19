package com.ss.android.ugc.aweme.xsearch.longvideo;

import X.C09DR;
import X.C09EK;
import X.C0XNL;
import X.C0Y11;
import X.C0Y4G;
import X.C0Y4L;
import X.C0Y4M;
import X.C0Y4O;
import X.C0Y4Q;
import X.C0Y4R;
import X.C0Y4Z;
import X.C0YAW;
import X.C0YD0;
import X.C0YSS;
import X.C1220080hkJ;
import X.C1689470txO;
import X.C16EO;
import X.C21629519e6;
import X.C431801fN;
import X.C778560UZf;
import X.C8398039t;
import X.C870990XzS;
import X.C872320Y3v;
import X.C872380Y4b;
import X.C876030YIc;
import X.C885630Yhy;
import X.C950850ak4;
import X.InterfaceC1689750txq;
import X.InterfaceC1992507kW;
import X.InterfaceC872170Y3g;
import X.InterfaceC872300Y3t;
import X.InterfaceC873680Y9b;
import X.InterfaceC889180Ynh;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.JavaOnlyMap;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.metrics.video.SearchVideoPlayExperienceState;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.feed.widget.LinearGradientDraweeView;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.o.oplayer.config.RenderType;
import com.ss.android.ugc.aweme.o.oplayer.modules.container.DVideoContainerModule;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.absettings.SearchPaymentSegmentDistribute;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.components.media.longvideov2.SearchLongVideoV2PlayCore;
import com.ss.android.ugc.aweme.search.components.model.SearchBtmInfo;
import com.ss.android.ugc.aweme.search.components.monitor.VideoPlayFinishMobEvent;
import com.ss.android.ugc.aweme.search.components.monitor.VideoPlayMobEvent;
import com.ss.android.ugc.aweme.search.components.monitor.VideoPlayTimeMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.DcmInfo;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchLongVideoV2ForLynx extends FrameLayout implements InterfaceC873680Y9b, C0YAW, InterfaceC1689750txq, InterfaceC889180Ynh {
    public final TransmitHandler a;
    public C0Y4M b;
    public final QUIManager c;
    public final Lazy d;
    public C0Y4G e;
    public final boolean f;
    public int g;
    public final LinearGradientDraweeView h;
    public final View i;
    public final LinearLayout j;
    public long k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Set<String> f13725m;
    public String n;
    public C0Y4L o;
    public final Lazy p;

    @Override // X.InterfaceC1689750txq
    public final void LJIILL() {
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLI() {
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

    @Override // X.InterfaceC873680Y9b
    public final void LLIFFJFJJ() {
    }

    @Override // X.InterfaceC873680Y9b
    public final String M1() {
        return "defaultString";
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

    @Override // X.InterfaceC873680Y9b
    public final void releaseMedia() {
    }

    public void setAutoPlay(boolean z) {
    }

    public void setAweme(String aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    public void setGuide(boolean z) {
    }

    public void setProgressBar(boolean z) {
    }

    public final C0Y4M getDataProvider() {
        return this.b;
    }

    @Override // X.C0Y8T
    public final int sessionId() {
        return this.g;
    }

    @Override // X.InterfaceC889180Ynh
    public final InterfaceC873680Y9b LJIIJ() {
        return getCore();
    }

    @Override // X.InterfaceC873680Y9b
    public final View LJJLIIIJLLLLLLLZ() {
        return getCore();
    }

    @Override // X.InterfaceC889180Ynh
    public final ScrollStateObserver n2() {
        return getMScrollStateObserver();
    }

    @Override // X.InterfaceC1689750txq
    public final void onResume() {
        this.k = System.currentTimeMillis();
    }

    private final Observer<List<String>> getPaidStatusObserver() {
        return (Observer) this.p.getValue();
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIIZZ() {
        C0Y4R c0y4r;
        C0Y4M c0y4m = this.b;
        if (c0y4m != null && (c0y4r = c0y4m.LJ) != null) {
            c0y4r.LJIIIZ();
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIZ() {
        C0Y4R c0y4r;
        C0Y4M c0y4m = this.b;
        if (c0y4m != null && (c0y4r = c0y4m.LJ) != null) {
            c0y4r.LJIIIZ();
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLIIIJLJLI() {
        C0Y4R c0y4r;
        C0Y4M c0y4m = this.b;
        if (c0y4m != null && (c0y4r = c0y4m.LJ) != null) {
            c0y4r.LJLJLLL(50L);
        }
    }

    public final SearchLongVideoV2PlayCore getCore() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SearchLongVideoV2PlayCore) value;
    }

    public final Aweme getMAweme() {
        C0Y4M c0y4m = this.b;
        if (c0y4m != null) {
            return c0y4m.LJII;
        }
        return null;
    }

    public final Function2<String, Map<String, ? extends Object>, Unit> getMEventChangeListener() {
        C0Y4M c0y4m = this.b;
        if (c0y4m != null) {
            return c0y4m.LJIIL;
        }
        return null;
    }

    public final C09DR getMPlayer() {
        C0Y4M c0y4m = this.b;
        if (c0y4m != null) {
            return c0y4m.LJFF;
        }
        return null;
    }

    public final a0 getMScrollStateManager() {
        C0Y4M c0y4m = this.b;
        if (c0y4m != null) {
            return c0y4m.LIZJ;
        }
        return null;
    }

    public final ScrollStateObserver getMScrollStateObserver() {
        C0Y4M c0y4m = this.b;
        if (c0y4m != null) {
            return c0y4m.LIZLLL;
        }
        return null;
    }

    public final C0Y4O getMobEventHelper() {
        C0Y4M c0y4m = this.b;
        if (c0y4m != null) {
            return c0y4m.LIZIZ;
        }
        return null;
    }

    public final C870990XzS getPaymentVideoPreviewHelper() {
        C0Y4M c0y4m = this.b;
        if (c0y4m != null) {
            return c0y4m.LJIIZILJ;
        }
        return null;
    }

    public final void LIZJ() {
        Lazy lazy = SearchTool.LIZ;
        FragmentActivity fragmentActivityLJFF = SearchTool.LJFF(getContext());
        if (fragmentActivityLJFF != null) {
            C885630Yhy.LIZ(fragmentActivityLJFF).Yk1(fragmentActivityLJFF, getPaidStatusObserver());
        }
    }

    public final void LJ() {
        Lazy lazy = SearchTool.LIZ;
        FragmentActivity fragmentActivityLJFF = SearchTool.LJFF(getContext());
        if (fragmentActivityLJFF != null) {
            C885630Yhy.LIZ(fragmentActivityLJFF).Zk1(getPaidStatusObserver());
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void LJIJ() {
        String aid;
        LIZ("error", new HashMap());
        Aweme mAweme = getMAweme();
        if (mAweme == null || (aid = mAweme.getAid()) == null) {
            aid = "";
        }
        C431801fN.LIZJ(aid, SearchVideoPlayExperienceState.OUTER_SCROLL_PLAY_FAILED, MapsKt__MapsKt.hashMapOf(TuplesKt.to("play_failed_msg", "long_video_error")));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C870990XzS paymentVideoPreviewHelper = getPaymentVideoPreviewHelper();
        if (paymentVideoPreviewHelper != null) {
            paymentVideoPreviewHelper.LJII = false;
        }
        LJIIIZ();
        EventBusWrapper.unregister(this);
        SearchMediaCenter.LIZ.LJIJ(getCore());
        a0 mScrollStateManager = getMScrollStateManager();
        if (mScrollStateManager != null) {
            mScrollStateManager.LJIJJ(getMScrollStateObserver());
        }
        QmiHandler.removeCallbacksAndMessages2(this.a, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        a0 a0Var;
        C0Y11 c0y11;
        C0Y11 c0y112;
        InterfaceC872300Y3t interfaceC872300Y3t;
        Fragment containerFragment;
        String str;
        Map<String, Object> mapLIZ;
        String string;
        Map<String, String> map;
        super.onAttachedToWindow();
        C0Y4O mobEventHelper = getMobEventHelper();
        if (mobEventHelper != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ItemMobParam itemMobParam = mobEventHelper.LIZ.LJIIJ;
            if (itemMobParam == null || (str = itemMobParam.LJII) == null) {
                str = "general_search";
            }
            linkedHashMap.put("enter_from", str);
            ItemMobParam itemMobParam2 = mobEventHelper.LIZ.LJIIJ;
            if (itemMobParam2 != null && (map = itemMobParam2.LJJIIJZLJL) != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            C0Y4L c0y4l = mobEventHelper.LIZ.LJIJJLI;
            if (c0y4l != null && (mapLIZ = c0y4l.LIZ()) != null) {
                for (Map.Entry<String, Object> entry2 : mapLIZ.entrySet()) {
                    Object value = entry2.getValue();
                    if (value != null && (string = value.toString()) != null) {
                        linkedHashMap.put(entry2.getKey(), string);
                    }
                }
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("video_lv_show", linkedHashMap, "com.ss.android.ugc.aweme.search.components.media.longvideov2.SearchLongVideoV2MobForLynx", "com.ss.android.ugc.aweme.search.components.media.longvideov2.SearchLongVideoV2MobForLynx", "sendVideoLVShowEvent", "()V", "0");
        }
        EventBusWrapper.register(this);
        if (this.f) {
            C0YSS c0yssLIZ = C1220080hkJ.LIZ(this);
            C0Y11 c0y113 = null;
            if (c0yssLIZ != null) {
                a0Var = c0yssLIZ.LIZ;
            } else {
                a0Var = null;
            }
            setMScrollStateManager(a0Var);
            C0Y4M c0y4m = this.b;
            if (c0y4m != null) {
                if (c0yssLIZ != null) {
                    interfaceC872300Y3t = c0yssLIZ.LIZIZ;
                } else {
                    interfaceC872300Y3t = null;
                }
                c0y4m.LJIJI = interfaceC872300Y3t;
                C0Y4L c0y4l2 = c0y4m.LJIJJLI;
                if (c0y4l2 != null) {
                    if (interfaceC872300Y3t != null) {
                        containerFragment = interfaceC872300Y3t.getContainerFragment();
                    } else {
                        containerFragment = null;
                    }
                    c0y4l2.LIZIZ = containerFragment;
                }
            }
            C0Y4M c0y4m2 = this.b;
            if (c0y4m2 != null) {
                c0y11 = c0y4m2.LIZ;
            } else {
                c0y11 = null;
            }
            if (c0y11 instanceof C872320Y3v) {
                if (c0y4m2 != null) {
                    c0y112 = c0y4m2.LIZ;
                } else {
                    c0y112 = null;
                }
                Intrinsics.checkNotNull(c0y112, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.components.dynamic.SearchLynxPlayObserver");
                C872320Y3v c872320Y3v = (C872320Y3v) c0y112;
                if (c0yssLIZ != null) {
                    c0y113 = c0yssLIZ.LIZJ;
                }
                c872320Y3v.b = c0y113;
            }
            SearchMediaCenter.LIZ.LJIILJJIL(getCore());
            a0 mScrollStateManager = getMScrollStateManager();
            if (mScrollStateManager != null) {
                mScrollStateManager.LJIJI(getMScrollStateObserver());
            }
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void onPlayCompleted() {
        String str;
        String str2;
        String str3;
        String str4;
        String authorUid;
        String aid;
        String string;
        Map<String, String> mapEmptyMap;
        Map<String, Object> mapLIZ;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        List<Integer> list;
        Integer num;
        C0Y4O mobEventHelper = getMobEventHelper();
        if (mobEventHelper != null) {
            ItemMobParam itemMobParam = mobEventHelper.LIZ.LJIIJ;
            DcmInfo dcmInfo = null;
            if (itemMobParam != null) {
                str = itemMobParam.LJII;
            } else {
                str = null;
            }
            if (str != null && str.length() != 0) {
                ItemMobParam itemMobParam2 = mobEventHelper.LIZ.LJIIJ;
                if (itemMobParam2 != null) {
                    str2 = itemMobParam2.LJII;
                } else {
                    str2 = null;
                }
            } else {
                str2 = "general_search";
            }
            VideoPlayFinishMobEvent videoPlayFinishMobEvent = new VideoPlayFinishMobEvent(mobEventHelper.LIZ.LJIIJ);
            Integer numValueOf = Integer.valueOf(mobEventHelper.LIZ.LJI);
            if (numValueOf != null) {
                numValueOf.intValue();
                videoPlayFinishMobEvent.LJIIJJI = String.valueOf(numValueOf);
            }
            videoPlayFinishMobEvent.LJJJJJ(mobEventHelper.LIZ.LJII);
            Intrinsics.checkNotNull(str2);
            videoPlayFinishMobEvent.LIZJ = str2;
            C0Y4M c0y4m = mobEventHelper.LIZ;
            ItemMobParam itemMobParam3 = c0y4m.LJIIJ;
            if (itemMobParam3 != null) {
                str3 = itemMobParam3.LJIIL;
            } else {
                str3 = null;
            }
            videoPlayFinishMobEvent.LJJIL = str3;
            videoPlayFinishMobEvent.LJJIIZI = mobEventHelper.LIZIZ;
            videoPlayFinishMobEvent.LJJLIIIJJIZ = 0;
            if (itemMobParam3 != null) {
                str4 = itemMobParam3.LJFF;
            } else {
                str4 = null;
            }
            videoPlayFinishMobEvent.LJLJL = str4;
            Aweme aweme = c0y4m.LJII;
            if (aweme != null) {
                authorUid = aweme.getAuthorUid();
            } else {
                authorUid = null;
            }
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            videoPlayFinishMobEvent.LJ("author_id", authorUid, c8398039t);
            Aweme aweme2 = mobEventHelper.LIZ.LJII;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            videoPlayFinishMobEvent.LJ("group_id", aid, c8398039t);
            Aweme aweme3 = mobEventHelper.LIZ.LJII;
            if (aweme3 != null && (lVideoBriefStruct = aweme3.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null && (list = albumInfoStruct.typeList) != null && (num = (Integer) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                string = num.toString();
            } else {
                string = null;
            }
            videoPlayFinishMobEvent.LJ("album_type", string, c8398039t);
            videoPlayFinishMobEvent.LJ("is_fullscreen", "0", c8398039t);
            ItemMobParam itemMobParam4 = mobEventHelper.LIZ.LJIIJ;
            if (itemMobParam4 == null || (mapEmptyMap = itemMobParam4.LJJIIJZLJL) == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            videoPlayFinishMobEvent.appendExtraParams(mapEmptyMap);
            Aweme aweme4 = mobEventHelper.LIZ.LJII;
            if (aweme4 != null) {
                dcmInfo = aweme4.getDcmInfo();
            }
            EventTrackingUtils.mergeSearchParamsFromDcm(videoPlayFinishMobEvent, dcmInfo, Boolean.FALSE);
            C0Y4L c0y4l = mobEventHelper.LIZ.LJIJJLI;
            if (c0y4l != null && (mapLIZ = c0y4l.LIZ()) != null) {
                videoPlayFinishMobEvent.LIZIZ(mapLIZ);
            }
            videoPlayFinishMobEvent.post();
        }
        LIZ("ended", new HashMap());
    }

    @Override // X.InterfaceC1689750txq
    public final void onPause() {
        String percentage;
        String str;
        String str2;
        String str3;
        String str4;
        String authorUid;
        String aid;
        String string;
        Map<String, String> mapEmptyMap;
        Map<String, Object> mapLIZ;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        List<Integer> list;
        Integer num;
        C1689470txO videoInfo;
        LIZ("pause", new HashMap());
        if (this.k > -1) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.k;
            this.k = -1L;
            C09DR mPlayer = getMPlayer();
            if (mPlayer == null || (videoInfo = mPlayer.getVideoInfo()) == null) {
                percentage = "0";
            } else {
                percentage = String.valueOf((jCurrentTimeMillis * 1.0f) / videoInfo.getDuration());
            }
            C0Y4O mobEventHelper = getMobEventHelper();
            if (mobEventHelper != null) {
                Intrinsics.checkNotNullParameter(percentage, "percentage");
                ItemMobParam itemMobParam = mobEventHelper.LIZ.LJIIJ;
                DcmInfo dcmInfo = null;
                if (itemMobParam != null) {
                    str = itemMobParam.LJII;
                } else {
                    str = null;
                }
                if (str != null && str.length() != 0) {
                    ItemMobParam itemMobParam2 = mobEventHelper.LIZ.LJIIJ;
                    if (itemMobParam2 != null) {
                        str2 = itemMobParam2.LJII;
                    } else {
                        str2 = null;
                    }
                } else {
                    str2 = "general_search";
                }
                VideoPlayTimeMobEvent videoPlayTimeMobEvent = new VideoPlayTimeMobEvent(mobEventHelper.LIZ.LJIIJ);
                videoPlayTimeMobEvent.LLIIJLIL(Integer.valueOf(mobEventHelper.LIZ.LJI));
                videoPlayTimeMobEvent.LJJJJL(mobEventHelper.LIZ.LJII);
                Intrinsics.checkNotNull(str2);
                videoPlayTimeMobEvent.LIZJ = str2;
                C0Y4M c0y4m = mobEventHelper.LIZ;
                ItemMobParam itemMobParam3 = c0y4m.LJIIJ;
                if (itemMobParam3 != null) {
                    str3 = itemMobParam3.LJIIL;
                } else {
                    str3 = null;
                }
                videoPlayTimeMobEvent.LJJIL = str3;
                videoPlayTimeMobEvent.LJJLIIIJ = C16EO.LJJIJ(c0y4m.LJII);
                videoPlayTimeMobEvent.LJJIIZI = mobEventHelper.LIZIZ;
                videoPlayTimeMobEvent.LJJJLIIL = jCurrentTimeMillis;
                videoPlayTimeMobEvent.LJJL = 0;
                ItemMobParam itemMobParam4 = mobEventHelper.LIZ.LJIIJ;
                if (itemMobParam4 != null) {
                    str4 = itemMobParam4.LJFF;
                } else {
                    str4 = null;
                }
                videoPlayTimeMobEvent.LJLL = str4;
                C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                videoPlayTimeMobEvent.LJ("percentage", percentage, c8398039t);
                Aweme aweme = mobEventHelper.LIZ.LJII;
                if (aweme != null) {
                    authorUid = aweme.getAuthorUid();
                } else {
                    authorUid = null;
                }
                videoPlayTimeMobEvent.LJ("author_id", authorUid, c8398039t);
                Aweme aweme2 = mobEventHelper.LIZ.LJII;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                videoPlayTimeMobEvent.LJ("group_id", aid, c8398039t);
                Aweme aweme3 = mobEventHelper.LIZ.LJII;
                if (aweme3 != null && (lVideoBriefStruct = aweme3.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null && (list = albumInfoStruct.typeList) != null && (num = (Integer) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                    string = num.toString();
                } else {
                    string = null;
                }
                videoPlayTimeMobEvent.LJ("album_type", string, c8398039t);
                videoPlayTimeMobEvent.LJ("is_fullscreen", "0", c8398039t);
                ItemMobParam itemMobParam5 = mobEventHelper.LIZ.LJIIJ;
                if (itemMobParam5 == null || (mapEmptyMap = itemMobParam5.LJJIIJZLJL) == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                videoPlayTimeMobEvent.appendExtraParams(mapEmptyMap);
                Aweme aweme4 = mobEventHelper.LIZ.LJII;
                if (aweme4 != null) {
                    dcmInfo = aweme4.getDcmInfo();
                }
                EventTrackingUtils.mergeSearchParamsFromDcm(videoPlayTimeMobEvent, dcmInfo, Boolean.FALSE);
                C0Y4L c0y4l = mobEventHelper.LIZ.LJIJJLI;
                if (c0y4l != null && (mapLIZ = c0y4l.LIZ()) != null) {
                    videoPlayTimeMobEvent.LIZIZ(mapLIZ);
                }
                videoPlayTimeMobEvent.post();
            }
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void onRenderFirstFrame() {
        LinearGradientDraweeView linearGradientDraweeView;
        String aid;
        Video video;
        String aid2;
        List<ImageUrlStruct> list;
        String str;
        String str2;
        String str3;
        String authorUid;
        String aid3;
        String string;
        Map<String, String> mapEmptyMap;
        DcmInfo dcmInfo;
        Map<String, Object> mapLIZ;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        List<Integer> list2;
        Integer num;
        String str4;
        this.k = System.currentTimeMillis();
        C0Y4O mobEventHelper = getMobEventHelper();
        Integer numValueOf = null;
        if (mobEventHelper != null) {
            ItemMobParam itemMobParam = mobEventHelper.LIZ.LJIIJ;
            if (itemMobParam != null && (str4 = itemMobParam.LJII) != null && str4.length() != 0) {
                ItemMobParam itemMobParam2 = mobEventHelper.LIZ.LJIIJ;
                if (itemMobParam2 != null) {
                    str = itemMobParam2.LJII;
                } else {
                    str = null;
                }
            } else {
                str = "general_search";
            }
            VideoPlayMobEvent videoPlayMobEvent = new VideoPlayMobEvent(mobEventHelper.LIZ.LJIIJ);
            videoPlayMobEvent.LJJJJZI(Integer.valueOf(mobEventHelper.LIZ.LJI));
            videoPlayMobEvent.LJJJJJ(mobEventHelper.LIZ.LJII);
            Intrinsics.checkNotNull(str);
            videoPlayMobEvent.LIZJ = str;
            C0Y4M c0y4m = mobEventHelper.LIZ;
            ItemMobParam itemMobParam3 = c0y4m.LJIIJ;
            if (itemMobParam3 != null) {
                str2 = itemMobParam3.LJIIL;
            } else {
                str2 = null;
            }
            videoPlayMobEvent.LJJIL = str2;
            videoPlayMobEvent.LJJLIIJ = 0;
            if (itemMobParam3 != null) {
                str3 = itemMobParam3.LJFF;
            } else {
                str3 = null;
            }
            videoPlayMobEvent.LJJLIIIJLLLLLLLZ = str3;
            Aweme aweme = c0y4m.LJII;
            if (aweme != null) {
                authorUid = aweme.getAuthorUid();
            } else {
                authorUid = null;
            }
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            videoPlayMobEvent.LJ("author_id", authorUid, c8398039t);
            Aweme aweme2 = mobEventHelper.LIZ.LJII;
            if (aweme2 != null) {
                aid3 = aweme2.getAid();
            } else {
                aid3 = null;
            }
            videoPlayMobEvent.LJ("group_id", aid3, c8398039t);
            Aweme aweme3 = mobEventHelper.LIZ.LJII;
            if (aweme3 != null && (lVideoBriefStruct = aweme3.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null && (list2 = albumInfoStruct.typeList) != null && (num = (Integer) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
                string = num.toString();
            } else {
                string = null;
            }
            videoPlayMobEvent.LJ("album_type", string, c8398039t);
            videoPlayMobEvent.LJ("is_fullscreen", "0", c8398039t);
            ItemMobParam itemMobParam4 = mobEventHelper.LIZ.LJIIJ;
            if (itemMobParam4 == null || (mapEmptyMap = itemMobParam4.LJJIIJZLJL) == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            videoPlayMobEvent.appendExtraParams(mapEmptyMap);
            Aweme aweme4 = mobEventHelper.LIZ.LJII;
            if (aweme4 != null) {
                dcmInfo = aweme4.getDcmInfo();
            } else {
                dcmInfo = null;
            }
            EventTrackingUtils.mergeSearchParamsFromDcm(videoPlayMobEvent, dcmInfo, Boolean.FALSE);
            C0Y4L c0y4l = mobEventHelper.LIZ.LJIJJLI;
            if (c0y4l != null && (mapLIZ = c0y4l.LIZ()) != null) {
                videoPlayMobEvent.LIZIZ(mapLIZ);
            }
            videoPlayMobEvent.post();
        }
        LinearGradientDraweeView linearGradientDraweeView2 = this.h;
        if ((linearGradientDraweeView2 == null || linearGradientDraweeView2.getVisibility() != 8) && (linearGradientDraweeView = this.h) != null) {
            linearGradientDraweeView.setVisibility(8);
        }
        this.l = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Aweme mAweme = getMAweme();
        if (mAweme != null) {
            aid = mAweme.getAid();
        } else {
            aid = null;
        }
        String strValueOf = String.valueOf(jCurrentTimeMillis - C431801fN.LIZIZ(0, aid));
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("duration", strValueOf));
        if (C21629519e6.LJJJIL(getMAweme())) {
            mapHashMapOf.put("audio_play_duration", strValueOf);
            Aweme mAweme2 = getMAweme();
            if (mAweme2 != null && (list = mAweme2.images) != null) {
                numValueOf = Integer.valueOf(list.size());
            }
            mapHashMapOf.put("total_image_count", String.valueOf(numValueOf));
        } else {
            Aweme mAweme3 = getMAweme();
            if (mAweme3 != null && (video = mAweme3.getVideo()) != null) {
                numValueOf = Integer.valueOf(video.getDuration());
            }
            mapHashMapOf.put("video_duration", String.valueOf(numValueOf));
        }
        Aweme mAweme4 = getMAweme();
        if (mAweme4 == null || (aid2 = mAweme4.getAid()) == null) {
            aid2 = "";
        }
        C431801fN.LIZJ(aid2, SearchVideoPlayExperienceState.OUTER_SCROLL_PLAY_FIRST_FRAME, mapHashMapOf);
    }

    public final void setDataProvider(C0Y4M c0y4m) {
        this.b = c0y4m;
    }

    public void setEventChangeListener(Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2) {
        setMEventChangeListener(function2);
    }

    private final void setMPlayer(C09DR c09dr) {
        C0Y4M c0y4m = this.b;
        if (c0y4m != null) {
            c0y4m.LJFF = c09dr;
        }
    }

    private final void setPaymentVideoPreviewHelper(C870990XzS c870990XzS) {
        C0Y4M c0y4m = this.b;
        if (c0y4m != null) {
            c0y4m.LJIIZILJ = c870990XzS;
        }
    }

    @Override // X.C0Y8T
    public final void LJII(int i) {
        if (this.g == i) {
            this.g = -1;
        }
    }

    public final void setInFreePlayTime(boolean z) {
        C0Y4M c0y4m = this.b;
        if (c0y4m != null) {
            c0y4m.LJIILL = z;
        }
    }

    public void setLongAweme(String longAweme) {
        Intrinsics.checkNotNullParameter(longAweme, "longAweme");
    }

    public final void setMEventChangeListener(Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2) {
        C0Y4M c0y4m = this.b;
        if (c0y4m != null) {
            c0y4m.LJIIL = function2;
        }
    }

    public final void setMScrollStateManager(a0 a0Var) {
        C0Y4M c0y4m = this.b;
        if (c0y4m != null) {
            c0y4m.LIZJ = a0Var;
        }
    }

    public final void setMScrollStateObserver(ScrollStateObserver scrollStateObserver) {
        C0Y4M c0y4m = this.b;
        if (c0y4m != null) {
            c0y4m.LIZLLL = scrollStateObserver;
        }
    }

    public final void setMobEventHelper(C0Y4O c0y4o) {
        C0Y4M c0y4m = this.b;
        if (c0y4m != null) {
            c0y4m.LIZIZ = c0y4o;
        }
    }

    public void setRepeat(boolean z) {
        C0Y4M c0y4m = this.b;
        if (c0y4m != null) {
            c0y4m.LJIILJJIL = z;
        }
    }

    public final void setStartPosition(int i) {
        C0Y4M c0y4m = this.b;
        if (c0y4m != null) {
            c0y4m.LJIIIZ = i;
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(boolean z) {
        if (z) {
            LIZ("loading", new HashMap());
        }
    }

    public void setPlaybackRate(float f) {
        C09DR mPlayer = getMPlayer();
        if (mPlayer != null) {
            mPlayer.setSpeed(f);
        }
    }

    private final void setMAweme(Aweme aweme) {
        Aweme aweme2;
        C0Y4M c0y4m;
        C0Y4M c0y4m2 = this.b;
        if (c0y4m2 != null) {
            aweme2 = c0y4m2.LJII;
        } else {
            aweme2 = null;
        }
        if (!Intrinsics.areEqual(aweme, aweme2) && (c0y4m = this.b) != null) {
            c0y4m.LJIIIIZZ = true;
        }
        C0Y4M c0y4m3 = this.b;
        if (c0y4m3 != null) {
            c0y4m3.LJII = aweme;
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void Ya(DPlayerState newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        if (C0Y4Q.LIZ[newState.ordinal()] == 3) {
            LIZ("play", new HashMap());
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlaying(String str) {
        OnUIPlayListener.CC.$default$onPlaying(this, str);
        Lazy lazy = SearchTools.LIZ;
        C950850ak4.LIZIZ(SearchTools.LJIIIIZZ(getContext()), getMAweme());
    }

    public void setMuted(boolean z) {
        if (z) {
            C09DR mPlayer = getMPlayer();
            if (mPlayer != null) {
                mPlayer.mute();
                return;
            }
            return;
        }
        C09DR mPlayer2 = getMPlayer();
        if (mPlayer2 == null) {
            return;
        }
        mPlayer2.unMute();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str) {
        String aid;
        OnUIPlayListener.CC.$default$onPausePlay(this, str);
        Aweme mAweme = getMAweme();
        if (mAweme == null || (aid = mAweme.getAid()) == null) {
            aid = "";
        }
        C431801fN.LIZJ(aid, SearchVideoPlayExperienceState.OUTER_SCROLL_PLAY_STOP, null);
        Lazy lazy = SearchTools.LIZ;
        C950850ak4.LIZ(SearchTools.LJIIIIZZ(getContext()), getMAweme());
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.lon10.SearchLongVideoV2ForLynx", "com_ss_android_ugc_aweme_xsearch_longvideo_SearchLongVideoV2ForLynx_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Subscribe
    public final void onVideoPayStatusEvent(C09EK event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZ;
        if (i != 1) {
            if (i == 3) {
                LIZ("video_pay", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_paid", 1)));
                return;
            }
            return;
        }
        LIZ("video_pay", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_paid", 0)));
    }

    public void setBtmInfo(SearchBtmInfo btmInfo) {
        Fragment containerFragment;
        Intrinsics.checkNotNullParameter(btmInfo, "btmInfo");
        C0Y4L c0y4l = new C0Y4L();
        this.o = c0y4l;
        c0y4l.LIZIZ(btmInfo);
        C0Y4M c0y4m = this.b;
        if (c0y4m != null) {
            C0Y4L c0y4l2 = this.o;
            c0y4m.LJIJJLI = c0y4l2;
            if (c0y4l2 != null) {
                c0y4l2.LIZ = c0y4m.LJIJJ;
                InterfaceC872300Y3t interfaceC872300Y3t = c0y4m.LJIJI;
                if (interfaceC872300Y3t != null) {
                    containerFragment = interfaceC872300Y3t.getContainerFragment();
                } else {
                    containerFragment = null;
                }
                c0y4l2.LIZIZ = containerFragment;
            }
        }
    }

    public void setObjectFit(String objectFit) {
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        Lazy<Set<String>> lazy = LynxSearchLongVideoV2.a;
        if (!Intrinsics.areEqual(objectFit, "fill") && !Intrinsics.areEqual(objectFit, "")) {
            RenderType renderType = RenderType.FIT_INSIDE;
            return;
        }
        C0Y4M c0y4m = this.b;
        if (c0y4m == null) {
            return;
        }
        RenderType renderType2 = RenderType.FIT_CROP;
        Intrinsics.checkNotNullParameter(renderType2, "<set-?>");
        c0y4m.LJIIJJI = renderType2;
    }

    public void setSessionId(int i) {
        C0Y4R c0y4r;
        this.g = i;
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(i);
        if (c0yd0LIZIZ != null) {
            c0yd0LIZIZ.LJ = new WeakReference<>(this);
        }
        SearchLongVideoV2PlayCore core = getCore();
        if (c0yd0LIZIZ != null) {
            c0yd0LIZIZ.LJIIIZ(new WeakReference<>(core));
        }
        C0Y4M c0y4m = this.b;
        if (c0y4m != null && (c0y4r = c0y4m.LJ) != null && c0yd0LIZIZ != null) {
            c0yd0LIZIZ.LJI = new WeakReference<>(c0y4r);
        }
        C0Y4G c0y4g = this.e;
        if (c0y4g != null) {
            setAwemeIndex(c0y4g);
        }
    }

    public void setLogExtra(HashMap<String, Object> logExtra) {
        ItemMobParam itemMobParam;
        C0Y4M c0y4m;
        ItemMobParam itemMobParam2;
        ItemMobParam itemMobParam3;
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        HashMap map = new HashMap();
        for (Map.Entry<String, Object> entry : logExtra.entrySet()) {
            if (entry.getValue() != null) {
                if (entry.getValue() instanceof JavaOnlyMap) {
                    map.put(entry.getKey(), GsonProtectorUtils.toJson(GsonHolder.LIZIZ().getGson(), entry.getValue()));
                } else {
                    map.put(entry.getKey(), String.valueOf(entry.getValue()));
                    if (Intrinsics.areEqual("enter_from", entry.getKey())) {
                        C0Y4M c0y4m2 = this.b;
                        if (c0y4m2 != null && (itemMobParam3 = c0y4m2.LJIIJ) != null) {
                            String str = (String) map.get("enter_from");
                            if (str == null) {
                                str = "general_search";
                            }
                            itemMobParam3.LJII = str;
                        }
                        map.remove("enter_from");
                    }
                }
            }
        }
        if (map.keySet().contains("request_id") && (c0y4m = this.b) != null && (itemMobParam2 = c0y4m.LJIIJ) != null) {
            String str2 = (String) map.get("request_id");
            if (str2 == null) {
                str2 = "";
            }
            itemMobParam2.LJIILJJIL = str2;
        }
        C0Y4M c0y4m3 = this.b;
        if (c0y4m3 != null && (itemMobParam = c0y4m3.LJIIJ) != null) {
            itemMobParam.LJJIIJZLJL = map;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x014a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SearchLongVideoV2ForLynx(android.content.Context r7) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xsearch.longvideo.SearchLongVideoV2ForLynx.<init>(android.content.Context):void");
    }

    public void setAwemeIndex(C0Y4G awemeIndex) {
        String aid;
        Video video;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(awemeIndex, "awemeIndex");
        this.e = awemeIndex;
        C0Y4M c0y4m = this.b;
        if (c0y4m != null) {
            c0y4m.LJI = awemeIndex.LIZ;
        }
        int i = this.g;
        if (i == -1) {
            return;
        }
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(i);
        Intrinsics.checkNotNull(c0yd0LIZIZ);
        List<Aweme> awemeList = c0yd0LIZIZ.LIZ.getAwemeList();
        Intrinsics.checkNotNull(awemeList);
        if (awemeIndex.LIZIZ < awemeList.size()) {
            Aweme aweme2 = awemeList.get(awemeIndex.LIZIZ);
            Intrinsics.checkNotNullExpressionValue(aweme2, "get(...)");
            Aweme aweme3 = aweme2;
            Intrinsics.checkNotNullParameter(aweme3, "aweme");
            String aid2 = aweme3.getAid();
            Aweme mAweme = getMAweme();
            if (mAweme != null) {
                aid = mAweme.getAid();
            } else {
                aid = null;
            }
            if (!Intrinsics.areEqual(aid2, aid)) {
                this.l = false;
                setMAweme(aweme3);
                if (SearchPaymentSegmentDistribute.LIZIZ()) {
                    if (C0Y4Z.LIZLLL(aweme3)) {
                        LinearLayout linearLayout = this.j;
                        if (linearLayout != null) {
                            linearLayout.setVisibility(0);
                        }
                        View view = this.i;
                        if (view != null) {
                            view.setVisibility(0);
                        }
                    } else {
                        LinearLayout linearLayout2 = this.j;
                        if (linearLayout2 != null) {
                            linearLayout2.setVisibility(8);
                        }
                        View view2 = this.i;
                        if (view2 != null) {
                            view2.setVisibility(8);
                        }
                        if (C0Y4Z.LJ(aweme3) && getPaymentVideoPreviewHelper() == null) {
                            setPaymentVideoPreviewHelper(new C870990XzS());
                            C870990XzS paymentVideoPreviewHelper = getPaymentVideoPreviewHelper();
                            if (paymentVideoPreviewHelper != null) {
                                paymentVideoPreviewHelper.LIZ = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uh5);
                                paymentVideoPreviewHelper.LIZIZ = null;
                                paymentVideoPreviewHelper.LIZJ = null;
                                paymentVideoPreviewHelper.LIZLLL = null;
                                paymentVideoPreviewHelper.LJ = null;
                            }
                        }
                        C870990XzS paymentVideoPreviewHelper2 = getPaymentVideoPreviewHelper();
                        if (paymentVideoPreviewHelper2 != null) {
                            paymentVideoPreviewHelper2.LIZ(aweme3);
                        }
                    }
                }
                IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                if (iAwemeServiceLJIJI != null) {
                    iAwemeServiceLJIJI.LLIIIZ(getMAweme());
                }
                if (getMAweme() != null) {
                    C0Y4M c0y4m2 = this.b;
                    if (c0y4m2 != null && (aweme = c0y4m2.LJII) != null) {
                        this.c.bind(DVideoContainerModule.class, new C872380Y4b(aweme));
                    }
                    Aweme mAweme2 = getMAweme();
                    if (mAweme2 != null && (video = mAweme2.getVideo()) != null) {
                        Lazy lazy = SearchTool.LIZ;
                        UrlModel resetCover = video.getResetCover();
                        if (resetCover != null || (resetCover = video.getOriginCover()) != null) {
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(resetCover);
                            lightenImageRequestBuilderLoad.callerId("SearchLVV2ForLynx");
                            lightenImageRequestBuilderLoad.into(this.h);
                        }
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void LLILZ(long j, long j2) {
        String nickname;
        User author;
        C870990XzS paymentVideoPreviewHelper = getPaymentVideoPreviewHelper();
        if (paymentVideoPreviewHelper != null) {
            paymentVideoPreviewHelper.LJ(j, new ALambdaS905S0100000_21(this, 244));
        }
        if (SearchPaymentSegmentDistribute.LIZIZ()) {
            C778560UZf c778560UZf = C778560UZf.LIZIZ;
            if (c778560UZf.LIZIZ(getMAweme(), new ALambdaS905S0100000_21(this, 245))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("verifyPaidVideo name:");
                Aweme mAweme = getMAweme();
                if (mAweme != null && (author = mAweme.getAuthor()) != null) {
                    nickname = author.getNickname();
                } else {
                    nickname = null;
                }
                sb.append(nickname);
                sb.append(" position:");
                sb.append(j);
                StringBuilderCache.release(sb);
                c778560UZf.LIZ(getMAweme(), j);
            }
        }
        LIZ("timeupdate", MapsKt__MapsKt.hashMapOf(TuplesKt.to("playTime", Long.valueOf(j))));
    }

    public final void LIZ(String str, Map<String, ? extends Object> map) {
        C0YD0 c0yd0LIZIZ;
        InterfaceC872170Y3g interfaceC872170Y3g;
        C0YD0 c0yd0LIZIZ2;
        InterfaceC872170Y3g interfaceC872170Y3g2;
        C0YD0 c0yd0LIZIZ3;
        InterfaceC872170Y3g interfaceC872170Y3g3;
        if ((!TextUtils.equals(this.n, str)) || this.f13725m.contains(str)) {
            this.n = str;
            Function2<String, Map<String, ? extends Object>, Unit> mEventChangeListener = getMEventChangeListener();
            if (mEventChangeListener != null) {
                mEventChangeListener.invoke(str, map);
            }
            int iHashCode = str.hashCode();
            String aid = null;
            if (iHashCode != 3443508) {
                if (iHashCode != 96651962) {
                    if (iHashCode == 106440182 && str.equals("pause") && (c0yd0LIZIZ3 = C876030YIc.LIZ.LIZIZ(this.g)) != null && (interfaceC872170Y3g3 = c0yd0LIZIZ3.LJIJJLI) != null) {
                        Aweme mAweme = getMAweme();
                        if (mAweme != null) {
                            mAweme.getAid();
                        }
                        interfaceC872170Y3g3.onPlayPause();
                        return;
                    }
                    return;
                }
                if (!str.equals("ended") || (c0yd0LIZIZ2 = C876030YIc.LIZ.LIZIZ(this.g)) == null || (interfaceC872170Y3g2 = c0yd0LIZIZ2.LJIJJLI) == null) {
                    return;
                }
                Aweme mAweme2 = getMAweme();
                if (mAweme2 != null) {
                    aid = mAweme2.getAid();
                }
                interfaceC872170Y3g2.LIZJ(aid);
                return;
            }
            if (!str.equals("play") || (c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(this.g)) == null || (interfaceC872170Y3g = c0yd0LIZIZ.LJIJJLI) == null) {
                return;
            }
            Aweme mAweme3 = getMAweme();
            if (mAweme3 != null) {
                aid = mAweme3.getAid();
            }
            interfaceC872170Y3g.LIZ(aid);
        }
    }

    @Override // X.C0YAW
    public final void LJIILIIL(int i, Map map, boolean z) {
        C1689470txO videoInfo;
        C09DR mPlayer;
        DPlayerState playerState;
        C09DR mPlayer2 = getMPlayer();
        if (mPlayer2 != null && (videoInfo = mPlayer2.getVideoInfo()) != null) {
            float duration = (i / videoInfo.getDuration()) * 100;
            C09DR mPlayer3 = getMPlayer();
            if (mPlayer3 != null) {
                mPlayer3.seek(duration);
            }
            if (z && (mPlayer = getMPlayer()) != null && (playerState = mPlayer.getPlayerState()) != null) {
                int i2 = C0Y4Q.LIZ[playerState.ordinal()];
                if (i2 != 1) {
                    if (i2 == 2) {
                        C0Y4M c0y4m = this.b;
                        if (c0y4m != null) {
                            c0y4m.LJIIIZ = i;
                        }
                        LJJLIIIJLJLI();
                        return;
                    }
                    return;
                }
                C09DR mPlayer4 = getMPlayer();
                if (mPlayer4 == null) {
                    return;
                }
                mPlayer4.resume();
            }
        }
    }
}
