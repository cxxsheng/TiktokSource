package com.ss.android.ugc.aweme.feed.viewholder;

import X.AbstractC927610a8a;
import X.C1232430i4E;
import X.C142S;
import X.C1627510sLS;
import X.C1653130t0m;
import X.C1655810t56;
import X.C1666706Xu;
import X.C1666806Xv;
import X.C1672530tW4;
import X.C1690660tzJ;
import X.C20210913vs;
import X.C2081007yn;
import X.C21629419e5;
import X.C916330ZqO;
import X.C920120ZwV;
import X.C920700ZxR;
import X.C922050Zzc;
import X.C925790a5e;
import X.C927620a8b;
import X.C927720a8l;
import X.C927800a8t;
import X.InterfaceC1067450dm8;
import X.InterfaceC1312030k8c;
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
import X.InterfaceC925600a5L;
import android.content.Context;
import android.view.Surface;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.collection.WeakContainer;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.bytedance.livesdk.impl.liveentrance.liveminimize.LiveMinimizeService;
import com.bytedance.livesdk.preview.AbsPreviewDelegateViewHolder;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class BaseFeedLiveViewHolder implements IFeedViewHolder, IFeedPlayerView, InterfaceC1654930t3g, InterfaceC1690540tz7 {
    public static final C927720a8l Companion = new Object() { // from class: X.0a8l
    };
    public final AbsPreviewDelegateViewHolder absDelegateViewHolder;
    public boolean enterLive;
    public boolean enterSmooth;
    public final Fragment fragment;
    public boolean isPlaying;
    public boolean leaveSmooth;
    public final InterfaceC2238708j8<C21629419e5> listener;
    public Aweme mAweme;
    public final Context mContext;
    public String mEnterMethodValue;
    public InterfaceC1968007gZ mLiveCallBack;
    public Room mRoomStruct;
    public final C1666806Xv mVMContext;
    public C922050Zzc unRecyclableData;
    public final View view;

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ void bind(Aweme aweme, int i) {
        bind(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ void bindStoryList(Aweme aweme, int i) {
        IFeedViewHolder.CC.$default$bindStoryList(this, aweme, i);
    }

    public void bindView() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ boolean blockCommonCleanModeEvent(boolean z) {
        return IFeedViewHolder.CC.$default$blockCommonCleanModeEvent(this, z);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ boolean canShowShareIcon(Aweme aweme) {
        return IFeedViewHolder.CC.$default$canShowShareIcon(this, aweme);
    }

    @Override // X.InterfaceC1654930t3g
    public void doAdaptation() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ boolean enableVideoPlay() {
        return IFeedViewHolder.CC.$default$enableVideoPlay(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void enterDislikeMode(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ void enterDislikeMode(boolean z, int i) {
        enterDislikeMode(z);
    }

    public void enterSeekBarMode(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public int getAwemeType() {
        return 101;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public boolean getCleanMode() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ String getCollectionType() {
        return IFeedViewHolder.CC.$default$getCollectionType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public InterfaceC1668730tPw getCommerceDelegate() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public int getContentType() {
        return 2;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ IFeedViewHolder getCurrentViewHolder() {
        return IFeedViewHolder.CC.$default$getCurrentViewHolder(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ InterfaceC1970007gt getDelegateP(Class cls) {
        return IFeedViewHolder.CC.$default$getDelegateP(this, cls);
    }

    public String getEnterFrom() {
        return "homepage_follow";
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ C1655810t56 getFeedFamiliarVM() {
        return IFeedViewHolder.CC.$default$getFeedFamiliarVM(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public IFeedPlayerView getFeedPlayerView() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ IFeedSlidesPhotosVM getFeedSlidesPhotosVM() {
        return IFeedViewHolder.CC.$default$getFeedSlidesPhotosVM(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public InterfaceC2195308c8 getFeedUGView() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ FeedItemFragmentVM getFeedVM() {
        return IFeedViewHolder.CC.$default$getFeedVM(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ Aweme getFromAweme() {
        return IFeedViewHolder.CC.$default$getFromAweme(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public /* synthetic */ InterfaceC19890912lM getInfoHudViewHolder() {
        return IFeedPlayerView.CC.$default$getInfoHudViewHolder(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public /* synthetic */ View getLivePlayerView() {
        return IFeedPlayerView.CC.$default$getLivePlayerView(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ String getOriginRequestId() {
        return IFeedViewHolder.CC.$default$getOriginRequestId(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ Aweme getOriginalAweme() {
        return getAweme();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ C1653130t0m getPreparePlayConfig() {
        return IFeedViewHolder.CC.$default$getPreparePlayConfig(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ View getRecommendLiveRootView() {
        return IFeedViewHolder.CC.$default$getRecommendLiveRootView(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public Surface getSurface() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ InterfaceC1067450dm8 getTrackNode() {
        return IFeedViewHolder.CC.$default$getTrackNode(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ VideoItemParams getVideoItemParams() {
        return IFeedViewHolder.CC.$default$getVideoItemParams(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public InterfaceC1653220t0v getVideoPlayerView() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public View getVideoView() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final /* synthetic */ Integer getVideoViewBackGroundColor() {
        return IFeedPlayerView.CC.$default$getVideoViewBackGroundColor(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ IFeedViewHolder getViewHolderByAwemeId(String str) {
        return IFeedViewHolder.CC.$default$getViewHolderByAwemeId(this, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public int getViewHolderType() {
        return 2;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ Aweme getWrappedOriginalAweme() {
        return getOriginalAweme();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
        return OnUIPlayListener.CC.$default$getWrapperedListener(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void handleDoubleClick(Aweme aweme) {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ void handlePageResume() {
        IFeedViewHolder.CC.$default$handlePageResume(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ void handlePauseP(C1690660tzJ c1690660tzJ) {
        IFeedViewHolder.CC.$default$handlePauseP(this, c1690660tzJ);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ void handleResumeP(C1690660tzJ c1690660tzJ) {
        IFeedViewHolder.CC.$default$handleResumeP(this, c1690660tzJ);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ String hashOfVideoView() {
        return IFeedViewHolder.CC.$default$hashOfVideoView(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final /* synthetic */ Boolean isCopyRightLongVideoAndNeedShowBackground(Aweme aweme) {
        return Boolean.FALSE;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ boolean isIMScene() {
        return IFeedViewHolder.CC.$default$isIMScene(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ boolean isInDislikeMode() {
        return IFeedViewHolder.CC.$default$isInDislikeMode(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public boolean isTextureAvailable() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public void makeTexturePaused(boolean z) {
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
    public void onBuffering(boolean z) {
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
    public void onDecoderBuffering(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ void onExitGuestMode() {
        IFeedViewHolder.CC.$default$onExitGuestMode(this);
    }

    public void onFeedPlayCompleted(int i) {
    }

    public void onFeedRenderReady() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public void onFeedResumePlay() {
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
    public void onInstantiateItem() {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
        OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
        OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
    }

    @Override // X.InterfaceC1690540tz7
    public void onPageLiveSelected() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ void onPanelHandlePageResume() {
        IFeedViewHolder.CC.$default$onPanelHandlePageResume(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onPause() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPausePlay(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPlayCompleted(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompleted(String str, int i) {
        OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPlayCompletedFirstTime(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPlayFailed(MediaError mediaError) {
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
    public void onPlayProgressChange(float f) {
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
    public /* synthetic */ void onPreScrolled() {
        IFeedViewHolder.CC.$default$onPreScrolled(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPreparePlay(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onProgressBarStateChanged(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ void onRecycle() {
        IFeedViewHolder.CC.$default$onRecycle(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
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
    public void onRenderReady(PlayerEvent playerEvent) {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onResume() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onResumePlay(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ void onResumePlayInContinue(String str) {
        IFeedViewHolder.CC.$default$onResumePlayInContinue(this, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onRetryOnError(MediaError mediaError) {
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
    public /* synthetic */ void onStart() {
        IFeedViewHolder.CC.$default$onStart(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ void onStop() {
        IFeedViewHolder.CC.$default$onStop(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void onStoryAwemeExchangeEvent(C2081007yn c2081007yn) {
        IFeedViewHolder.CC.$default$onStoryAwemeExchangeEvent(this, c2081007yn);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ void onUserLeaveHint() {
        IFeedViewHolder.CC.$default$onUserLeaveHint(this);
    }

    public void onVSStart(long j) {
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
    public /* synthetic */ void onViewHolderDataChanged() {
        IFeedViewHolder.CC.$default$onViewHolderDataChanged(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ void onViewHolderStartToSettle(int i) {
        IFeedViewHolder.CC.$default$onViewHolderStartToSettle(i, this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void openCleanMode(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ void postEvent(Object obj) {
        IFeedViewHolder.CC.$default$postEvent(this, obj);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void privateFeedSuccess(C1672530tW4 c1672530tW4) {
    }

    public void registerDataContexts(Function1<? super Class<? extends C1627510sLS>, Unit> registerFun) {
        Intrinsics.checkNotNullParameter(registerFun, "registerFun");
    }

    public void registerWidgets(Function1<? super Class<? extends VHWidget>, Unit> registerAction) {
        Intrinsics.checkNotNullParameter(registerAction, "registerAction");
    }

    public void registerWidgetsEvents() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ void releasePlayer() {
        IFeedViewHolder.CC.$default$releasePlayer(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ void scrollStateForNextViewHolder(int i) {
        IFeedViewHolder.CC.$default$scrollStateForNextViewHolder(i, this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ void scrollStateForPreviousViewHolder(int i) {
        IFeedViewHolder.CC.$default$scrollStateForPreviousViewHolder(i, this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void setCurrentFrontierState(Long l) {
        IFeedViewHolder.CC.$default$setCurrentFrontierState(this, l);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ void setIsPageChangeDown(boolean z) {
        IFeedViewHolder.CC.$default$setIsPageChangeDown(this, z);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void setLastConnectionTime(Long l) {
        IFeedViewHolder.CC.$default$setLastConnectionTime(this, l);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void setLastDisconnectionTime(Long l) {
        IFeedViewHolder.CC.$default$setLastDisconnectionTime(this, l);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public /* synthetic */ void setResumePlay(boolean z) {
        IFeedPlayerView.CC.$default$setResumePlay(this, true);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void shareComplete(ShareCompleteEvent shareCompleteEvent) {
    }

    @Override // X.InterfaceC1690540tz7
    public void showLiveSkyLightTopContainer(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ boolean stopSamplePlayProgressWhenPlayCompleted() {
        return IFeedViewHolder.CC.$default$stopSamplePlayProgressWhenPlayCompleted(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ void tryStartAnimationWhenScrolledIdle(int i) {
        IFeedViewHolder.CC.$default$tryStartAnimationWhenScrolledIdle(i, this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ void updateStatisticInfo(Map map, int i) {
        IFeedViewHolder.CC.$default$updateStatisticInfo(this, map, i);
    }

    public final AbsPreviewDelegateViewHolder getAbsDelegateViewHolder() {
        return this.absDelegateViewHolder;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public Aweme getAweme() {
        return this.mAweme;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public Context getContext() {
        return this.mContext;
    }

    public final boolean getEnterLive() {
        return this.enterLive;
    }

    public final boolean getEnterSmooth() {
        return this.enterSmooth;
    }

    public InterfaceC1968007gZ getFeedLiveCallback() {
        return this.mLiveCallBack;
    }

    public final Fragment getFragment() {
        return this.fragment;
    }

    public final boolean getLeaveSmooth() {
        return this.leaveSmooth;
    }

    public final InterfaceC2238708j8<C21629419e5> getListener() {
        return this.listener;
    }

    public final Aweme getMAweme() {
        return this.mAweme;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final String getMEnterMethodValue() {
        return this.mEnterMethodValue;
    }

    public final InterfaceC1968007gZ getMLiveCallBack() {
        return this.mLiveCallBack;
    }

    public final Room getMRoomStruct() {
        return this.mRoomStruct;
    }

    public final C1666806Xv getMVMContext() {
        return this.mVMContext;
    }

    public final C922050Zzc getUnRecyclableData() {
        return this.unRecyclableData;
    }

    public final View getView() {
        return this.view;
    }

    public final boolean isPlaying() {
        return this.isPlaying;
    }

    public VHPreviewContext getVHPreviewContext() {
        return this.absDelegateViewHolder.LJIIZILJ;
    }

    public void stopPreview() {
        this.absDelegateViewHolder.LJJIIZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void tryStopAnimationWhenScrollStart() {
        C20210913vs.LIZIZ(1500L);
    }

    public final C916330ZqO getPageStateContext() {
        return (C916330ZqO) this.absDelegateViewHolder.LJI.LIZ(C916330ZqO.class);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onPageSelected() {
        this.enterLive = false;
        this.enterSmooth = false;
        playLive();
    }

    private final boolean shouldShowFeedLiveOptionDialog() {
        Lazy lazy = ServiceCache.LIZ;
        InterfaceC925600a5L interfaceC925600a5L = (InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class);
        if (interfaceC925600a5L == null || (((Number) interfaceC925600a5L.getLiveSettingValue("live_dislike_type", 0)).intValue() & 4) == 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onDestroyView() {
        this.absDelegateViewHolder.LJIILJJIL();
        if (Intrinsics.areEqual(this.mLiveCallBack, C927620a8b.LIZ().LIZ)) {
            C927620a8b.LIZ().LIZIZ(null);
        }
        if (this.fragment.getActivity() != null) {
            FragmentManager childFragmentManager = this.fragment.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.remove(this.mVMContext);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onPageScrolled() {
        WeakContainer<VideoViewHolder> weakContainer = VideoViewHolder.V3.get(this.mContext);
        if (weakContainer != null) {
            Iterator<VideoViewHolder> it = weakContainer.iterator();
            while (it.hasNext()) {
                VideoViewHolder next = it.next();
                Aweme aweme = next.mAweme;
                if (aweme != null) {
                    next.LJJIJL(aweme.getVideo());
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onViewHolderUnSelected() {
        InterfaceC1616790s4A<AbstractC927610a8a> interfaceC1616790s4AZk1;
        this.absDelegateViewHolder.LJIL();
        C1666706Xu c1666706Xu = (C1666706Xu) this.mVMContext.uV(C1666706Xu.class);
        if (c1666706Xu != null && (interfaceC1616790s4AZk1 = c1666706Xu.Zk1()) != null) {
            interfaceC1616790s4AZk1.LIZ(new AbstractC927610a8a() { // from class: X.0a8k
            });
        }
        C927800a8t.b.LIZ(LiveMinimizeService.class);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void unBind() {
        InterfaceC1616790s4A<AbstractC927610a8a> interfaceC1616790s4AZk1;
        this.absDelegateViewHolder.LJJIIZI();
        C1666706Xu c1666706Xu = (C1666706Xu) this.mVMContext.uV(C1666706Xu.class);
        if (c1666706Xu != null && (interfaceC1616790s4AZk1 = c1666706Xu.Zk1()) != null) {
            interfaceC1616790s4AZk1.LIZ(new AbstractC927610a8a() { // from class: X.0a8j
            });
        }
        if (Intrinsics.areEqual(this.mLiveCallBack, C927620a8b.LIZ().LIZ)) {
            C927620a8b.LIZ().LIZIZ(null);
        }
    }

    public final void logLivePlayFollowNotice() {
        Room room = this.mRoomStruct;
        if (room != null && room.getLiveRoomMode() == 5) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", getEnterFrom());
        eventMapBuilderNewBuilder.appendParam("notice_type", C142S.LIZ);
        eventMapBuilderNewBuilder.appendParam("show_cnt", String.valueOf(C142S.LIZJ));
        eventMapBuilderNewBuilder.appendParam("yellow_dot_logid", C142S.LJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("live_play_page_notice", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder", "com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder", "logLivePlayFollowNotice", "()V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x005c A[PHI: r2
      0x005c: PHI (r2v4 boolean) = (r2v1 boolean), (r2v1 boolean), (r2v6 boolean) binds: [B:23:0x004d, B:25:0x0053, B:5:0x0009] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void playLive() {
        /*
            r3 = this;
            boolean r0 = X.C0ZTO.LIZ
            if (r0 == 0) goto L2d
            r2 = 1
            com.ss.android.ugc.aweme.live.ILiveOuterService r0 = com.ss.android.ugc.aweme.live.LiveOuterService.LLLLLLIL()
            if (r0 == 0) goto L5c
            r0.getStrategyOuterService()
            com.ss.android.ugc.aweme.live.UnifyStrategyOuterService r1 = com.ss.android.ugc.aweme.live.UnifyStrategyOuterService.LIZ
        L10:
            if (r2 == 0) goto L1e
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r3.mRoomStruct
            if (r0 == 0) goto L1e
            r0.init()
            if (r1 == 0) goto L1e
            r1.LJ(r0)
        L1e:
            com.bytedance.livesdk.preview.AbsPreviewDelegateViewHolder r0 = r3.absDelegateViewHolder
            r0.LJJIIJZLJL()
            X.0a8b r1 = X.C927620a8b.LIZ()
            X.07gZ r0 = r3.mLiveCallBack
            r1.LIZIZ(r0)
            return
        L2d:
            com.ss.android.ugc.aweme.live.ILiveOuterService r0 = com.ss.android.ugc.aweme.live.LiveOuterService.LLLLLLIL()
            if (r0 == 0) goto L5a
            com.ss.android.ugc.aweme.live.ILive r2 = r0.getLive()
            if (r2 == 0) goto L5a
            java.lang.String r1 = "live_search_bundle_inject"
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r0 = r2.getLiveSettingValue(r1, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L5a
            boolean r2 = r0.booleanValue()
        L49:
            com.ss.android.ugc.aweme.live.ILiveOuterService r0 = com.ss.android.ugc.aweme.live.LiveOuterService.LLLLLLIL()
            if (r0 == 0) goto L5c
            com.ss.android.ugc.aweme.live.ILive r0 = r0.getLive()
            if (r0 == 0) goto L5c
            X.0ZTJ r1 = r0.getStrategyOuterService()
            goto L10
        L5a:
            r2 = 0
            goto L49
        L5c:
            r1 = 0
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.viewholder.BaseFeedLiveViewHolder.playLive():void");
    }

    public final void setEnterLive(boolean z) {
        this.enterLive = z;
    }

    public final void setEnterSmooth(boolean z) {
        this.enterSmooth = z;
    }

    public final void setLeaveSmooth(boolean z) {
        this.leaveSmooth = z;
    }

    public final void setMAweme(Aweme aweme) {
        this.mAweme = aweme;
    }

    public final void setMLiveCallBack(InterfaceC1968007gZ interfaceC1968007gZ) {
        this.mLiveCallBack = interfaceC1968007gZ;
    }

    public final void setMRoomStruct(Room room) {
        this.mRoomStruct = room;
    }

    public final void setPlaying(boolean z) {
        this.isPlaying = z;
    }

    public final void setUnRecyclableData(C922050Zzc c922050Zzc) {
        this.unRecyclableData = c922050Zzc;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void setEnterMethodValue(String enterMethodValue) {
        Intrinsics.checkNotNullParameter(enterMethodValue, "enterMethodValue");
        this.mEnterMethodValue = enterMethodValue;
    }

    public final void setMEnterMethodValue(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mEnterMethodValue = str;
    }

    public final InterfaceC1312030k8c getLongPressAwemeListener(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!shouldShowFeedLiveOptionDialog()) {
            return null;
        }
        return new InterfaceC1312030k8c() { // from class: X.08Id
            @Override // X.InterfaceC1312030k8c
            public final void LIZ(float f, float f2) {
                if (!C10W6.LJIIIZ() && !ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                    CrashlyticsWrapper.log(4, "DislikeAwemeEvent", "BaseFeedLiveViewHolder post Event");
                    Context context2 = context;
                    if (context2 instanceof AnonymousClass1463) {
                        EventBusWrapper.post(new C1351460lAD(2, f, context2.hashCode(), f2, 3, true));
                    } else if (context2 instanceof InterfaceC1969107gk) {
                        EventBusWrapper.post(new C1351460lAD(3, f, context2.hashCode(), f2, 3, true));
                    } else {
                        EventBusWrapper.post(new C1351460lAD(1, f, context2.hashCode(), f2, 3, true));
                    }
                }
            }
        };
    }

    @Override // X.InterfaceC2236208ij
    public <T extends QViewModel> T getVM(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return (T) ViewModelProviders.of(this.fragment).get(modelClass);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onHolderPause(int i) {
        InterfaceC1616790s4A<AbstractC927610a8a> interfaceC1616790s4AZk1;
        this.absDelegateViewHolder.LJIILL(i);
        C1666706Xu c1666706Xu = (C1666706Xu) this.mVMContext.uV(C1666706Xu.class);
        if (c1666706Xu != null && (interfaceC1616790s4AZk1 = c1666706Xu.Zk1()) != null) {
            interfaceC1616790s4AZk1.LIZ(new AbstractC927610a8a() { // from class: X.0a8f
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public void resumeFeedPlay(Aweme aweme) {
        InterfaceC1616790s4A<AbstractC927610a8a> interfaceC1616790s4AZk1;
        C1666706Xu c1666706Xu = (C1666706Xu) this.mVMContext.uV(C1666706Xu.class);
        if (c1666706Xu != null && (interfaceC1616790s4AZk1 = c1666706Xu.Zk1()) != null) {
            interfaceC1616790s4AZk1.LIZ(new AbstractC927610a8a() { // from class: X.0a8h
            });
        }
        this.enterLive = false;
        this.enterSmooth = false;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onHolderResume(int i) {
        InterfaceC1616790s4A<AbstractC927610a8a> interfaceC1616790s4AZk1;
        this.absDelegateViewHolder.LJIIZILJ(i);
        C1666706Xu c1666706Xu = (C1666706Xu) this.mVMContext.uV(C1666706Xu.class);
        if (c1666706Xu != null && (interfaceC1616790s4AZk1 = c1666706Xu.Zk1()) != null) {
            interfaceC1616790s4AZk1.LIZ(new AbstractC927610a8a() { // from class: X.0a8g
            });
        }
        this.enterLive = false;
        this.enterSmooth = false;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onViewHolderSelected(int i) {
        Room room;
        InterfaceC1616790s4A<AbstractC927610a8a> interfaceC1616790s4AZk1;
        this.absDelegateViewHolder.LJIJJLI();
        C1666706Xu c1666706Xu = (C1666706Xu) this.mVMContext.uV(C1666706Xu.class);
        if (c1666706Xu != null && (interfaceC1616790s4AZk1 = c1666706Xu.Zk1()) != null) {
            interfaceC1616790s4AZk1.LIZ(new AbstractC927610a8a() { // from class: X.0a8i
            });
        }
        EventBusWrapper.post(new C1232430i4E(this.mAweme));
        if (C927800a8t.b.LIZ(LiveMinimizeService.class) != null && (room = this.mRoomStruct) != null) {
            room.getId();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void bind(Aweme aweme) {
        Long lValueOf;
        String nickName;
        Room roomLIZ;
        InterfaceC1616790s4A<AbstractC927610a8a> interfaceC1616790s4AZk1;
        Room roomLIZ2;
        User owner;
        Room roomLIZ3;
        C920120ZwV c920120ZwV;
        VHPreviewContext vHPreviewContext = this.absDelegateViewHolder.LJIIZILJ;
        C922050Zzc c920700ZxR = null;
        if ((vHPreviewContext instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContext) != null) {
            c920120ZwV.x2 = aweme;
        }
        VHPreviewContext vHPreviewContext2 = getVHPreviewContext();
        if (aweme != null && (roomLIZ3 = AwemeUtilsKt.LIZ(aweme)) != null) {
            lValueOf = Long.valueOf(roomLIZ3.getId());
        } else {
            lValueOf = null;
        }
        vHPreviewContext2.b = lValueOf;
        VHPreviewContext vHPreviewContext3 = getVHPreviewContext();
        if (aweme != null && (roomLIZ2 = AwemeUtilsKt.LIZ(aweme)) != null && (owner = roomLIZ2.getOwner()) != null) {
            nickName = owner.getNickName();
        } else {
            nickName = null;
        }
        vHPreviewContext3.H = nickName;
        AbsPreviewDelegateViewHolder absPreviewDelegateViewHolder = this.absDelegateViewHolder;
        if (aweme != null) {
            roomLIZ = AwemeUtilsKt.LIZ(aweme);
        } else {
            roomLIZ = null;
        }
        absPreviewDelegateViewHolder.LJIILIIL(roomLIZ);
        C1666706Xu c1666706Xu = (C1666706Xu) this.mVMContext.uV(C1666706Xu.class);
        if (c1666706Xu != null && (interfaceC1616790s4AZk1 = c1666706Xu.Zk1()) != null) {
            interfaceC1616790s4AZk1.LIZ(new AbstractC927610a8a() { // from class: X.0a8e
            });
        }
        if (aweme != null) {
            int iHashCode = aweme.hashCode();
            C925790a5e c925790a5e = (C925790a5e) ViewModelProviders.of(this.fragment).get(C925790a5e.class);
            c920700ZxR = new C920700ZxR();
            c925790a5e.getClass();
            if (c925790a5e.a.get(iHashCode) != null) {
                c920700ZxR = c925790a5e.a.get(iHashCode);
            } else {
                c925790a5e.a.put(iHashCode, c920700ZxR);
            }
        }
        this.unRecyclableData = c920700ZxR;
        this.enterLive = false;
        this.enterSmooth = false;
        this.mAweme = aweme;
        if (aweme != null) {
            this.mRoomStruct = AwemeUtilsKt.LIZ(aweme);
        }
        bindView();
    }

    public BaseFeedLiveViewHolder(final View view, final Fragment fragment, InterfaceC2238708j8<C21629419e5> interfaceC2238708j8) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.view = view;
        this.fragment = fragment;
        this.listener = interfaceC2238708j8;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.mContext = context;
        this.mEnterMethodValue = "click";
        C1666806Xv c1666806Xv = new C1666806Xv();
        this.mVMContext = c1666806Xv;
        FragmentManager childFragmentManager = fragment.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.add(c1666806Xv, "FeedLiveNewViewHolder");
        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        this.absDelegateViewHolder = new AbsPreviewDelegateViewHolder(fragment, view) { // from class: X.0a5o
            @Override // com.bytedance.livesdk.preview.AbsPreviewDelegateViewHolder
            public final void LJI() {
            }

            @Override // com.bytedance.livesdk.preview.AbsPreviewDelegateViewHolder
            public final void LJJI(Function3<? super FrameLayout, ? super Map<LayerIndex, Integer>, ? super LayerDescriptorList, Unit> registerAction) {
                Intrinsics.checkNotNullParameter(registerAction, "registerAction");
            }

            @Override // com.bytedance.livesdk.preview.AbsPreviewDelegateViewHolder
            public final Class<? extends VHPreviewContext> LJ() {
                return C920120ZwV.class;
            }

            @Override // com.bytedance.livesdk.preview.AbsPreviewDelegateViewHolder
            public final C922050Zzc LJFF() {
                return new C920700ZxR();
            }

            @Override // com.bytedance.livesdk.preview.AbsPreviewDelegateViewHolder
            public final C926040a63 LJII() {
                return C926030a62.LIZ();
            }

            @Override // com.bytedance.livesdk.preview.AbsPreviewDelegateViewHolder
            public final void LJJ(Function1<? super Class<? extends C1627510sLS>, Unit> registerAction) {
                Intrinsics.checkNotNullParameter(registerAction, "registerAction");
                this.LJJIIJZLJL.registerDataContexts(registerAction);
            }

            @Override // com.bytedance.livesdk.preview.AbsPreviewDelegateViewHolder
            public final void LJJIFFI(Function1<? super Class<? extends VHWidget>, Unit> registerAction) {
                Intrinsics.checkNotNullParameter(registerAction, "registerAction");
                this.LJJIIJZLJL.registerWidgets(registerAction);
            }
        };
    }
}
