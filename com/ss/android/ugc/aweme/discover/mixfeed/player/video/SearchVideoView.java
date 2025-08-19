package com.ss.android.ugc.aweme.discover.mixfeed.player.video;

import X.AbstractC1665450tKe;
import X.C0M4G;
import X.C0XNL;
import X.C0Y3F;
import X.C0Y3H;
import X.C0YC6;
import X.C0YWY;
import X.C0Z1W;
import X.C1299460joL;
import X.C16EO;
import X.C868640Xvf;
import X.C868780Xvt;
import X.C871990Y2o;
import X.C872010Y2q;
import X.C877210YMq;
import X.C878160YQh;
import X.C883320YeF;
import X.InterfaceC1312030k8c;
import X.InterfaceC1665460tKf;
import X.InterfaceC20093313cu;
import X.InterfaceC871950Y2k;
import X.InterfaceC871970Y2m;
import X.InterfaceC872040Y2t;
import Y.AObjectS159S0100000_21;
import Y.ATListenerS627S0100000_21;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService;
import com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.long_press_panel.LongPressPanelLauncher;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LongPressPanelOccasion;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogMobBean;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.h;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.search.components.monitor.SearchVideoMob;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.VideoPerformanceEvent;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public final class SearchVideoView extends FrameLayout implements C0Y3F, InterfaceC1665460tKf, WeakHandler.IHandler {
    public SearchVideoDataProvider a;
    public ImageView b;
    public ImageView c;
    public ImageView d;
    public boolean e;
    public InterfaceC872040Y2t f;
    public final Lazy g;
    public final Lazy h;
    public ViewGroup i;
    public ImageView j;
    public LongPressLayout k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public MotionEvent f9430m;
    public MotionEvent n;
    public boolean o;
    public final Lazy p;
    public boolean q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final ATListenerS627S0100000_21 f9431t;

    @Override // X.C0Y3F, X.InterfaceC873680Y9b
    public final void LJIIIIZZ() {
    }

    @Override // X.C0Y3F, X.InterfaceC873680Y9b
    public final void LJIIIZ() {
    }

    @Override // X.C0Y3F, X.InterfaceC873680Y9b
    public final void LJJLIIIJLJLI() {
    }

    @Override // X.InterfaceC873680Y9b
    public final void LLIFFJFJJ() {
    }

    @Override // X.InterfaceC873680Y9b
    public final String M1() {
        return "defaultString";
    }

    @Override // X.C0Y3F
    public final boolean S3() {
        return true;
    }

    public final InterfaceC871970Y2m getContentDescriptionObtain() {
        return null;
    }

    @Override // X.InterfaceC1665460tKf
    public Function1<InteractStickerStruct, Boolean> getInteractStickerFilter() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public OnUIPlayListener getWrapperedListener() {
        return null;
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBufferedPercent(String str, long j, int i) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBufferedTimeMs(String str, long j) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(String str, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "")
    public final void onBuffering(boolean z) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onCompleteLoaded(String str, boolean z) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(String str, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(boolean z) {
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

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str, int i) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "")
    public final void onPlayFailed(MediaError mediaError) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(String str, MediaError mediaError) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPause(String str) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPrepare(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayPrepared(String str) {
        OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "")
    public final void onPlayProgressChange(float f) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
        OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayRelease(String str) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str, JSONObject jSONObject) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str, boolean z) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlaying(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreRenderSessionMissed(String str) {
    }

    @Override // X.C0Y3F, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreparePlay(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreparePlay(String str, PlayerEvent playerEvent) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "")
    public final void onRenderFirstFrameFromResume(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "")
    public final void onRetryOnError(MediaError mediaError) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRetryOnError(String str, MediaError mediaError) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSeekEnd(String str, boolean z) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSeekStart(String str, int i, float f) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onSpeedChanged(String str, float f) {
        OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
    }

    @Override // X.C0Y3F, X.InterfaceC20176913qO
    public final void onSurfaceTextureSizeChanged(int i, int i2) {
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
    }

    @Override // X.C0Y3F, X.InterfaceC20176913qO
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onVideoSizeChanged(String str, int i, int i2) {
    }

    public final void setContentDescriptionObtain(InterfaceC871970Y2m interfaceC871970Y2m) {
    }

    public final InterfaceC872040Y2t getCore() {
        return this.f;
    }

    public final SearchVideoDataProvider getDataProvider() {
        return this.a;
    }

    public final ImageView getIvLoading() {
        return this.j;
    }

    public final ImageView getIvPause() {
        return this.d;
    }

    public final ImageView getIvPlay() {
        return this.c;
    }

    public final ImageView getMCoverView() {
        return this.b;
    }

    public final boolean getMWatchedMonitor() {
        return this.q;
    }

    @Override // X.C0Y3F, X.InterfaceC873680Y9b
    public final void releaseMedia() {
        LIZJ();
    }

    @Override // X.InterfaceC873680Y9b
    public final View LJJLIIIJLLLLLLLZ() {
        return getItemView();
    }

    @Override // X.C0Y3F, X.InterfaceC20176913qO
    public final void onSurfaceDestroyed() {
        LIZJ();
        EventBusWrapper.unregister(this);
    }

    private final View getItemView() {
        SearchVideoDataProvider searchVideoDataProvider = this.a;
        if (searchVideoDataProvider != null) {
            return searchVideoDataProvider.b;
        }
        return null;
    }

    private final View getLoadingLayout() {
        Object value = this.s.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    private final C0YWY getMPlayVideoHelper() {
        SearchVideoDataProvider searchVideoDataProvider = this.a;
        if (searchVideoDataProvider != null) {
            return searchVideoDataProvider.g;
        }
        return null;
    }

    private final RotateAnimation getMRotateAnimation() {
        return (RotateAnimation) this.r.getValue();
    }

    public final void LIZJ() {
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
    }

    public final long getCurrentPosition() {
        InterfaceC872040Y2t interfaceC872040Y2t = this.f;
        if (interfaceC872040Y2t != null) {
            return interfaceC872040Y2t.getCurrentPosition();
        }
        return 0L;
    }

    public final SearchIntermediateViewModel getIntermediateViewModel() {
        return (SearchIntermediateViewModel) this.g.getValue();
    }

    public final Aweme getMAweme() {
        SearchVideoDataProvider searchVideoDataProvider = this.a;
        if (searchVideoDataProvider != null) {
            return searchVideoDataProvider.d;
        }
        return null;
    }

    public final String getMEventType() {
        SearchVideoDataProvider searchVideoDataProvider = this.a;
        if (searchVideoDataProvider != null) {
            return searchVideoDataProvider.v;
        }
        return null;
    }

    public final WeakHandler getMHandler() {
        return (WeakHandler) this.p.getValue();
    }

    public final String getMPreviousPage() {
        SearchVideoDataProvider searchVideoDataProvider = this.a;
        if (searchVideoDataProvider != null) {
            return searchVideoDataProvider.w;
        }
        return null;
    }

    public final a0 getMScrollStateManager() {
        SearchVideoDataProvider searchVideoDataProvider = this.a;
        if (searchVideoDataProvider != null) {
            return searchVideoDataProvider.f12094m;
        }
        return null;
    }

    public final ScrollStateObserver getMScrollStateObserver() {
        SearchVideoDataProvider searchVideoDataProvider = this.a;
        if (searchVideoDataProvider != null) {
            return searchVideoDataProvider.n;
        }
        return null;
    }

    public final C868780Xvt getVideoPerformanceViewModel() {
        return (C868780Xvt) this.h.getValue();
    }

    public final void LIZIZ() {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) currentActivity;
            C0M4G.LIZ(fragmentActivity).g.observe(fragmentActivity, new AObjectS159S0100000_21(this, CameraPositionSearchWaitTime.DEFAULT));
        }
    }

    @Override // X.C0Y3F, X.InterfaceC873680Y9b
    public final void LJJLI() {
        p pVarLIZJ;
        View view;
        View view2;
        Object obj = this.f;
        if ((obj instanceof View) && (view2 = (View) obj) != null) {
            view2.setVisibility(8);
        }
        Object obj2 = this.f;
        if ((obj2 instanceof View) && (view = (View) obj2) != null) {
            view.setVisibility(0);
        }
        SearchVideoDataProvider searchVideoDataProvider = this.a;
        if (searchVideoDataProvider == null || (pVarLIZJ = searchVideoDataProvider.LIZJ()) == null || pVarLIZJ.LJI == null) {
            LIZJ();
        }
    }

    @Override // X.InterfaceC1665460tKf
    public final AbstractC1665450tKe LLJJJIL() {
        Context context;
        AbstractC1665450tKe abstractC1665450tKeNewInstanceInteractStickerWidget = C0Z1W.LIZ().newInstanceInteractStickerWidget();
        SearchVideoDataProvider searchVideoDataProvider = this.a;
        if (searchVideoDataProvider != null) {
            context = searchVideoDataProvider.getContext();
        } else {
            context = null;
        }
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        WidgetManager.of((FragmentActivity) context, getItemView()).load(R.id.l3o, abstractC1665450tKeNewInstanceInteractStickerWidget);
        return abstractC1665450tKeNewInstanceInteractStickerWidget;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        ConcurrentHashMap<String, WeakReference<ItemMobParam>> concurrentHashMap;
        String aid;
        ItemMobParam itemMobParam;
        super.onAttachedToWindow();
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null && iSearchBusinessServiceLIZIZ.LIZ() != null && (concurrentHashMap = C878160YQh.LJJJJ) != null) {
            Aweme mAweme = getMAweme();
            if (mAweme == null || (aid = mAweme.getAid()) == null) {
                aid = "";
            }
            SearchVideoDataProvider searchVideoDataProvider = this.a;
            if (searchVideoDataProvider != null) {
                itemMobParam = searchVideoDataProvider.x;
            } else {
                itemMobParam = null;
            }
            concurrentHashMap.put(aid, new WeakReference<>(itemMobParam));
        }
    }

    public final void setCore(InterfaceC872040Y2t interfaceC872040Y2t) {
        this.f = interfaceC872040Y2t;
    }

    public final void setDataProvider(SearchVideoDataProvider searchVideoDataProvider) {
        this.a = searchVideoDataProvider;
    }

    public final void setIvLoading(ImageView imageView) {
        this.j = imageView;
    }

    public final void setIvPause(ImageView imageView) {
        this.d = imageView;
    }

    public final void setIvPlay(ImageView imageView) {
        this.c = imageView;
    }

    public final void setMCoverView(ImageView imageView) {
        this.b = imageView;
    }

    public final void setMWatchedMonitor(boolean z) {
        this.q = z;
    }

    public final void setNeedPlayButton(boolean z) {
        this.e = z;
    }

    private final void setMAweme(Aweme aweme) {
        SearchVideoDataProvider searchVideoDataProvider = this.a;
        if (searchVideoDataProvider != null) {
            searchVideoDataProvider.d = aweme;
        }
    }

    @Override // X.C0Y3F, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    @Override // X.C0Y3F, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    public final void setCurrentPosition(long j) {
        InterfaceC872040Y2t interfaceC872040Y2t = this.f;
        if (interfaceC872040Y2t != null) {
            interfaceC872040Y2t.setCurrentPosition(j);
        }
    }

    public final void setMScrollStateManager(a0 a0Var) {
        SearchVideoDataProvider searchVideoDataProvider = this.a;
        if (searchVideoDataProvider != null) {
            searchVideoDataProvider.f12094m = a0Var;
        }
    }

    public final void setMScrollStateObserver(ScrollStateObserver scrollStateObserver) {
        SearchVideoDataProvider searchVideoDataProvider = this.a;
        if (searchVideoDataProvider != null) {
            searchVideoDataProvider.n = scrollStateObserver;
        }
    }

    private final void setMEventType(String str) {
        SearchVideoDataProvider searchVideoDataProvider = this.a;
        if (searchVideoDataProvider != null) {
            if (str == null) {
                str = "";
            }
            searchVideoDataProvider.v = str;
        }
    }

    private final void setMPreviousPage(String str) {
        SearchVideoDataProvider searchVideoDataProvider = this.a;
        if (searchVideoDataProvider != null) {
            if (str == null) {
                str = "";
            }
            searchVideoDataProvider.w = str;
        }
    }

    public final void hf(String subTag) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        InterfaceC872040Y2t interfaceC872040Y2t = this.f;
        if (interfaceC872040Y2t != null) {
            interfaceC872040Y2t.hf(subTag);
        }
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str) {
        C16EO.LJJIFFI(getMAweme());
        EventBusWrapper.post(new C868640Xvf());
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    public final void setPressLayoutLongListener(View.OnLongClickListener onLongClickListener) {
        LongPressLayout longPressLayout = this.k;
        if (longPressLayout != null) {
            longPressLayout.setListener(null);
        }
        LongPressLayout longPressLayout2 = this.k;
        if (longPressLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(longPressLayout2, onLongClickListener);
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        SearchVideoDataProvider searchVideoDataProvider;
        InterfaceC871950Y2k interfaceC871950Y2k;
        if (message != null && message.what == 0 && h.LIZ() && (searchVideoDataProvider = this.a) != null && (interfaceC871950Y2k = searchVideoDataProvider.p) != null) {
            interfaceC871950Y2k.LIZJ();
        }
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str) {
        if (this.q) {
            this.q = false;
            EventBusWrapper.post(new C872010Y2q());
        }
        EventBusWrapper.post(new C883320YeF(4, "SearchVideoView", 0));
    }

    public final void setLoadingViewPosition(int i) {
        ViewGroup.LayoutParams layoutParams = getLoadingLayout().getLayoutParams();
        if ((layoutParams instanceof FrameLayout.LayoutParams) && layoutParams != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getLoadingLayout(), new FrameLayout.LayoutParams(-2, -2, i));
        }
    }

    public final void setTapContainer(LongPressLayout containerView) {
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        containerView.setTapListener(this.f9431t);
        LongPressLayout longPressLayout = this.k;
        if (longPressLayout != null) {
            longPressLayout.setTapListener(null);
        }
    }

    public final void LIZ(SmartImageView smartImageView) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        if (smartImageView == null || !(smartImageView.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            return;
        }
        ViewParent parent = getLoadingLayout().getParent();
        if ((parent instanceof FrameLayout) && (viewGroup = (ViewGroup) parent) != null) {
            ViewParent parent2 = smartImageView.getParent();
            if ((parent2 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent2) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, smartImageView);
            }
            viewGroup.addView(smartImageView);
            viewGroup.bringChildToFront(getLoadingLayout());
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.pl.vi.SearchVideoView", "com_ss_android_ugc_aweme_discover_mixfeed_player_video_SearchVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJ(boolean z) {
        if (!this.o) {
            return;
        }
        if (z) {
            ImageView imageView = this.j;
            if (imageView != null && imageView.getVisibility() == 0) {
                return;
            }
            ImageView imageView2 = this.j;
            if (imageView2 != null) {
                imageView2.startAnimation(getMRotateAnimation());
            }
            ImageView imageView3 = this.j;
            if (imageView3 == null) {
                return;
            }
            imageView3.setVisibility(0);
            return;
        }
        ImageView imageView4 = this.j;
        if (imageView4 != null && imageView4.getVisibility() == 8) {
            return;
        }
        ImageView imageView5 = this.j;
        if (imageView5 != null) {
            imageView5.clearAnimation();
        }
        ImageView imageView6 = this.j;
        if (imageView6 == null) {
            return;
        }
        imageView6.setVisibility(8);
    }

    @Override // X.C0Y3F
    public final void LJJLJLI(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        if (this.e) {
                            ImageView imageView = this.c;
                            if (imageView != null) {
                                imageView.setVisibility(8);
                            }
                            ImageView imageView2 = this.d;
                            if (imageView2 != null) {
                                imageView2.setVisibility(8);
                            }
                        }
                        LJ(false);
                        return;
                    }
                    return;
                }
                if (this.e) {
                    ImageView imageView3 = this.c;
                    if (imageView3 != null) {
                        imageView3.setVisibility(8);
                    }
                    ImageView imageView4 = this.d;
                    if (imageView4 != null) {
                        imageView4.setVisibility(8);
                    }
                }
                LJ(true);
                return;
            }
            if (this.e) {
                ImageView imageView5 = this.d;
                if (imageView5 != null) {
                    imageView5.setVisibility(8);
                }
                ImageView imageView6 = this.c;
                if (imageView6 != null) {
                    imageView6.setVisibility(0);
                }
            }
            LJ(false);
            return;
        }
        if (this.e) {
            ImageView imageView7 = this.c;
            if (imageView7 != null) {
                imageView7.setVisibility(8);
            }
            ImageView imageView8 = this.d;
            if (imageView8 != null) {
                imageView8.setVisibility(0);
            }
        }
        LJ(false);
    }

    public final void bind(Aweme aweme) {
        ConcurrentHashMap<String, WeakReference<ItemMobParam>> concurrentHashMap;
        ItemMobParam itemMobParam;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null && iSearchBusinessServiceLIZIZ.LIZ() != null && (concurrentHashMap = C878160YQh.LJJJJ) != null) {
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            SearchVideoDataProvider searchVideoDataProvider = this.a;
            if (searchVideoDataProvider != null) {
                itemMobParam = searchVideoDataProvider.x;
            } else {
                itemMobParam = null;
            }
            concurrentHashMap.put(aid, new WeakReference<>(itemMobParam));
        }
        setMAweme(aweme);
        InterfaceC872040Y2t interfaceC872040Y2t = this.f;
        if (interfaceC872040Y2t != null) {
            interfaceC872040Y2t.bind(aweme);
        }
        if (getMAweme() != null) {
            if (getMAweme() != null) {
                LIZJ();
            }
            LongPressLayout longPressLayout = this.k;
            if (longPressLayout != null) {
                String title = aweme.getTitle();
                if (title == null) {
                    title = aweme.getDesc();
                }
                longPressLayout.setContentDescription(title);
            }
        }
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        if (playerFirstFrameEvent != null) {
            playerFirstFrameEvent.getId();
        }
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        FamiliarTabService.INSTANCE.repetitionService().setAwemeRead(getMAweme(), getMEventType());
        if (TextUtils.equals(getMEventType(), "homepage_follow") && (getContext() instanceof FragmentActivity)) {
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            C1299460joL.Zk1((FragmentActivity) context).al1();
        }
        C0YC6.LIZ();
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderReady(PlayerEvent playerEvent) {
        String aid;
        VideoPerformanceEvent videoPerformanceEvent;
        C868780Xvt videoPerformanceViewModel = getVideoPerformanceViewModel();
        if (videoPerformanceViewModel != null && (videoPerformanceEvent = videoPerformanceViewModel.a) != null) {
            videoPerformanceEvent.LJJJJI();
        }
        if (getMAweme() != null) {
            Object[] objArr = new Object[2];
            Aweme mAweme = getMAweme();
            Long lValueOf = null;
            if (mAweme != null) {
                aid = mAweme.getAid();
            } else {
                aid = null;
            }
            objArr[0] = aid;
            if (playerEvent != null) {
                lValueOf = Long.valueOf(playerEvent.LIZJ);
            }
            objArr[1] = lValueOf;
            Intrinsics.checkNotNullExpressionValue(String.format("onRenderReady: preload, sourceId=%s, duration=%d", Arrays.copyOf(objArr, 2)), "format(...)");
        }
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
        onSurfaceDestroyed();
    }

    @Override // X.C0Y3F, X.InterfaceC20176913qO
    public final void onSurfaceAvailable(int i, int i2) {
        EventBusWrapper.register(this);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        VideoPerformanceEvent videoPerformanceEvent;
        int index;
        C868780Xvt videoPerformanceViewModel = getVideoPerformanceViewModel();
        if (videoPerformanceViewModel != null && (videoPerformanceEvent = videoPerformanceViewModel.a) != null) {
            videoPerformanceEvent.LJJI("video_type", "video_view");
            SearchResultParam value = getIntermediateViewModel().pl1().getValue();
            if (value != null) {
                index = value.getIndex();
            } else {
                index = 0;
            }
            videoPerformanceEvent.LJJI("page_index", String.valueOf(index));
            VideoPerformanceEvent videoPerformanceEventLJJJJIZL = videoPerformanceEvent.LJJJJIZL();
            if (videoPerformanceEventLJJJJIZL != null) {
                videoPerformanceEventLJJJJIZL.post();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchVideoView(Context context, AttributeSet attributeSet) throws Throwable {
        SearchVideoDataProvider dataProvider;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 372));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 375));
        this.o = true;
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 374));
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(420));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 373));
        ATListenerS627S0100000_21 aTListenerS627S0100000_21 = new ATListenerS627S0100000_21(this, 1);
        this.f9431t = aTListenerS627S0100000_21;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040c4d});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.o = typedArrayObtainStyledAttributes.getBoolean(0, true);
        typedArrayObtainStyledAttributes.recycle();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d30f3, this, true);
        this.i = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lk0);
        this.f = (InterfaceC872040Y2t) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0ff_res_0x7f0aac3f);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kf__res_0x7f0a4712);
        this.j = imageView;
        if (!this.o && imageView != null) {
            imageView.setVisibility(8);
        }
        this.k = (LongPressLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p23);
        InterfaceC872040Y2t interfaceC872040Y2t = this.f;
        if (interfaceC872040Y2t != null) {
            dataProvider = interfaceC872040Y2t.getDataProvider();
        } else {
            dataProvider = null;
        }
        this.a = dataProvider;
        if (dataProvider != null) {
            dataProvider.LIZ(this, new SearchVideoMob(this.a));
        }
        LongPressLayout longPressLayout = this.k;
        if (longPressLayout != null) {
            longPressLayout.setTapListener(aTListenerS627S0100000_21);
        }
        LongPressLayout longPressLayout2 = this.k;
        if (longPressLayout2 != null) {
            longPressLayout2.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: X.0Y2l
                public boolean LIZ;

                @Override // android.view.View.AccessibilityDelegate
                public final boolean dispatchPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
                    SearchVideoDataProvider searchVideoDataProvider;
                    InterfaceC871950Y2k interfaceC871950Y2k;
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (!this.LIZ && event.getContentDescription() != null) {
                        this.LIZIZ.getContentDescriptionObtain();
                        event.setContentDescription(event.getContentDescription());
                        LongPressLayout longPressLayout3 = this.LIZIZ.k;
                        if (longPressLayout3 != null) {
                            longPressLayout3.setContentDescription(event.getContentDescription());
                        }
                        this.LIZ = true;
                    }
                    if (event.getContentDescription() != null && event.getEventType() == 1) {
                        SearchVideoView searchVideoView = this.LIZIZ;
                        searchVideoView.getClass();
                        if (h.LIZ() && (searchVideoDataProvider = searchVideoView.a) != null && (interfaceC871950Y2k = searchVideoDataProvider.p) != null) {
                            interfaceC871950Y2k.LIZJ();
                        }
                    }
                    return super.dispatchPopulateAccessibilityEvent(host, event);
                }
            });
        }
        InterfaceC1312030k8c interfaceC1312030k8c = new InterfaceC1312030k8c() { // from class: X.0Y2n
            @Override // X.InterfaceC1312030k8c
            public final void LIZ(float f, float f2) {
                String str;
                ItemMobParam itemMobParam;
                if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
                    return;
                }
                if (ComplianceServiceProvider.businessService().isGuestMode()) {
                    IComplianceBusinessService iComplianceBusinessServiceBusinessService = ComplianceServiceProvider.businessService();
                    Context context2 = this.LIZ.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    iComplianceBusinessServiceBusinessService.showExitGuestModeDialog(context2);
                    return;
                }
                Aweme mAweme = this.LIZ.getMAweme();
                if (mAweme != null && mAweme.isAwemeFromXiGua()) {
                    return;
                }
                LongPressDialogMobBean longPressDialogMobBean = new LongPressDialogMobBean(0);
                SearchVideoDataProvider dataProvider2 = this.LIZ.getDataProvider();
                String str2 = "";
                if (dataProvider2 == null || (itemMobParam = dataProvider2.x) == null || (str = itemMobParam.LJIIL) == null) {
                    str = "";
                }
                longPressDialogMobBean.LJII(str);
                LongPressDialogConfig.Builder builder = new LongPressDialogConfig.Builder();
                builder.LIZJ(this.LIZ.getMAweme());
                String mEventType = this.LIZ.getMEventType();
                if (mEventType == null) {
                    mEventType = "";
                }
                builder.LJII(mEventType);
                String mPreviousPage = this.LIZ.getMPreviousPage();
                if (mPreviousPage != null) {
                    str2 = mPreviousPage;
                }
                builder.LJJLIIIJL(str2);
                builder.LIZ("search_result_all_cover");
                builder.LJJJLIIL(longPressDialogMobBean);
                LongPressPanelLauncher.LIZIZ(this.LIZ.getContext(), new LongPressDialogConfig(builder), LongPressPanelOccasion.EXTRA_PREVIEW_CARD);
            }
        };
        LongPressLayout longPressLayout3 = this.k;
        if (longPressLayout3 != null) {
            longPressLayout3.setListener(interfaceC1312030k8c);
        }
        getMPlayVideoHelper();
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            LIZIZ();
        } else {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Y2p
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZIZ();
                }
            });
        }
        LJ(false);
        if (this.e) {
            ImageView imageView2 = this.d;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            ImageView imageView3 = this.c;
            if (imageView3 != null) {
                imageView3.setVisibility(0);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new View.OnClickListener() { // from class: X.04in
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1217404in.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1217404in viewOnClickListenerC1217404in, View view) {
                String simpleName;
                viewOnClickListenerC1217404in.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1217404in.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.pl.vi.SearchVideoView$2", "com_ss_android_ugc_aweme_discover_mixfeed_player_video_SearchVideoView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    @Override // X.C0Y3F, X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
        C0Y3H.onPlayerInternalEvent(this, str, i, jSONObject);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(String str, long j, long j2) {
        if (this.q && j / 1000 >= C871990Y2o.LIZ.getWatchedMonitorDuration()) {
            this.q = false;
            EventBusWrapper.post(new C872010Y2q());
        }
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
        onSurfaceAvailable(i, i2);
    }
}
