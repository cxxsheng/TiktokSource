package com.ss.android.ugc.aweme.xsearch.video;

import X.AbstractC1665450tKe;
import X.C0LOC;
import X.C0XNL;
import X.C0Y11;
import X.C0Y32;
import X.C0Y3F;
import X.C0Y3H;
import X.C0Y41;
import X.C0Y4G;
import X.C0Y4L;
import X.C0Y4Z;
import X.C0Y8R;
import X.C0Y9H;
import X.C0Y9R;
import X.C0Y9S;
import X.C0Y9V;
import X.C0YAW;
import X.C0YC6;
import X.C0YD0;
import X.C0YSS;
import X.C0YVD;
import X.C0YWQ;
import X.C0YWY;
import X.C0Z1W;
import X.C1008210cEa;
import X.C1181130gjU;
import X.C1211300hW9;
import X.C1220080hkJ;
import X.C16EO;
import X.C1883260yzx;
import X.C21629519e6;
import X.C2226908hE;
import X.C2227308hI;
import X.C2291071EfG;
import X.C3264018h;
import X.C405220Fnx;
import X.C431801fN;
import X.C778560UZf;
import X.C861320Xjr;
import X.C862320XlT;
import X.C862640Xlz;
import X.C864610XpA;
import X.C867980Xub;
import X.C868640Xvf;
import X.C868780Xvt;
import X.C869640XxH;
import X.C870990XzS;
import X.C871990Y2o;
import X.C872010Y2q;
import X.C872270Y3q;
import X.C872280Y3r;
import X.C872320Y3v;
import X.C876030YIc;
import X.C878160YQh;
import X.C883320YeF;
import X.C885630Yhy;
import X.C950850ak4;
import X.InterfaceC1219600hjX;
import X.InterfaceC1665460tKf;
import X.InterfaceC1971307h6;
import X.InterfaceC20093313cu;
import X.InterfaceC867960XuZ;
import X.InterfaceC872040Y2t;
import X.InterfaceC872110Y3a;
import X.InterfaceC872170Y3g;
import X.InterfaceC872300Y3t;
import X.InterfaceC872350Y3y;
import X.InterfaceC872360Y3z;
import X.InterfaceC873680Y9b;
import X.InterfaceC889180Ynh;
import Y.ACallableS1S1400000_21;
import Y.AObjectS159S0100000_21;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.SurfaceTexture;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.utils.LynxViexExtKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.bullet.lynx.util.JsonConvertHelper;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.google.gson.reflect.TypeToken;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.search.service.CommercialFlowFeedService;
import com.ss.android.ugc.aweme.common.widget.DiggLayout;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import com.ss.android.ugc.aweme.discover.absettings.FoldP0BugFixAB;
import com.ss.android.ugc.aweme.discover.absettings.FoldReplayCardBundleListAB;
import com.ss.android.ugc.aweme.discover.absettings.MemoryLeakLegacyRepairExperiment;
import com.ss.android.ugc.aweme.discover.absettings.SearchVideoRepeatPlayFix;
import com.ss.android.ugc.aweme.discover.metrics.video.SearchVideoPlayExperienceState;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.cover.PaidCover;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.exp.StaggerAutoPlayLynxBugFix;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchUserGuide;
import com.ss.android.ugc.aweme.discover.series.SeriesFilingsHolder;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.SearchLiveVerticalDualAutoPlayExp;
import com.ss.android.ugc.aweme.exp.SearchCustomImageCacheExp;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.familiar.service.IFamiliarRepetitionService;
import com.ss.android.ugc.aweme.feed.adapter.FeedRecallHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.ImageInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.widget.LinearGradientDraweeView;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.absettings.SearchPaymentSegmentDistribute;
import com.ss.android.ugc.aweme.search.abtest.experiment.NewHubbleHomePageSearchPlan;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.GeneralSearchColumnAutoPlayCardWhitelist;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.VideoSearchColumnAutoPlayCardWhitelist;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.components.media.SearchAutoPlayScrollStateObserver;
import com.ss.android.ugc.aweme.search.components.media.SearchPlayerCore;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.search.components.model.SearchBtmInfo;
import com.ss.android.ugc.aweme.search.components.monitor.SearchVideoMob;
import com.ss.android.ugc.aweme.search.components.monitor.VideoPlayTimeMobEvent;
import com.ss.android.ugc.aweme.search.guide.SearchClickVideoGuide;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.VideoPerformanceEvent;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.settings.SearchLynxVideoBtmEnableSettings;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.aweme.xsearch.abtest.FixLynxSearchVideoCoverMultiBind;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public final class SearchVideoForLynx extends FrameLayout implements C0Y3F, InterfaceC1665460tKf, InterfaceC873680Y9b, C0YAW, InterfaceC872350Y3y<Aweme>, InterfaceC889180Ynh, InterfaceC1219600hjX, ScrollStateObserver.CoverStateListener {
    public String A;
    public final Lazy B;
    public final Lazy C;
    public String D;
    public HashMap<String, Object> E;
    public String F;
    public final InterfaceC872360Y3z G;
    public final Set<String> H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public C0Y32 f13735J;
    public boolean K;
    public final Lazy L;
    public String M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f13736O;
    public boolean P;
    public final Lazy Q;
    public final SeriesFilingsHolder R;
    public C0Y4L S;
    public final C872280Y3r T;
    public C0Y9R U;
    public final C867980Xub V;
    public final Lazy W;
    public final C872270Y3q a;
    public SearchVideoDataProvider b;
    public LinearGradientDraweeView c;
    public FrameLayout d;
    public InterfaceC872040Y2t e;
    public LynxBaseUI f;
    public Integer g;
    public int h;
    public String i;
    public boolean j;
    public final int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f13737m;
    public ViewGroup n;
    public ProgressBar o;
    public ViewStub p;
    public DiggLayout q;
    public View r;
    public Function2<? super String, ? super Map<String, ? extends Object>, Unit> s;

    /* renamed from: t, reason: collision with root package name */
    public C0Y4G f13738t;
    public int u;
    public boolean v;
    public boolean w;
    public float x;
    public float y;
    public boolean z;

    @Override // X.C0Y3F, X.InterfaceC873680Y9b
    public final void LJIIIIZZ() {
    }

    @Override // X.C0Y3F, X.InterfaceC873680Y9b
    public final void LJIIIZ() {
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

    @Override // X.InterfaceC1665460tKf
    public Function1<InteractStickerStruct, Boolean> getInteractStickerFilter() {
        return null;
    }

    public final C0Y41 getVideoPlayerStatusListener() {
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
    @Deprecated(message = "")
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

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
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

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreRenderSessionMissed(String str) {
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

    @Override // X.C0Y3F, X.InterfaceC873680Y9b
    public final void releaseMedia() {
    }

    public final void setSessionId(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
    }

    public final void setVideoPlayerStatusListener(C0Y41 c0y41) {
    }

    @Override // X.InterfaceC889180Ynh
    public final InterfaceC873680Y9b LJIIJ() {
        return this.e;
    }

    public final InterfaceC872040Y2t getCore() {
        return this.e;
    }

    public final FrameLayout getCoverContainer() {
        return this.d;
    }

    public final C0Y9R getCoverHelper() {
        return this.U;
    }

    public final SearchVideoDataProvider getDataProvider() {
        return this.b;
    }

    public final LynxBaseUI getLynxBaseUI() {
        return this.f;
    }

    public final LinearGradientDraweeView getMCoverView() {
        return this.c;
    }

    public final HashMap<String, Object> getMLogExtra() {
        return this.E;
    }

    public final boolean getMWatchedMonitor() {
        return this.I;
    }

    public final String getPoster() {
        return this.D;
    }

    @Override // X.C0Y8T
    public final int sessionId() {
        return this.h;
    }

    @Override // X.InterfaceC889180Ynh
    public final ScrollStateObserver n2() {
        return getMScrollStateObserver();
    }

    @Override // X.C0Y3F, X.InterfaceC20176913qO
    public final void onSurfaceDestroyed() {
        LJJIII();
        EventBusWrapper.unregister(this);
    }

    private final View getItemView() {
        SearchVideoDataProvider searchVideoDataProvider = this.b;
        if (searchVideoDataProvider != null) {
            return searchVideoDataProvider.b;
        }
        return null;
    }

    private final C861320Xjr getMPatchDataCenterViewModel() {
        return (C861320Xjr) this.Q.getValue();
    }

    private final C0YWY getMPlayVideoHelper() {
        SearchVideoDataProvider searchVideoDataProvider = this.b;
        if (searchVideoDataProvider != null) {
            return searchVideoDataProvider.g;
        }
        return null;
    }

    private final Observer<List<String>> getPaidStatusObserver() {
        return (Observer) this.W.getValue();
    }

    public final void LJIJJ() {
        InterfaceC872110Y3a interfaceC872110Y3a;
        SearchVideoDataProvider searchVideoDataProvider = this.b;
        if (searchVideoDataProvider != null && (interfaceC872110Y3a = searchVideoDataProvider.o) != null) {
            interfaceC872110Y3a.LJIIIZ();
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final View LJJLIIIJLLLLLLLZ() {
        Object obj = this.e;
        if (obj instanceof View) {
            return (View) obj;
        }
        return null;
    }

    public final SmartImageView getCoverImageView() {
        FrameLayout frameLayout = this.d;
        if (frameLayout != null) {
            return (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.b3);
        }
        return null;
    }

    public final JSONObject getCustomInfo() {
        return C2291071EfG.LIZIZ("search-video", new ALambdaS905S0100000_21(this, 258));
    }

    public final SearchIntermediateViewModel getIntermediateViewModel() {
        return (SearchIntermediateViewModel) this.B.getValue();
    }

    public final Aweme getMAweme() {
        SearchVideoDataProvider searchVideoDataProvider = this.b;
        if (searchVideoDataProvider != null) {
            return searchVideoDataProvider.d;
        }
        return null;
    }

    public final SearchClickVideoGuide getMClickVideoGuide() {
        return (SearchClickVideoGuide) this.L.getValue();
    }

    public final a0 getMScrollStateManager() {
        SearchVideoDataProvider searchVideoDataProvider = this.b;
        if (searchVideoDataProvider != null) {
            return searchVideoDataProvider.f12094m;
        }
        return null;
    }

    public final ScrollStateObserver getMScrollStateObserver() {
        SearchVideoDataProvider searchVideoDataProvider = this.b;
        if (searchVideoDataProvider != null) {
            return searchVideoDataProvider.n;
        }
        return null;
    }

    public final C868780Xvt getVideoPerformanceViewModel() {
        return (C868780Xvt) this.C.getValue();
    }

    public final void LJIJI() {
        Lazy lazy = SearchTool.LIZ;
        FragmentActivity fragmentActivityLJFF = SearchTool.LJFF(getContext());
        if (fragmentActivityLJFF != null) {
            C885630Yhy.LIZ(fragmentActivityLJFF).Yk1(fragmentActivityLJFF, getPaidStatusObserver());
        }
    }

    public final void LJIL() {
        LJIJJ();
        LJIILIIL((int) (this.x * 1000), null, false);
        this.z = false;
        LJJIII();
        EventBusWrapper.post(new C883320YeF(4, "SearchVideoForLynx", 0));
    }

    public final void LJJIFFI() {
        Lazy lazy = SearchTool.LIZ;
        FragmentActivity fragmentActivityLJFF = SearchTool.LJFF(getContext());
        if (fragmentActivityLJFF != null) {
            C885630Yhy.LIZ(fragmentActivityLJFF).Zk1(getPaidStatusObserver());
        }
    }

    public final Integer getAdapterHashCode() {
        InterfaceC872300Y3t interfaceC872300Y3t;
        Object adapter;
        SearchVideoDataProvider searchVideoDataProvider = this.b;
        if (searchVideoDataProvider != null && (interfaceC872300Y3t = searchVideoDataProvider.l) != null && (adapter = interfaceC872300Y3t.getAdapter()) != null) {
            return Integer.valueOf(adapter.hashCode());
        }
        return null;
    }

    @Override // X.InterfaceC1219600hjX
    public ISimPlayer getPlayer() {
        IPlayerManager iPlayerManager;
        C0YWY mPlayVideoHelper = getMPlayVideoHelper();
        if (mPlayVideoHelper != null && (iPlayerManager = mPlayVideoHelper.LJI) != null) {
            return iPlayerManager.LLIIJLIL();
        }
        return null;
    }

    public final ProgressBar getProgressBar() {
        ProgressBar progressBar;
        View viewInflate;
        if (this.o == null) {
            ViewStub viewStub = this.p;
            if (viewStub != null && (viewInflate = viewStub.inflate()) != null) {
                progressBar = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.progress_bar);
            } else {
                progressBar = null;
            }
            this.o = progressBar;
        }
        return this.o;
    }

    public final SearchUserGuide getUserGuide() {
        Context context;
        Lazy lazy = SearchTools.LIZ;
        SearchVideoDataProvider searchVideoDataProvider = this.b;
        if (searchVideoDataProvider != null) {
            context = searchVideoDataProvider.getContext();
        } else {
            context = null;
        }
        GlobalDoodleConfig globalDoodleConfigLIZLLL = SearchTools.LIZLLL(context);
        if (globalDoodleConfigLIZLLL == null) {
            return null;
        }
        return globalDoodleConfigLIZLLL.userGuide;
    }

    public final void LJ() throws Throwable {
        Unit unit;
        if (getMAweme() == null) {
            return;
        }
        String str = this.A;
        if (str != null) {
            try {
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
                ViewGroup viewGroup = this.n;
                if (viewGroup != null) {
                    viewGroup.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.xs.vi.SearchVideoForLynx", "initCoverBg", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        LJJIIJZLJL();
        LJJIII();
    }

    public final void LJIJJLI() {
        InterfaceC872110Y3a interfaceC872110Y3a;
        p pVarLIZJ;
        SearchVideoDataProvider searchVideoDataProvider = this.b;
        if (searchVideoDataProvider != null && (pVarLIZJ = searchVideoDataProvider.LIZJ()) != null && pVarLIZJ.LIZIZ == 3) {
            pVarLIZJ.LIZIZ = 0;
        }
        SearchVideoDataProvider searchVideoDataProvider2 = this.b;
        if (searchVideoDataProvider2 != null && (interfaceC872110Y3a = searchVideoDataProvider2.o) != null) {
            interfaceC872110Y3a.LJLJLLL(50L);
        }
        C0Y8R.LIZIZ(this);
    }

    public final boolean LJJII() {
        SearchUserGuide userGuide;
        if ((this.K && !this.f13737m) || (userGuide = getUserGuide()) == null || !C0YWQ.LIZ().getBoolean("search_video_guide_show", true) || !userGuide.showRespGuide) {
            return false;
        }
        return true;
    }

    public final void LJJIIJ() throws Throwable {
        if (!(getItemView() instanceof ViewGroup)) {
            return;
        }
        View itemView = getItemView();
        Intrinsics.checkNotNull(itemView, "null cannot be cast to non-null type android.view.ViewGroup");
        final ViewGroup viewGroup = (ViewGroup) itemView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ofj);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            return;
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d11a1, viewGroup, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate == null) {
            return;
        }
        TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.03Xb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
                layoutParams.width = viewGroup.getWidth();
                layoutParams.height = viewGroup.getHeight();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
                viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
        });
    }

    @Override // X.C0Y3F, X.InterfaceC873680Y9b
    public final void LJJLIIIJLJLI() {
        long currentPosition;
        if (this.w) {
            float f = 1000;
            long j = (long) (this.x * f);
            InterfaceC872040Y2t interfaceC872040Y2t = this.e;
            if (interfaceC872040Y2t != null) {
                currentPosition = interfaceC872040Y2t.getCurrentPosition();
            } else {
                currentPosition = 0;
            }
            if (j > currentPosition && this.z) {
                LJIILIIL((int) (this.x * f), null, true);
            }
        }
    }

    @Override // X.InterfaceC1665460tKf
    public final AbstractC1665450tKe LLJJJIL() {
        Context context;
        AbstractC1665450tKe abstractC1665450tKeNewInstanceInteractStickerWidget = C0Z1W.LIZ().newInstanceInteractStickerWidget();
        SearchVideoDataProvider searchVideoDataProvider = this.b;
        if (searchVideoDataProvider != null) {
            context = searchVideoDataProvider.getContext();
        } else {
            context = null;
        }
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        WidgetManager.of((FragmentActivity) context, getItemView()).load(R.id.l3o, abstractC1665450tKeNewInstanceInteractStickerWidget);
        return abstractC1665450tKeNewInstanceInteractStickerWidget;
    }

    public final void LJFF() {
        int iHashCode;
        InterfaceC872040Y2t interfaceC872040Y2t = this.e;
        if (interfaceC872040Y2t != null) {
            SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
            Intrinsics.checkNotNull(interfaceC872040Y2t);
            searchMediaCenter.LJIJ(interfaceC872040Y2t);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchVideoForLynx(");
        sb.append(hashCode());
        sb.append(") unregister RecyclerViewScrollStateManager(");
        ScrollStateObserver mScrollStateObserver = getMScrollStateObserver();
        if (mScrollStateObserver != null) {
            iHashCode = mScrollStateObserver.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append(')');
        StringBuilderCache.release(sb);
        a0 mScrollStateManager = getMScrollStateManager();
        if (mScrollStateManager != null) {
            mScrollStateManager.LJIJJ(getMScrollStateObserver());
        }
    }

    public final void LJIILJJIL() {
        PaidCover paidCover;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hide cover  aweme: ");
        Aweme mAweme = getMAweme();
        String desc = null;
        if (mAweme != null) {
            desc = mAweme.getDesc();
        }
        sb.append(desc);
        StringBuilderCache.release(sb);
        if (C0Y4Z.LJFF(getMAweme()) == 1) {
            if (C0Y4Z.LJ(getMAweme())) {
                C0Y9R c0y9r = this.U;
                if ((c0y9r instanceof PaidCover) && (paidCover = (PaidCover) c0y9r) != null) {
                    paidCover.LJFF();
                }
                LinearGradientDraweeView linearGradientDraweeView = this.c;
                if (linearGradientDraweeView != null) {
                    linearGradientDraweeView.setVisibility(8);
                    return;
                }
                return;
            }
            return;
        }
        FrameLayout frameLayout = this.d;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        LinearGradientDraweeView linearGradientDraweeView2 = this.c;
        if (linearGradientDraweeView2 != null) {
            linearGradientDraweeView2.setVisibility(8);
        }
        this.V.LJJJJZ(false);
    }

    public final void LJJIIJZLJL() throws Throwable {
        ViewTreeObserver viewTreeObserver;
        if ((getWidth() == 0 || getHeight() == 0) && (getLayoutParams() == null || getLayoutParams().width <= 0 || getLayoutParams().height <= 0)) {
            if (((Boolean) FixLynxSearchVideoCoverMultiBind.LIZ.getValue()).booleanValue()) {
                viewTreeObserver = getRootView().getViewTreeObserver();
            } else {
                viewTreeObserver = getViewTreeObserver();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.0Y3o
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() throws Throwable {
                    ViewTreeObserver viewTreeObserver2;
                    if (((Boolean) FixLynxSearchVideoCoverMultiBind.LIZ.getValue()).booleanValue()) {
                        viewTreeObserver2 = this.a.getRootView().getViewTreeObserver();
                    } else {
                        viewTreeObserver2 = this.a.getViewTreeObserver();
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver2, this);
                    if (this.a.getWidth() == 0 && this.a.getHeight() == 0) {
                        this.a.LJJIIJZLJL();
                    } else {
                        this.a.LIZIZ();
                    }
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            });
            return;
        }
        LIZIZ();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        C870990XzS c870990XzS;
        View itemView;
        C861320Xjr mPatchDataCenterViewModel;
        C0Y9S c0y9s;
        super.onDetachedFromWindow();
        LJFF();
        DiggLayout diggLayout = this.q;
        if (diggLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(diggLayout);
            diggLayout.LIZ();
        }
        if (this.f13736O && (itemView = getItemView()) != null && (mPatchDataCenterViewModel = getMPatchDataCenterViewModel()) != null && (c0y9s = mPatchDataCenterViewModel.a) != null) {
            c0y9s.LIZIZ(itemView);
        }
        SearchVideoDataProvider searchVideoDataProvider = this.b;
        if (searchVideoDataProvider != null && (c870990XzS = searchVideoDataProvider.G) != null) {
            c870990XzS.LIZLLL();
        }
        if (NewHubbleHomePageSearchPlan.LIZ() || GeneralSearchColumnAutoPlayCardWhitelist.LIZ(false) || VideoSearchColumnAutoPlayCardWhitelist.LIZ() || SearchLiveVerticalDualAutoPlayExp.LIZ()) {
            int i = C0YVD.LIZJ;
            C0LOC.LIZ.LIZLLL(this.a);
        }
    }

    public final void LIZ() {
        a0 a0Var;
        C0Y11 c0y11;
        C0Y11 c0y112;
        C0Y11 c0y113;
        InterfaceC872300Y3t interfaceC872300Y3t;
        if (!this.j) {
            return;
        }
        if (StringExtKt.isNotNullOrEmpty(this.i)) {
            SearchVideoDataProvider searchVideoDataProvider = this.b;
            if (searchVideoDataProvider != null) {
                searchVideoDataProvider.LJ(new InterfaceC872300Y3t() { // from class: X.0Y3u
                    @Override // X.InterfaceC872300Y3t
                    public final boolean M() {
                        return true;
                    }

                    @Override // X.InterfaceC872300Y3t
                    public final Object getAdapter() {
                        return null;
                    }

                    @Override // X.InterfaceC872300Y3t
                    public final Fragment getContainerFragment() {
                        return null;
                    }

                    @Override // X.InterfaceC872300Y3t
                    public final String getIdentifier() {
                        return "key_container_default";
                    }

                    @Override // X.InterfaceC872300Y3t
                    public final boolean isActive() {
                        return true;
                    }

                    @Override // X.InterfaceC872300Y3t
                    public final Context getContext() {
                        Context context = this.a.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        return context;
                    }
                });
                return;
            }
            return;
        }
        C0YSS c0yssLIZ = C1220080hkJ.LIZ(this);
        String strLIZIZ = null;
        if (c0yssLIZ != null) {
            a0Var = c0yssLIZ.LIZ;
        } else {
            a0Var = null;
        }
        setMScrollStateManager(a0Var);
        SearchVideoDataProvider searchVideoDataProvider2 = this.b;
        if (searchVideoDataProvider2 != null) {
            if (c0yssLIZ != null) {
                interfaceC872300Y3t = c0yssLIZ.LIZIZ;
            } else {
                interfaceC872300Y3t = null;
            }
            searchVideoDataProvider2.LJ(interfaceC872300Y3t);
        }
        SearchVideoDataProvider searchVideoDataProvider3 = this.b;
        if (searchVideoDataProvider3 != null) {
            c0y11 = searchVideoDataProvider3.k;
        } else {
            c0y11 = null;
        }
        if (c0y11 instanceof C872320Y3v) {
            if (searchVideoDataProvider3 != null) {
                c0y112 = searchVideoDataProvider3.k;
            } else {
                c0y112 = null;
            }
            Intrinsics.checkNotNull(c0y112, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.components.dynamic.SearchLynxPlayObserver");
            C872320Y3v c872320Y3v = (C872320Y3v) c0y112;
            if (c0yssLIZ != null) {
                c0y113 = c0yssLIZ.LIZJ;
            } else {
                c0y113 = null;
            }
            c872320Y3v.b = c0y113;
        }
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(this.h);
        if (c0yd0LIZIZ != null) {
            SearchVideoDataProvider searchVideoDataProvider4 = this.b;
            if (searchVideoDataProvider4 != null) {
                strLIZIZ = searchVideoDataProvider4.LIZIZ();
            }
            c0yd0LIZIZ.LIZJ = strLIZIZ;
        }
        if (this.e != null) {
            SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
            InterfaceC872040Y2t interfaceC872040Y2t = this.e;
            Intrinsics.checkNotNull(interfaceC872040Y2t);
            searchMediaCenter.LJIILJJIL(interfaceC872040Y2t);
        }
        a0 mScrollStateManager = getMScrollStateManager();
        if (mScrollStateManager != null) {
            mScrollStateManager.LJIJI(getMScrollStateObserver());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xsearch.video.SearchVideoForLynx.LIZIZ():void");
    }

    public final void LIZJ() {
        Aweme mAweme;
        Aweme mAweme2;
        Video video;
        boolean z;
        GenericDraweeHierarchy hierarchy;
        ScalingUtils.ScaleType scaleType;
        LinearGradientDraweeView linearGradientDraweeView = this.c;
        if (linearGradientDraweeView != null && (mAweme = getMAweme()) != null && (mAweme2 = getMAweme()) != null && (video = mAweme2.getVideo()) != null) {
            Lazy lazy = SearchTools.LIZ;
            UrlModel urlModelLIZJ = SearchTools.LIZJ(video);
            float height = video.getHeight() / video.getWidth();
            int width = linearGradientDraweeView.getLayoutParams().width;
            if (width <= 0) {
                if (getWidth() > 0) {
                    width = getWidth();
                } else {
                    width = video.getWidth();
                }
            }
            int i = (int) (width * height);
            String str = this.M;
            if (!Intrinsics.areEqual(str, "fill") && !Intrinsics.areEqual(str, "")) {
                z = true;
            } else {
                z = false;
            }
            LinearGradientDraweeView linearGradientDraweeView2 = this.c;
            if (linearGradientDraweeView2 != null && (hierarchy = linearGradientDraweeView2.getHierarchy()) != null) {
                if (!z) {
                    scaleType = ScalingUtils.ScaleType.CENTER_CROP;
                } else {
                    scaleType = ScalingUtils.ScaleType.FIT_CENTER;
                }
                hierarchy.setActualImageScaleType(scaleType);
            }
            if (StringUtilsKt.isNonNullOrEmpty(this.D)) {
                String str2 = this.D;
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(str2, CollectionsKt__CollectionsJVMKt.listOf(str2)));
                lightenImageRequestBuilderLoad.callerId("SearchVideoForLynx");
                C1008210cEa.LIZ(lightenImageRequestBuilderLoad, SearchCustomImageCacheExp.LIZ());
                lightenImageRequestBuilderLoad.into(this.c);
                lightenImageRequestBuilderLoad.display();
                return;
            }
            if (urlModelLIZJ != null) {
                if (height < 1.0f) {
                    C1883260yzx.LIZ(this.c, urlModelLIZJ, width, i, null, null, "");
                    return;
                } else {
                    C1883260yzx.LIZ(this.c, urlModelLIZJ, 0, 0, null, null, "");
                    return;
                }
            }
            UrlModel cover = video.getCover();
            if (cover == null && mAweme.getImageInfos() != null) {
                List<ImageInfo> imageInfos = mAweme.getImageInfos();
                Intrinsics.checkNotNull(imageInfos);
                if (imageInfos.size() > 1) {
                    List<ImageInfo> imageInfos2 = mAweme.getImageInfos();
                    Intrinsics.checkNotNull(imageInfos2);
                    cover = imageInfos2.get(0).getLabelThumb();
                }
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(C2227308hI.LIZ(cover));
            lightenImageRequestBuilderLoad2.callerId("SearchVideoForLynx");
            C1008210cEa.LIZ(lightenImageRequestBuilderLoad2, SearchCustomImageCacheExp.LIZ());
            lightenImageRequestBuilderLoad2.into(this.c);
            lightenImageRequestBuilderLoad2.display();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIII() {
        /*
            r6 = this;
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "show cover aweme: "
            r2.append(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r6.getMAweme()
            r0 = 0
            if (r1 == 0) goto L14
            java.lang.String r0 = r1.getDesc()
        L14:
            r2.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r2)
            android.widget.FrameLayout r0 = r6.d
            r3 = 0
            if (r0 == 0) goto L22
            r0.setVisibility(r3)
        L22:
            com.ss.android.ugc.aweme.feed.widget.LinearGradientDraweeView r0 = r6.c
            if (r0 == 0) goto L29
            r0.setVisibility(r3)
        L29:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.getMAweme()
            int r1 = X.C0Y4Z.LJFF(r0)
            r4 = 8
            if (r1 == 0) goto L84
            r5 = 1
            if (r1 == r5) goto L41
            r0 = 2
            if (r1 == r0) goto L84
        L3b:
            X.0Xub r0 = r6.V
            r0.LJJJJLL(r3)
            return
        L41:
            android.widget.FrameLayout r0 = r6.d
            if (r0 == 0) goto L48
            r0.setVisibility(r3)
        L48:
            X.0Y9R r2 = r6.U
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.discover.mixfeed.ui.cover.PaidCover
            if (r0 == 0) goto L7c
            com.ss.android.ugc.aweme.discover.mixfeed.ui.cover.PaidCover r2 = (com.ss.android.ugc.aweme.discover.mixfeed.ui.cover.PaidCover) r2
            if (r2 == 0) goto L7c
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[showCoverExceptMask] "
            r1.append(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.LJIILL
            java.lang.String r0 = r2.LIZJ(r0)
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "PaidCover"
            X.C1181120gjT.LIZ(r0, r1)
            X.0XzS r0 = r2.LJIJ
            if (r0 == 0) goto L7c
            boolean r0 = r0.LJI
            if (r0 != r5) goto L7c
            com.bytedance.lighten.loader.SmartImageView r0 = r2.LJ
            if (r0 == 0) goto L7c
            r0.setVisibility(r3)
        L7c:
            com.ss.android.ugc.aweme.feed.widget.LinearGradientDraweeView r0 = r6.c
            if (r0 == 0) goto L3b
            r0.setVisibility(r4)
            goto L3b
        L84:
            android.widget.FrameLayout r0 = r6.d
            if (r0 == 0) goto L8b
            r0.setVisibility(r4)
        L8b:
            com.ss.android.ugc.aweme.feed.widget.LinearGradientDraweeView r0 = r6.c
            if (r0 == 0) goto L3b
            r0.setVisibility(r3)
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xsearch.video.SearchVideoForLynx.LJJIII():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    @Override // X.C0Y3F, X.InterfaceC873680Y9b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLI() {
        /*
            r9 = this;
            com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider r0 = r9.b
            r4 = 0
            if (r0 == 0) goto Lab
            com.ss.android.ugc.aweme.flowfeed.utils.p r0 = r0.LIZJ()
            if (r0 == 0) goto Lab
            com.ss.android.ugc.aweme.video.IPlayerManager r0 = r0.LJI
        Ld:
            r5 = 1
            r8 = 0
            if (r0 != 0) goto L19
            com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider r0 = r9.b
            if (r0 == 0) goto L41
            com.ss.android.ugc.aweme.video.IPlayerManager r0 = r0.r
            if (r0 == 0) goto L41
        L19:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.xsearch.abtest.FixHorizontalVideoCoverBug.LIZ
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.xsearch.abtest.FixHorizontalVideoCoverBug.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L44
            com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider r0 = r9.b
            r6 = 0
            if (r0 == 0) goto L9a
            com.ss.android.ugc.aweme.flowfeed.utils.p r0 = r0.LIZJ()
            if (r0 == 0) goto L9a
            com.ss.android.ugc.aweme.video.IPlayerManager r0 = r0.LJI
            if (r0 == 0) goto L9a
            long r1 = r0.getCurrentPosition()
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 != 0) goto L9a
        L41:
            r9.LJJIII()
        L44:
            X.0YWY r0 = r9.getMPlayVideoHelper()
            if (r0 == 0) goto L97
            long r2 = r0.LIZLLL()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "contextResume currentPosition:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = " desc:"
            r1.append(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r9.getMAweme()
            if (r0 == 0) goto L98
            java.lang.String r0 = r0.getDesc()
        L69:
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            kotlin.Pair[] r5 = new kotlin.Pair[r5]
            java.lang.String r1 = "playTime"
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r5[r8] = r0
            java.util.HashMap r1 = kotlin.collections.MapsKt.hashMapOf(r5)
            java.lang.String r0 = "timeupdate"
            r9.LJIILLIIL(r0, r1)
            X.0Y9R r1 = r9.U
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.discover.mixfeed.ui.cover.PaidCover
            if (r0 == 0) goto L97
            com.ss.android.ugc.aweme.discover.mixfeed.ui.cover.PaidCover r1 = (com.ss.android.ugc.aweme.discover.mixfeed.ui.cover.PaidCover) r1
            if (r1 == 0) goto L97
            X.0XzS r0 = r1.LJIJ
            if (r0 == 0) goto L97
            r0.LJ(r2, r4)
        L97:
            return
        L98:
            r0 = r4
            goto L69
        L9a:
            com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider r0 = r9.b
            if (r0 == 0) goto L44
            com.ss.android.ugc.aweme.video.IPlayerManager r0 = r0.r
            if (r0 == 0) goto L44
            long r1 = r0.getCurrentPosition()
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 != 0) goto L44
            goto L41
        Lab:
            r0 = r4
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xsearch.video.SearchVideoForLynx.LJJLI():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() throws Throwable {
        String aid;
        ItemMobParam itemMobParam;
        C0Y4G c0y4g;
        C0YD0 c0yd0LIZIZ;
        DynamicPatch dynamicPatch;
        List<Aweme> awemeList;
        C861320Xjr mPatchDataCenterViewModel;
        C0Y9S c0y9s;
        super.onAttachedToWindow();
        C0Y8R.LIZ(this, new Runnable() { // from class: X.0Y3w
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ();
            }
        });
        C878160YQh.LIZ.getClass();
        ConcurrentHashMap<String, WeakReference<ItemMobParam>> concurrentHashMap = C878160YQh.LJJJJ;
        Aweme mAweme = getMAweme();
        if (mAweme == null || (aid = mAweme.getAid()) == null) {
            aid = "";
        }
        SearchVideoDataProvider searchVideoDataProvider = this.b;
        if (searchVideoDataProvider != null) {
            itemMobParam = searchVideoDataProvider.x;
        } else {
            itemMobParam = null;
        }
        concurrentHashMap.put(aid, new WeakReference<>(itemMobParam));
        if (this.N && (c0y4g = this.f13738t) != null && (c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(this.h)) != null && (dynamicPatch = c0yd0LIZIZ.LIZ) != null && (awemeList = dynamicPatch.getAwemeList()) != null) {
            if (c0y4g.LIZIZ >= awemeList.size()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mAwemeIndex: ");
                sb.append(c0y4g.LIZIZ);
                sb.append(", list size: ");
                sb.append(awemeList.size());
                sb.append(", lynxSessionId=");
                sb.append(this.h);
                C1181130gjU.LIZJ("SearchVideoForLynx", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("IndexOutOfRange: ");
                sb2.append(c0y4g.LIZIZ);
                sb2.append(", size: ");
                sb2.append(awemeList.size());
                Ensure.ensureNotReachHere(StringBuilderCache.release(sb2));
            } else {
                Aweme aweme = awemeList.get(c0y4g.LIZIZ);
                if (aweme.isBrief) {
                    View itemView = getItemView();
                    if (itemView != null && (mPatchDataCenterViewModel = getMPatchDataCenterViewModel()) != null && (c0y9s = mPatchDataCenterViewModel.a) != null) {
                        c0y9s.LIZJ(itemView, this, aweme.fp);
                    }
                } else {
                    Intrinsics.checkNotNull(aweme);
                    LJIIL(aweme);
                }
            }
        }
        if (NewHubbleHomePageSearchPlan.LIZ() || GeneralSearchColumnAutoPlayCardWhitelist.LIZ(false) || VideoSearchColumnAutoPlayCardWhitelist.LIZ() || SearchLiveVerticalDualAutoPlayExp.LIZ()) {
            int i = C0YVD.LIZJ;
            C0LOC.LIZ.LIZJ(this.a);
        }
    }

    public final void LJJI() {
        int iIntValue;
        String str;
        Integer num;
        String aid;
        String aid2;
        String str2;
        String str3;
        Integer numValueOf;
        long currentPosition;
        String aid3;
        ItemMobParam itemMobParam;
        Integer num2;
        C876030YIc c876030YIc = C876030YIc.LIZ;
        C0YD0 c0yd0LIZIZ = c876030YIc.LIZIZ(this.h);
        int iIntValue2 = -1;
        String str4 = "";
        if (c0yd0LIZIZ == null || (str = c0yd0LIZIZ.LJIJI) == null) {
            C0YD0 c0yd0LIZIZ2 = c876030YIc.LIZIZ(this.h);
            if (c0yd0LIZIZ2 != null && (num = c0yd0LIZIZ2.LJII) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            C0YD0 c0yd0LIZIZ3 = c876030YIc.LIZIZ(iIntValue);
            if (c0yd0LIZIZ3 == null || (str = c0yd0LIZIZ3.LJIJI) == null) {
                str = "";
            }
        }
        C0YD0 c0yd0LIZIZ4 = c876030YIc.LIZIZ(this.h);
        if (c0yd0LIZIZ4 != null && (num2 = c0yd0LIZIZ4.LJIJ) != null) {
            iIntValue2 = num2.intValue();
        }
        Aweme mAweme = getMAweme();
        if (mAweme != null) {
            aid = mAweme.getAid();
        } else {
            aid = null;
        }
        C431801fN.LIZ(0, aid);
        Aweme mAweme2 = getMAweme();
        if (mAweme2 == null || (aid2 = mAweme2.getAid()) == null) {
            aid2 = "";
        }
        SearchVideoPlayExperienceState searchVideoPlayExperienceState = SearchVideoPlayExperienceState.OUTER_SCROLL_PLAY;
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("tab_type", "general");
        if (this.P) {
            str2 = "scroll_play";
        } else {
            str2 = "first_frame_cost";
        }
        pairArr[1] = TuplesKt.to(Scene.SCENE_SERVICE, str2);
        pairArr[2] = TuplesKt.to("card_name", str);
        if (C21629519e6.LJJJIL(getMAweme())) {
            str3 = "album";
        } else {
            str3 = UGCMonitor.TYPE_VIDEO;
        }
        pairArr[3] = TuplesKt.to("card_business_type", str3);
        pairArr[4] = TuplesKt.to("is_lynx_card", ProfileManager.VERSION);
        SearchVideoDataProvider searchVideoDataProvider = this.b;
        if (searchVideoDataProvider != null && (itemMobParam = searchVideoDataProvider.x) != null) {
            numValueOf = Integer.valueOf(itemMobParam.LJIIZILJ);
        } else {
            numValueOf = null;
        }
        pairArr[5] = TuplesKt.to("rank", String.valueOf(numValueOf));
        pairArr[6] = TuplesKt.to("sub_rank", String.valueOf(iIntValue2));
        C431801fN.LIZJ(aid2, searchVideoPlayExperienceState, MapsKt__MapsKt.hashMapOf(pairArr));
        Aweme mAweme3 = getMAweme();
        if (mAweme3 != null && (aid3 = mAweme3.getAid()) != null) {
            str4 = aid3;
        }
        C431801fN.LIZJ(str4, SearchVideoPlayExperienceState.OUTER_SCROLL_PLAY_SUCCESS, MapsKt__MapsKt.hashMapOf(TuplesKt.to("play_success", ProfileManager.VERSION)));
        if (this.w) {
            float f = 1000;
            long j = (long) (this.x * f);
            InterfaceC872040Y2t interfaceC872040Y2t = this.e;
            if (interfaceC872040Y2t != null) {
                currentPosition = interfaceC872040Y2t.getCurrentPosition();
            } else {
                currentPosition = 0;
            }
            if (j > currentPosition && this.z) {
                LJIILIIL((int) (this.x * f), null, true);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver.CoverStateListener
    public final void hide(ScrollStateObserver scrollStateObserver) {
        LJIILJJIL();
    }

    public final void setCore(InterfaceC872040Y2t interfaceC872040Y2t) {
        this.e = interfaceC872040Y2t;
    }

    public final void setCoverContainer(FrameLayout frameLayout) {
        this.d = frameLayout;
    }

    public final void setCoverHelper(C0Y9R c0y9r) {
        this.U = c0y9r;
    }

    public final void setDataProvider(SearchVideoDataProvider searchVideoDataProvider) {
        this.b = searchVideoDataProvider;
    }

    public void setEventChangeListener(Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2) {
        this.s = function2;
    }

    public void setGuide(boolean z) {
        this.f13737m = z;
    }

    public final void setLynxBaseUI(LynxBaseUI lynxBaseUI) {
        this.f = lynxBaseUI;
    }

    public final void setMCoverView(LinearGradientDraweeView linearGradientDraweeView) {
        this.c = linearGradientDraweeView;
    }

    public final void setMLogExtra(HashMap<String, Object> map) {
        this.E = map;
    }

    public final void setMWatchedMonitor(boolean z) {
        this.I = z;
    }

    public final void setPlayClipDuration(float f) {
        this.y = f;
    }

    public void setProgressBar(boolean z) {
        this.l = z;
    }

    public final void setStartPlayTime(float f) {
        this.x = f;
    }

    public final void setWatchedMonitor(boolean z) {
        this.I = z;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver.CoverStateListener
    public final void show(ScrollStateObserver scrollStateObserver) {
        LJJIII();
    }

    private final void setMAweme(Aweme aweme) {
        SearchVideoDataProvider searchVideoDataProvider = this.b;
        if (searchVideoDataProvider != null) {
            searchVideoDataProvider.d = aweme;
        }
    }

    @Override // X.C0Y8T
    public final void LJII(int i) {
        if (this.h == i) {
            this.h = -1;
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

    public void setAutoPlay(boolean z) {
        this.j = z;
        if (!z) {
            LJFF();
        }
    }

    public void setLongAweme(String longAweme) {
        Intrinsics.checkNotNullParameter(longAweme, "longAweme");
    }

    public final void setMScrollStateManager(a0 a0Var) {
        SearchVideoDataProvider searchVideoDataProvider = this.b;
        if (searchVideoDataProvider != null) {
            searchVideoDataProvider.f12094m = a0Var;
        }
    }

    public final void setMScrollStateObserver(ScrollStateObserver scrollStateObserver) {
        SearchVideoDataProvider searchVideoDataProvider = this.b;
        if (searchVideoDataProvider != null) {
            searchVideoDataProvider.n = scrollStateObserver;
        }
    }

    public void setMuted(boolean z) {
        SearchVideoDataProvider searchVideoDataProvider = this.b;
        if (searchVideoDataProvider != null) {
            searchVideoDataProvider.LJII(z);
        }
    }

    public final void setPlaceHolderColor(String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.A = color;
    }

    @Override // X.InterfaceC1219600hjX
    public void setPlayer(IPlayerManager iPlayerManager) {
        SearchVideoDataProvider searchVideoDataProvider = this.b;
        if (searchVideoDataProvider != null) {
            searchVideoDataProvider.r = iPlayerManager;
        }
    }

    public final void setPoster(String str) throws Throwable {
        this.D = str;
        LJJIIJZLJL();
    }

    public void setRepeat(boolean z) {
        SearchVideoDataProvider searchVideoDataProvider = this.b;
        if (searchVideoDataProvider != null) {
            searchVideoDataProvider.i = z;
        }
    }

    @Override // X.InterfaceC872350Y3y
    public final void LJI(Aweme aweme) throws Throwable {
        Aweme data = aweme;
        Intrinsics.checkNotNullParameter(data, "data");
        LJIIL(data);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str) {
        C16EO.LJJIFFI(getMAweme());
        EventBusWrapper.post(new C868640Xvf());
    }

    @Override // X.C0Y3F, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreparePlay(String str) {
        VideoPerformanceEvent videoPerformanceEvent;
        C868780Xvt videoPerformanceViewModel = getVideoPerformanceViewModel();
        if (videoPerformanceViewModel != null && (videoPerformanceEvent = videoPerformanceViewModel.a) != null) {
            videoPerformanceEvent.LJJJJI();
        }
    }

    public final void setIsPlayClip(boolean z) {
        this.w = z;
        InterfaceC872040Y2t interfaceC872040Y2t = this.e;
        if (interfaceC872040Y2t != null) {
            interfaceC872040Y2t.setUnSharePlayerManager(z);
        }
    }

    public void setPlaybackRate(float f) {
        IPlayerManager iPlayerManager;
        C0YWY mPlayVideoHelper = getMPlayVideoHelper();
        if (mPlayVideoHelper != null && (iPlayerManager = mPlayVideoHelper.LJI) != null) {
            iPlayerManager.setSpeed(f);
        }
    }

    public final boolean LJIIJJI(String str) {
        if (!CollectionsKt___CollectionsKt.contains(this.H, str) && TextUtils.equals(this.F, str)) {
            return false;
        }
        return true;
    }

    public final void LJIIL(Aweme aweme) throws Throwable {
        if (aweme.isBrief) {
            return;
        }
        a0 mScrollStateManager = getMScrollStateManager();
        if (mScrollStateManager != null) {
            mScrollStateManager.LIZIZ();
        }
        bind(aweme);
        this.N = false;
        InterfaceC872040Y2t interfaceC872040Y2t = this.e;
        if (interfaceC872040Y2t instanceof InterfaceC872350Y3y) {
            Intrinsics.checkNotNull(interfaceC872040Y2t, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.mixfeed.CompleteDataObserver<com.ss.android.ugc.aweme.feed.model.Aweme>");
            ((InterfaceC872350Y3y) interfaceC872040Y2t).LJI(aweme);
        }
    }

    public final void LJJ(Set<String> set) throws Throwable {
        String aid;
        if (!CollectionUtils.isEmpty(set)) {
            Aweme mAweme = getMAweme();
            if (mAweme != null) {
                aid = mAweme.getAid();
            } else {
                aid = null;
            }
            if (CollectionsKt___CollectionsKt.contains(set, aid)) {
                InterfaceC872040Y2t interfaceC872040Y2t = this.e;
                if (interfaceC872040Y2t != null) {
                    interfaceC872040Y2t.LJIIIZ();
                }
                LJJIIJ();
                Aweme mAweme2 = getMAweme();
                if (mAweme2 != null) {
                    mAweme2.setSearchRecalled(true);
                }
                LJIILLIIL("recallvideo", new HashMap());
            }
        }
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(boolean z) {
        String aid;
        if (getMAweme() != null) {
            Object[] objArr = new Object[2];
            Aweme mAweme = getMAweme();
            if (mAweme != null) {
                aid = mAweme.getAid();
            } else {
                aid = null;
            }
            objArr[0] = aid;
            objArr[1] = Boolean.valueOf(z);
            Intrinsics.checkNotNullExpressionValue(String.format("onBuffering: sourceId=%s, start=%s", Arrays.copyOf(objArr, 2)), "format(...)");
        }
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlaying(String str) {
        InterfaceC872170Y3g interfaceC872170Y3g;
        SeriesFilingsHolder seriesFilingsHolder = this.R;
        Lazy lazy = SearchTools.LIZ;
        FragmentActivity fragmentActivityLJIIIIZZ = SearchTools.LJIIIIZZ(getContext());
        seriesFilingsHolder.getClass();
        if (fragmentActivityLJIIIIZZ instanceof SearchResultActivity) {
            LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragmentActivityLJIIIIZZ);
            if (lifecycleScope instanceof LifecycleCoroutineScope) {
                seriesFilingsHolder.LIZLLL(lifecycleScope);
            }
        }
        C950850ak4.LIZIZ(SearchTools.LJIIIIZZ(getContext()), getMAweme());
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(this.h);
        if (c0yd0LIZIZ != null && (interfaceC872170Y3g = c0yd0LIZIZ.LJIJJLI) != null) {
            interfaceC872170Y3g.onPlaying();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.vi.SearchVideoForLynx", "com_ss_android_ugc_aweme_xsearch_video_SearchVideoForLynx_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Subscribe
    public final void recallVideo(C869640XxH event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        Aweme mAweme = getMAweme();
        if (mAweme != null) {
            aid = mAweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(str, aid)) {
            LJIILLIIL("recallvideo", new HashMap());
        }
    }

    public void setBtmInfo(SearchBtmInfo btmInfo) {
        Fragment containerFragment;
        Intrinsics.checkNotNullParameter(btmInfo, "btmInfo");
        C0Y4L c0y4l = new C0Y4L();
        this.S = c0y4l;
        c0y4l.LIZIZ(btmInfo);
        SearchVideoDataProvider searchVideoDataProvider = this.b;
        if (searchVideoDataProvider != null) {
            C0Y4L c0y4l2 = this.S;
            searchVideoDataProvider.H = c0y4l2;
            if (c0y4l2 != null) {
                c0y4l2.LIZ = searchVideoDataProvider.b;
                InterfaceC872300Y3t interfaceC872300Y3t = searchVideoDataProvider.l;
                if (interfaceC872300Y3t != null) {
                    containerFragment = interfaceC872300Y3t.getContainerFragment();
                } else {
                    containerFragment = null;
                }
                c0y4l2.LIZIZ = containerFragment;
            }
        }
    }

    public final void setCacheKey(String cacheKey) {
        IPlayerManager iPlayerManager;
        String str;
        ItemMobParam itemMobParam;
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        this.i = cacheKey;
        C0Y32 c0y32 = this.f13735J;
        ISimPlayer iSimPlayerLLIIJLIL = null;
        if (c0y32 != null) {
            SearchVideoDataProvider searchVideoDataProvider = this.b;
            if (searchVideoDataProvider != null && (itemMobParam = searchVideoDataProvider.x) != null) {
                str = itemMobParam.LJII;
            } else {
                str = null;
            }
            c0y32.c = str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setCacheKey: player=");
        C0YWY mPlayVideoHelper = getMPlayVideoHelper();
        if (mPlayVideoHelper != null && (iPlayerManager = mPlayVideoHelper.LJI) != null) {
            iSimPlayerLLIIJLIL = iPlayerManager.LLIIJLIL();
        }
        sb.append(iSimPlayerLLIIJLIL);
        StringBuilderCache.release(sb);
    }

    public final void setInitialStartTime(int i) {
        String sourceId;
        Video video;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setInitialStartTime id = ");
        Aweme mAweme = getMAweme();
        if (mAweme != null && (video = mAweme.getVideo()) != null) {
            sourceId = video.getSourceId();
        } else {
            sourceId = null;
        }
        sb.append(sourceId);
        sb.append("  time = ");
        sb.append(i);
        StringBuilderCache.release(sb);
        InterfaceC872040Y2t interfaceC872040Y2t = this.e;
        if (interfaceC872040Y2t != null) {
            interfaceC872040Y2t.setInitialStartTime(RangesKt___RangesKt.coerceAtLeast(i, 0));
        }
    }

    public void setObjectFit(String objectFit) {
        SearchPlayerCore searchPlayerCore;
        int i;
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        this.M = objectFit;
        InterfaceC872040Y2t interfaceC872040Y2t = this.e;
        if ((interfaceC872040Y2t instanceof SearchPlayerCore) && (searchPlayerCore = (SearchPlayerCore) interfaceC872040Y2t) != null) {
            if (!Intrinsics.areEqual(objectFit, "fill") && !Intrinsics.areEqual(objectFit, "")) {
                i = 1;
            } else {
                i = 0;
            }
            searchPlayerCore.setFitType(i);
        }
    }

    @Override // X.C0Y3F
    public final void LJJLJLI(int i) {
        int i2;
        SearchVideoDataProvider searchVideoDataProvider;
        IPlayerManager iPlayerManager;
        SearchVideoDataProvider searchVideoDataProvider2;
        IPlayerManager iPlayerManager2;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 5) {
                        LJIILLIIL("pause", new HashMap());
                        return;
                    }
                    return;
                }
                LJIILLIIL("loading", new HashMap());
                return;
            }
            if (LJIIJJI("pause") && this.k > 0 && (searchVideoDataProvider2 = this.b) != null && (iPlayerManager2 = searchVideoDataProvider2.r) != null) {
                iPlayerManager2.stopSamplePlayProgress();
            }
            LJIILLIIL("pause", new HashMap());
            return;
        }
        if (LJIIJJI("play") && (i2 = this.k) > 0 && (searchVideoDataProvider = this.b) != null && (iPlayerManager = searchVideoDataProvider.r) != null) {
            iPlayerManager.LIZIZ(i2);
        }
        LJIILLIIL("play", new HashMap());
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        String schema;
        DynamicPatch dynamicPatch;
        if (C1211300hW9.LIZIZ() && FoldP0BugFixAB.LIZ()) {
            C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(this.h);
            if (c0yd0LIZIZ == null || (dynamicPatch = c0yd0LIZIZ.LIZ) == null || (schema = dynamicPatch.getSchema()) == null) {
                schema = "";
            }
            List<String> list = FoldReplayCardBundleListAB.LIZ;
            Iterator it = ((List) FoldReplayCardBundleListAB.LIZIZ.getValue()).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) it.next(), false, 2, (Object) null)) {
                    a0 mScrollStateManager = getMScrollStateManager();
                    if (mScrollStateManager != null) {
                        mScrollStateManager.LIZIZ();
                    }
                    a0 mScrollStateManager2 = getMScrollStateManager();
                    if (mScrollStateManager2 != null) {
                        mScrollStateManager2.LJFF();
                    }
                }
            }
        }
        super.onConfigurationChanged(configuration);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str) {
        String aid;
        String aid2;
        InterfaceC872170Y3g interfaceC872170Y3g;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPausePlay: sourceId=");
        sb.append(str);
        sb.append("  aweme: ");
        Aweme mAweme = getMAweme();
        if (mAweme != null) {
            aid = mAweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        StringBuilderCache.release(sb);
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(this.h);
        if (c0yd0LIZIZ != null && (interfaceC872170Y3g = c0yd0LIZIZ.LJIJJLI) != null) {
            Aweme mAweme2 = getMAweme();
            if (mAweme2 != null) {
                mAweme2.getAid();
            }
            interfaceC872170Y3g.onPlayPause();
        }
        this.R.LIZ("pausePlay");
        Aweme mAweme3 = getMAweme();
        if (mAweme3 == null || (aid2 = mAweme3.getAid()) == null) {
            aid2 = "";
        }
        C431801fN.LIZJ(aid2, SearchVideoPlayExperienceState.OUTER_SCROLL_PLAY_STOP, null);
        Lazy lazy = SearchTools.LIZ;
        C950850ak4.LIZ(SearchTools.LJIIIIZZ(getContext()), getMAweme());
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str) {
        IPlayerManager iPlayerManager;
        InterfaceC872170Y3g interfaceC872170Y3g;
        String aid;
        LJIILLIIL("ended", new HashMap());
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(this.h);
        Long lValueOf = null;
        if (c0yd0LIZIZ != null && (interfaceC872170Y3g = c0yd0LIZIZ.LJIJJLI) != null) {
            Aweme mAweme = getMAweme();
            if (mAweme != null) {
                aid = mAweme.getAid();
            } else {
                aid = null;
            }
            interfaceC872170Y3g.LIZJ(aid);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayCompleted   duration:");
        SearchVideoDataProvider searchVideoDataProvider = this.b;
        if (searchVideoDataProvider != null && (iPlayerManager = searchVideoDataProvider.r) != null) {
            lValueOf = Long.valueOf(iPlayerManager.getDuration());
        }
        sb.append(lValueOf);
        StringBuilderCache.release(sb);
        if (this.w) {
            LJIL();
        } else {
            if (!((Boolean) StaggerAutoPlayLynxBugFix.LIZ.getValue()).booleanValue()) {
                return;
            }
            EventBusWrapper.post(new C883320YeF(4, "SearchVideoForLynx", 0));
        }
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(MediaError mediaError) {
        String aid;
        LJIILLIIL("error", MapsKt__MapsKt.hashMapOf(TuplesKt.to("error", String.valueOf(mediaError))));
        Aweme mAweme = getMAweme();
        if (mAweme == null || (aid = mAweme.getAid()) == null) {
            aid = "";
        }
        C431801fN.LIZJ(aid, SearchVideoPlayExperienceState.OUTER_SCROLL_PLAY_FAILED, MapsKt__MapsKt.hashMapOf(TuplesKt.to("play_failed_msg", String.valueOf(mediaError))));
        Exception exc = new Exception(String.valueOf(mediaError));
        JSONObject customInfo = getCustomInfo();
        SearchJson.LIZ.getClass();
        SearchJson.LJFF(customInfo, PushMessageHelper.ERROR_TYPE, "play error");
        SearchJson.LJFF(customInfo, "error_desc", "search-video 播放错误");
        SearchJson.LJFF(customInfo, "error_detail", String.valueOf(mediaError));
        C2291071EfG.LIZLLL(this, exc, customInfo);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderReady(PlayerEvent playerEvent) {
        String aid;
        IPlayerManager iPlayerManager;
        int i;
        SearchVideoDataProvider searchVideoDataProvider = this.b;
        Long lValueOf = null;
        if (searchVideoDataProvider != null && (iPlayerManager = searchVideoDataProvider.r) != null && Long.valueOf(iPlayerManager.getDuration()) != null && (i = this.u) > 0) {
            LJIILIIL(i, null, this.v);
        }
        if (getMAweme() != null) {
            Object[] objArr = new Object[2];
            Aweme mAweme = getMAweme();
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

    public void setAweme(String aweme) throws Throwable {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.length() != 0) {
            Aweme aweme2 = (Aweme) GsonProtectorUtils.fromJson(GsonHolder.LIZIZ().getGson(), aweme, new TypeToken<Aweme>() { // from class: X.0Y3x
            }.getType());
            if (aweme2 != null) {
                if (getMAweme() != null) {
                    Aweme mAweme = getMAweme();
                    Intrinsics.checkNotNull(mAweme);
                    if (Intrinsics.areEqual(mAweme.getAid(), aweme2.getAid())) {
                        return;
                    }
                }
                bind(aweme2);
            }
        }
    }

    public final void setDisableAutoPlayPause(boolean z) {
        SearchAutoPlayScrollStateObserver searchAutoPlayScrollStateObserver;
        String sourceId;
        Integer numValueOf;
        Video video;
        ScrollStateObserver mScrollStateObserver = getMScrollStateObserver();
        Integer numValueOf2 = null;
        if (mScrollStateObserver instanceof C0Y9H) {
            searchAutoPlayScrollStateObserver = (SearchAutoPlayScrollStateObserver) mScrollStateObserver;
        } else {
            searchAutoPlayScrollStateObserver = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setDisableAutoPlayStart] id:");
        Aweme mAweme = getMAweme();
        if (mAweme != null && (video = mAweme.getVideo()) != null) {
            sourceId = video.getSourceId();
        } else {
            sourceId = null;
        }
        sb.append(sourceId);
        sb.append(" disableAutoPlayStart:");
        sb.append(z);
        sb.append(" obs:");
        if (searchAutoPlayScrollStateObserver != null) {
            numValueOf = Integer.valueOf(searchAutoPlayScrollStateObserver.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" mScrollStateObserver:");
        ScrollStateObserver mScrollStateObserver2 = getMScrollStateObserver();
        if (mScrollStateObserver2 != null) {
            numValueOf2 = Integer.valueOf(mScrollStateObserver2.hashCode());
        }
        sb.append(numValueOf2);
        C1181130gjU.LIZ("SearchVideoForLynx", StringBuilderCache.release(sb));
        if (searchAutoPlayScrollStateObserver != null) {
            searchAutoPlayScrollStateObserver.r = z;
        }
    }

    public final void setDisableAutoPlayStart(boolean z) {
        SearchAutoPlayScrollStateObserver searchAutoPlayScrollStateObserver;
        String sourceId;
        Integer numValueOf;
        Video video;
        ScrollStateObserver mScrollStateObserver = getMScrollStateObserver();
        Integer numValueOf2 = null;
        if (mScrollStateObserver instanceof C0Y9H) {
            searchAutoPlayScrollStateObserver = (SearchAutoPlayScrollStateObserver) mScrollStateObserver;
        } else {
            searchAutoPlayScrollStateObserver = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setDisableAutoPlayStart] id:");
        Aweme mAweme = getMAweme();
        if (mAweme != null && (video = mAweme.getVideo()) != null) {
            sourceId = video.getSourceId();
        } else {
            sourceId = null;
        }
        sb.append(sourceId);
        sb.append(" disableAutoPlayStart:");
        sb.append(z);
        sb.append(" obs:");
        if (searchAutoPlayScrollStateObserver != null) {
            numValueOf = Integer.valueOf(searchAutoPlayScrollStateObserver.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" mScrollStateObserver:");
        ScrollStateObserver mScrollStateObserver2 = getMScrollStateObserver();
        if (mScrollStateObserver2 != null) {
            numValueOf2 = Integer.valueOf(mScrollStateObserver2.hashCode());
        }
        sb.append(numValueOf2);
        C1181130gjU.LIZ("SearchVideoForLynx", StringBuilderCache.release(sb));
        if (searchAutoPlayScrollStateObserver != null) {
            searchAutoPlayScrollStateObserver.q = z;
        }
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(float f) {
        long currentPosition;
        IPlayerManager iPlayerManager;
        IPlayerManager iPlayerManager2;
        IPlayerManager iPlayerManager3;
        SearchVideoDataProvider searchVideoDataProvider;
        IPlayerManager iPlayerManager4;
        long currentPosition2 = 0;
        if (this.l && (searchVideoDataProvider = this.b) != null && (iPlayerManager4 = searchVideoDataProvider.r) != null && 30000 < iPlayerManager4.getDuration()) {
            ProgressBar progressBar = getProgressBar();
            if (progressBar != null) {
                progressBar.setProgress((int) (f * 100));
            }
        } else {
            ProgressBar progressBar2 = getProgressBar();
            if (progressBar2 != null) {
                progressBar2.setProgress(0);
            }
        }
        SearchVideoDataProvider searchVideoDataProvider2 = this.b;
        if (searchVideoDataProvider2 != null && (iPlayerManager3 = searchVideoDataProvider2.r) != null) {
            LJIILLIIL("timeupdate", MapsKt__MapsKt.hashMapOf(TuplesKt.to("playTime", Integer.valueOf((int) iPlayerManager3.getCurrentPosition()))));
        }
        C867980Xub c867980Xub = this.V;
        SearchVideoDataProvider searchVideoDataProvider3 = this.b;
        if (searchVideoDataProvider3 != null && (iPlayerManager2 = searchVideoDataProvider3.r) != null) {
            currentPosition = iPlayerManager2.getCurrentPosition();
        } else {
            currentPosition = -1;
        }
        c867980Xub.LIZJ(currentPosition, null);
        if (this.w) {
            SearchVideoDataProvider searchVideoDataProvider4 = this.b;
            if (searchVideoDataProvider4 != null && (iPlayerManager = searchVideoDataProvider4.r) != null) {
                currentPosition2 = iPlayerManager.getCurrentPosition();
            }
            if (currentPosition2 > (this.x + this.y) * 1000) {
                LJIL();
            }
        }
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
        String aid;
        Boolean boolValueOf;
        String aid2;
        SearchVideoDataProvider searchVideoDataProvider;
        C0YWY c0ywy;
        IPlayerManager iPlayerManager;
        InterfaceC872170Y3g interfaceC872170Y3g;
        String aid3;
        C0YWY c0ywy2;
        IPlayerManager iPlayerManager2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResumePlay: sourceId=");
        sb.append(str);
        sb.append("  aweme: ");
        Aweme mAweme = getMAweme();
        String aid4 = null;
        if (mAweme != null) {
            aid = mAweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(" , isplaying : ");
        SearchVideoDataProvider searchVideoDataProvider2 = this.b;
        if (searchVideoDataProvider2 != null && (c0ywy2 = searchVideoDataProvider2.g) != null && (iPlayerManager2 = c0ywy2.LJI) != null) {
            boolValueOf = Boolean.valueOf(iPlayerManager2.isPlaying());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        StringBuilderCache.release(sb);
        if (!SearchVideoRepeatPlayFix.INSTANCE.getEnable() || this.P) {
            LJIILJJIL();
        }
        C0YWY mPlayVideoHelper = getMPlayVideoHelper();
        if (mPlayVideoHelper != null) {
            mPlayVideoHelper.LJI();
        }
        C0YWY mPlayVideoHelper2 = getMPlayVideoHelper();
        if (mPlayVideoHelper2 != null) {
            mPlayVideoHelper2.LIZLLL();
        }
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(this.h);
        if (c0yd0LIZIZ != null && (interfaceC872170Y3g = c0yd0LIZIZ.LJIJJLI) != null) {
            Aweme mAweme2 = getMAweme();
            if (mAweme2 != null) {
                aid3 = mAweme2.getAid();
            } else {
                aid3 = null;
            }
            interfaceC872170Y3g.LIZ(aid3);
        }
        Aweme mAweme3 = getMAweme();
        if (mAweme3 != null) {
            aid2 = mAweme3.getAid();
        } else {
            aid2 = null;
        }
        if (!Intrinsics.areEqual(str, aid2) && str != null && (searchVideoDataProvider = this.b) != null && (c0ywy = searchVideoDataProvider.g) != null && (iPlayerManager = c0ywy.LJI) != null && iPlayerManager.isPlaying()) {
            Throwable th = new Throwable("onResumePlay awemeId != mAweme.aid");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sourceId=");
            sb2.append(str);
            sb2.append(", mAwemeId=");
            Aweme mAweme4 = getMAweme();
            if (mAweme4 != null) {
                aid4 = mAweme4.getAid();
            }
            sb2.append(aid4);
            Ensure.ensureNotReachHereWithLogType("LynxSearchVideo", th, StringBuilderCache.release(sb2));
        }
    }

    public void setAwemeIndex(C0Y4G awemeIndex) throws Throwable {
        String strLIZIZ;
        List<Aweme> items;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(awemeIndex, "awemeIndex");
        this.f13738t = awemeIndex;
        SearchVideoDataProvider searchVideoDataProvider = this.b;
        if (searchVideoDataProvider != null) {
            searchVideoDataProvider.A = awemeIndex.LIZ;
        }
        String str = this.i;
        if (str != null) {
            BatchDetailList batchDetailListLIZ = C0Y9V.LIZ(str);
            if (batchDetailListLIZ != null && (items = batchDetailListLIZ.getItems()) != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(items, awemeIndex.LIZIZ)) != null) {
                bind(aweme);
                setObjectFit(this.M);
                return;
            }
            return;
        }
        int i = this.h;
        if (i != -1) {
            Integer num = this.g;
            if (num != null && i == num.intValue()) {
                return;
            }
            C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(this.h);
            Intrinsics.checkNotNull(c0yd0LIZIZ);
            List<Aweme> awemeList = c0yd0LIZIZ.LIZ.getAwemeList();
            Intrinsics.checkNotNull(awemeList);
            if (awemeIndex.LIZIZ < awemeList.size()) {
                Aweme aweme2 = awemeList.get(awemeIndex.LIZIZ);
                Intrinsics.checkNotNullExpressionValue(aweme2, "get(...)");
                bind(aweme2);
                SearchVideoDataProvider searchVideoDataProvider2 = this.b;
                if (searchVideoDataProvider2 != null) {
                    strLIZIZ = searchVideoDataProvider2.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                c0yd0LIZIZ.LIZJ = strLIZIZ;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setAwemeIndex=");
                sb.append(awemeIndex);
                sb.append(", size=");
                sb.append(awemeList.size());
                sb.append(", lynxSessionId=");
                sb.append(this.h);
                C1181130gjU.LIZJ("SearchVideoForLynx", StringBuilderCache.release(sb));
            }
            setObjectFit(this.M);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e7 A[PHI: r2
      0x00e7: PHI (r2v1 java.util.Map<java.lang.String, java.lang.String>) = (r2v0 java.util.Map<java.lang.String, java.lang.String>), (r2v5 java.util.Map<java.lang.String, java.lang.String>) binds: [B:84:0x00e3, B:27:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setSessionId(int r8) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xsearch.video.SearchVideoForLynx.setSessionId(int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Y3q] */
    /* JADX WARN: Type inference failed for: r0v40, types: [X.0Y3r] */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.0Y32, java.lang.Object] */
    public SearchVideoForLynx(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new InterfaceC867960XuZ() { // from class: X.0Y3q
            @Override // X.InterfaceC867960XuZ
            public final void LIZ(IPlayerManager iPlayerManager) {
                IPlayerManager iPlayerManager2;
                SearchVideoDataProvider dataProvider = this.LIZ.getDataProvider();
                if (dataProvider != null) {
                    iPlayerManager2 = dataProvider.r;
                } else {
                    iPlayerManager2 = null;
                }
                if (Intrinsics.areEqual(iPlayerManager2, iPlayerManager)) {
                    this.LIZ.LJJIII();
                }
            }
        };
        this.h = -1;
        this.j = true;
        this.k = 50;
        this.u = -1;
        this.z = true;
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 1119));
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 1123));
        this.G = CommercialFlowFeedService.LIZ().LJJII();
        this.H = SetsKt__SetsJVMKt.setOf("timeupdate");
        this.L = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 1120));
        this.M = "";
        this.Q = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(context, 1121));
        this.R = new SeriesFilingsHolder();
        if (C3264018h.LIZ) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3254, this, true);
            this.p = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u2r);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3253, this, true);
            this.o = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.progress_bar);
        }
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lk0);
        this.n = viewGroup;
        if (viewGroup != null) {
            Lazy lazy = SearchTools.LIZ;
            viewGroup.setBackground(SearchTools.LJFF(R.color.__res_0x7f0603d9));
        }
        this.c = (LinearGradientDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cover);
        this.d = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e5__res_0x7f0a257a);
        InterfaceC872040Y2t interfaceC872040Y2t = (InterfaceC872040Y2t) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0ff_res_0x7f0aac3f);
        this.e = interfaceC872040Y2t;
        if (interfaceC872040Y2t != null) {
            interfaceC872040Y2t.hf("search_video_lynx");
        }
        this.q = (DiggLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f6p);
        InterfaceC872040Y2t interfaceC872040Y2t2 = this.e;
        SearchVideoDataProvider dataProvider = interfaceC872040Y2t2 != null ? interfaceC872040Y2t2.getDataProvider() : null;
        this.b = dataProvider;
        if (dataProvider != null) {
            dataProvider.LJFF(this);
        }
        final SearchVideoDataProvider searchVideoDataProvider = this.b;
        ?? r2 = new SearchVideoMob(searchVideoDataProvider) { // from class: X.0Y32
            @Override // com.ss.android.ugc.aweme.search.components.monitor.SearchVideoMob, X.C0Y3F, X.InterfaceC873680Y9b
            public final void LJJLIIIJLJLI() {
                C875950YHu c875950YHuLJIILLIIL = LJIILLIIL();
                if (c875950YHuLJIILLIIL != null) {
                    c875950YHuLJIILLIIL.LIZ();
                }
                super.LJJLIIIJLJLI();
            }

            public final C875950YHu LJIILLIIL() {
                int i;
                C876030YIc c876030YIc = C876030YIc.LIZ;
                SearchVideoDataProvider searchVideoDataProvider2 = this.a;
                if (searchVideoDataProvider2 != null) {
                    i = searchVideoDataProvider2.E;
                } else {
                    i = -1;
                }
                C0YD0 c0yd0LIZIZ = c876030YIc.LIZIZ(i);
                if (c0yd0LIZIZ != null) {
                    return c0yd0LIZIZ.LJIIJJI;
                }
                return null;
            }

            @Override // com.ss.android.ugc.aweme.search.components.monitor.SearchVideoMob, X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompleted(String str) {
                C405220Fnx.LIZLLL(LJFF());
            }

            @Override // com.ss.android.ugc.aweme.search.components.monitor.SearchVideoMob, X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                C875950YHu c875950YHuLJIILLIIL = LJIILLIIL();
                if (c875950YHuLJIILLIIL != null) {
                    c875950YHuLJIILLIIL.onFirstFrame();
                }
                super.onRenderFirstFrame(playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.search.components.monitor.SearchVideoMob
            public final VideoPlayTimeMobEvent LJ(long j) {
                VideoPlayTimeMobEvent videoPlayTimeMobEventLJ = super.LJ(j);
                videoPlayTimeMobEventLJ.LIZLLL("postseek_duration", C405220Fnx.LIZ(LJFF()));
                return videoPlayTimeMobEventLJ;
            }

            @Override // com.ss.android.ugc.aweme.search.components.monitor.SearchVideoMob, X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPausePlay(String str) {
                C875950YHu c875950YHuLJIILLIIL = LJIILLIIL();
                if (c875950YHuLJIILLIIL != null) {
                    c875950YHuLJIILLIIL.LIZJ();
                }
                C405220Fnx.LIZLLL(LJFF());
                super.onPausePlay(str);
            }

            @Override // com.ss.android.ugc.aweme.search.components.monitor.SearchVideoMob
            public final void LJIILIIL(long j) {
                InterfaceC872300Y3t interfaceC872300Y3t;
                Fragment containerFragment;
                C1213540hZl c1213540hZl;
                super.LJIILIIL(j);
                SearchVideoDataProvider searchVideoDataProvider2 = this.a;
                String aid = null;
                if (searchVideoDataProvider2 != null && (interfaceC872300Y3t = searchVideoDataProvider2.l) != null && (containerFragment = interfaceC872300Y3t.getContainerFragment()) != null && (c1213540hZl = (C1213540hZl) ViewModelProviders.of(containerFragment).get(C1213540hZl.class)) != null) {
                    Aweme awemeLJFF = LJFF();
                    if (awemeLJFF != null) {
                        aid = awemeLJFF.getAid();
                    }
                    c1213540hZl.bl1(j, aid);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:32:0x0062  */
            @Override // com.ss.android.ugc.aweme.search.components.monitor.SearchVideoMob, X.InterfaceC872100Y2z
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void L5(boolean r9) {
                /*
                    r8 = this;
                    boolean r0 = X.C227400nV.LIZ
                    if (r0 == 0) goto L6b
                    com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider r0 = r8.a
                    r9 = 0
                    if (r0 == 0) goto L69
                    com.ss.android.ugc.aweme.flowfeed.utils.p r5 = r0.LIZJ()
                Ld:
                    r1 = -1
                    if (r5 == 0) goto L62
                    long r3 = r5.LIZLLL
                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                    if (r0 <= 0) goto L62
                L17:
                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                    if (r0 <= 0) goto L5f
                    long r6 = java.lang.System.currentTimeMillis()
                    long r6 = r6 - r3
                    if (r5 == 0) goto L24
                    r5.LIZLLL = r1
                L24:
                    com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider r0 = r8.a
                    if (r0 == 0) goto L2a
                    r0.D = r1
                L2a:
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.LJFF()
                    if (r0 == 0) goto L5f
                    r1 = 0
                    int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
                    if (r0 < 0) goto L5f
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.LJFF()
                    if (r0 == 0) goto L60
                    com.ss.android.ugc.aweme.feed.model.Aweme r3 = r0.m838clone()
                L40:
                    java.lang.String r5 = r8.LJI()
                    X.0YI8 r1 = com.ss.android.ugc.aweme.search.mob.ItemMobParam.LJLIL
                    com.ss.android.ugc.aweme.search.mob.ItemMobParam r0 = r8.LJII()
                    r1.getClass()
                    com.ss.android.ugc.aweme.search.mob.ItemMobParam r4 = X.C0YI8.LIZ(r0)
                    com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider r0 = r8.a
                    if (r0 == 0) goto L57
                    java.util.Map<java.lang.String, ? extends java.lang.Object> r9 = r0.u
                L57:
                    X.0XmB r2 = new X.0XmB
                    r2.<init>()
                    bolts.Task.callInBackground(r2)
                L5f:
                    return
                L60:
                    r3 = r9
                    goto L40
                L62:
                    com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider r0 = r8.a
                    if (r0 == 0) goto L5f
                    long r3 = r0.D
                    goto L17
                L69:
                    r5 = r9
                    goto Ld
                L6b:
                    r0 = 1
                    super.L5(r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0Y32.L5(boolean):void");
            }

            @Override // com.ss.android.ugc.aweme.search.components.monitor.SearchVideoMob
            public final void LJIIJJI(boolean z) {
                p pVarLIZJ;
                if (C227400nV.LIZ) {
                    SearchVideoDataProvider searchVideoDataProvider2 = this.a;
                    Map<String, ? extends Object> map = null;
                    if (searchVideoDataProvider2 != null && (pVarLIZJ = searchVideoDataProvider2.LIZJ()) != null && !pVarLIZJ.LJ) {
                        pVarLIZJ.LJ = true;
                        if (LJFF() != null) {
                            Aweme awemeLJFF = LJFF();
                            Intrinsics.checkNotNull(awemeLJFF);
                            Aweme awemeM838clone = awemeLJFF.m838clone();
                            Intrinsics.checkNotNullExpressionValue(awemeM838clone, "clone(...)");
                            String strLJI = LJI();
                            C0YI8 c0yi8 = ItemMobParam.LJLIL;
                            ItemMobParam itemMobParamLJII = LJII();
                            c0yi8.getClass();
                            ItemMobParam itemMobParamLIZ = C0YI8.LIZ(itemMobParamLJII);
                            SearchVideoDataProvider searchVideoDataProvider3 = this.a;
                            if (searchVideoDataProvider3 != null) {
                                map = searchVideoDataProvider3.u;
                            }
                            Task.callInBackground(new ACallableS1S1400000_21(itemMobParamLIZ, strLJI, awemeM838clone, this, map, 0));
                            return;
                        }
                        return;
                    }
                    return;
                }
                super.LJIIJJI(true);
            }
        };
        this.f13735J = r2;
        SearchVideoDataProvider searchVideoDataProvider2 = this.b;
        if (searchVideoDataProvider2 != null) {
            Intrinsics.checkNotNull(r2);
            searchVideoDataProvider2.LIZ(this, r2);
        }
        addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Y3p
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
                C872280Y3r c872280Y3r = this.a.T;
                feedRecallHelper.getClass();
                FeedRecallHelper.LJII(c872280Y3r);
                this.a.LJIJI();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
                C872280Y3r c872280Y3r = this.a.T;
                feedRecallHelper.getClass();
                FeedRecallHelper.LJIIIZ(c872280Y3r);
                this.a.LJJIFFI();
            }
        });
        SearchVideoDataProvider searchVideoDataProvider3 = this.b;
        if (searchVideoDataProvider3 != null) {
            searchVideoDataProvider3.C = new ALambdaS852S0100000_21(this, 1118);
        }
        getMPlayVideoHelper();
        SearchVideoDataProvider searchVideoDataProvider4 = this.b;
        if (searchVideoDataProvider4 != null) {
            ItemMobParam.LJLIL.getClass();
            searchVideoDataProvider4.x = new ItemMobParam();
        }
        ALambdaS905S0100000_21 aLambdaS905S0100000_21 = new ALambdaS905S0100000_21(this, 259);
        C0Y9H c0y9h = new C0Y9H();
        aLambdaS905S0100000_21.invoke(c0y9h);
        setMScrollStateObserver(c0y9h);
        SearchVideoDataProvider searchVideoDataProvider5 = this.b;
        if (searchVideoDataProvider5 != null) {
            searchVideoDataProvider5.k = new C872320Y3v(this.e);
        }
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Y3L
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Activity currentActivity;
                if (MemoryLeakLegacyRepairExperiment.LIZ()) {
                    ActivityUtil activityUtil = ActivityUtil.INSTANCE;
                    Context context2 = this.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    currentActivity = activityUtil.getActivityByContext(context2);
                } else {
                    currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                }
                if (currentActivity instanceof FragmentActivity) {
                    FragmentActivity fragmentActivity = (FragmentActivity) currentActivity;
                    C0M4G.LIZ(fragmentActivity).g.observe(fragmentActivity, new AObjectS159S0100000_21(this.a, 359));
                }
            }
        });
        this.T = new InterfaceC1971307h6() { // from class: X.0Y3r
            @Override // X.InterfaceC1971307h6
            public final void LLLLLJLJLL(Set<String> aidSet) throws Throwable {
                Intrinsics.checkNotNullParameter(aidSet, "aidSet");
                this.a.LJJ(aidSet);
            }
        };
        this.V = new C867980Xub(this, AFLambdaS319S0000000_21.get$arr$(627), new ALambdaS852S0100000_21(this, 1111), true);
        this.W = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 1122));
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bind(com.ss.android.ugc.aweme.feed.model.Aweme r7) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xsearch.video.SearchVideoForLynx.bind(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        IPlayerManager iPlayerManager;
        ISimPlayer iSimPlayerLLIIJLIL;
        ItemMobParam itemMobParam;
        InterfaceC872170Y3g interfaceC872170Y3g;
        String aid;
        IPlayerManager iPlayerManager2;
        if (playerFirstFrameEvent != null) {
            playerFirstFrameEvent.getId();
        }
        this.P = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRenderFirstFrame: cacheKey=");
        sb.append(this.i);
        sb.append(", player=");
        C0YWY mPlayVideoHelper = getMPlayVideoHelper();
        String str = null;
        if (mPlayVideoHelper != null) {
            iPlayerManager = mPlayVideoHelper.LJI;
        } else {
            iPlayerManager = null;
        }
        sb.append(iPlayerManager);
        sb.append(", simPlayer=");
        C0YWY mPlayVideoHelper2 = getMPlayVideoHelper();
        if (mPlayVideoHelper2 != null && (iPlayerManager2 = mPlayVideoHelper2.LJI) != null) {
            iSimPlayerLLIIJLIL = iPlayerManager2.LLIIJLIL();
        } else {
            iSimPlayerLLIIJLIL = null;
        }
        sb.append(iSimPlayerLLIIJLIL);
        StringBuilderCache.release(sb);
        String str2 = this.i;
        if (str2 != null) {
            C0Y9V.LIZIZ.put(str2, this);
        }
        LJIILJJIL();
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(this.h);
        if (c0yd0LIZIZ != null && (interfaceC872170Y3g = c0yd0LIZIZ.LJIJJLI) != null) {
            Aweme mAweme = getMAweme();
            if (mAweme != null) {
                aid = mAweme.getAid();
            } else {
                aid = null;
            }
            interfaceC872170Y3g.onRenderFirstFrame(aid);
        }
        IFamiliarRepetitionService iFamiliarRepetitionServiceRepetitionService = FamiliarTabService.INSTANCE.repetitionService();
        Aweme mAweme2 = getMAweme();
        SearchVideoDataProvider searchVideoDataProvider = this.b;
        if (searchVideoDataProvider != null && (itemMobParam = searchVideoDataProvider.x) != null) {
            str = itemMobParam.LJII;
        }
        iFamiliarRepetitionServiceRepetitionService.setAwemeRead(mAweme2, str);
        C0YC6.LIZ();
    }

    public void setLogExtra(HashMap<String, Object> logExtra) {
        String str;
        ItemMobParam itemMobParam;
        SearchVideoDataProvider searchVideoDataProvider;
        ItemMobParam itemMobParam2;
        final String str2;
        ItemMobParam itemMobParam3;
        ItemMobParam itemMobParam4;
        Map<String, ? extends Object> map;
        ItemMobParam itemMobParam5;
        ItemMobParam itemMobParam6;
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        this.E = logExtra;
        HashMap map2 = new HashMap();
        Iterator<Map.Entry<String, Object>> it = logExtra.entrySet().iterator();
        while (true) {
            str = "";
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, Object> next = it.next();
            if (next.getValue() != null) {
                if (next.getValue() instanceof JavaOnlyMap) {
                    map2.put(next.getKey(), GsonProtectorUtils.toJson(GsonHolder.LIZIZ().getGson(), next.getValue()));
                } else {
                    map2.put(next.getKey(), String.valueOf(next.getValue()));
                    if (Intrinsics.areEqual("enter_from", next.getKey())) {
                        SearchVideoDataProvider searchVideoDataProvider2 = this.b;
                        if (searchVideoDataProvider2 != null && (itemMobParam6 = searchVideoDataProvider2.x) != null) {
                            String str3 = (String) map2.get("enter_from");
                            if (str3 != null) {
                                str = str3;
                            }
                            itemMobParam6.LJII = str;
                        }
                        map2.remove("enter_from");
                    }
                }
            }
        }
        if (SearchLynxVideoBtmEnableSettings.isOpen() && map2.keySet().contains("btm") && (str2 = (String) map2.get("btm")) != null) {
            SearchVideoDataProvider searchVideoDataProvider3 = this.b;
            if (searchVideoDataProvider3 != null && (itemMobParam5 = searchVideoDataProvider3.x) != null) {
                itemMobParam5.LJJLJLI = str2;
            }
            map2.remove("btm");
            SearchVideoDataProvider searchVideoDataProvider4 = this.b;
            if (searchVideoDataProvider4 == null || (itemMobParam4 = searchVideoDataProvider4.x) == null || (map = itemMobParam4.LJJLJ) == null || map.isEmpty()) {
                if (ViewCompat.isAttachedToWindow(this)) {
                    SearchVideoDataProvider dataProvider = getDataProvider();
                    if (dataProvider != null && (itemMobParam3 = dataProvider.x) != null) {
                        BtmSDK btmSDK = BtmSDK.INSTANCE;
                        PageFinder pageFinderVia = PageFinder.via((View) this);
                        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                        itemMobParam3.LJJLJ = btmSDK.createReportParams(str2, pageFinderVia);
                    }
                } else {
                    addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Xqg
                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewDetachedFromWindow(View view) {
                        }

                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewAttachedToWindow(View view) {
                            ItemMobParam itemMobParam7;
                            this.removeOnAttachStateChangeListener(this);
                            SearchVideoDataProvider dataProvider2 = this.getDataProvider();
                            if (dataProvider2 != null && (itemMobParam7 = dataProvider2.x) != null) {
                                BtmSDK btmSDK2 = BtmSDK.INSTANCE;
                                String str4 = str2;
                                PageFinder pageFinderVia2 = PageFinder.via((View) this);
                                Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
                                itemMobParam7.LJJLJ = btmSDK2.createReportParams(str4, pageFinderVia2);
                            }
                        }
                    });
                }
            }
        }
        if (map2.keySet().contains("request_id") && (searchVideoDataProvider = this.b) != null && (itemMobParam2 = searchVideoDataProvider.x) != null) {
            String str4 = (String) map2.get("request_id");
            if (str4 != null) {
                str = str4;
            }
            itemMobParam2.LJIILJJIL = str;
        }
        SearchVideoDataProvider searchVideoDataProvider5 = this.b;
        if (searchVideoDataProvider5 != null && (itemMobParam = searchVideoDataProvider5.x) != null) {
            itemMobParam.LJJIIJZLJL = map2;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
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
    public final void onPlayCompleted(String str, int i) {
        if (this.I) {
            EventBusWrapper.post(new C872010Y2q());
        }
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSeekEnd(String str, boolean z) {
        LJIILLIIL("seekend", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("success", Integer.valueOf(z ? 1 : 0))));
    }

    @Override // X.InterfaceC1219600hjX
    public final void sendEvent(String str, JSONObject params) {
        LynxView lynxView;
        Intrinsics.checkNotNullParameter(params, "params");
        LynxBaseUI lynxBaseUI = this.f;
        if (lynxBaseUI != null) {
            LynxContext lynxContext = lynxBaseUI.getLynxContext();
            if (lynxContext != null) {
                lynxView = lynxContext.getLynxView();
            } else {
                lynxView = null;
            }
            if (lynxView instanceof AnnieXLynxView) {
                ((AnnieXLynxView) lynxView).sendEvent("notification", params, true);
            } else {
                if (lynxView == null) {
                    return;
                }
                JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
                javaOnlyArray.pushMap(JsonConvertHelper.INSTANCE.jsonToReact(params));
                LynxViexExtKt.sendGlobalEventInternal(lynxView, "notification", javaOnlyArray);
            }
        }
    }

    public final void LJIILLIIL(String str, Map<String, Object> map) {
        String aid;
        if (LJIIJJI(str)) {
            if (!this.H.contains(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("notifyEventChange event:");
                sb.append(str);
                sb.append("; data:");
                sb.append(map);
                sb.append("  awesome：");
                Aweme mAweme = getMAweme();
                if (mAweme != null) {
                    aid = mAweme.getAid();
                } else {
                    aid = null;
                }
                sb.append(aid);
                StringBuilderCache.release(sb);
            }
            this.F = str;
            map.put("timestamp", Long.valueOf(System.currentTimeMillis()));
            Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2 = this.s;
            if (function2 != null) {
                function2.invoke(str, map);
            }
        }
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        String aid;
        String str2;
        Video video;
        String aid2;
        List<ImageUrlStruct> list;
        IPlayerManager iPlayerManager;
        VideoPerformanceEvent videoPerformanceEvent;
        int index;
        InterfaceC872170Y3g interfaceC872170Y3g;
        String aid3;
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(this.h);
        Integer numValueOf = null;
        if (c0yd0LIZIZ != null && (interfaceC872170Y3g = c0yd0LIZIZ.LJIJJLI) != null) {
            Aweme mAweme = getMAweme();
            if (mAweme != null) {
                aid3 = mAweme.getAid();
            } else {
                aid3 = null;
            }
            interfaceC872170Y3g.onRenderFirstFrame(aid3);
        }
        C868780Xvt videoPerformanceViewModel = getVideoPerformanceViewModel();
        if (videoPerformanceViewModel != null && (videoPerformanceEvent = videoPerformanceViewModel.a) != null) {
            videoPerformanceEvent.LJJI("video_type", "video_lynx");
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
        long jCurrentTimeMillis = System.currentTimeMillis();
        Aweme mAweme2 = getMAweme();
        if (mAweme2 != null) {
            aid = mAweme2.getAid();
        } else {
            aid = null;
        }
        String strValueOf = String.valueOf(jCurrentTimeMillis - C431801fN.LIZIZ(0, aid));
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("duration", strValueOf);
        C0YWY mPlayVideoHelper = getMPlayVideoHelper();
        if (mPlayVideoHelper != null && (iPlayerManager = mPlayVideoHelper.LJI) != null && iPlayerManager.isPrepared()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        pairArr[1] = TuplesKt.to("is_preload", str2);
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        if (C21629519e6.LJJJIL(getMAweme())) {
            mapHashMapOf.put("audio_play_duration", strValueOf);
            Aweme mAweme3 = getMAweme();
            if (mAweme3 != null && (list = mAweme3.images) != null) {
                numValueOf = Integer.valueOf(list.size());
            }
            mapHashMapOf.put("total_image_count", String.valueOf(numValueOf));
        } else {
            Aweme mAweme4 = getMAweme();
            if (mAweme4 != null && (video = mAweme4.getVideo()) != null) {
                numValueOf = Integer.valueOf(video.getDuration());
            }
            mapHashMapOf.put("video_duration", String.valueOf(numValueOf));
        }
        Aweme mAweme5 = getMAweme();
        if (mAweme5 == null || (aid2 = mAweme5.getAid()) == null) {
            aid2 = "";
        }
        C431801fN.LIZJ(aid2, SearchVideoPlayExperienceState.OUTER_SCROLL_PLAY_FIRST_FRAME, mapHashMapOf);
    }

    @Override // X.C0Y3F, X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
        C0Y3H.onPlayerInternalEvent(this, str, i, jSONObject);
    }

    @Override // X.C0YAW
    public final void LJIILIIL(int i, Map map, boolean z) {
        Boolean bool;
        IPlayerManager iPlayerManager;
        Long lValueOf;
        SearchVideoDataProvider searchVideoDataProvider = this.b;
        Object obj = null;
        if (searchVideoDataProvider != null && searchVideoDataProvider.r != null) {
            if (searchVideoDataProvider != null && (iPlayerManager = searchVideoDataProvider.r) != null && (lValueOf = Long.valueOf(iPlayerManager.getDuration())) != null) {
                long jLongValue = lValueOf.longValue();
                C0YWY mPlayVideoHelper = getMPlayVideoHelper();
                if (mPlayVideoHelper != null) {
                    mPlayVideoHelper.LJIIL((float) ((i * 100.0d) / jLongValue));
                }
                this.u = -1;
            }
            if (z) {
                if (map != null) {
                    obj = map.get("needRecordSeekDuration");
                }
                if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null && bool.booleanValue()) {
                    C405220Fnx.LJ(getMAweme());
                }
                LJIJJLI();
                return;
            }
            LJIJJ();
            return;
        }
        this.u = i;
        this.v = z;
        LJIJJLI();
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(String str, long j, long j2) {
        long currentPosition;
        InterfaceC872170Y3g interfaceC872170Y3g;
        IPlayerManager iPlayerManager;
        InterfaceC872360Y3z interfaceC872360Y3z;
        int iIntValue;
        SearchUserGuide userGuide;
        ItemMobParam itemMobParam;
        Integer num;
        User author;
        PaidCover paidCover;
        C870990XzS c870990XzS;
        C0Y9R c0y9r = this.U;
        String nickname = null;
        if ((c0y9r instanceof PaidCover) && (paidCover = (PaidCover) c0y9r) != null && (c870990XzS = paidCover.LJIJ) != null) {
            c870990XzS.LJ(j, new ALambdaS905S0100000_21(this, 260));
        }
        if (SearchPaymentSegmentDistribute.LIZIZ()) {
            C778560UZf c778560UZf = C778560UZf.LIZIZ;
            if (c778560UZf.LIZIZ(getMAweme(), new ALambdaS905S0100000_21(this, 261))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("verifyPaidVideo name:");
                Aweme mAweme = getMAweme();
                if (mAweme != null && (author = mAweme.getAuthor()) != null) {
                    nickname = author.getNickname();
                }
                sb.append(nickname);
                sb.append(" position:");
                sb.append(j);
                StringBuilderCache.release(sb);
                c778560UZf.LIZ(getMAweme(), j);
            }
        }
        if (LJJII()) {
            SearchUserGuide userGuide2 = getUserGuide();
            if (userGuide2 != null && (num = userGuide2.respSecond) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            if (j >= iIntValue * 1000 && (userGuide = getUserGuide()) != null && LJJII()) {
                this.K = true;
                SearchClickVideoGuide mClickVideoGuide = getMClickVideoGuide();
                if (mClickVideoGuide != null) {
                    mClickVideoGuide.b = new C864610XpA<>(userGuide.showRespGuide);
                }
                SearchClickVideoGuide mClickVideoGuide2 = getMClickVideoGuide();
                if (mClickVideoGuide2 != null) {
                    Aweme mAweme2 = getMAweme();
                    SearchVideoDataProvider searchVideoDataProvider = this.b;
                    if (searchVideoDataProvider == null || (itemMobParam = searchVideoDataProvider.x) == null) {
                        ItemMobParam.LJLIL.getClass();
                        itemMobParam = new ItemMobParam();
                    }
                    mClickVideoGuide2.k = new C862640Xlz(mAweme2, itemMobParam);
                }
                SearchClickVideoGuide mClickVideoGuide3 = getMClickVideoGuide();
                if (mClickVideoGuide3 != null) {
                    C862320XlT.LIZ(mClickVideoGuide3);
                }
            }
        }
        if (this.I && j / 1000 >= C871990Y2o.LIZ.getWatchedMonitorDuration()) {
            this.I = false;
            EventBusWrapper.post(new C872010Y2q());
        }
        Aweme mAweme3 = getMAweme();
        if (mAweme3 != null && (interfaceC872360Y3z = this.G) != null) {
            interfaceC872360Y3z.LIZ(j, mAweme3);
        }
        C867980Xub c867980Xub = this.V;
        SearchVideoDataProvider searchVideoDataProvider2 = this.b;
        if (searchVideoDataProvider2 != null && (iPlayerManager = searchVideoDataProvider2.r) != null) {
            currentPosition = iPlayerManager.getCurrentPosition();
        } else {
            currentPosition = -1;
        }
        c867980Xub.LIZJ(currentPosition, new ALambdaS905S0100000_21(this, 262));
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(this.h);
        if (c0yd0LIZIZ != null && (interfaceC872170Y3g = c0yd0LIZIZ.LJIJJLI) != null) {
            interfaceC872170Y3g.LIZIZ(str);
        }
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
        onSurfaceAvailable(i, i2);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }
}
