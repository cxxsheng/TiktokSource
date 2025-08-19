package com.ss.android.ugc.aweme.feed.viewholder;

import X.C01DP;
import X.C04PE;
import X.C063V;
import X.C063W;
import X.C0ZUB;
import X.C0ZUC;
import X.C0ZVG;
import X.C1232430i4E;
import X.C1289590jYQ;
import X.C1318760kJT;
import X.C1627510sLS;
import X.C1653130t0m;
import X.C1655810t56;
import X.C1672530tW4;
import X.C1690660tzJ;
import X.C1EWD;
import X.C20210913vs;
import X.C2023907pa;
import X.C20458914um;
import X.C2081007yn;
import X.C21629419e5;
import X.C2399611Ipw;
import X.C776400UQx;
import X.C912920Zkt;
import X.C916330ZqO;
import X.C920120ZwV;
import X.C921740Zz7;
import X.C922000ZzX;
import X.C924810a44;
import X.C925860a5l;
import X.C925870a5m;
import X.C925900a5p;
import X.C926970a7Y;
import X.C927100a7l;
import X.C927580a8X;
import X.C927600a8Z;
import X.C927620a8b;
import X.C927640a8d;
import X.C927780a8r;
import X.C927800a8t;
import X.C928110a9O;
import X.InterfaceC1067450dm8;
import X.InterfaceC1162204Zt;
import X.InterfaceC1616790s4A;
import X.InterfaceC1653220t0v;
import X.InterfaceC1654930t3g;
import X.InterfaceC1668730tPw;
import X.InterfaceC1690540tz7;
import X.InterfaceC1968007gZ;
import X.InterfaceC1970007gt;
import X.InterfaceC19890912lM;
import X.InterfaceC2195308c8;
import X.InterfaceC2238708j8;
import X.InterfaceC919400ZvL;
import X.InterfaceC925600a5L;
import X.InterfaceC925910a5q;
import X.InterfaceC927010a7c;
import X.InterfaceC927630a8c;
import X.InterfaceC927730a8m;
import X.InterfaceC927760a8p;
import X.RunnableC920140ZwX;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.os.Message;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.collection.RenamedLruCache;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.livesdk.init.LiveInitUnitKey;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdkapi.depend.log.LiveFeedMainMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.bytedance.android.livesdkapi.depend.model.live.vs.MultiTab;
import com.bytedance.android.livesdkapi.init.LiveInitAssistant;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.IPreviewPerformanceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.ICrashCallback;
import com.bytedance.crash.Npth;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.ies.uikit.util.IESUIUtils;
import com.bytedance.livesdk.experiment.LivePreviewSurfaceViewFirstFrameCacheOpt;
import com.bytedance.livesdk.impl.liveentrance.liveminimize.LiveMinimizeService;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.livesdk.preview.event.VHEvent;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedLiveServiceImpl;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.IAdDetailFeedLiveService;
import com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.experiments.LiveCallbackMemLeakAB;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewFluencyOpt;
import com.ss.android.ugc.aweme.feed.experiments.ResumePlayMixAudioFix;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.monitor.LivePreviewTraceData;
import com.ss.android.ugc.aweme.feed.performance.FeedNoStreamMonitor;
import com.ss.android.ugc.aweme.feed.performance.FeedStreamSegmentTrace;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.feed.widget.PreviewReplaceViewModel;
import com.ss.android.ugc.aweme.follow.service.FollowFeedServiceImpl;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.live.IAdSupportService;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.init.LiveHostInitExecutor;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.live.utils.LiveScreenUtils;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.preload.Schedulers;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.aweme.service.IFollowFeedService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.pendant.IPendantFactory;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class BaseCommonLiveViewHolder implements IFeedViewHolder, IFeedPlayerView, InterfaceC1654930t3g, InterfaceC1690540tz7, ViewModelStoreOwner, InterfaceC919400ZvL, InterfaceC927010a7c, InterfaceC927760a8p {
    public final View a;
    public final Fragment b;
    public final InterfaceC2238708j8<C21629419e5> c;
    public String d;
    public final Context e;
    public final C925900a5p f;
    public Aweme g;
    public boolean h;
    public final Disposable i;
    public final C920120ZwV j;
    public final InterfaceC1968007gZ k;
    public InterfaceC925910a5q l;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList<InterfaceC927630a8c> f10120m;
    public final C1318760kJT n;
    public final WidgetManager o;
    public FeedStreamSegmentTrace p;
    public Disposable q;
    public final C927600a8Z r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10121t;

    public void LJIILLIIL(Function1<? super Class<? extends C1627510sLS>, Unit> registerFun) {
        Intrinsics.checkNotNullParameter(registerFun, "registerFun");
    }

    public void LJIIZILJ(Function3<? super FrameLayout, ? super Map<LayerIndex, Integer>, ? super LayerDescriptorList, Unit> registerAction) {
        Intrinsics.checkNotNullParameter(registerAction, "registerAction");
    }

    public void LJIJI(Function1<? super Class<? extends VHWidget>, Unit> registerFun) {
        Intrinsics.checkNotNullParameter(registerFun, "registerFun");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void bindStoryList(Aweme aweme, int i) {
        IFeedViewHolder.CC.$default$bindStoryList(this, aweme, i);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ boolean blockCommonCleanModeEvent(boolean z) {
        return IFeedViewHolder.CC.$default$blockCommonCleanModeEvent(this, z);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ boolean canShowShareIcon(Aweme aweme) {
        return IFeedViewHolder.CC.$default$canShowShareIcon(this, aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ boolean enableVideoPlay() {
        return IFeedViewHolder.CC.$default$enableVideoPlay(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void enterDislikeMode(boolean z, int i) {
        enterDislikeMode(z);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getAwemeType() {
        return 101;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final boolean getCleanMode() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ String getCollectionType() {
        return IFeedViewHolder.CC.$default$getCollectionType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final InterfaceC1668730tPw getCommerceDelegate() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final int getContentType() {
        return 2;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ IFeedViewHolder getCurrentViewHolder() {
        return IFeedViewHolder.CC.$default$getCurrentViewHolder(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ InterfaceC1970007gt getDelegateP(Class cls) {
        return IFeedViewHolder.CC.$default$getDelegateP(this, cls);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ C1655810t56 getFeedFamiliarVM() {
        return IFeedViewHolder.CC.$default$getFeedFamiliarVM(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final IFeedPlayerView getFeedPlayerView() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ IFeedSlidesPhotosVM getFeedSlidesPhotosVM() {
        return IFeedViewHolder.CC.$default$getFeedSlidesPhotosVM(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final InterfaceC2195308c8 getFeedUGView() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ FeedItemFragmentVM getFeedVM() {
        return IFeedViewHolder.CC.$default$getFeedVM(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ Aweme getFromAweme() {
        return IFeedViewHolder.CC.$default$getFromAweme(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final /* synthetic */ InterfaceC19890912lM getInfoHudViewHolder() {
        return IFeedPlayerView.CC.$default$getInfoHudViewHolder(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ String getOriginRequestId() {
        return IFeedViewHolder.CC.$default$getOriginRequestId(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ Aweme getOriginalAweme() {
        return getAweme();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ C1653130t0m getPreparePlayConfig() {
        return IFeedViewHolder.CC.$default$getPreparePlayConfig(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final Surface getSurface() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ InterfaceC1067450dm8 getTrackNode() {
        return IFeedViewHolder.CC.$default$getTrackNode(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ VideoItemParams getVideoItemParams() {
        return IFeedViewHolder.CC.$default$getVideoItemParams(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final InterfaceC1653220t0v getVideoPlayerView() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final View getVideoView() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final /* synthetic */ Integer getVideoViewBackGroundColor() {
        return IFeedPlayerView.CC.$default$getVideoViewBackGroundColor(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ IFeedViewHolder getViewHolderByAwemeId(String str) {
        return IFeedViewHolder.CC.$default$getViewHolderByAwemeId(this, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getViewHolderType() {
        return 2;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ Aweme getWrappedOriginalAweme() {
        return getOriginalAweme();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
        return OnUIPlayListener.CC.$default$getWrapperedListener(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void handleDoubleClick(Aweme aweme) {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void handlePageResume() {
        IFeedViewHolder.CC.$default$handlePageResume(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ String hashOfVideoView() {
        return IFeedViewHolder.CC.$default$hashOfVideoView(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final /* synthetic */ Boolean isCopyRightLongVideoAndNeedShowBackground(Aweme aweme) {
        return Boolean.FALSE;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ boolean isIMScene() {
        return IFeedViewHolder.CC.$default$isIMScene(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ boolean isInDislikeMode() {
        return IFeedViewHolder.CC.$default$isInDislikeMode(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final boolean isTextureAvailable() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final void makeTexturePaused(boolean z) {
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

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBuffering(boolean z) {
        IFeedPlayerView.CC.$default$onBuffering(this, z);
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
        IFeedPlayerView.CC.$default$onDecoderBuffering(this, z);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void onExitGuestMode() {
        IFeedViewHolder.CC.$default$onExitGuestMode(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final /* synthetic */ void onFeedResumePlay() {
        IFeedPlayerView.CC.$default$onFeedResumePlay(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
        OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void onImTopShareClick() {
        IFeedViewHolder.CC.$default$onImTopShareClick(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onInstantiateItem() {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
        OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
        OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onPageScrolled() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void onPanelHandlePageResume() {
        IFeedViewHolder.CC.$default$onPanelHandlePageResume(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onPause() {
        this.h = false;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPausePlay(String str) {
        IFeedPlayerView.CC.$default$onPausePlay(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompleted(String str) {
        IFeedPlayerView.CC.$default$onPlayCompleted(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompleted(String str, int i) {
        OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
        IFeedPlayerView.CC.$default$onPlayCompletedFirstTime(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
        IFeedPlayerView.CC.$default$onPlayFailed(this, mediaError);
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

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayProgressChange(float f) {
        IFeedPlayerView.CC.$default$onPlayProgressChange(this, f);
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

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPreRenderSessionMissed(String str) {
        OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void onPreScrolled() {
        IFeedViewHolder.CC.$default$onPreScrolled(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPreparePlay(String str) {
        IFeedPlayerView.CC.$default$onPreparePlay(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onProgressBarStateChanged(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        IFeedPlayerView.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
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

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onResume() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onResumePlay(String str) {
        IFeedPlayerView.CC.$default$onResumePlay(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void onResumePlayInContinue(String str) {
        IFeedViewHolder.CC.$default$onResumePlayInContinue(this, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
        IFeedPlayerView.CC.$default$onRetryOnError(this, mediaError);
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

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void onStart() {
        IFeedViewHolder.CC.$default$onStart(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void onStop() {
        IFeedViewHolder.CC.$default$onStop(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void onStoryAwemeExchangeEvent(C2081007yn c2081007yn) {
        IFeedViewHolder.CC.$default$onStoryAwemeExchangeEvent(this, c2081007yn);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void onUserLeaveHint() {
        IFeedViewHolder.CC.$default$onUserLeaveHint(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
        OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void onViewHolderDataChanged() {
        IFeedViewHolder.CC.$default$onViewHolderDataChanged(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void onViewHolderStartToSettle(int i) {
        IFeedViewHolder.CC.$default$onViewHolderStartToSettle(i, this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void postEvent(Object obj) {
        IFeedViewHolder.CC.$default$postEvent(this, obj);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void privateFeedSuccess(C1672530tW4 c1672530tW4) {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void setIsPageChangeDown(boolean z) {
        IFeedViewHolder.CC.$default$setIsPageChangeDown(this, z);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final /* synthetic */ void setResumePlay(boolean z) {
        IFeedPlayerView.CC.$default$setResumePlay(this, true);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void shareComplete(ShareCompleteEvent shareCompleteEvent) {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ boolean stopSamplePlayProgressWhenPlayCompleted() {
        return IFeedViewHolder.CC.$default$stopSamplePlayProgressWhenPlayCompleted(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void updateStatisticInfo(Map map, int i) {
        IFeedViewHolder.CC.$default$updateStatisticInfo(this, map, i);
    }

    @Override // X.InterfaceC919400ZvL
    public final String LJFF() {
        return this.s;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Aweme getAweme() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Context getContext() {
        return this.e;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final View getRecommendLiveRootView() {
        return this.a;
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public final ViewModelStore getViewModelStore() {
        return new ViewModelStore();
    }

    @Override // X.InterfaceC919400ZvL
    public final int LIZJ() {
        Integer num;
        C920120ZwV c920120ZwV = this.j;
        if (c920120ZwV != null && (num = c920120ZwV.n) != null) {
            return num.intValue();
        }
        return -1;
    }

    @Override // X.InterfaceC927010a7c
    public final void LJI() {
        onHolderPause(2);
        LJIILLIIL(1);
    }

    public final C916330ZqO LJIIJ() {
        return (C916330ZqO) this.f.LJI.LIZ(C916330ZqO.class);
    }

    public void LJIILIIL() {
        EventBusWrapper.post(new C1232430i4E(this.g));
    }

    public static boolean LJII() {
        Lazy lazy = ServiceCache.LIZ;
        InterfaceC925600a5L interfaceC925600a5L = (InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class);
        if (interfaceC925600a5L != null) {
            return ((Boolean) interfaceC925600a5L.getLiveSettingValue("live_no_stream_auto_fix_play_enable", Boolean.FALSE)).booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC919400ZvL
    public final void LIZ() {
        if (LJII() && !this.h) {
            C927620a8b.LIZ().LIZJ();
            resumeFeedPlay(null);
            C1EWD.LIZJ(4, "FeedNoStreamAutoFix", "onTryPlay");
        }
    }

    @Override // X.InterfaceC927010a7c
    public final void LIZIZ() {
        if (LJII() && !this.h) {
            onHolderResume(2);
            LJIJ(1);
            resumeFeedPlay(null);
        }
    }

    @Override // X.InterfaceC919400ZvL
    public final boolean LJ() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
        C920120ZwV c920120ZwV = this.j;
        if (c920120ZwV != null && (interfaceC1162204ZtQl1 = c920120ZwV.ql1()) != null) {
            return interfaceC1162204ZtQl1.getValue().booleanValue();
        }
        return true;
    }

    public boolean LJIIL() {
        C920120ZwV c920120ZwV;
        boolean z = C926970a7Y.LIZ;
        VHPreviewContext vHPreviewContext = this.f.LJIIZILJ;
        if (vHPreviewContext instanceof C920120ZwV) {
            c920120ZwV = (C920120ZwV) vHPreviewContext;
        } else {
            c920120ZwV = null;
        }
        if (C926970a7Y.LIZ(c920120ZwV) && this.f.LJIIZILJ.N) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final View getLivePlayerView() {
        C0ZVG c0zvg = (C0ZVG) this.f.LJI.LIZ(C0ZVG.class);
        if (c0zvg != null) {
            return c0zvg.b;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void tryStopAnimationWhenScrollStart() {
        IFeedViewHolder.CC.$default$tryStopAnimationWhenScrollStart(this);
        C20210913vs.LIZIZ(1500L);
        this.f.LJIIZILJ.getVhEvent().LIZ(C924810a44.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onPageSelected() {
        LJIJJ("onPageSelected");
        String strLIZIZ = FunctoolsKt.LIZIZ(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageSelected_exc room(");
        sb.append(this.d);
        sb.append(')');
        C1EWD.LIZJ(4, strLIZIZ, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onRecycle() {
        if (ViewLeakFixV3.LIZ()) {
            FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
            String strLIZIZ = FunctoolsKt.LIZIZ(this);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRecycle live: ");
            sb.append(hashCode());
            feedCommonLogger.i(strLIZIZ, StringBuilderCache.release(sb));
            onDestroyView();
            LJIILJJIL();
            C927780a8r.LIZ(this.o, this.b);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void releasePlayer() {
        Long lValueOf;
        IRoom liveRoom;
        LJIJJLI("releasePlayer", false);
        this.h = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("releasePlayer ");
        Aweme aweme = this.g;
        if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null) {
            lValueOf = Long.valueOf(liveRoom.getId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        C1EWD.LIZJ(4, "preview_continuous_live", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1654930t3g
    public final void doAdaptation() {
        C928110a9O c928110a9OLLLLII;
        if (!C2399611Ipw.LIZ.LJIIIIZZ() ? !((c928110a9OLLLLII = LiveOuterService.LLLLLLIL().LLLLII()) == null || !c928110a9OLLLLII.LIZIZ()) : LiveScreenUtils.LIZ()) {
            ScreenUtils.initScreenSize(this.e);
        }
        this.f.LJIIZILJ.il1().LIZ(Unit.INSTANCE);
        Iterator<InterfaceC927630a8c> it = this.f10120m.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onDestroyView() {
        LJIILJJIL("onDestroyView", null);
        this.l = null;
        LJIILJJIL();
        this.h = false;
        if (Intrinsics.areEqual(this.k, C927620a8b.LIZ().LIZ)) {
            C927620a8b.LIZ().LIZIZ(null);
        }
        Disposable disposable = this.i;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b.getLifecycle().removeObserver(this.r);
        ArrayList<InterfaceC927630a8c> arrayList = this.f10120m;
        if (arrayList != null) {
            Iterator<InterfaceC927630a8c> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().onDestroy();
            }
        }
    }

    @Override // X.InterfaceC1690540tz7
    public final void onPageLiveSelected() {
        String aid;
        this.f.LJIIZILJ.T = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeID  ");
        Aweme aweme = this.g;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append("    服务端时间 : ");
        sb.append(NetworkUtils.getServerTime());
        sb.append("    设置mStartShowTime + onPageLiveSelected()   ");
        sb.append(this.f.LJIIZILJ.T);
        C1EWD.LIZJ(4, "LivePreviewCommonMobWidgetDuration", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void unBind() {
        LJIILJJIL("onUnBind", null);
        LJJIIZI();
        this.h = false;
        this.f.LJIIZILJ.o = null;
        Disposable disposable = this.q;
        if (disposable != null) {
            disposable.dispose();
        }
        LJIJJLI("unBind", false);
        this.p = null;
        String strLIZIZ = FunctoolsKt.LIZIZ(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unBind_exc room(");
        sb.append(this.d);
        sb.append(')');
        C1EWD.LIZJ(4, strLIZIZ, StringBuilderCache.release(sb));
        Iterator<C063W> it = C063V.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ();
        }
        ArrayList<InterfaceC927630a8c> arrayList = this.f10120m;
        if (arrayList != null) {
            Iterator<InterfaceC927630a8c> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                it2.next().unBind();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0080, code lost:
    
        if ((java.lang.System.currentTimeMillis() - r8.getSecond().longValue()) < com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay.DEFAULT) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean LJIIJJI() {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.viewholder.BaseCommonLiveViewHolder.LJIIJJI():boolean");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderUnSelected() {
        C920120ZwV c920120ZwV;
        FeedNoStreamMonitor feedNoStreamMonitor;
        Aweme aweme;
        PreviewReplaceViewModel previewReplaceViewModelLIZ = PreviewReplaceViewModel.Companion.LIZ(this.f.LJIIZILJ);
        if (previewReplaceViewModelLIZ != null && (aweme = this.g) != null) {
            C2023907pa c2023907pa = (C2023907pa) ((Map) previewReplaceViewModelLIZ.d.getValue()).get(Integer.valueOf(System.identityHashCode(aweme)));
            if (c2023907pa != null) {
                c2023907pa.LIZ = false;
            }
        }
        boolean z = this instanceof DetailPreviewLiveViewHolder;
        if (!z) {
            C1289590jYQ.LIZIZ();
        }
        LJIILJJIL("onVHUnSelected", null);
        if (!z && (c920120ZwV = this.j) != null && (feedNoStreamMonitor = c920120ZwV.P1) != null) {
            feedNoStreamMonitor.LIZLLL(1);
        }
        if (((Boolean) ResumePlayMixAudioFix.LIZ.getValue()).booleanValue()) {
            LJIJJLI("unSelected", false);
        }
        C920120ZwV c920120ZwV2 = this.j;
        if (c920120ZwV2 != null) {
            c920120ZwV2.c = false;
        }
        C916330ZqO c916330ZqOLJIIJ = LJIIJ();
        if (c916330ZqOLJIIJ != null) {
            c916330ZqOLJIIJ.d = 100;
            c916330ZqOLJIIJ.b.setValue(new C0ZUC(100));
        }
        LJIL();
        C927800a8t.b.LIZ(LiveMinimizeService.class);
        this.f.LJIIZILJ.n = null;
        this.h = false;
        this.l = null;
        Disposable disposable = this.q;
        if (disposable != null) {
            disposable.dispose();
        }
        this.s = "draw";
        this.f.LJIIZILJ.f7902J = "draw";
        String strLIZIZ = FunctoolsKt.LIZIZ(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewHolderUnSelect_exc room(");
        sb.append(this.d);
        sb.append(')');
        C1EWD.LIZJ(4, strLIZIZ, StringBuilderCache.release(sb));
        C920120ZwV c920120ZwV3 = this.j;
        if (c920120ZwV3 != null) {
            c920120ZwV3.k = "slide";
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void setCurrentFrontierState(Long l) {
        this.f.LJIIZILJ.K = l;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void setLastConnectionTime(Long l) {
        this.f.LJIIZILJ.L = l;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void setLastDisconnectionTime(Long l) {
        this.f.LJIIZILJ.M = l;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void setEnterMethodValue(String enterMethodValue) {
        Intrinsics.checkNotNullParameter(enterMethodValue, "enterMethodValue");
        C920120ZwV c920120ZwV = this.j;
        if (c920120ZwV != null) {
            c920120ZwV.k = enterMethodValue;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void enterDislikeMode(boolean z) {
        InterfaceC1616790s4A<C776400UQx> interfaceC1616790s4AUl1;
        C920120ZwV c920120ZwV = this.j;
        if (c920120ZwV != null && (interfaceC1616790s4AUl1 = c920120ZwV.ul1()) != null) {
            interfaceC1616790s4AUl1.LIZ(new C776400UQx(z, 200L));
        }
    }

    @Override // X.InterfaceC2236208ij
    public final <T extends QViewModel> T getVM(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return (T) ViewModelProviders.of(this.b).get(modelClass);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void openCleanMode(boolean z) {
        InterfaceC1616790s4A<C776400UQx> interfaceC1616790s4AUl1;
        C920120ZwV c920120ZwV = this.j;
        if (c920120ZwV != null && (interfaceC1616790s4AUl1 = c920120ZwV.ul1()) != null) {
            interfaceC1616790s4AUl1.LIZ(new C776400UQx(z, 200L));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void scrollStateForNextViewHolder(int i) {
        IFeedViewHolder.CC.$default$scrollStateForNextViewHolder(i, this);
        this.f.LJIIZILJ.getVhEvent().LIZ(new C925860a5l(i));
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void scrollStateForPreviousViewHolder(int i) {
        IFeedViewHolder.CC.$default$scrollStateForPreviousViewHolder(i, this);
        this.f.LJIIZILJ.getVhEvent().LIZ(new C925870a5m(i));
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void tryStartAnimationWhenScrolledIdle(int i) {
        IFeedViewHolder.CC.$default$tryStartAnimationWhenScrolledIdle(i, this);
        this.f.LJIIZILJ.getVhEvent().LIZ(new VHEvent() { // from class: X.0a5n
        });
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        if (LJIIL()) {
            return;
        }
        IFeedViewHolder.CC.$default$handlePauseP(this, c1690660tzJ);
        if (c1690660tzJ == null) {
            return;
        }
        C916330ZqO c916330ZqOLJIIJ = LJIIJ();
        if (c916330ZqOLJIIJ != null) {
            int i = c1690660tzJ.LIZ;
            c916330ZqOLJIIJ.d = i;
            c916330ZqOLJIIJ.b.setValue(new C0ZUC(i));
        }
        int i2 = c1690660tzJ.LIZ;
        if (i2 != -1 && i2 != 1) {
            this.f.LJIIZILJ.f7900m = false;
        }
        LJIILLIIL(i2);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        if (LJIIL()) {
            return;
        }
        IFeedViewHolder.CC.$default$handleResumeP(this, c1690660tzJ);
        if (c1690660tzJ == null) {
            return;
        }
        C916330ZqO c916330ZqOLJIIJ = LJIIJ();
        if (c916330ZqOLJIIJ != null) {
            int i = c1690660tzJ.LIZ;
            c916330ZqOLJIIJ.c = i;
            c916330ZqOLJIIJ.d = 0;
            c916330ZqOLJIIJ.b.setValue(new C0ZUB(i));
        }
        int i2 = c1690660tzJ.LIZ;
        if (i2 != -1 && i2 != 1) {
            this.f.LJIIZILJ.f7900m = true;
        }
        LJIJ(i2);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onHolderResume(int i) {
        if (LJIIL()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mode=");
        sb.append(i);
        LJIILJJIL("onHolderResume", StringBuilderCache.release(sb));
        LJIIZILJ(i);
        if (this.f.LJIIZILJ.l && !LJIIL()) {
            this.f.LJIIZILJ.l = false;
            EventBusWrapper.post(new C922000ZzX(true));
        }
    }

    @Override // X.InterfaceC1690540tz7
    public final void showLiveSkyLightTopContainer(boolean z) {
        String str;
        IFollowFeedService iFollowFeedServiceLJ = FollowFeedServiceImpl.LJ();
        if (iFollowFeedServiceLJ != null && iFollowFeedServiceLJ.LJJIJIIJIL()) {
            C920120ZwV c920120ZwV = this.j;
            ColorDrawable colorDrawable = null;
            if (c920120ZwV != null) {
                str = c920120ZwV.j;
            } else {
                str = null;
            }
            if ("homepage_follow".equalsIgnoreCase(str)) {
                ColorDrawable colorDrawable2 = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.e, R.color.ConstBGInverse));
                View view = this.a;
                if (z) {
                    colorDrawable = colorDrawable2;
                }
                IESUIUtils.setViewBackground(view, colorDrawable);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onHolderPause(int i) {
        String str;
        C920120ZwV c920120ZwV;
        C0ZVG c0zvg;
        InterfaceC927730a8m interfaceC927730a8m;
        C920120ZwV c920120ZwV2;
        TransmitHandler transmitHandler;
        C920120ZwV c920120ZwV3;
        FeedNoStreamMonitor feedNoStreamMonitor;
        if (LJIIL()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mode=");
        sb.append(i);
        LJIILJJIL("onHolderPause", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("holderPause(");
        sb2.append(i);
        sb2.append(')');
        LJIJJLI(StringBuilderCache.release(sb2), true);
        LJIILL(i);
        this.h = false;
        if (!(this instanceof DetailPreviewLiveViewHolder) && (c920120ZwV3 = this.j) != null && (feedNoStreamMonitor = c920120ZwV3.P1) != null) {
            feedNoStreamMonitor.LIZLLL(3);
        }
        View view = this.a;
        Runnable runnable = new Runnable() { // from class: X.0a8Y
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IAdSupportService iAdSupportServiceLJIJ = LiveAdSupportService.LJIJ();
                if (iAdSupportServiceLJIJ != null) {
                    this.a.hashCode();
                    iAdSupportServiceLJIJ.LJ(this.a.g);
                }
            }
        };
        if (!ViewUtils.LJII(view) && (c920120ZwV2 = this.j) != null && (transmitHandler = c920120ZwV2.f7904X) != null) {
            transmitHandler.postDelayed(new RunnableC920140ZwX(this, runnable, view), 200L);
        }
        VHPreviewContext vHPreviewContext = this.f.LJIIZILJ;
        if (vHPreviewContext.l) {
            str = "inner_back";
        } else {
            str = "switch_page";
        }
        this.s = str;
        vHPreviewContext.f7902J = str;
        if (LivePreviewSurfaceViewFirstFrameCacheOpt.LIZ() && (c920120ZwV = this.j) != null && !c920120ZwV.l && (c0zvg = (C0ZVG) this.f.LJI.LIZ(C0ZVG.class)) != null && (interfaceC927730a8m = c0zvg.d) != null) {
            interfaceC927730a8m.xg("handlePauseP_vh");
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderSelected(int i) {
        String aid;
        Integer num;
        String str;
        LivePlayerView livePlayerView;
        ILivePlayerClient client;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> playing;
        Boolean value;
        FeedNoStreamMonitor feedNoStreamMonitor;
        String str2;
        Aweme aweme;
        IRoom liveRoom;
        Aweme aweme2;
        PreviewReplaceViewModel previewReplaceViewModelLIZ = PreviewReplaceViewModel.Companion.LIZ(this.f.LJIIZILJ);
        boolean zBooleanValue = false;
        if (previewReplaceViewModelLIZ != null && (aweme2 = this.g) != null) {
            C2023907pa c2023907pa = (C2023907pa) ((Map) previewReplaceViewModelLIZ.d.getValue()).get(Integer.valueOf(System.identityHashCode(aweme2)));
            if (c2023907pa != null) {
                c2023907pa.LIZ = false;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("position=");
        sb.append(i);
        LJIILJJIL("onVHSelected", StringBuilderCache.release(sb));
        C920120ZwV c920120ZwV = this.j;
        if (c920120ZwV != null) {
            c920120ZwV.c = true;
        }
        this.f.LJIIZILJ.n = Integer.valueOf(i);
        this.f.LJIIZILJ.T = System.currentTimeMillis();
        this.f.LJIIZILJ.l = false;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("AwemeID  ");
        Aweme aweme3 = this.g;
        LivePlayerView livePlayerView2 = null;
        if (aweme3 != null) {
            aid = aweme3.getAid();
        } else {
            aid = null;
        }
        sb2.append(aid);
        sb2.append("    服务端时间 : ");
        sb2.append(NetworkUtils.getServerTime());
        sb2.append("    设置mStartShowTime + onViewHolderSelected    ");
        sb2.append(this.f.LJIIZILJ.T);
        C1EWD.LIZJ(4, "LivePreviewCommonMobWidgetDuration", StringBuilderCache.release(sb2));
        C916330ZqO c916330ZqOLJIIJ = LJIIJ();
        if (c916330ZqOLJIIJ != null) {
            c916330ZqOLJIIJ.c = 100;
            c916330ZqOLJIIJ.d = 0;
            c916330ZqOLJIIJ.b.setValue(new C0ZUB(100));
        }
        LJIJJLI();
        LJIILIIL();
        if (C927800a8t.b.LIZ(LiveMinimizeService.class) != null && (aweme = this.g) != null && (liveRoom = aweme.getLiveRoom()) != null) {
            liveRoom.getId();
        }
        if (!(this instanceof DetailPreviewLiveViewHolder) && this.b.isResumed()) {
            C920120ZwV c920120ZwV2 = this.j;
            if (c920120ZwV2 != null && (feedNoStreamMonitor = c920120ZwV2.P1) != null) {
                Aweme aweme4 = this.g;
                C0ZVG c0zvg = (C0ZVG) this.f.LJI.LIZ(C0ZVG.class);
                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.geb);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.v_w_res_0x7f0a921a);
                Aweme aweme5 = this.g;
                C920120ZwV c920120ZwV3 = this.j;
                if (c920120ZwV3 != null) {
                    str2 = c920120ZwV3.j;
                } else {
                    str2 = null;
                }
                feedNoStreamMonitor.LIZJ(aweme4, c0zvg, viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, CommonAdDataBaseUtils.LJJIII(aweme5, str2), Integer.valueOf(i), this.b);
            }
            C0ZVG c0zvg2 = (C0ZVG) this.f.LJI.LIZ(C0ZVG.class);
            if (c0zvg2 != null && (livePlayerView = c0zvg2.b) != null && (client = livePlayerView.getClient()) != null && (eventHub = client.getEventHub()) != null && (playing = eventHub.getPlaying()) != null && (value = playing.getValue()) != null) {
                zBooleanValue = value.booleanValue();
            }
            FeedStreamSegmentTrace feedStreamSegmentTrace = this.p;
            if (feedStreamSegmentTrace != null) {
                C920120ZwV c920120ZwV4 = this.j;
                if (c920120ZwV4 != null) {
                    num = c920120ZwV4.n;
                } else {
                    num = null;
                }
                Aweme aweme6 = this.g;
                if (c920120ZwV4 != null) {
                    str = c920120ZwV4.j;
                } else {
                    str = null;
                }
                String strLJJIII = CommonAdDataBaseUtils.LJJIII(aweme6, str);
                C0ZVG c0zvg3 = (C0ZVG) this.f.LJI.LIZ(C0ZVG.class);
                if (c0zvg3 != null) {
                    livePlayerView2 = c0zvg3.b;
                }
                FeedStreamSegmentTrace.LIZLLL(feedStreamSegmentTrace, zBooleanValue, num, strLJJIII, livePlayerView2);
            }
        }
        String strLIZIZ = FunctoolsKt.LIZIZ(this);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("onViewHolderSelect_exc room(");
        sb3.append(this.d);
        sb3.append(')');
        C1EWD.LIZJ(4, strLIZIZ, StringBuilderCache.release(sb3));
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final void resumeFeedPlay(Aweme aweme) {
        C920120ZwV c920120ZwV;
        Integer num;
        String str;
        LivePlayerView livePlayerView;
        LivePlayerView livePlayerView2;
        ILivePlayerClient client;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> playing;
        Boolean value;
        String str2;
        Room roomLIZ;
        if (LJIIL()) {
            return;
        }
        String aid = null;
        LJIILJJIL("resumeFeedPlay", null);
        boolean zBooleanValue = false;
        if (aweme != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme)) != null) {
            Lazy lazy = ServiceCache.LIZ;
            IPreviewPerformanceManager iPreviewPerformanceManager = (IPreviewPerformanceManager) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IPreviewPerformanceManager.class);
            if (iPreviewPerformanceManager != null) {
                iPreviewPerformanceManager.setRoomData(roomLIZ);
            }
        }
        if (this.h && LJII()) {
            String strLIZIZ = FunctoolsKt.LIZIZ(this);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("resumeFeedPlay_intercept by repeat filter room(");
            sb.append(this.d);
            sb.append(')');
            C1EWD.LIZJ(4, strLIZIZ, StringBuilderCache.release(sb));
            return;
        }
        this.h = true;
        LJIJJ("resumeFeedPlay");
        if (this.b.isResumed() && !(this instanceof DetailPreviewLiveViewHolder) && (c920120ZwV = this.j) != null && c920120ZwV.c) {
            FeedNoStreamMonitor feedNoStreamMonitor = c920120ZwV.P1;
            if (feedNoStreamMonitor != null) {
                Aweme aweme2 = this.g;
                C0ZVG c0zvg = (C0ZVG) this.f.LJI.LIZ(C0ZVG.class);
                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.geb);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.v_w_res_0x7f0a921a);
                Aweme aweme3 = this.g;
                C920120ZwV c920120ZwV2 = this.j;
                if (c920120ZwV2 != null) {
                    str2 = c920120ZwV2.j;
                } else {
                    str2 = null;
                }
                feedNoStreamMonitor.LIZJ(aweme2, c0zvg, viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, CommonAdDataBaseUtils.LJJIII(aweme3, str2), this.f.LJIIZILJ.n, this.b);
            }
            C0ZVG c0zvg2 = (C0ZVG) this.f.LJI.LIZ(C0ZVG.class);
            if (c0zvg2 != null && (livePlayerView2 = c0zvg2.b) != null && (client = livePlayerView2.getClient()) != null && (eventHub = client.getEventHub()) != null && (playing = eventHub.getPlaying()) != null && (value = playing.getValue()) != null) {
                zBooleanValue = value.booleanValue();
            }
            FeedStreamSegmentTrace feedStreamSegmentTrace = this.p;
            if (feedStreamSegmentTrace != null) {
                C920120ZwV c920120ZwV3 = this.j;
                if (c920120ZwV3 != null) {
                    num = c920120ZwV3.n;
                } else {
                    num = null;
                }
                Aweme aweme4 = this.g;
                if (c920120ZwV3 != null) {
                    str = c920120ZwV3.j;
                } else {
                    str = null;
                }
                String strLJJIII = CommonAdDataBaseUtils.LJJIII(aweme4, str);
                C0ZVG c0zvg3 = (C0ZVG) this.f.LJI.LIZ(C0ZVG.class);
                if (c0zvg3 != null) {
                    livePlayerView = c0zvg3.b;
                } else {
                    livePlayerView = null;
                }
                FeedStreamSegmentTrace.LIZLLL(feedStreamSegmentTrace, zBooleanValue, num, strLJJIII, livePlayerView);
            }
        }
        this.f.LJIIZILJ.T = System.currentTimeMillis();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("AwemeID  ");
        Aweme aweme5 = this.g;
        if (aweme5 != null) {
            aid = aweme5.getAid();
        }
        sb2.append(aid);
        sb2.append("    服务端时间 : ");
        sb2.append(NetworkUtils.getServerTime());
        sb2.append("    设置mStartShowTime + resumeFeedPlay    ");
        sb2.append(this.f.LJIIZILJ.T);
        C1EWD.LIZJ(4, "LivePreviewCommonMobWidgetDuration", StringBuilderCache.release(sb2));
        String strLIZIZ2 = FunctoolsKt.LIZIZ(this);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("resumeFeedPlay_exc room(");
        sb3.append(this.d);
        sb3.append(')');
        C1EWD.LIZJ(4, strLIZIZ2, StringBuilderCache.release(sb3));
    }

    public final void LJIJJ(String str) {
        Long lValueOf;
        Room room;
        C0ZVG c0zvg;
        ILivePlayerClient client;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> surfaceReady;
        FeedStreamSegmentTrace feedStreamSegmentTrace;
        int i;
        Integer numValueOf;
        String str2;
        List<MultiTab.TabItem> validTabs;
        EpisodeMod episodeMod;
        Integer numValueOf2;
        String string;
        String str3;
        FeedNoStreamMonitor feedNoStreamMonitor;
        C0ZVG c0zvg2;
        InterfaceC927730a8m interfaceC927730a8m;
        IRoom liveRoom;
        if (LJIIL()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startPreview ");
        Aweme aweme = this.g;
        String str4 = null;
        if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null) {
            lValueOf = Long.valueOf(liveRoom.getId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(", source=");
        sb.append(str);
        C1EWD.LIZJ(4, "preview_continuous_live", StringBuilderCache.release(sb));
        if (LivePreviewSurfaceViewFirstFrameCacheOpt.LIZ() && (c0zvg2 = (C0ZVG) this.f.LJI.LIZ(C0ZVG.class)) != null && (interfaceC927730a8m = c0zvg2.d) != null) {
            interfaceC927730a8m.Z7("startPreview_vh", true);
        }
        C927620a8b.LIZ().LIZIZ(this.k);
        FeedStreamSegmentTrace feedStreamSegmentTrace2 = this.p;
        if (feedStreamSegmentTrace2 != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            feedStreamSegmentTrace2.LJIIIIZZ = jCurrentTimeMillis;
            feedStreamSegmentTrace2.LIZ("start_pull_stream", jCurrentTimeMillis);
        }
        C920120ZwV c920120ZwV = this.j;
        if (c920120ZwV != null && (feedNoStreamMonitor = c920120ZwV.P1) != null) {
            feedNoStreamMonitor.LJIILL = System.currentTimeMillis();
        }
        LJJIIJZLJL();
        HashMap<String, String> map = C927580a8X.LIZ;
        C920120ZwV c920120ZwV2 = this.j;
        if (c920120ZwV2 != null) {
            room = c920120ZwV2.G;
        } else {
            room = null;
        }
        try {
            if (C912920Zkt.LJII.LIZ().booleanValue() && room != null) {
                if (!C927580a8X.LIZIZ.getAndSet(true)) {
                    Npth.registerCrashCallback(new ICrashCallback() { // from class: X.0a8V
                        @Override // com.bytedance.crash.ICrashCallback
                        public final void onCrash(CrashType crashType, String str5, Thread thread) {
                            Intrinsics.checkNotNullParameter(crashType, "<unused var>");
                            try {
                                HashMap<String, String> map2 = C927580a8X.LIZ;
                                if (!map2.isEmpty()) {
                                    Npth.addTags(map2);
                                    map2.clear();
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.RoomInfoNpthReporter$registerCrashCallback$1", "ocra", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                    }, CrashType.ALL);
                }
                HashMap<String, String> map2 = C927580a8X.LIZ;
                map2.clear();
                EpisodeExtraInfo episodeExtraInfo = room.episodeExtra;
                if (episodeExtraInfo != null && (str3 = episodeExtraInfo.seasonId) != null) {
                    map2.put("live_season_id", str3);
                }
                map2.put("live_room_id", String.valueOf(room.getRoomId()));
                map2.put("live_anchor_id", room.getOwnerUserIdString());
                LiveMode streamType = room.getStreamType();
                if (streamType != null) {
                    i = C04PE.LIZ[streamType.ordinal()];
                } else {
                    i = -1;
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i == 5) {
                                    str4 = "media";
                                }
                            } else {
                                str4 = "voice_live";
                            }
                        } else {
                            str4 = "third_party";
                        }
                    } else {
                        str4 = "game";
                    }
                } else {
                    str4 = "video_live";
                }
                if (str4 == null) {
                    map2.put("live_room_type", "preview");
                } else {
                    map2.put("live_room_type", "preview-".concat(str4));
                }
                EpisodeExtraInfo episodeExtraInfo2 = room.episodeExtra;
                if (episodeExtraInfo2 != null && (episodeMod = episodeExtraInfo2.mod) != null && (numValueOf2 = Integer.valueOf(episodeMod.episodeStage)) != null && numValueOf2.intValue() != 0) {
                    if (numValueOf2.intValue() == 1) {
                        string = "LIVE";
                    } else if (numValueOf2.intValue() == 2) {
                        string = "PREMIERE";
                    } else if (numValueOf2.intValue() == 3) {
                        string = "RECORD";
                    } else if (numValueOf2.intValue() == 4) {
                        string = "REPLAY";
                    } else {
                        string = numValueOf2.toString();
                        if (string != null) {
                        }
                    }
                    map2.put("live_episode_stage", string);
                }
                EpisodeExtraInfo episodeExtraInfo3 = room.episodeExtra;
                if (episodeExtraInfo3 != null) {
                    MultiTab multiTab = episodeExtraInfo3.multiTab;
                    if (multiTab != null && (validTabs = multiTab.getValidTabs()) != null && (!validTabs.isEmpty())) {
                        str2 = "multi_tab";
                    } else {
                        EpisodeMod episodeMod2 = episodeExtraInfo3.mod;
                        if (episodeMod2 != null && (numValueOf = Integer.valueOf(episodeMod2.episodeSubType)) != null && numValueOf.intValue() != 0) {
                            if (numValueOf.intValue() == 1) {
                                str2 = "NORMAL";
                            } else if (numValueOf.intValue() == 2) {
                                str2 = "GUIDE";
                            }
                        }
                    }
                    map2.put("live_episode_sub_type", str2);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.roo18", "recroifocrar", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (!(this instanceof DetailPreviewLiveViewHolder) && (c0zvg = (C0ZVG) this.f.LJI.LIZ(C0ZVG.class)) != null) {
            LivePlayerView livePlayerView = c0zvg.b;
            if (livePlayerView != null && (client = livePlayerView.getClient()) != null && (eventHub = client.getEventHub()) != null && (surfaceReady = eventHub.getSurfaceReady()) != null && Intrinsics.areEqual(surfaceReady.getValue(), Boolean.TRUE) && (feedStreamSegmentTrace = this.p) != null) {
                feedStreamSegmentTrace.LIZ("play_container_build", System.currentTimeMillis());
            }
            Disposable disposable = this.q;
            if (disposable != null) {
                disposable.dispose();
            }
            this.q = c0zvg.bl1().onEvent().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 372), 142));
        }
        if (this.f.LJIIZILJ.l && !LJIIL()) {
            this.f.LJIIZILJ.l = false;
            EventBusWrapper.post(new C922000ZzX(true));
        }
        this.f10121t = true;
        EventBusWrapper.post(new C927100a7l(true));
        String strLIZIZ = FunctoolsKt.LIZIZ(this);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("startPreview_exc source(");
        sb2.append(str);
        sb2.append(") room(");
        sb2.append(this.d);
        sb2.append(')');
        C1EWD.LIZJ(4, strLIZIZ, StringBuilderCache.release(sb2));
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void bind(Aweme aweme) {
        int adSourceType;
        boolean zIsHardAd;
        Long lValueOf;
        String nickName;
        String requestId;
        Room roomLIZ;
        final int uiLayout;
        final Set<String> setKeySet;
        final boolean zIsLiveTypeAudio;
        String str;
        Room roomLIZ2;
        String nickName2;
        IRoom liveRoom;
        IRoom liveRoom2;
        Map<String, Long> linkMap;
        IRoom liveRoom3;
        ILinkerDetail linkerDetail;
        IRoom liveRoom4;
        IBaseUser owner;
        IRoom liveRoom5;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        C920120ZwV c920120ZwV;
        User author;
        long id;
        this.g = aweme;
        this.h = false;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            IRoom liveRoom6 = aweme.getLiveRoom();
            if (liveRoom6 != null) {
                id = liveRoom6.getId();
            } else {
                id = 0;
            }
            author.roomId = id;
        }
        LJIILJJIL("onBind", null);
        VHPreviewContext vHPreviewContext = this.f.LJIIZILJ;
        if ((vHPreviewContext instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContext) != null) {
            c920120ZwV.x2 = this.g;
        }
        Aweme aweme2 = this.g;
        if (aweme2 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
            adSourceType = awemeRawAdLIZIZ2.getAdSourceType();
        } else {
            adSourceType = 0;
        }
        vHPreviewContext.A = adSourceType;
        VHPreviewContext vHPreviewContext2 = this.f.LJIIZILJ;
        Aweme aweme3 = this.g;
        if (aweme3 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme3)) != null) {
            zIsHardAd = awemeRawAdLIZIZ.isHardAd();
        } else {
            zIsHardAd = false;
        }
        vHPreviewContext2.B = zIsHardAd;
        VHPreviewContext vHPreviewContext3 = this.f.LJIIZILJ;
        if (aweme != null && (liveRoom5 = aweme.getLiveRoom()) != null) {
            lValueOf = Long.valueOf(liveRoom5.getId());
        } else {
            lValueOf = null;
        }
        vHPreviewContext3.b = lValueOf;
        VHPreviewContext vHPreviewContext4 = this.f.LJIIZILJ;
        if (aweme != null && (liveRoom4 = aweme.getLiveRoom()) != null && (owner = liveRoom4.getOwner()) != null) {
            nickName = owner.getNickName();
        } else {
            nickName = null;
        }
        vHPreviewContext4.H = nickName;
        VHPreviewContext vHPreviewContext5 = this.f.LJIIZILJ;
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        vHPreviewContext5.o = requestId;
        VHPreviewContext vHPreviewContext6 = this.f.LJIIZILJ;
        String strLJJIII = CommonAdDataBaseUtils.LJJIII(this.g, vHPreviewContext6.j);
        Intrinsics.checkNotNullParameter(strLJJIII, "<set-?>");
        vHPreviewContext6.f7905Y = strLJJIII;
        C925900a5p c925900a5p = this.f;
        if (aweme != null) {
            roomLIZ = AwemeUtilsKt.LIZ(aweme);
        } else {
            roomLIZ = null;
        }
        c925900a5p.LJIILIIL(roomLIZ);
        this.f.LJIIZILJ.il1().LIZ(Unit.INSTANCE);
        if (aweme != null && (liveRoom3 = aweme.getLiveRoom()) != null && (linkerDetail = liveRoom3.getLinkerDetail()) != null) {
            uiLayout = linkerDetail.getUiLayout();
        } else {
            uiLayout = -1;
        }
        if (aweme != null && (liveRoom2 = aweme.getLiveRoom()) != null && (linkMap = liveRoom2.getLinkMap()) != null) {
            setKeySet = linkMap.keySet();
        } else {
            setKeySet = null;
        }
        this.f.LJIIZILJ.getClass();
        if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null) {
            zIsLiveTypeAudio = liveRoom.isLiveTypeAudio();
        } else {
            zIsLiveTypeAudio = false;
        }
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null && iLiveOuterServiceLLLLLLIL.LIZIZ()) {
            Hive.INSTANCE.getClass();
            if (Hive.LIZJ("m.l.live.plugin")) {
                ServiceManager serviceManager = ServiceManager.get();
                Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
                ILiveService iLiveService = (ILiveService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ILiveService.class));
                if (iLiveService != null) {
                    iLiveService.preInflateVerticalView(this.e, 0, uiLayout, setKeySet, zIsLiveTypeAudio);
                }
            } else {
                Schedulers.LIZJ.LIZ(new Runnable() { // from class: X.0Zwa
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ServiceManager serviceManager2 = ServiceManager.get();
                        Intrinsics.checkNotNullExpressionValue(serviceManager2, "get(...)");
                        ILiveService iLiveService2 = (ILiveService) ServiceManagerExt.getOrNull(serviceManager2, Reflection.getOrCreateKotlinClass(ILiveService.class));
                        if (iLiveService2 != null) {
                            iLiveService2.preInflateVerticalView(this.a.e, 0, uiLayout, setKeySet, zIsLiveTypeAudio);
                        }
                    }
                });
            }
        }
        this.s = "draw";
        this.f.LJIIZILJ.f7902J = "draw";
        Aweme aweme4 = this.g;
        String str2 = "";
        if (aweme4 != null && (roomLIZ2 = AwemeUtilsKt.LIZ(aweme4)) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("roomId", Long.valueOf(roomLIZ2.getRoomId()));
            com.bytedance.android.live.base.model.user.User owner2 = roomLIZ2.getOwner();
            if (owner2 == null || (nickName2 = owner2.getNickName()) == null) {
                nickName2 = "";
            }
            linkedHashMap.put("nickName", nickName2);
            String string = linkedHashMap.toString();
            if (string != null) {
                str2 = string;
            }
        }
        this.d = str2;
        if (!(this instanceof DetailPreviewLiveViewHolder)) {
            this.p = new FeedStreamSegmentTrace(this.b, this.g);
            RenamedLruCache<Long, C921740Zz7> renamedLruCache = LivePreviewTraceData.LIZ;
            Aweme aweme5 = this.g;
            C920120ZwV c920120ZwV2 = this.j;
            if (c920120ZwV2 != null) {
                str = c920120ZwV2.j;
            } else {
                str = null;
            }
            if (aweme5 != null) {
                LivePreviewTraceData.LIZJ(aweme5, null, str, 2);
            }
        }
        Iterator<InterfaceC927630a8c> it = this.f10120m.iterator();
        while (it.hasNext()) {
            it.next().bind();
        }
        String strLIZIZ = FunctoolsKt.LIZIZ(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind_exc room(");
        sb.append(this.d);
        sb.append(')');
        C1EWD.LIZJ(4, strLIZIZ, StringBuilderCache.release(sb));
        Iterator<C063W> it2 = C063V.LIZ.iterator();
        while (it2.hasNext()) {
            it2.next().LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme, int i) {
        bind(aweme);
        if (C01DP.LIZ) {
            LiveHostInitExecutor.INSTANCE.doInitSpecificUnits(CollectionsKt__CollectionsJVMKt.listOf(LiveInitUnitKey.LiveInitLiveIOTask));
        }
        C920120ZwV c920120ZwV = this.j;
        if (c920120ZwV != null) {
            LiveInitAssistant liveInitAssistant = LiveInitAssistant.INSTANCE;
            String scene = c920120ZwV.j;
            long j = c920120ZwV.H0;
            liveInitAssistant.getClass();
            Intrinsics.checkNotNullParameter(scene, "scene");
            if (!LiveInitAssistant.LJIILJJIL && LiveInitAssistant.LJ == null) {
                LiveInitAssistant.LJ = new C20458914um(scene, j, i);
            }
        }
    }

    public final void LJIILJJIL(String str, String str2) {
        String string;
        String str3;
        Room roomLIZ;
        com.bytedance.android.live.base.model.user.User owner;
        Room roomLIZ2;
        Aweme aweme = this.g;
        String nickName = null;
        if (aweme != null && (roomLIZ2 = AwemeUtilsKt.LIZ(aweme)) != null) {
            string = Long.valueOf(roomLIZ2.getRoomId()).toString();
        } else {
            string = null;
        }
        Aweme aweme2 = this.g;
        if (aweme2 != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme2)) != null && (owner = roomLIZ.getOwner()) != null) {
            nickName = owner.getNickName();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VH-");
        sb.append(hashCode());
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("enter_from_merge=");
        C920120ZwV c920120ZwV = this.j;
        if (c920120ZwV == null || (str3 = c920120ZwV.j) == null) {
            str3 = "";
        }
        sb2.append(str3);
        sb2.append("; enter_method=live_cell; ");
        if (str2 == null) {
            str2 = "";
        }
        sb2.append(str2);
        LiveFeedMainMonitor.printFeedLog("feed", str, string, nickName, strRelease, StringBuilderCache.release(sb2));
    }

    public final void LJIJJLI(String str, boolean z) {
        Aweme aweme;
        String aid;
        IPendantFactory iPendantFactoryLJII;
        IVideoPendant iVideoPendantLIZIZ;
        Fragment fragment;
        IAdDetailFeedLiveService iAdDetailFeedLiveServiceLIZJ;
        if (LJIIL()) {
            return;
        }
        String strLIZIZ = FunctoolsKt.LIZIZ(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopPreview_call source(");
        sb.append(str);
        sb.append(") checkIntercept(");
        sb.append(z);
        sb.append(") room(");
        sb.append(this.d);
        sb.append(')');
        C1EWD.LIZJ(4, strLIZIZ, StringBuilderCache.release(sb));
        if (z && LJIIJJI()) {
            String strLIZIZ2 = FunctoolsKt.LIZIZ(this);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("stopPreview_intercept source(");
            sb2.append(str);
            sb2.append(") by enterLive room(");
            sb2.append(this.d);
            sb2.append(')');
            C1EWD.LIZJ(4, strLIZIZ2, StringBuilderCache.release(sb2));
            return;
        }
        if (LivePreviewFluencyOpt.LIZ() && !this.f10121t) {
            String strLIZIZ3 = FunctoolsKt.LIZIZ(this);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("stopPreview_intercept source(");
            sb3.append(str);
            sb3.append(") by repeat filter room(");
            sb3.append(this.d);
            sb3.append(')');
            C1EWD.LIZJ(4, strLIZIZ3, StringBuilderCache.release(sb3));
            return;
        }
        this.f10121t = false;
        LJJIIZ();
        try {
            HashMap<String, String> map = C927580a8X.LIZ;
            if (!map.isEmpty()) {
                if (Npth.hasCrash()) {
                    TransmitHandler transmitHandler = C927580a8X.LIZJ;
                    if (transmitHandler == null || !QmiHandler.hasMessages2(transmitHandler, 1)) {
                        if (C927580a8X.LIZJ == null) {
                            TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new Handler.Callback() { // from class: X.0a8W
                                @Override // android.os.Handler.Callback
                                public final boolean handleMessage(Message it) {
                                    try {
                                        StackCarrier.replay(it);
                                        Intrinsics.checkNotNullParameter(it, "it");
                                        if (it.what == 1) {
                                            C927580a8X.LIZ.clear();
                                        }
                                        return true;
                                    } finally {
                                        StackCarrier.restore();
                                    }
                                }
                            });
                            QmiHandler.setName2(transmitHandler2, "RoomInfoNpthReporter_clearRoomInfoRecord_handler");
                            C927580a8X.LIZJ = transmitHandler2;
                        }
                        TransmitHandler transmitHandler3 = C927580a8X.LIZJ;
                        if (transmitHandler3 != null) {
                            transmitHandler3.sendEmptyMessageDelayed(1, 1000L);
                        }
                    }
                } else {
                    map.clear();
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.roo18", "cleroirec", "java/lang/Throwable", ProfileManager.VERSION);
        }
        C920120ZwV c920120ZwV = this.j;
        if (c920120ZwV != null && (fragment = c920120ZwV.z) != null) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdDetailFeedLiveService.class, false);
            if (serviceFromMap != null) {
                iAdDetailFeedLiveServiceLIZJ = (IAdDetailFeedLiveService) serviceFromMap;
            } else {
                iAdDetailFeedLiveServiceLIZJ = AdDetailFeedLiveServiceImpl.LIZJ();
            }
            if (iAdDetailFeedLiveServiceLIZJ != null) {
                iAdDetailFeedLiveServiceLIZJ.LIZIZ(fragment, this.g);
            }
        }
        if (AppContextManager.INSTANCE.isDouyinLite() && (aweme = this.g) != null && (aid = aweme.getAid()) != null && (iPendantFactoryLJII = PendantFactoryImpl.LJII()) != null && (iVideoPendantLIZIZ = iPendantFactoryLJII.LIZIZ()) != null) {
            iVideoPendantLIZIZ.onStopPlayLive(aid);
        }
        if (!Intrinsics.areEqual(str, "releasePlayer")) {
            EventBusWrapper.post(new C927100a7l(false));
        }
        this.h = false;
        C927640a8d c927640a8d = (C927640a8d) LiveCallbackMemLeakAB.LIZIZ.getValue();
        if (c927640a8d != null && c927640a8d.LIZIZ() && Intrinsics.areEqual(this.k, C927620a8b.LIZ().LIZ)) {
            C927620a8b.LIZ().LIZIZ(null);
        }
        String strLIZIZ4 = FunctoolsKt.LIZIZ(this);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("stop_exc source(");
        sb4.append(str);
        sb4.append(") room(");
        sb4.append(this.d);
        sb4.append(')');
        C1EWD.LIZJ(4, strLIZIZ4, StringBuilderCache.release(sb4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e6  */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0a5p, com.bytedance.livesdk.preview.AbsPreviewDelegateViewHolder] */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0a8Z, androidx.lifecycle.LifecycleObserver] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BaseCommonLiveViewHolder(final android.view.View r7, final androidx.fragment.app.Fragment r8, X.InterfaceC2238708j8<X.C21629419e5> r9) {
        /*
            r6 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "fragment"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r6.<init>()
            r6.a = r7
            r6.b = r8
            r6.c = r9
            com.ss.android.ugc.aweme.live.Live.initDecouplingService()
            java.lang.String r0 = ""
            r6.d = r0
            android.content.Context r1 = r7.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r6.e = r1
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r6.f10120m = r0
            androidx.lifecycle.ViewModelProvider r0 = X.C1669240tQl.LIZ(r8, r6)
            X.0kJT r1 = X.C1318760kJT.Yk1(r0, r8)
            java.lang.String r0 = "create(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r6.n = r1
            com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager r0 = com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager.of(r8, r7)
            r0.setDataCenter(r1)
            r6.o = r0
            X.0a8Z r5 = new X.0a8Z
            r5.<init>()
            r6.r = r5
            java.lang.String r0 = "draw"
            r6.s = r0
            X.0a5q r0 = X.C927840a8x.LIZ()
            r6.l = r0
            boolean r3 = r6 instanceof com.ss.android.ugc.aweme.feed.viewholder.DetailPreviewLiveViewHolder
            X.0a5p r0 = new X.0a5p
            r0.<init>(r8, r7, r3)
            r6.f = r0
            com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r2 = r0.LJIIZILJ
            boolean r0 = r2 instanceof X.C920120ZwV
            r4 = 0
            if (r0 == 0) goto Lf0
            X.0ZwV r2 = (X.C920120ZwV) r2
        L67:
            r6.j = r2
            if (r2 == 0) goto L86
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "VH-"
            r1.append(r0)
            int r0 = r6.hashCode()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r2.u1 = r1
        L86:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.experiments.LiveCallbackMemLeakAB.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.0a8d r0 = (X.C927640a8d) r0
            if (r0 == 0) goto Le8
            boolean r1 = r0.LIZ()
            r0 = 1
            if (r1 != r0) goto Le8
            X.0a85 r1 = new X.0a85
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r6)
            r1.<init>(r0)
            r6.k = r1
        La3:
            if (r3 != 0) goto Le3
            if (r2 == 0) goto Le6
            com.bytedance.livesdk.preview.enter.EnterRoomManager r1 = r2.q
            if (r1 == 0) goto Lb3
            X.0ZwQ r0 = new X.0ZwQ
            r0.<init>()
            r1.LIZIZ(r0)
        Lb3:
            X.04Zt r0 = r2.ql1()
            if (r0 == 0) goto Le6
            io.reactivex.Observable r3 = r0.onValueChanged()
            if (r3 == 0) goto Le6
            kotlin.jvm.internal.ALambdaS906S0100000_22 r2 = new kotlin.jvm.internal.ALambdaS906S0100000_22
            r0 = 371(0x173, float:5.2E-43)
            r2.<init>(r6, r0)
            Y.AConsumerS109S0100000_22 r1 = new Y.AConsumerS109S0100000_22
            r0 = 142(0x8e, float:1.99E-43)
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r0 = r3.subscribe(r1)
        Ld1:
            r6.i = r0
            com.ss.android.ugc.aweme.utils.EventBusWrapper.register(r6)
            androidx.lifecycle.Lifecycle r0 = r8.getLifecycle()
            r0.addObserver(r5)
            java.lang.String r0 = "holder_init"
            r6.LJIILJJIL(r0, r4)
            return
        Le3:
            if (r2 == 0) goto Le6
            goto Lb3
        Le6:
            r0 = r4
            goto Ld1
        Le8:
            X.0a89 r0 = new X.0a89
            r0.<init>()
            r6.k = r0
            goto La3
        Lf0:
            r2 = r4
            goto L67
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.viewholder.BaseCommonLiveViewHolder.<init>(android.view.View, androidx.fragment.app.Fragment, X.08j8):void");
    }
}
