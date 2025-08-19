package com.ss.android.ugc.aweme.feed.viewholder;

import X.C04ZY;
import X.C0G0D;
import X.C0ZTD;
import X.C13HE;
import X.C14HE;
import X.C1570310qrC;
import X.C1653130t0m;
import X.C1653430t1G;
import X.C1655810t56;
import X.C1690660tzJ;
import X.C193I;
import X.C19810812Wh;
import X.C19810912Wi;
import X.C1994307ko;
import X.C19GM;
import X.C1IUN;
import X.C20458914um;
import X.C21400218iD;
import X.C21403418ij;
import X.C2267001DhX;
import X.C562730LvQ;
import X.C668520Q3z;
import X.C675902de;
import X.C920003bv;
import X.C922380a09;
import X.C922390a0A;
import X.C923080a1H;
import X.C923110a1K;
import X.C923120a1L;
import X.C923130a1M;
import X.C923140a1N;
import X.C923150a1O;
import X.C927070a7i;
import X.C927100a7l;
import X.C927460a8L;
import X.C927510a8Q;
import X.C927530a8S;
import X.C927620a8b;
import X.C928130a9Q;
import X.C928740aAP;
import X.C928880aAd;
import X.InterfaceC1067450dm8;
import X.InterfaceC1640410sgG;
import X.InterfaceC1688750twE;
import X.InterfaceC1968007gZ;
import X.InterfaceC1970007gt;
import X.InterfaceC19890912lM;
import X.InterfaceC2209508eQ;
import X.InterfaceC275220Ajl;
import X.InterfaceC282640Avj;
import X.InterfaceC925600a5L;
import X.InterfaceC927250a80;
import X.InterfaceC927480a8N;
import Y.AConsumerS109S0100000_22;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.init.LiveInitAssistant;
import com.bytedance.android.livesdkapi.paramtransfer.produce.RoomParamsProduceManager;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ad.settings.SearchAdParamsInterceptEnable;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commercialize.feed.AdReRankFeedMode;
import com.ss.android.ugc.aweme.commercialize.feed.IAdGapInfoLogService;
import com.ss.android.ugc.aweme.commercialize.model.AdEventData;
import com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdDataService;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchAdDataService;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.commercialize.service.SendTrackServiceImpl;
import com.ss.android.ugc.aweme.commercialize.util.AdGapInfoLogUtils;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeExtensionsKt;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.ClientAdsStrategy;
import com.ss.android.ugc.aweme.feed.model.LiveCommentHideEvent;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.setting.LiveSearchSlideJerkOptAB;
import com.ss.android.ugc.aweme.feed.utils.task.LiveExternalTaskScene;
import com.ss.android.ugc.aweme.feed.viewholder.DetailFeedLiveViewHolder;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.combine.roomenter.enterparam.EntranceTag;
import com.ss.android.ugc.aweme.live_ad.ab.HotsoonRSingleRowAdEventAB;
import com.ss.android.ugc.aweme.live_ad.ab.HotsoonRSingleRowDelayClickExperiment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.pendant.IPendantFactory;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class DetailFeedLiveViewHolder extends BaseFeedLiveViewHolder {
    public static final C927070a7i Companion = new Object() { // from class: X.0a7i
    };
    public static final AtomicInteger sNextGeneratedId = new AtomicInteger(1);
    public boolean canDetailPreview;
    public Disposable clickDelayTrackTask;
    public int curIndex;
    public boolean curLiveIsPlaying;
    public InterfaceC927480a8N detailLivePreviewContainer;
    public String eventType;
    public boolean hasShowRootBg;
    public final Lazy isEnterCoverOpt$delegate;
    public boolean isFromOutflowClickForShop;
    public boolean isVHSelected;
    public final JSONObject jsonExtra;
    public InterfaceC282640Avj liveRoomFragment;
    public final RemoteImageView mCoverView;
    public boolean mHasAdd;
    public boolean mHasTriggeredDislike;
    public final FrameLayout mLiveContainer;
    public RoomParamsProduceManager mProduceManager;
    public boolean onPause;
    public long pageId;
    public final VideoViewHolderProducerParams params;
    public long startWatchLiveTime;

    public static void android_widget_FrameLayout_fork_by_sceneContext_setId(FrameLayout frameLayout, int i) {
        frameLayout.setId(i);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.feed.viewholder.DetailFeedLiveViewHolder.bindView()");
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* bridge */ /* synthetic */ void bindStoryList(Aweme aweme, int i) {
        IFeedViewHolder.CC.$default$bindStoryList(this, aweme, i);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* bridge */ /* synthetic */ boolean blockCommonCleanModeEvent(boolean z) {
        return IFeedViewHolder.CC.$default$blockCommonCleanModeEvent(this, z);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* bridge */ /* synthetic */ void enterDislikeMode(boolean z, int i) {
        enterDislikeMode(z);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* bridge */ /* synthetic */ String getCollectionType() {
        return IFeedViewHolder.CC.$default$getCollectionType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* bridge */ /* synthetic */ IFeedViewHolder getCurrentViewHolder() {
        return IFeedViewHolder.CC.$default$getCurrentViewHolder(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* bridge */ /* synthetic */ InterfaceC1970007gt getDelegateP(Class cls) {
        return IFeedViewHolder.CC.$default$getDelegateP(this, cls);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* bridge */ /* synthetic */ C1655810t56 getFeedFamiliarVM() {
        return IFeedViewHolder.CC.$default$getFeedFamiliarVM(this);
    }

    public /* bridge */ /* synthetic */ IFeedPlayerView getFeedPlayerViewTemp() {
        return IFeedViewHolder.CC.$default$getFeedPlayerViewTemp(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* bridge */ /* synthetic */ FeedItemFragmentVM getFeedVM() {
        return IFeedViewHolder.CC.$default$getFeedVM(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* bridge */ /* synthetic */ Aweme getFromAweme() {
        return IFeedViewHolder.CC.$default$getFromAweme(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public /* bridge */ /* synthetic */ InterfaceC19890912lM getInfoHudViewHolder() {
        return IFeedPlayerView.CC.$default$getInfoHudViewHolder(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public /* bridge */ /* synthetic */ View getLivePlayerView() {
        return IFeedPlayerView.CC.$default$getLivePlayerView(this);
    }

    public /* bridge */ /* synthetic */ InterfaceC2209508eQ getOnCommentTransYStartListener() {
        return IFeedViewHolder.CC.$default$getOnCommentTransYStartListener(this);
    }

    public /* bridge */ /* synthetic */ OnShowHeightChangeListener getOnShowHeightChangeListener() {
        return IFeedViewHolder.CC.$default$getOnShowHeightChangeListener(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* bridge */ /* synthetic */ String getOriginRequestId() {
        return IFeedViewHolder.CC.$default$getOriginRequestId(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* bridge */ /* synthetic */ Aweme getOriginalAweme() {
        return getAweme();
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* bridge */ /* synthetic */ C1653130t0m getPreparePlayConfig() {
        return IFeedViewHolder.CC.$default$getPreparePlayConfig(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* bridge */ /* synthetic */ View getRecommendLiveRootView() {
        return IFeedViewHolder.CC.$default$getRecommendLiveRootView(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* bridge */ /* synthetic */ InterfaceC1067450dm8 getTrackNode() {
        return IFeedViewHolder.CC.$default$getTrackNode(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* bridge */ /* synthetic */ VideoItemParams getVideoItemParams() {
        return IFeedViewHolder.CC.$default$getVideoItemParams(this);
    }

    public /* bridge */ /* synthetic */ C1653430t1G getVideoUiConfig() {
        return IFeedViewHolder.CC.$default$getVideoUiConfig(this);
    }

    public /* bridge */ /* synthetic */ ImageView getVideoViewBackGroundView() {
        return IFeedPlayerView.CC.$default$getVideoViewBackGroundView(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* bridge */ /* synthetic */ IFeedViewHolder getViewHolderByAwemeId(String str) {
        return IFeedViewHolder.CC.$default$getViewHolderByAwemeId(this, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* bridge */ /* synthetic */ Aweme getWrappedOriginalAweme() {
        return getOriginalAweme();
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* bridge */ /* synthetic */ void handlePageResume() {
        IFeedViewHolder.CC.$default$handlePageResume(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* bridge */ /* synthetic */ void handlePauseP(C1690660tzJ c1690660tzJ) {
        IFeedViewHolder.CC.$default$handlePauseP(this, c1690660tzJ);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* bridge */ /* synthetic */ void handleResumeP(C1690660tzJ c1690660tzJ) {
        IFeedViewHolder.CC.$default$handleResumeP(this, c1690660tzJ);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* bridge */ /* synthetic */ String hashOfVideoView() {
        return IFeedViewHolder.CC.$default$hashOfVideoView(this);
    }

    public /* bridge */ /* synthetic */ boolean isCoverEnabled() {
        return IFeedViewHolder.CC.$default$isCoverEnabled(this);
    }

    public /* bridge */ /* synthetic */ boolean isCoverLoad() {
        return IFeedViewHolder.CC.$default$isCoverLoad(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* bridge */ /* synthetic */ boolean isIMScene() {
        return IFeedViewHolder.CC.$default$isIMScene(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* bridge */ /* synthetic */ boolean isInDislikeMode() {
        return IFeedViewHolder.CC.$default$isInDislikeMode(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* bridge */ /* synthetic */ void onExitGuestMode() {
        IFeedViewHolder.CC.$default$onExitGuestMode(this);
    }

    public /* bridge */ /* synthetic */ void onLoadMoreErrer() {
        IFeedViewHolder.CC.$default$onLoadMoreErrer(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* bridge */ /* synthetic */ void onPanelHandlePageResume() {
        IFeedViewHolder.CC.$default$onPanelHandlePageResume(this);
    }

    public /* bridge */ /* synthetic */ void onPlayFinish2Times(String str) {
        IFeedViewHolder.CC.$default$onPlayFinish2Times(this, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* bridge */ /* synthetic */ void onRecycle() {
        IFeedViewHolder.CC.$default$onRecycle(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* bridge */ /* synthetic */ void onResumePlayInContinue(String str) {
        IFeedViewHolder.CC.$default$onResumePlayInContinue(this, str);
    }

    public /* bridge */ /* synthetic */ void onScrollIn(float f) {
        IFeedViewHolder.CC.$default$onScrollIn(this, f);
    }

    public /* bridge */ /* synthetic */ void onScrollOut(float f) {
        IFeedViewHolder.CC.$default$onScrollOut(this, f);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* bridge */ /* synthetic */ void onStart() {
        IFeedViewHolder.CC.$default$onStart(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* bridge */ /* synthetic */ void onStop() {
        IFeedViewHolder.CC.$default$onStop(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* bridge */ /* synthetic */ void onViewHolderDataChanged() {
        IFeedViewHolder.CC.$default$onViewHolderDataChanged(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* bridge */ /* synthetic */ void onViewHolderStartToSettle(int i) {
        IFeedViewHolder.CC.$default$onViewHolderStartToSettle(i, this);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* bridge */ /* synthetic */ void postEvent(Object obj) {
        IFeedViewHolder.CC.$default$postEvent(this, obj);
    }

    public /* bridge */ /* synthetic */ void reCreateView() {
        IFeedPlayerView.CC.$default$reCreateView(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* bridge */ /* synthetic */ void setIsPageChangeDown(boolean z) {
        IFeedViewHolder.CC.$default$setIsPageChangeDown(this, z);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public /* bridge */ /* synthetic */ void setResumePlay(boolean z) {
        IFeedPlayerView.CC.$default$setResumePlay(this, z);
    }

    public /* bridge */ /* synthetic */ boolean skipVerticalScrollCheck() {
        return IFeedViewHolder.CC.$default$skipVerticalScrollCheck(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* bridge */ /* synthetic */ boolean stopSamplePlayProgressWhenPlayCompleted() {
        return IFeedViewHolder.CC.$default$stopSamplePlayProgressWhenPlayCompleted(this);
    }

    public /* bridge */ /* synthetic */ boolean toggleNewCleanMode(int i) {
        return IFeedViewHolder.CC.$default$toggleNewCleanMode(i, this);
    }

    public /* bridge */ /* synthetic */ void tryOptimizeOverdraw(boolean z) {
        IFeedViewHolder.CC.$default$tryOptimizeOverdraw(this, z);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* bridge */ /* synthetic */ void tryStartAnimationWhenScrolledIdle(int i) {
        IFeedViewHolder.CC.$default$tryStartAnimationWhenScrolledIdle(i, this);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* bridge */ /* synthetic */ void updateStatisticInfo(Map map, int i) {
        IFeedViewHolder.CC.$default$updateStatisticInfo(this, map, i);
    }

    public final int getCurIndex() {
        return this.curIndex;
    }

    public final InterfaceC282640Avj getLiveRoomFragment() {
        return this.liveRoomFragment;
    }

    public final VideoViewHolderProducerParams getParams() {
        return this.params;
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onPreScrolled() {
        InterfaceC927480a8N interfaceC927480a8N = this.detailLivePreviewContainer;
        if (interfaceC927480a8N != null) {
            interfaceC927480a8N.LIZJ();
        }
    }

    private final boolean isEnterCoverOpt() {
        return ((Boolean) this.isEnterCoverOpt$delegate.getValue()).booleanValue();
    }

    private final boolean enableDetailPreEnterRoom() {
        Lazy lazy = ServiceCache.LIZ;
        InterfaceC925600a5L interfaceC925600a5L = (InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class);
        if (interfaceC925600a5L != null) {
            return ((Boolean) interfaceC925600a5L.getLiveSettingValue("live_detail_pre_enter_room", Boolean.FALSE)).booleanValue();
        }
        return false;
    }

    private final boolean isEnterFromBrandLive() {
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme mAweme = getMAweme();
        if (mAweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(mAweme)) == null || awemeRawAdLIZIZ.getAdStyleType() != 8) {
            return false;
        }
        return true;
    }

    private final boolean isSearchSlideStutterOpt() {
        Lazy lazy = ServiceCache.LIZ;
        InterfaceC925600a5L interfaceC925600a5L = (InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class);
        if (interfaceC925600a5L != null) {
            return ((Boolean) interfaceC925600a5L.getLiveSettingValue("live_search_slide_stutter_opt", Boolean.FALSE)).booleanValue();
        }
        return false;
    }

    public final boolean enableDetailMultiPlayer() {
        Lazy lazy = ServiceCache.LIZ;
        InterfaceC925600a5L interfaceC925600a5L = (InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class);
        if (interfaceC925600a5L != null) {
            return ((Boolean) interfaceC925600a5L.getLiveSettingValue("live_detail_enable_multi_player", Boolean.FALSE)).booleanValue();
        }
        return false;
    }

    public final void hideCommerceHybridCover() {
        if (getFragment() instanceof InterfaceC1688750twE) {
            IBaseListFragmentPanel iBaseListFragmentPanelR2 = ((InterfaceC1688750twE) getFragment()).r2();
            Intrinsics.checkNotNullExpressionValue(iBaseListFragmentPanelR2, "getFragmentPanel(...)");
            iBaseListFragmentPanelR2.hideInitBgImg();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onPause() {
        Activity activity;
        super.onPause();
        this.onPause = true;
        Context mContext = getMContext();
        if ((mContext instanceof FragmentActivity) && (activity = (Activity) mContext) != null && activity.isFinishing()) {
            tryPauseLive(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onUserLeaveHint() {
        InterfaceC282640Avj realAction;
        IFeedViewHolder.CC.$default$onUserLeaveHint(this);
        InterfaceC282640Avj interfaceC282640Avj = this.liveRoomFragment;
        if (interfaceC282640Avj != null && (realAction = interfaceC282640Avj.getRealAction()) != null) {
            realAction.onUserLeaveHint();
        }
    }

    public final boolean fromSearchLive() {
        String str = this.params.LJIIIIZZ;
        String liveEnterMethod = getLiveEnterMethod();
        if (liveEnterMethod == null) {
            liveEnterMethod = "live_cover";
        }
        if (Intrinsics.areEqual(str, "general_search") || Intrinsics.areEqual(str, "search_result") || Intrinsics.areEqual(str, "search_result_live")) {
            if (Intrinsics.areEqual(liveEnterMethod, "live_cell_cover") || Intrinsics.areEqual(liveEnterMethod, "live_cover") || Intrinsics.areEqual(liveEnterMethod, "live_cell")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean isSearchLiveAdType() {
        Aweme mAweme = getMAweme();
        if (mAweme != null && mAweme.isAd()) {
            if (isEnterFromBrandLive() || isEnterFromBiddingLive() || Intrinsics.areEqual(this.eventType, "search_order_center_tab_shop") || Intrinsics.areEqual(this.eventType, "ecom_search_except_search_order_center_shop")) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void releasePlayer() {
        User author;
        ILivePlayerService iLivePlayerServiceLivePlayerService;
        ILivePlayerClient clientWithIdentifier;
        Aweme mAweme = getMAweme();
        if (mAweme != null && (author = mAweme.getAuthor()) != null) {
            long j = author.roomId;
            Lazy lazy = ServiceCache.LIZ;
            ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService();
            if (liveService != null && (iLivePlayerServiceLivePlayerService = liveService.livePlayerService()) != null && (clientWithIdentifier = iLivePlayerServiceLivePlayerService.getClientWithIdentifier(String.valueOf(j))) != null) {
                clientWithIdentifier.release();
            }
        }
    }

    public final void setDetailRootBg() {
        if (!this.hasShowRootBg && isEnterCoverOpt() && (this.params.LJ instanceof InterfaceC1688750twE) && getContext() != null) {
            this.hasShowRootBg = true;
            View view = this.params.LJ.getView();
            if (view != null) {
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstBGInverse));
            }
        }
    }

    private final String getLiveEnterMethod() {
        String aid;
        C562730LvQ c562730LvQ = C1994307ko.b;
        Context mContext = getMContext();
        c562730LvQ.getClass();
        FeedParam feedParamLIZ = C562730LvQ.LIZ(mContext);
        String liveEnterMethodValue = feedParamLIZ.getLiveEnterMethodValue();
        if (Intrinsics.areEqual(this.eventType, "homepage_video_hotsoon")) {
            FeedParam feedParamLJ = this.params.LJI.LJ();
            Intrinsics.checkNotNullExpressionValue(feedParamLJ, "getParam(...)");
            if (Intrinsics.areEqual("homepage_hot", getEnterFromMerge(feedParamLJ))) {
                Aweme aweme = getAweme();
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (TextUtils.equals(aid, feedParamLIZ.getAid())) {
                    liveEnterMethodValue = feedParamLIZ.getLiveEnterMethodValue();
                } else {
                    if (getAweme() != null) {
                        Aweme aweme2 = getAweme();
                        Intrinsics.checkNotNull(aweme2);
                        aweme2.isAd();
                    }
                    liveEnterMethodValue = "live_cell_cover";
                }
            }
        }
        ItemMobParam itemMobParamR = C1IUN.LIZJ.r();
        if (itemMobParamR == null) {
            return liveEnterMethodValue;
        }
        String str = itemMobParamR.LJJIIJZLJL.get("enter_method");
        if (str == null) {
            str = itemMobParamR.LJIIIIZZ;
        }
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        return liveEnterMethodValue;
    }

    private final boolean isEnterFromBiddingLive() {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        Aweme mAweme = getMAweme();
        if (mAweme != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(mAweme)) != null && awemeRawAdLIZIZ3.getAdStyleType() == 10) {
            return true;
        }
        Aweme mAweme2 = getMAweme();
        if (mAweme2 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(mAweme2)) != null && awemeRawAdLIZIZ2.getAdStyleType() == 21) {
            return true;
        }
        Aweme mAweme3 = getMAweme();
        if (mAweme3 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(mAweme3)) != null && awemeRawAdLIZIZ.getAdStyleType() == 26) {
            return true;
        }
        return false;
    }

    private final void markLiveRead() {
        Aweme aweme;
        Long lValueOf;
        if (C675902de.LIZ && Intrinsics.areEqual(this.eventType, "homepage_video_hotsoon") && (aweme = getAweme()) != null && aweme.isLive() && aweme.getLiveRoom() != null) {
            Long lValueOf2 = null;
            if (1 != 0) {
                C927460a8L c927460a8L = C927460a8L.LJFF;
                LiveOuterService.LLLLLLIL().LLJIJIL();
                C928130a9Q c928130a9Q = C928130a9Q.LIZ;
                IRoom liveRoom = aweme.getLiveRoom();
                if (liveRoom != null) {
                    lValueOf = Long.valueOf(liveRoom.getId());
                } else {
                    lValueOf = null;
                }
                c928130a9Q.LJIILIIL(c927460a8L, String.valueOf(lValueOf));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("markLiveRead: ");
                IRoom liveRoom2 = aweme.getLiveRoom();
                if (liveRoom2 != null) {
                    lValueOf2 = Long.valueOf(liveRoom2.getId());
                }
                sb.append(lValueOf2);
                sb.append(", scene: ");
                sb.append("homepage_hot_video_inner");
                StringBuilderCache.release(sb);
            }
        }
    }

    public final String getActionType() {
        C562730LvQ c562730LvQ = C1994307ko.b;
        Context mContext = getMContext();
        c562730LvQ.getClass();
        FeedParam feedParamLIZ = C562730LvQ.LIZ(mContext);
        if (feedParamLIZ.isHotSpot() && !Intrinsics.areEqual(feedParamLIZ.getEventType(), "trending_page") && !Intrinsics.areEqual(feedParamLIZ.getEventType(), "trending_detail_subpage")) {
            setMEnterMethodValue("draw");
        }
        if (TextUtils.equals(feedParamLIZ.getNearbyInnerPageSearchType(), "from_nearby_inner_page")) {
            setMEnterMethodValue("draw");
        }
        if (!TextUtils.equals(getMEnterMethodValue(), "click")) {
            return "draw";
        }
        return getMEnterMethodValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onViewHolderUnSelected() throws JSONException {
        C04ZY c04zy;
        InterfaceC282640Avj interfaceC282640Avj;
        InterfaceC282640Avj realAction;
        InterfaceC275220Ajl currentFragment;
        InterfaceC275220Ajl realAction2;
        super.onViewHolderUnSelected();
        this.isVHSelected = false;
        if (isSearchLiveAdType() && this.curLiveIsPlaying) {
            adLogDetailLive$default(this, "break", null, System.currentTimeMillis() - this.startWatchLiveTime, this.jsonExtra, 2, null);
        }
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && Intrinsics.areEqual(liveService.getLiveSettingValue("live_detail_surfaceview", Boolean.FALSE), Boolean.TRUE) && (interfaceC282640Avj = this.liveRoomFragment) != null && (realAction = interfaceC282640Avj.getRealAction()) != null && (currentFragment = realAction.getCurrentFragment()) != null && (realAction2 = currentFragment.getRealAction()) != null) {
            realAction2.detachSurfaceView();
        }
        InterfaceC282640Avj interfaceC282640Avj2 = this.liveRoomFragment;
        if ((interfaceC282640Avj2 instanceof C04ZY) && (c04zy = (C04ZY) interfaceC282640Avj2) != null) {
            c04zy.D0();
        }
        Disposable disposable = this.clickDelayTrackTask;
        if (disposable != null) {
            disposable.dispose();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewHolderUnSelected,  ");
        sb.append(hashCode());
        C0ZTD.LIZIZ("FeedLiveNewViewHolder", StringBuilderCache.release(sb));
    }

    public final void prePlayLive() {
        boolean z;
        InterfaceC282640Avj realAction;
        Fragment fragmentSelf;
        ILiveRoomService iLiveRoomServiceRoomService;
        long id;
        Bundle arguments;
        InterfaceC282640Avj realAction2;
        Fragment fragmentSelf2;
        Lazy lazy = ServiceCache.LIZ;
        ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService();
        if (liveService != null) {
            Lazy lazy2 = LiveSearchSlideJerkOptAB.LIZIZ;
            C927530a8S c927530a8S = (C927530a8S) lazy2.getValue();
            if (c927530a8S != null && c927530a8S.LIZ()) {
                z = true;
            } else {
                z = false;
            }
            Bundle arguments2 = null;
            long id2 = 0;
            if (z && (iLiveRoomServiceRoomService = liveService.roomService()) != null) {
                Room mRoomStruct = getMRoomStruct();
                if (mRoomStruct != null) {
                    id = mRoomStruct.getId();
                } else {
                    id = 0;
                }
                InterfaceC282640Avj interfaceC282640Avj = this.liveRoomFragment;
                if (interfaceC282640Avj != null && (realAction2 = interfaceC282640Avj.getRealAction()) != null && (fragmentSelf2 = realAction2.self()) != null) {
                    arguments = fragmentSelf2.getArguments();
                } else {
                    arguments = null;
                }
                iLiveRoomServiceRoomService.preEnterRoom(id, arguments);
            }
            C927530a8S c927530a8S2 = (C927530a8S) lazy2.getValue();
            if (c927530a8S2 != null && c927530a8S2.LIZIZ()) {
                Room mRoomStruct2 = getMRoomStruct();
                if (mRoomStruct2 != null) {
                    id2 = mRoomStruct2.getId();
                }
                InterfaceC282640Avj interfaceC282640Avj2 = this.liveRoomFragment;
                if (interfaceC282640Avj2 != null && (realAction = interfaceC282640Avj2.getRealAction()) != null && (fragmentSelf = realAction.self()) != null) {
                    arguments2 = fragmentSelf.getArguments();
                }
                liveService.prePullStream(id2, arguments2);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void unBind() {
        Fragment fragmentSelf;
        this.isVHSelected = false;
        super.unBind();
        tryPauseLive(false);
        EventBusWrapper.unregister(this);
        InterfaceC282640Avj interfaceC282640Avj = this.liveRoomFragment;
        if (interfaceC282640Avj != null && (getMContext() instanceof FragmentActivity)) {
            FragmentTransaction fragmentTransactionBeginTransaction = getFragmentManager((FragmentActivity) getMContext()).beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            InterfaceC282640Avj realAction = interfaceC282640Avj.getRealAction();
            if (realAction != null) {
                fragmentSelf = realAction.self();
            } else {
                fragmentSelf = null;
            }
            Intrinsics.checkNotNull(fragmentSelf);
            fragmentTransactionBeginTransaction.remove(fragmentSelf);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("remove fragment ");
            sb.append(this.mLiveContainer.getId());
            ALog.d("live_fragment_id", StringBuilderCache.release(sb));
        }
        this.mHasAdd = false;
        this.hasShowRootBg = false;
        this.mCoverView.setVisibility(0);
        this.canDetailPreview = false;
        InterfaceC927480a8N interfaceC927480a8N = this.detailLivePreviewContainer;
        if (interfaceC927480a8N != null) {
            interfaceC927480a8N.unBind();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("unBind ");
        sb2.append(hashCode());
        C0ZTD.LIZIZ("FeedLiveNewViewHolder", StringBuilderCache.release(sb2));
        this.detailLivePreviewContainer = null;
        if (C668520Q3z.LIZ.getValue().LIZ()) {
            this.liveRoomFragment = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder
    public void playLive() throws JSONException {
        Long lValueOf;
        InterfaceC282640Avj realAction;
        InterfaceC275220Ajl currentFragment;
        InterfaceC275220Ajl realAction2;
        InterfaceC282640Avj realAction3;
        InterfaceC282640Avj realAction4;
        InterfaceC282640Avj realAction5;
        Fragment fragmentSelf;
        ILiveRoomService iLiveRoomServiceRoomService;
        Bundle arguments;
        InterfaceC282640Avj realAction6;
        Fragment fragmentSelf2;
        InterfaceC282640Avj realAction7;
        Fragment fragmentSelf3;
        Bundle arguments2;
        ILiveRoomService iLiveRoomServiceRoomService2;
        long id;
        Bundle arguments3;
        InterfaceC282640Avj realAction8;
        Fragment fragmentSelf4;
        InterfaceC282640Avj realAction9;
        Fragment fragmentSelf5;
        Bundle arguments4;
        Bundle bundle;
        String ownerUserIdString;
        String string;
        InterfaceC282640Avj realAction10;
        Fragment fragmentSelf6;
        Bundle arguments5;
        InterfaceC1640410sgG liveGiftPlayControllerManager;
        long id2;
        super.playLive();
        DetailFeedManager detailFeedManager = DetailFeedManager.LIZ;
        Context context = getMContext();
        detailFeedManager.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        if (DetailFeedManager.LIZ().isLiveDetailActivity(context)) {
            Room mRoomStruct = getMRoomStruct();
            if (mRoomStruct != null) {
                id2 = mRoomStruct.getId();
            } else {
                id2 = -1;
            }
            updateLiveRoomId(id2);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playLive() called");
        sb.append(this);
        sb.append(':');
        sb.append(this.liveRoomFragment);
        sb.append(':');
        sb.append(getMRoomStruct());
        sb.append(':');
        Room mRoomStruct2 = getMRoomStruct();
        Bundle arguments6 = null;
        if (mRoomStruct2 != null) {
            lValueOf = Long.valueOf(mRoomStruct2.getRoomId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        StringBuilderCache.release(sb);
        if (this.liveRoomFragment != null && (getMContext() instanceof FragmentActivity)) {
            Lazy lazy = ServiceCache.LIZ;
            ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService();
            if (liveService != null && (liveGiftPlayControllerManager = liveService.getLiveGiftPlayControllerManager()) != null) {
                liveGiftPlayControllerManager.LIZIZ(getMContext().hashCode(), (LifecycleOwner) getMContext());
            }
        }
        Room mRoomStruct3 = getMRoomStruct();
        if (mRoomStruct3 != null) {
            InterfaceC282640Avj interfaceC282640Avj = this.liveRoomFragment;
            if (interfaceC282640Avj != null && (realAction10 = interfaceC282640Avj.getRealAction()) != null && (fragmentSelf6 = realAction10.self()) != null && (arguments5 = fragmentSelf6.getArguments()) != null) {
                arguments5.putString("anchor_id", mRoomStruct3.getOwnerUserIdString());
            }
            JSONObject jSONObject = this.jsonExtra;
            Room mRoomStruct4 = getMRoomStruct();
            if (mRoomStruct4 != null) {
                ownerUserIdString = mRoomStruct4.getOwnerUserIdString();
            } else {
                ownerUserIdString = null;
            }
            jSONObject.put("anchor_id", ownerUserIdString);
            JSONObject jSONObject2 = this.jsonExtra;
            Room mRoomStruct5 = getMRoomStruct();
            if (mRoomStruct5 != null) {
                string = Long.valueOf(mRoomStruct5.getId()).toString();
            } else {
                string = null;
            }
            jSONObject2.put("room_id", string);
        }
        InterfaceC282640Avj interfaceC282640Avj2 = this.liveRoomFragment;
        if (interfaceC282640Avj2 != null && (realAction9 = interfaceC282640Avj2.getRealAction()) != null && (fragmentSelf5 = realAction9.self()) != null && (arguments4 = fragmentSelf5.getArguments()) != null && (bundle = arguments4.getBundle("live.intent.extra.ENTER_LIVE_EXTRA")) != null) {
            bundle.putLong("live.intent.extra.LOAD_DURATION", SystemClock.elapsedRealtime());
        }
        if (!this.isVHSelected) {
            long id3 = 0;
            if (enableDetailPreEnterRoom()) {
                Lazy lazy2 = ServiceCache.LIZ;
                ILiveService liveService2 = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService();
                if (liveService2 != null && (iLiveRoomServiceRoomService2 = liveService2.roomService()) != null) {
                    Room mRoomStruct6 = getMRoomStruct();
                    if (mRoomStruct6 != null) {
                        id = mRoomStruct6.getId();
                    } else {
                        id = 0;
                    }
                    InterfaceC282640Avj interfaceC282640Avj3 = this.liveRoomFragment;
                    if (interfaceC282640Avj3 != null && (realAction8 = interfaceC282640Avj3.getRealAction()) != null && (fragmentSelf4 = realAction8.self()) != null) {
                        arguments3 = fragmentSelf4.getArguments();
                    } else {
                        arguments3 = null;
                    }
                    iLiveRoomServiceRoomService2.preEnterRoom(id, arguments3);
                }
            }
            if (enableDetailMultiPlayer()) {
                InterfaceC282640Avj interfaceC282640Avj4 = this.liveRoomFragment;
                if (interfaceC282640Avj4 != null && (realAction7 = interfaceC282640Avj4.getRealAction()) != null && (fragmentSelf3 = realAction7.self()) != null && (arguments2 = fragmentSelf3.getArguments()) != null) {
                    arguments2.putBoolean("key_extra_pull_stream_mute", true);
                }
                Lazy lazy3 = ServiceCache.LIZ;
                ILiveService liveService3 = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService();
                if (liveService3 != null && (iLiveRoomServiceRoomService = liveService3.roomService()) != null) {
                    Room mRoomStruct7 = getMRoomStruct();
                    if (mRoomStruct7 != null) {
                        id3 = mRoomStruct7.getId();
                    }
                    InterfaceC282640Avj interfaceC282640Avj5 = this.liveRoomFragment;
                    if (interfaceC282640Avj5 != null && (realAction6 = interfaceC282640Avj5.getRealAction()) != null && (fragmentSelf2 = realAction6.self()) != null) {
                        arguments = fragmentSelf2.getArguments();
                    } else {
                        arguments = null;
                    }
                    iLiveRoomServiceRoomService.preEnterRoom(id3, arguments);
                }
            }
        }
        if (!enableDetailMultiPlayer() || this.onPause || this.isVHSelected) {
            InterfaceC282640Avj interfaceC282640Avj6 = this.liveRoomFragment;
            if (interfaceC282640Avj6 != null && (realAction5 = interfaceC282640Avj6.getRealAction()) != null && (fragmentSelf = realAction5.self()) != null) {
                arguments6 = fragmentSelf.getArguments();
            }
            initRoomParamsProduceManager(arguments6);
            InterfaceC282640Avj interfaceC282640Avj7 = this.liveRoomFragment;
            if (interfaceC282640Avj7 != null && (realAction4 = interfaceC282640Avj7.getRealAction()) != null) {
                realAction4.Pn();
            }
            if (this.mHasAdd) {
                InterfaceC282640Avj interfaceC282640Avj8 = this.liveRoomFragment;
                if (interfaceC282640Avj8 != null && (realAction3 = interfaceC282640Avj8.getRealAction()) != null) {
                    realAction3.e7(getActionType());
                }
            } else {
                commonInitLiveFragment(getMContext());
            }
            InterfaceC282640Avj interfaceC282640Avj9 = this.liveRoomFragment;
            if (interfaceC282640Avj9 != null && (realAction = interfaceC282640Avj9.getRealAction()) != null && (currentFragment = realAction.getCurrentFragment()) != null && (realAction2 = currentFragment.getRealAction()) != null) {
                realAction2.setUserVisibleHint(true);
            }
        }
        InterfaceC927480a8N interfaceC927480a8N = this.detailLivePreviewContainer;
        if (interfaceC927480a8N != null) {
            interfaceC927480a8N.LIZLLL();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x042d A[PHI: r1
      0x042d: PHI (r1v67 java.lang.String) = (r1v66 java.lang.String), (r1v71 java.lang.String) binds: [B:89:0x02a0, B:87:0x029a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02b9  */
    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void bindView() {
        /*
            Method dump skipped, instructions count: 1137
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.viewholder.DetailFeedLiveViewHolder.bindView():void");
    }

    public final void setCurIndex(int i) {
        this.curIndex = i;
    }

    private final FragmentManager getFragmentManager(FragmentActivity fragmentActivity) {
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        return supportFragmentManager;
    }

    @Subscribe
    public final void onDeleteAwemeEvent(DeleteAwemeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.mHasAdd = false;
        this.mHasTriggeredDislike = true;
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void scrollStateForNextViewHolder(int i) {
        InterfaceC927480a8N interfaceC927480a8N = this.detailLivePreviewContainer;
        if (interfaceC927480a8N != null) {
            interfaceC927480a8N.LIZ(i, "scrollStateForNextViewHolder");
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void scrollStateForPreviousViewHolder(int i) {
        InterfaceC927480a8N interfaceC927480a8N = this.detailLivePreviewContainer;
        if (interfaceC927480a8N != null) {
            interfaceC927480a8N.LIZ(i, "scrollStateForPreviousViewHolder");
        }
    }

    private final void updateLiveRoomId(long j) {
        DetailFeedManager detailFeedManager = DetailFeedManager.LIZ;
        Context mContext = getMContext();
        detailFeedManager.getClass();
        if (DetailFeedManager.LIZIZ(mContext)) {
            C928740aAP.LIZ = j;
        }
    }

    @Subscribe
    public final void onLaunchLiveActivityEvent(C2267001DhX event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.isVHSelected && this.curLiveIsPlaying) {
            tryPauseLive(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public void resumeFeedPlay(Aweme aweme) {
        if (LiveSearchSlideJerkOptAB.LIZ()) {
            prePlayLive();
        }
        boolean z = C927510a8Q.LIZ;
        C927510a8Q.LIZ(LiveExternalTaskScene.START_LIVE, new Runnable() { // from class: X.0a8C
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DetailFeedLiveViewHolder detailFeedLiveViewHolder = this.a;
                if (detailFeedLiveViewHolder.mHasTriggeredDislike) {
                    detailFeedLiveViewHolder.bind(detailFeedLiveViewHolder.getMAweme());
                    this.a.mHasTriggeredDislike = false;
                }
                this.a.playLive();
                this.a.onPause = false;
            }
        });
    }

    public final boolean adaptFullScreen(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (ToolUtils.isMiui() && Build.VERSION.SDK_INT >= 28 && !C14HE.LJIJ(context)) {
            int i = C14HE.LJIIL;
            C920003bv.LIZ.getClass();
            if (C14HE.LJIILIIL) {
                return true;
            }
        }
        int i2 = C14HE.LJIIL;
        C920003bv.LIZ.getClass();
        return !C14HE.LJIILIIL;
    }

    public final void tryPrePauseLive(boolean z) {
        InterfaceC282640Avj interfaceC282640Avj;
        InterfaceC282640Avj realAction;
        InterfaceC275220Ajl currentFragment;
        InterfaceC275220Ajl realAction2;
        if (this.pageId == C927620a8b.LIZLLL && (interfaceC282640Avj = this.liveRoomFragment) != null && (realAction = interfaceC282640Avj.getRealAction()) != null && (currentFragment = realAction.getCurrentFragment()) != null && (realAction2 = currentFragment.getRealAction()) != null) {
            realAction2.mutePlayerClient(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetailFeedLiveViewHolder(VideoViewHolderProducerParams params) {
        super(params.LIZ, params.LJ, params.LIZJ);
        Intrinsics.checkNotNullParameter(params, "params");
        this.params = params;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.v_w_res_0x7f0a921a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.mCoverView = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.geb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.mLiveContainer = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.jsonExtra = new JSONObject();
        this.curIndex = -1;
        this.eventType = "";
        this.isEnterCoverOpt$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 271));
        this.pageId = params.LJIIIZ;
        this.eventType = params.LJIIIIZZ;
        if (getMContext() instanceof FragmentActivity) {
            ((ComponentActivity) getMContext()).getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: X.0a88
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                    InterfaceC1640410sgG liveGiftPlayControllerManager;
                    Intrinsics.checkNotNullParameter(source, "source");
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        Lazy lazy = ServiceCache.LIZ;
                        ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService();
                        if (liveService != null && (liveGiftPlayControllerManager = liveService.getLiveGiftPlayControllerManager()) != null) {
                            liveGiftPlayControllerManager.release(this.a.getMContext().hashCode());
                        }
                    }
                }
            });
        }
    }

    private final String getEnterFromMerge(FeedParam feedParam) {
        String strLJJIIJ = this.eventType;
        if (TextUtils.equals(strLJJIIJ, "challenge")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("live_");
            sb.append(strLJJIIJ);
            strLJJIIJ = StringBuilderCache.release(sb);
        }
        if (TextUtils.equals(strLJJIIJ, "homepage_video_hotsoon")) {
            strLJJIIJ = "homepage_hot";
        }
        if (isSearchLiveAdType()) {
            return getSearchAdLiveEnterFromMerge(strLJJIIJ);
        }
        if (LiveAdSupportService.LJIJ().LIZ(getMAweme()) && !TextUtils.equals(this.eventType, "homepage_video_hotsoon")) {
            strLJJIIJ = CommonAdDataBaseUtils.LJJIIJ(getMAweme(), this.eventType);
        }
        if (feedParam.isCommerceHybridPage()) {
            return "order_center";
        }
        return strLJJIIJ;
    }

    private final String getSearchAdLiveEnterFromMerge(String str) {
        Long lValueOf;
        AwemeRawAd awemeRawAdLIZIZ;
        AdEventData adEventData;
        Aweme mAweme = getMAweme();
        if (mAweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(mAweme)) != null && (adEventData = awemeRawAdLIZIZ.getAdEventData()) != null) {
            lValueOf = Long.valueOf(adEventData.getDocId());
        } else {
            lValueOf = null;
        }
        if (C0G0D.LJII(lValueOf) > 0) {
            SearchAdParamsInterceptEnable.LIZ.getClass();
            if (SearchAdParamsInterceptEnable.LIZ() && C193I.LJIIJJI(this.eventType)) {
                return str;
            }
        }
        if (isEnterFromBrandLive()) {
            return "ad_feedslive_search";
        }
        return "ad_link_search";
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void bind(Aweme aweme) {
        InterfaceC1640410sgG liveGiftPlayControllerManager;
        super.bind(aweme);
        setMLiveCallBack(new InterfaceC1968007gZ() { // from class: X.0a8B
            @Override // X.InterfaceC1968007gZ
            public final void LIZ() {
            }

            @Override // X.InterfaceC1968007gZ
            public final boolean isPlaying() {
                return false;
            }

            @Override // X.InterfaceC1968007gZ
            public final void LIZIZ() {
                if (LiveSearchSlideJerkOptAB.LIZ()) {
                    this.LIZ.tryPrePauseLive(true);
                }
                boolean z = C927510a8Q.LIZ;
                LiveExternalTaskScene liveExternalTaskScene = LiveExternalTaskScene.STOP_LIVE;
                final DetailFeedLiveViewHolder detailFeedLiveViewHolder = this.LIZ;
                C927510a8Q.LIZ(liveExternalTaskScene, new Runnable() { // from class: X.0a8M
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        detailFeedLiveViewHolder.tryPauseLive(true);
                    }
                });
            }
        });
        if (this.liveRoomFragment != null && (getMContext() instanceof FragmentActivity)) {
            Lazy lazy = ServiceCache.LIZ;
            ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService();
            if (liveService != null && (liveGiftPlayControllerManager = liveService.getLiveGiftPlayControllerManager()) != null) {
                liveGiftPlayControllerManager.LIZIZ(getMContext().hashCode(), (LifecycleOwner) getMContext());
            }
        }
        EventBusWrapper.register(this);
    }

    private final void commonInitLiveFragment(Context context) {
        Fragment fragmentSelf;
        Bundle arguments;
        Fragment fragmentSelf2;
        Bundle arguments2;
        InterfaceC282640Avj interfaceC282640Avj = this.liveRoomFragment;
        if (interfaceC282640Avj != null) {
            InterfaceC282640Avj realAction = interfaceC282640Avj.getRealAction();
            if (realAction != null && (fragmentSelf2 = realAction.self()) != null && (arguments2 = fragmentSelf2.getArguments()) != null) {
                arguments2.putString("live.intent.extra.ENTER_TYPE", getActionType());
            }
            InterfaceC282640Avj realAction2 = interfaceC282640Avj.getRealAction();
            if (realAction2 != null && (fragmentSelf = realAction2.self()) != null && (arguments = fragmentSelf.getArguments()) != null) {
                arguments.putBoolean("key_extra_do_not_enter_room", false);
            }
            if (context instanceof FragmentActivity) {
                FragmentTransaction fragmentTransactionBeginTransaction = getFragmentManager((FragmentActivity) context).beginTransaction();
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                int id = this.mLiveContainer.getId();
                InterfaceC282640Avj realAction3 = interfaceC282640Avj.getRealAction();
                Intrinsics.checkNotNull(realAction3);
                fragmentTransactionBeginTransaction.replace(id, realAction3.self(), InterfaceC282640Avj.class.getSimpleName());
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                this.mHasAdd = true;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("replace fragment ");
                sb.append(this.mLiveContainer.getId());
                ALog.d("live_fragment_id", StringBuilderCache.release(sb));
            }
        }
    }

    private final void handleHotSoonSingleRowDraw(int i) throws JSONException {
        Aweme mAweme;
        Long lValueOf;
        if (AppContextManager.INSTANCE.isHotsoon() && ((Boolean) HotsoonRSingleRowAdEventAB.LIZ.getValue()).booleanValue() && (mAweme = getMAweme()) != null && mAweme.isAd() && AwemeRawAdExtensions.LIZIZ(mAweme) != null) {
            JSONObject jSONObject = new JSONObject();
            Room mRoomStruct = getMRoomStruct();
            String ownerUserIdString = null;
            if (mRoomStruct != null) {
                lValueOf = Long.valueOf(mRoomStruct.getRoomId());
            } else {
                lValueOf = null;
            }
            jSONObject.put("room_id", lValueOf);
            Room mRoomStruct2 = getMRoomStruct();
            if (mRoomStruct2 != null) {
                ownerUserIdString = mRoomStruct2.getOwnerUserIdString();
            }
            jSONObject.put("anchor_id", ownerUserIdString);
            adLogDetailLive$default(this, "show", null, 0L, jSONObject, 6, null);
            adGapInfoLog(mAweme, i);
            this.clickDelayTrackTask = Observable.timer(((Number) HotsoonRSingleRowDelayClickExperiment.LIZ.getValue()).intValue(), TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(this, jSONObject, 87), 143));
        }
    }

    private final void initRoomParamsProduceManager(Bundle bundle) {
        Lazy lazy = ServiceCache.LIZ;
        InterfaceC925600a5L interfaceC925600a5L = (InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class);
        if (interfaceC925600a5L == null || !((Boolean) interfaceC925600a5L.getLiveSettingValue("live_room_params_transfer", Boolean.TRUE)).booleanValue() || bundle == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        if (Intrinsics.areEqual(getActionType(), "click")) {
            hashSet.add(EntranceTag.TAG_DETAIL_SEARCH_CLICK);
        } else if (Intrinsics.areEqual(getActionType(), "draw")) {
            hashSet.add(EntranceTag.TAG_DETAIL_SEARCH_DRAW);
        }
        Object mAweme = getMAweme();
        if (mAweme == null) {
            mAweme = getMRoomStruct();
        }
        RoomParamsProduceManager roomParamsProduceManager = new RoomParamsProduceManager();
        roomParamsProduceManager.addRoomParamsProducers(CollectionsKt__CollectionsKt.mutableListOf(new C923110a1K(mAweme), new C922390a0A(mAweme), new C923120a1L(mAweme), new C923130a1M(mAweme), new C922380a09(mAweme), new C923080a1H(mAweme), new C923150a1O(mAweme), new C923140a1N(mAweme)));
        Function2<Set<?>, Bundle, Unit> onPutRoomParams = roomParamsProduceManager.getOnPutRoomParams();
        if (onPutRoomParams != null) {
            onPutRoomParams.invoke(hashSet, bundle);
        }
        this.mProduceManager = roomParamsProduceManager;
    }

    private final void logClickInnerFlow(boolean z) throws JSONException {
        String creativeIdStr;
        List<String> urlList;
        Long creativeId;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        UrlModel clickTrackUrlList;
        AwemeRawAd awemeRawAdLIZIZ4;
        Aweme mAweme = getMAweme();
        if (mAweme == null || (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(mAweme)) == null || (creativeIdStr = awemeRawAdLIZIZ4.getCreativeIdStr()) == null) {
            creativeIdStr = "";
        }
        C21403418ij.LIZJ(creativeIdStr, this.jsonExtra);
        adLogDetailLive$default(this, "click", UGCMonitor.TYPE_VIDEO, 0L, this.jsonExtra, 4, null);
        ISendTrackService iSendTrackServiceLJIIIIZZ = C21400218iD.LJIIIIZZ();
        Aweme aweme = getAweme();
        String logExtra = null;
        if (aweme != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (clickTrackUrlList = awemeRawAdLIZIZ3.getClickTrackUrlList()) != null) {
            urlList = clickTrackUrlList.getUrlList();
        } else {
            urlList = null;
        }
        Aweme aweme2 = getAweme();
        if (aweme2 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
            creativeId = awemeRawAdLIZIZ2.getCreativeId();
        } else {
            creativeId = null;
        }
        Aweme aweme3 = getAweme();
        if (aweme3 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme3)) != null) {
            logExtra = awemeRawAdLIZIZ.getLogExtra();
        }
        ((SendTrackServiceImpl) iSendTrackServiceLJIIIIZZ).track("click", urlList, creativeId, logExtra);
        if (z) {
            adLogDetailLive$default(this, "live_click_source", null, 0L, this.jsonExtra, 6, null);
        } else {
            adLogDetailLive$default(this, "live_click_source", UGCMonitor.TYPE_VIDEO, 0L, this.jsonExtra, 4, null);
        }
    }

    public final void tryPauseLive(boolean z) {
        Long lValueOf;
        InterfaceC275220Ajl currentFragment;
        Aweme aweme;
        String aid;
        IPendantFactory iPendantFactoryLJII;
        IVideoPendant iVideoPendantLIZIZ;
        if (AppContextManager.INSTANCE.isDouyinLite() && (aweme = getAweme()) != null && (aid = aweme.getAid()) != null && (iPendantFactoryLJII = PendantFactoryImpl.LJII()) != null && (iVideoPendantLIZIZ = iPendantFactoryLJII.LIZIZ()) != null) {
            iVideoPendantLIZIZ.onStopPlayLive(aid);
        }
        EventBusWrapper.post(new C927100a7l(false));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryPauseLive() called, ");
        Room mRoomStruct = getMRoomStruct();
        if (mRoomStruct != null) {
            lValueOf = Long.valueOf(mRoomStruct.getRoomId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        StringBuilderCache.release(sb);
        if (this.pageId == C927620a8b.LIZLLL) {
            InterfaceC282640Avj interfaceC282640Avj = this.liveRoomFragment;
            if (interfaceC282640Avj != null) {
                ILiveService liveService = TTLiveService.getLiveService();
                if (((liveService != null && Intrinsics.areEqual(liveService.getLiveSettingValue("live_search_end_reason", Boolean.FALSE), Boolean.TRUE)) || this.canDetailPreview) && z) {
                    InterfaceC282640Avj realAction = interfaceC282640Avj.getRealAction();
                    if (realAction != null) {
                        realAction.stopRoom("detailScroll");
                    }
                } else {
                    InterfaceC282640Avj realAction2 = interfaceC282640Avj.getRealAction();
                    if (realAction2 != null) {
                        realAction2.stopRoom("finalCleanUp");
                    }
                }
                InterfaceC282640Avj realAction3 = interfaceC282640Avj.getRealAction();
                if (realAction3 != null && (currentFragment = realAction3.getCurrentFragment()) != null) {
                    currentFragment.setUserVisibleHint(false);
                }
            }
            updateLiveRoomId(-1L);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onViewHolderSelected(int i) throws JSONException {
        InterfaceC282640Avj interfaceC282640Avj;
        InterfaceC282640Avj realAction;
        InterfaceC275220Ajl currentFragment;
        InterfaceC275220Ajl realAction2;
        String ownerUserIdString;
        String string;
        String liveActionExtra;
        long id;
        Aweme aweme;
        User author;
        Aweme aweme2;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        String creativeIdStr;
        AwemeRawAd awemeRawAdLIZIZ3;
        String creativeIdStr2;
        AwemeRawAd awemeRawAdLIZIZ4;
        AwemeRawAd awemeRawAdLIZIZ5;
        boolean zIsDetached;
        Fragment fragmentSelf;
        Fragment fragmentSelf2;
        InterfaceC282640Avj realAction3;
        InterfaceC282640Avj realAction4;
        InterfaceC275220Ajl currentFragment2;
        InterfaceC282640Avj realAction5;
        Fragment fragmentSelf3;
        Bundle arguments;
        super.onViewHolderSelected(i);
        InterfaceC927480a8N interfaceC927480a8N = this.detailLivePreviewContainer;
        if (interfaceC927480a8N != null) {
            interfaceC927480a8N.LIZIZ();
        }
        this.isVHSelected = true;
        if (TextUtils.equals(getActionType(), "draw")) {
            InterfaceC282640Avj interfaceC282640Avj2 = this.liveRoomFragment;
            if (interfaceC282640Avj2 != null && (realAction5 = interfaceC282640Avj2.getRealAction()) != null && (fragmentSelf3 = realAction5.self()) != null && (arguments = fragmentSelf3.getArguments()) != null) {
                arguments.putLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", System.currentTimeMillis());
            }
            handleHotSoonSingleRowDraw(i);
        }
        InterfaceC282640Avj interfaceC282640Avj3 = this.liveRoomFragment;
        if (interfaceC282640Avj3 != null && (realAction4 = interfaceC282640Avj3.getRealAction()) != null && (currentFragment2 = realAction4.getCurrentFragment()) != null) {
            currentFragment2.setUserVisibleHint(true);
        }
        if (enableDetailMultiPlayer()) {
            if (this.mHasAdd) {
                InterfaceC282640Avj interfaceC282640Avj4 = this.liveRoomFragment;
                if (interfaceC282640Avj4 != null && (realAction3 = interfaceC282640Avj4.getRealAction()) != null) {
                    realAction3.e7(getActionType());
                }
                final InterfaceC282640Avj interfaceC282640Avj5 = this.liveRoomFragment;
                if (interfaceC282640Avj5 != null) {
                    InterfaceC282640Avj realAction6 = interfaceC282640Avj5.getRealAction();
                    if (realAction6 != null && (fragmentSelf2 = realAction6.self()) != null) {
                        zIsDetached = fragmentSelf2.isDetached();
                    } else {
                        zIsDetached = false;
                    }
                    InterfaceC282640Avj realAction7 = interfaceC282640Avj5.getRealAction();
                    if (realAction7 != null && (fragmentSelf = realAction7.self()) != null && fragmentSelf.isAdded() && !zIsDetached) {
                        setFragmentLifecycleResume(interfaceC282640Avj5, getMContext());
                    } else {
                        TimonTransmit.android_view_View_post(this.mLiveContainer, new Runnable() { // from class: X.0a8H
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                DetailFeedLiveViewHolder detailFeedLiveViewHolder = this.a;
                                detailFeedLiveViewHolder.setFragmentLifecycleResume(interfaceC282640Avj5, detailFeedLiveViewHolder.getMContext());
                            }
                        });
                    }
                }
            } else {
                commonInitLiveFragment(getMContext());
            }
        }
        if (isSearchLiveAdType()) {
            EventBusWrapper.post(new LiveCommentHideEvent());
            JSONObject jSONObject = this.jsonExtra;
            Room mRoomStruct = getMRoomStruct();
            AwemeRawAd awemeRawAdLIZIZ6 = null;
            if (mRoomStruct != null) {
                ownerUserIdString = mRoomStruct.getOwnerUserIdString();
            } else {
                ownerUserIdString = null;
            }
            jSONObject.put("anchor_id", ownerUserIdString);
            JSONObject jSONObject2 = this.jsonExtra;
            Room mRoomStruct2 = getMRoomStruct();
            if (mRoomStruct2 != null) {
                string = Long.valueOf(mRoomStruct2.getId()).toString();
            } else {
                string = null;
            }
            jSONObject2.put("room_id", string);
            if (!getVHPreviewContext().I) {
                this.jsonExtra.put("action_type", "draw");
                Aweme mAweme = getMAweme();
                if (mAweme == null || (awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(mAweme)) == null || (creativeIdStr2 = awemeRawAdLIZIZ5.getCreativeIdStr()) == null) {
                    creativeIdStr2 = "";
                }
                C21403418ij.LIZJ(creativeIdStr2, this.jsonExtra);
                adLogDetailLive$default(this, "show", null, 0L, this.jsonExtra, 6, null);
                adGapInfoLog(getAweme(), i);
                Aweme aweme3 = getAweme();
                if (aweme3 != null && (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme3)) != null) {
                    C1570310qrC.LIZIZ.LIZ("show", awemeRawAdLIZIZ4.getTrackUrlList(), awemeRawAdLIZIZ4.getCreativeId(), awemeRawAdLIZIZ4.getLogExtra());
                }
            }
            if (isEnterFromBiddingLive()) {
                ISearchAdDataService iSearchAdDataServiceLJI = SearchAdDataService.LJI();
                Aweme aweme4 = getAweme();
                if (aweme4 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme4)) != null) {
                    creativeIdStr = awemeRawAdLIZIZ3.getCreativeIdStr();
                } else {
                    creativeIdStr = null;
                }
                iSearchAdDataServiceLJI.LJFF(System.currentTimeMillis(), creativeIdStr);
            }
            C19GM c19gm = C928880aAd.LIZ;
            if (c19gm.LIZIZ() != null) {
                Aweme aweme5 = getAweme();
                if (aweme5 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme5)) != null) {
                    liveActionExtra = awemeRawAdLIZIZ2.getLiveActionExtra();
                } else {
                    liveActionExtra = null;
                }
                Aweme aweme6 = getAweme();
                if (aweme6 != null && aweme6.getAuthor() != null && (aweme = getAweme()) != null && (author = aweme.getAuthor()) != null && author.isLive() && !TextUtils.isEmpty(liveActionExtra) && (aweme2 = getAweme()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
                    awemeRawAdLIZIZ.setActionExtra(liveActionExtra);
                }
                InterfaceC927250a80 interfaceC927250a80LIZIZ = c19gm.LIZIZ();
                if (interfaceC927250a80LIZIZ != null) {
                    Room mRoomStruct3 = getMRoomStruct();
                    if (mRoomStruct3 != null) {
                        id = mRoomStruct3.getId();
                    } else {
                        id = 0;
                    }
                    Aweme aweme7 = getAweme();
                    if (aweme7 != null) {
                        awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(aweme7);
                    }
                    interfaceC927250a80LIZIZ.putFeedRawAdStr(id, GsonUtil.toJson(awemeRawAdLIZIZ6));
                }
            }
        }
        if (!getVHPreviewContext().I) {
            this.jsonExtra.put("action_type", "draw");
            if (isEnterFromBrandLive()) {
                logClickInnerFlow(false);
            } else if (isEnterFromBiddingLive()) {
                logClickInnerFlow(true);
            }
        }
        if (getVHPreviewContext().I) {
            this.isFromOutflowClickForShop = true;
            getVHPreviewContext().I = false;
        }
        if (enableDetailMultiPlayer() && (interfaceC282640Avj = this.liveRoomFragment) != null && (realAction = interfaceC282640Avj.getRealAction()) != null && (currentFragment = realAction.getCurrentFragment()) != null && (realAction2 = currentFragment.getRealAction()) != null) {
            realAction2.mutePlayerClient(false);
        }
        markLiveRead();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewHolderSelected position:");
        sb.append(i);
        sb.append(",  ");
        sb.append(hashCode());
        C0ZTD.LIZIZ("FeedLiveNewViewHolder", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void bind(Aweme aweme, int i) {
        this.curIndex = i;
        LiveInitAssistant liveInitAssistant = LiveInitAssistant.INSTANCE;
        String scene = this.eventType;
        long j = this.pageId;
        liveInitAssistant.getClass();
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!LiveInitAssistant.LJIILJJIL && LiveInitAssistant.LJ == null) {
            LiveInitAssistant.LJ = new C20458914um(scene, j, i);
        }
        bind(aweme);
    }

    public final void setFragmentLifecycleResume(InterfaceC282640Avj interfaceC282640Avj, Context context) {
        boolean zIsDetached;
        Fragment fragmentSelf;
        Fragment fragmentSelf2;
        Fragment fragmentSelf3;
        InterfaceC282640Avj realAction = interfaceC282640Avj.getRealAction();
        if (realAction != null && (fragmentSelf3 = realAction.self()) != null) {
            zIsDetached = fragmentSelf3.isDetached();
        } else {
            zIsDetached = false;
        }
        InterfaceC282640Avj realAction2 = interfaceC282640Avj.getRealAction();
        if (realAction2 != null && (fragmentSelf = realAction2.self()) != null && fragmentSelf.isAdded() && !zIsDetached && (context instanceof FragmentActivity)) {
            FragmentTransaction fragmentTransactionBeginTransaction = getFragmentManager((FragmentActivity) context).beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            InterfaceC282640Avj realAction3 = interfaceC282640Avj.getRealAction();
            if (realAction3 != null) {
                fragmentSelf2 = realAction3.self();
            } else {
                fragmentSelf2 = null;
            }
            Intrinsics.checkNotNull(fragmentSelf2);
            fragmentTransactionBeginTransaction.setMaxLifecycle(fragmentSelf2, Lifecycle.State.RESUMED);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    private final void adGapInfoLog(Aweme aweme, int i) {
        AwemeRawAd awemeRawAdLIZIZ;
        long jLongValue;
        Object objCreateFailure;
        int iIntValue;
        Integer originalItemGap;
        if (aweme == null || !aweme.isAd() || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || !awemeRawAdLIZIZ.isFirstShow) {
            return;
        }
        Long adId = awemeRawAdLIZIZ.getAdId();
        if (adId != null) {
            jLongValue = adId.longValue();
        } else {
            jLongValue = 0;
        }
        String creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
        String str = "";
        if (creativeIdStr == null) {
            creativeIdStr = "";
        }
        try {
            String str2 = aweme.extraInfo;
            if (str2 == null) {
                str2 = "";
            }
            objCreateFailure = new JSONObject(str2);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.vie.det27", "adgapil", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        String strOptString = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JSONObject jSONObject = (JSONObject) objCreateFailure;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("item_pitaya_param");
        }
        IAdGapInfoLogService iAdGapInfoLogServiceLIZJ = AdGapInfoLogUtils.LIZJ();
        String aid = aweme.getAid();
        if (aid != null) {
            str = aid;
        }
        String strValueOf = String.valueOf(jLongValue);
        String logExtra = awemeRawAdLIZIZ.getLogExtra();
        boolean zIsHardAd = awemeRawAdLIZIZ.isHardAd();
        int awemeType = aweme.getAwemeType();
        ClientAdsStrategy clientAdsStrategy = awemeRawAdLIZIZ.clientAdsStrategy;
        if (clientAdsStrategy != null && (originalItemGap = clientAdsStrategy.getOriginalItemGap()) != null) {
            iIntValue = originalItemGap.intValue();
        } else {
            iIntValue = 0;
        }
        iAdGapInfoLogServiceLIZJ.LIZIZ(new C13HE(str, strValueOf, creativeIdStr, logExtra, zIsHardAd ? 1 : 0, awemeType, iIntValue, aweme.getPullType(), aweme.getRequestId(), AwemeExtensionsKt.LIZLLL(aweme).getType(), i, System.currentTimeMillis(), strOptString), awemeRawAdLIZIZ.getRit(), Integer.valueOf(AdReRankFeedMode.VIDEO_IN_FEED.getMode()));
        awemeRawAdLIZIZ.isFirstShow = false;
    }

    private final void adLogDetailLive(String str, String str2, long j, JSONObject jSONObject) throws JSONException {
        int i;
        boolean z;
        Aweme mAweme = getMAweme();
        int searchPosition = -1;
        if (mAweme != null) {
            i = mAweme.originSearchPosition;
        } else {
            i = -1;
        }
        Aweme mAweme2 = getMAweme();
        if (mAweme2 != null) {
            searchPosition = mAweme2.getSearchPosition();
        }
        if (jSONObject != null) {
            jSONObject.put("init_pos", i);
            jSONObject.put("show_pos", searchPosition);
            if (searchPosition != i) {
                z = true;
            } else {
                z = false;
            }
            jSONObject.put("success_pitaya_re_rank", z);
        }
        C19810812Wh c19810812WhLIZ = C19810912Wi.LIZ();
        c19810812WhLIZ.LJ(getMAweme());
        c19810812WhLIZ.LIZ = "draw_ad";
        c19810812WhLIZ.LIZIZ = str;
        if (StringUtilsKt.isNonNullOrEmpty(str2)) {
            c19810812WhLIZ.LJIIIZ(str2);
        }
        if (j != 0) {
            c19810812WhLIZ.LIZLLL(j);
        }
        if (jSONObject != null) {
            c19810812WhLIZ.LIZIZ(jSONObject);
        }
        c19810812WhLIZ.LJIIJ(getContext());
    }

    public static /* synthetic */ void adLogDetailLive$default(DetailFeedLiveViewHolder detailFeedLiveViewHolder, String str, String str2, long j, JSONObject jSONObject, int i, Object obj) throws JSONException {
        long j2 = j;
        String str3 = str2;
        JSONObject jSONObject2 = null;
        if ((i & 2) != 0) {
            str3 = null;
        }
        if ((i & 4) != 0) {
            j2 = 0;
        }
        if ((i & 8) == 0) {
            jSONObject2 = jSONObject;
        }
        detailFeedLiveViewHolder.adLogDetailLive(str, str3, j2, jSONObject2);
    }
}
