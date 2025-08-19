package com.ss.android.ugc.aweme.live;

import X.AbstractBinderC1450780nkP;
import X.AbstractC1019690cX6;
import X.AbstractC272200Aet;
import X.AbstractC945640abf;
import X.AnonymousClass0681;
import X.AnonymousClass0690;
import X.C06AC;
import X.C073F;
import X.C07L9;
import X.C07N2;
import X.C07RV;
import X.C0B36;
import X.C0ZTJ;
import X.C1019670cX4;
import X.C1019680cX5;
import X.C1407900mdF;
import X.C1445430nbm;
import X.C1485210odw;
import X.C1500620p2n;
import X.C1500630p2o;
import X.C1500660p2r;
import X.C1GLA;
import X.C1GLB;
import X.C1HOT;
import X.C2331681G8t;
import X.C280640AsV;
import X.C282550Ava;
import X.C922850a0u;
import X.C925490a5A;
import X.InterfaceC1012920cMB;
import X.InterfaceC1092620eQj;
import X.InterfaceC1236290iAS;
import X.InterfaceC1241640iJ5;
import X.InterfaceC1292360jct;
import X.InterfaceC1407190mc6;
import X.InterfaceC1407300mcH;
import X.InterfaceC1407340mcL;
import X.InterfaceC1407350mcM;
import X.InterfaceC1407370mcO;
import X.InterfaceC1407380mcP;
import X.InterfaceC1407390mcQ;
import X.InterfaceC1407400mcR;
import X.InterfaceC1407420mcT;
import X.InterfaceC1407430mcU;
import X.InterfaceC1407440mcV;
import X.InterfaceC1407460mcX;
import X.InterfaceC1407470mcY;
import X.InterfaceC1407480mcZ;
import X.InterfaceC1407490mca;
import X.InterfaceC1407500mcb;
import X.InterfaceC1407510mcc;
import X.InterfaceC1407520mcd;
import X.InterfaceC1407530mce;
import X.InterfaceC1407540mcf;
import X.InterfaceC1407780md3;
import X.InterfaceC1410430mhK;
import X.InterfaceC1416190mqc;
import X.InterfaceC1416290mqm;
import X.InterfaceC1445490nbs;
import X.InterfaceC1448000nfv;
import X.InterfaceC1448010nfw;
import X.InterfaceC1453760npD;
import X.InterfaceC15942065x;
import X.InterfaceC1640410sgG;
import X.InterfaceC21151517jC;
import X.InterfaceC2266921DhP;
import X.InterfaceC2267101Dhh;
import X.InterfaceC278940Apl;
import X.InterfaceC278990Apq;
import X.InterfaceC279930ArM;
import X.InterfaceC282640Avj;
import X.InterfaceC283580AxF;
import X.InterfaceC310590Bzi;
import X.InterfaceC311710C3q;
import X.InterfaceC639530Ow0;
import X.InterfaceC670190QAk;
import X.InterfaceC819210Vy8;
import X.InterfaceC890390Ype;
import X.InterfaceC902890ZNk;
import X.InterfaceC904320ZSx;
import X.InterfaceC908010Zcy;
import X.InterfaceC910700ZhJ;
import X.InterfaceC910970Zhk;
import X.InterfaceC912270Zjq;
import X.InterfaceC914390ZnG;
import X.InterfaceC915710ZpO;
import X.InterfaceC916060Zpx;
import X.InterfaceC921640Zyx;
import X.InterfaceC926660a73;
import X.InterfaceC926810a7I;
import X.InterfaceC927350a8A;
import X.InterfaceC944200aZL;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.format.service.IFormatSDKService;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition;
import com.bytedance.android.live.platformplayer.layout.LayoutContextCollect;
import com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveAdService;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService;
import com.bytedance.android.livehostapi.business.depend.locallife.ILiveLocalLifeService;
import com.bytedance.android.livesdk.chatroom.multitask.ILiveInnerDependentTaskHelper;
import com.bytedance.android.livesdk.chatroom.replay_api.service.out.IReplayExternalVideoService;
import com.bytedance.android.livesdk.chatroom.replay_api.service.out.listener.IEnterReplayCallback;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdkapi.ILiveMiscService;
import com.bytedance.android.livesdkapi.IRecordStub;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.android.livesdkapi.auth.IAuthRoutine;
import com.bytedance.android.livesdkapi.broadcast.IBroadcastMiniAppService;
import com.bytedance.android.livesdkapi.browse.ILiveBrowserService;
import com.bytedance.android.livesdkapi.calendar.ICalendarManager;
import com.bytedance.android.livesdkapi.coin.CoinTaskStatus;
import com.bytedance.android.livesdkapi.config.FastStartLiveConfig;
import com.bytedance.android.livesdkapi.customize.ICustomizeTool;
import com.bytedance.android.livesdkapi.depend.live.ILiveMessageBridge;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ILivePreviewContainer;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.IDislikeRepository;
import com.bytedance.android.livesdkapi.feed.IInteractFeedView;
import com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService;
import com.bytedance.android.livesdkapi.feed.IOpenFeedRepository;
import com.bytedance.android.livesdkapi.feed.arch.IComponentsAlign;
import com.bytedance.android.livesdkapi.feed.constant.FeedType;
import com.bytedance.android.livesdkapi.feed.manager.IInteractFeedViewManager;
import com.bytedance.android.livesdkapi.feed.manager.ILivePreviewKtvComponentWidget;
import com.bytedance.android.livesdkapi.feed.manager.ISingleBroadcastPreviewKtvComponent;
import com.bytedance.android.livesdkapi.feed.open.IOpenLiveListFactory;
import com.bytedance.android.livesdkapi.gamecp.IGameCpService;
import com.bytedance.android.livesdkapi.hybrid.ILiveHybridTool;
import com.bytedance.android.livesdkapi.lifecycle.ILiveLifecycle;
import com.bytedance.android.livesdkapi.livestate.ILiveStateChecker;
import com.bytedance.android.livesdkapi.livestate.ILiveStateService;
import com.bytedance.android.livesdkapi.livetrace.ILiveCloudGameTraceMonitor;
import com.bytedance.android.livesdkapi.livetrace.ILiveGameTraceMonitor;
import com.bytedance.android.livesdkapi.log.IAuthLogHelper;
import com.bytedance.android.livesdkapi.message.IPreviewMessageManager;
import com.bytedance.android.livesdkapi.minigame.IBroadcastMiniGameService;
import com.bytedance.android.livesdkapi.model.AbsLiveMessage;
import com.bytedance.android.livesdkapi.model.ParseSeiData;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.monitor.ILiveHybridMonitor;
import com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter;
import com.bytedance.android.livesdkapi.paidlive.IPaidLiveTraceMonitor;
import com.bytedance.android.livesdkapi.preview.IPreviewSeiService;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClientPool;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerFunctionHandler;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService;
import com.bytedance.android.livesdkapi.roomplayer.ILivePreviewCoverView;
import com.bytedance.android.livesdkapi.roomplayer.ILivePreviewFragment;
import com.bytedance.android.livesdkapi.roomplayer.ILivePurePreviewView;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LiveMetricsParams;
import com.bytedance.android.livesdkapi.service.ICommodityNoFilterUploadCallBack;
import com.bytedance.android.livesdkapi.service.ICurrentInteractionUiAction;
import com.bytedance.android.livesdkapi.service.IFeedRevenueContext;
import com.bytedance.android.livesdkapi.service.ILiveAnchorCenter;
import com.bytedance.android.livesdkapi.service.ILiveAnchorShareService;
import com.bytedance.android.livesdkapi.service.ILiveNetworkPredict;
import com.bytedance.android.livesdkapi.service.ILiveRoomPreloadService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.ILiveServiceForSaas$CC;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.livesdkapi.service.IWidgetLiveService;
import com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService;
import com.bytedance.android.livesdkapi.service.vs.IVSHistoryProgressService;
import com.bytedance.android.livesdkapi.service.vs.IVSVideoService;
import com.bytedance.android.livesdkapi.setting.HostSettingKey;
import com.bytedance.android.livesdkapi.share.ILiveQrCodeShareHelper;
import com.bytedance.android.livesdkapi.test.ILiveTestService;
import com.bytedance.android.livesdkapi.urge.IExternalGiftService;
import com.bytedance.android.livesdkapi.util.IInteractPlayView;
import com.bytedance.android.livesdkapi.util.IMultiScenePreviewStatistics;
import com.bytedance.android.livesdkapi.view.ILivePlayerView;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.bytedance.android.livesdkapi.wallet.ILiveCJPayObserver;
import com.bytedance.android.livesdkapi.wallet.ILiveRealNameCallback;
import com.bytedance.android.openlive.realtime.IUserRealtimeSignalFeature;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.retrofit2.CallAdapter;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.experiment.LiveInitOptNewAB;
import com.ss.android.ugc.aweme.live.feedpage.LiveRoomInfoApi;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class LiveImpl implements ILive {
    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ void asyncCheckRoomStatus(long j, String str, InterfaceC278990Apq interfaceC278990Apq) {
        ILiveServiceForSaas$CC.$default$asyncCheckRoomStatus(this, j, str, interfaceC278990Apq);
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ IAuthRoutine authRoutine() {
        return ILiveServiceForSaas$CC.$default$authRoutine(this);
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ void clearGiftMarkResource() {
        ILiveServiceForSaas$CC.$default$clearGiftMarkResource(this);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void closeDrawer(Activity activity) {
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ View createLiveEntranceView(Context context) {
        return ILiveServiceForSaas$CC.$default$createLiveEntranceView(this, context);
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ InterfaceC1407380mcP createLiveVerticalViewPager(Context context) {
        ILiveServiceForSaas$CC.$default$createLiveVerticalViewPager(this, context);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ void createPreviewContainerFragment(Context context, Bundle bundle, InterfaceC1448000nfv interfaceC1448000nfv) {
        ILiveServiceForSaas$CC.$default$createPreviewContainerFragment(this, context, bundle, interfaceC1448000nfv);
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ InterfaceC1416290mqm createSimpleBrowserFragment(Bundle bundle) {
        return ILiveServiceForSaas$CC.$default$createSimpleBrowserFragment(this, bundle);
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ void createStartLiveFragment(Context context, Bundle bundle, InterfaceC1448010nfw interfaceC1448010nfw) {
        ILiveServiceForSaas$CC.$default$createStartLiveFragment(this, context, bundle, interfaceC1448010nfw);
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ void dismissLiveWindow() {
        ILiveServiceForSaas$CC.$default$dismissLiveWindow(this);
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ void dismissLiveWindowAndStop() {
        ILiveServiceForSaas$CC.$default$dismissLiveWindowAndStop(this);
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ void enterLiveForTask(InterfaceC278990Apq interfaceC278990Apq, CoinTaskStatus coinTaskStatus, Map map) {
        ILiveServiceForSaas$CC.$default$enterLiveForTask(this, interfaceC278990Apq, coinTaskStatus, map);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public ILiveFeedOuterService feedOuterService() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void firstShowSeek(ILivePlayerClient iLivePlayerClient, int i) {
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ IGameCpService gameCpService() {
        ILiveServiceForSaas$CC.$default$gameCpService(this);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ IAuthLogHelper getAuthLogHelper() {
        ILiveServiceForSaas$CC.$default$getAuthLogHelper(this);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ long getAuthToastTimeWithId(String str) {
        return ILiveServiceForSaas$CC.$default$getAuthToastTimeWithId(this, str);
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ AbstractBinderC1450780nkP getBgBroadcastService() {
        return ILiveServiceForSaas$CC.$default$getBgBroadcastService(this);
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ IBroadcastMiniAppService getBroadcastMiniappService() {
        ILiveServiceForSaas$CC.$default$getBroadcastMiniappService(this);
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public Map<String, Object> getCacheByScheme(String str) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ ICustomizeTool getCustomizeTool() {
        return ILiveServiceForSaas$CC.$default$getCustomizeTool(this);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public MutableLiveData<Boolean> getDialogShowViewModel() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ IDislikeRepository getDislikeRepository() {
        return ILiveServiceForSaas$CC.$default$getDislikeRepository(this);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public InterfaceC915710ZpO getFakeDiggView(Context context) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ IOpenFeedRepository getFeedRepository() {
        return ILiveServiceForSaas$CC.$default$getFeedRepository(this);
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ HybridCard getHybridCard(Context context, Uri uri, CommonLifecycle commonLifecycle) {
        return ILiveServiceForSaas$CC.$default$getHybridCard(this, context, uri, commonLifecycle);
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ HybridCard getHybridCard(Context context, Uri uri, CommonLifecycle commonLifecycle, Bundle bundle) {
        return ILiveServiceForSaas$CC.$default$getHybridCard(this, context, uri, commonLifecycle, bundle);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public IInteractFeedView getInteractFeedViewByVer(Context context, SeiAppData seiAppData, int i, IFeedRevenueContext iFeedRevenueContext) {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public List<InterfaceC908010Zcy> getInteractFeedViewImCaches() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.bytedance.android.livesdkapi.service.IMiddlewareLiveService
    public IInteractPlayView getInteractPlayView(Context context) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public InterfaceC311710C3q getKtvComponentFeedViewManage() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public long getLastEnterRoomTime() {
        return 0L;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public Bitmap getLastFrame() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ ILiveHybridMonitor getLiveHybridMonitor() {
        ILiveServiceForSaas$CC.$default$getLiveHybridMonitor(this);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ ILiveHybridTool getLiveHybridTool() {
        ILiveServiceForSaas$CC.$default$getLiveHybridTool(this);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ ILivePlayerFunctionHandler getLivePlayerFunctionHandler() {
        ILiveServiceForSaas$CC.$default$getLivePlayerFunctionHandler(this);
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public <T> T getLivePluginProperties(String str, T t2) {
        return t2;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ ILivePreviewFragment getLivePreviewFragment(Context context, LiveMetricsParams liveMetricsParams) {
        ILiveServiceForSaas$CC.$default$getLivePreviewFragment(this, context, liveMetricsParams);
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public ILivePreviewKtvComponentWidget getLivePreviewKtvComponentWidget(ViewGroup viewGroup, ISingleBroadcastPreviewKtvComponent iSingleBroadcastPreviewKtvComponent) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public InterfaceC904320ZSx getLivePreviewMultiLinkCommonWidget() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public <T> T getLiveProperties(String str, T t2) {
        return t2;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ InterfaceC1407470mcY getLiveProvider() {
        ILiveServiceForSaas$CC.$default$getLiveProvider(this);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ InterfaceC1407440mcV getLivePush() {
        ILiveServiceForSaas$CC.$default$getLivePush(this);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ IRecordStub getLiveRecordStub() {
        return ILiveServiceForSaas$CC.$default$getLiveRecordStub(this);
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ ILiveStateChecker getLiveStateChecker() {
        ILiveServiceForSaas$CC.$default$getLiveStateChecker(this);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ ILiveStateService getLiveStateService() {
        return ILiveServiceForSaas$CC.$default$getLiveStateService(this);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public String getMultiProcessShareData() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public IMultiScenePreviewStatistics getMultiScenePreviewStatistics(long j) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ IOpenLiveListFactory getOpenLiveListFactory() {
        ILiveServiceForSaas$CC.$default$getOpenLiveListFactory(this);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ String getOutFlowFeedUrl(String str, String str2, FeedType feedType) {
        return ILiveServiceForSaas$CC.$default$getOutFlowFeedUrl(this, str, str2, feedType);
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ InterfaceC1407460mcX getOuterLiveRoomService() {
        ILiveServiceForSaas$CC.$default$getOuterLiveRoomService(this);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ IInteractFeedViewManager getPreviewInteractFeedViewManager(ViewGroup viewGroup, int i) {
        return ILiveServiceForSaas$CC.$default$getPreviewInteractFeedViewManager(this, viewGroup, i);
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public IPreviewSeiService getPreviewSeiService() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public ILiveQrCodeShareHelper getQrCodeShareHelper(int i) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ InterfaceC1407350mcM getRecommendController() {
        ILiveServiceForSaas$CC.$default$getRecommendController(this);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ IUserRealtimeSignalFeature getUserRealtimeSignalFeature() {
        return ILiveServiceForSaas$CC.$default$getUserRealtimeSignalFeature(this);
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ boolean handleSchemaFromHost(Context context, Uri uri, boolean z) {
        return ILiveServiceForSaas$CC.$default$handleSchemaFromHost(this, context, uri, z);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public boolean handleSchemaWithHostFallback(Context context, String str) {
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void hotLiveEnterRoom(Map<String, String> map) {
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ void initECFloatWindowService() {
        ILiveServiceForSaas$CC.$default$initECFloatWindowService(this);
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ void initFileProvider(String str) {
        ILiveServiceForSaas$CC.$default$initFileProvider(this, str);
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ boolean isDigHoleDevice(Context context) {
        return ILiveServiceForSaas$CC.$default$isDigHoleDevice(this, context);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public boolean isFaceLiveSdkActivity(Activity activity) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public boolean isSupportedCommonInteractFeedView(int i, int i2) {
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public ILiveMiscService liveMiscService() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ ILivePreviewCoverView makePreviewCoverView(Context context) {
        ILiveServiceForSaas$CC.$default$makePreviewCoverView(this, context);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ ILivePreviewCoverView makePreviewCoverView(Context context, LiveMetricsParams liveMetricsParams) {
        ILiveServiceForSaas$CC.$default$makePreviewCoverView(this, context, liveMetricsParams);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ ILivePreviewCoverView makePreviewCoverView(Context context, LiveMetricsParams liveMetricsParams, Bundle bundle) {
        ILiveServiceForSaas$CC.$default$makePreviewCoverView(this, context, liveMetricsParams, bundle);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ ILivePurePreviewView makePurePreviewView(Context context, LiveMetricsParams liveMetricsParams) {
        ILiveServiceForSaas$CC.$default$makePurePreviewView(this, context, liveMetricsParams);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ void openAnchorCenter(FragmentActivity fragmentActivity, String str, ILiveAnchorCenter iLiveAnchorCenter) {
        ILiveServiceForSaas$CC.$default$openAnchorCenter(this, fragmentActivity, str, iLiveAnchorCenter);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public boolean openExternalUrl(Context context, String str, Uri uri) {
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public Fragment openLiveDrawer(Activity activity, Bundle bundle, boolean z) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public ParseSeiData parseSeiDataBySei(String str) {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void preRequestVideoBySchema(String str, boolean z) {
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void prefetch(String str) {
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void prepareVideoBackground(long j, ImageModel imageModel) {
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public boolean prepareVideoPlayer(String str, Context context, Bundle bundle) {
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void registerPrepareListener(Long l, InterfaceC1407390mcQ interfaceC1407390mcQ) {
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void releaseAllPreparedVideoPlayer(Context context) {
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public void reportAwemeStats(Map<String, String> map) {
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public <T> void saveLivePluginProperties(String str, T t2) {
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void sendMessage(AbsLiveMessage absLiveMessage) {
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ void setEventListener(InterfaceC1407780md3 interfaceC1407780md3) {
        ILiveServiceForSaas$CC.$default$setEventListener(this, interfaceC1407780md3);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void setRoomCache(Room room) {
    }

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService
    public void showLivePrivilegeManagerDialog(Context context) {
    }

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService
    public void showLiveProfileManagerDialog(Context context) {
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ void showLiveWindow(Activity activity, JSONObject jSONObject) {
        ILiveServiceForSaas$CC.$default$showLiveWindow(this, activity, jSONObject);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void unregisterPreRequestListener(Long l) {
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ void updateAppSettings(JSONObject jSONObject) {
        ILiveServiceForSaas$CC.$default$updateAppSettings(this, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public /* bridge */ /* synthetic */ void updateSetting(HostSettingKey hostSettingKey, Object obj) {
        ILiveServiceForSaas$CC.$default$updateSetting(this, hostSettingKey, obj);
    }

    public static ILive inst() {
        return C1GLB.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public void refreshLoginState() {
        C2331681G8t.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public boolean openLiveRecord() {
        return Live.openLiveRecord();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void asyncCommerceFlashBubble() {
        if (Live.getService() != null) {
            Live.getService().asyncCommerceFlashBubble();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void clearMarkResource() {
        if (Live.getService() != null) {
            Live.getService().clearMarkResource();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void clearSensitiveLRUAsset() {
        if (Live.getService() != null) {
            Live.getService().clearSensitiveLRUAsset();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public InterfaceC1407540mcf createLiveResponseExtraInfoParser() {
        if (Live.getService() != null) {
            Live.getService().createLiveResponseExtraInfoParser();
            return null;
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService
    public InterfaceC921640Zyx getCommonMonitorService() {
        if (Live.getService() != null) {
            Live.getService().getCommonMonitorService();
            return null;
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public IExternalGiftService getExternalGiftService() {
        ILiveService service = Live.getService();
        if (service != null) {
            return service.getExternalGiftService();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public C1HOT getGameStickerServiceV2() {
        return Live.getService().getGameStickerServiceV2();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public InterfaceC1012920cMB getLivePlayController() {
        if (Live.getService() != null) {
            Live.getService().getLivePlayController();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public ILivePlayerLayoutManager getLivePlayerLayoutManager() {
        return Live.getService().getLivePlayerLayoutManager();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public ILiveRoomPreloadService getLiveRoomPreloadService() {
        if (Live.getService() != null) {
            Live.getService().getLiveRoomPreloadService();
            return null;
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public InterfaceC1407420mcT getLiveStreamMockService() {
        if (Live.getService() != null) {
            Live.getService().getLiveStreamMockService();
            return null;
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public InterfaceC1092620eQj getPreviewBarrageService() {
        if (Live.getService() != null) {
            Live.getService().getPreviewBarrageService();
            return null;
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void hideLiveOperationArea() {
        if (Live.getService() != null) {
            Live.getService().hideLiveOperationArea();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void initBroadcast() {
        if (Live.getService() != null) {
            Live.getService().initBroadcast();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void initGiftResourceCache() {
        if (Live.getService() != null) {
            Live.getService().initGiftResourceCache();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public boolean isAllowF2PopWindow() {
        return Live.getService().isAllowF2PopWindow();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public boolean isFoldScreen() {
        return Live.getService().isFoldScreen();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public boolean isLiveScene() {
        return Live.getService().isLiveScene();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public boolean isLiveShakeEnable() {
        return Live.getService().isLiveShakeEnable();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void liveGeckoRegister() {
        if (Live.getService() != null) {
            Live.getService().liveGeckoRegister();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void muteLivePlayer() {
        if (Live.getService() != null) {
            Live.getService().muteLivePlayer();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void notifyIMFansManagePageDestory() {
        if (Live.getService() != null) {
            Live.getService().notifyIMFansManagePageDestory();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void pauseLivePlayController() {
        if (Live.getService() != null) {
            Live.getService().pauseLivePlayController();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void registerGeckoAk() {
        if (Live.getService() != null) {
            Live.getService().registerGeckoAk();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void resumeLivePlayController() {
        if (Live.getService() != null) {
            Live.getService().resumeLivePlayController();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void sentLoginSuccessEvent() {
        if (Live.getService() != null) {
            Live.getService().sentLoginSuccessEvent();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void setPbAdapterConfig() {
        if (Live.getService() != null) {
            Live.getService().setPbAdapterConfig();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService
    public boolean shouldUseNewLivePlayerLayout() {
        return Live.getService().shouldUseNewLivePlayerLayout();
    }

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService
    public boolean shouldUsePkFeedViewFix() {
        return Live.getService().shouldUsePkFeedViewFix();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void showLiveOperationArea() {
        if (Live.getService() != null) {
            Live.getService().showLiveOperationArea();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void slideToExitRoom() {
        if (Live.getService() != null) {
            Live.getService().slideToExitRoom();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void syncAssetsList() {
        if (Live.getService() != null) {
            Live.getService().syncAssetsList();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void syncGiftList() {
        if (Live.getService() != null) {
            Live.getService().syncGiftList();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void tryPreloadMultiLinkResource() {
        ILiveService serviceWithoutInit = Live.getServiceWithoutInit();
        if (serviceWithoutInit != null) {
            serviceWithoutInit.tryPreloadMultiLinkResource();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void unMuteLivePlayer() {
        if (Live.getService() != null) {
            Live.getService().unMuteLivePlayer();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void updateDynamicStrategyInfo() {
        if (Live.getService() != null) {
            Live.getService().updateDynamicStrategyInfo();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public IAnnouncementService announcementService() {
        if (Live.getService() != null) {
            return Live.getService().announcementService();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public Bundle clearOverdueResource() {
        if (Live.getService() != null) {
            return Live.getService().clearOverdueResource();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public AbstractBinderC1450780nkP creatBgBroadcastBinder() {
        if (Live.getService() != null) {
            return Live.getService().creatBgBroadcastBinder();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public Fragment createFansClubAutoLightFragment() {
        if (Live.getService() != null) {
            return Live.getService().createFansClubAutoLightFragment();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public Fragment createLiveGiftAdFragment() {
        if (Live.getService() != null) {
            return Live.getService().createLiveGiftAdFragment();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public Fragment createLiveSettingFragment() {
        if (Live.getService() != null) {
            return Live.getService().createLiveSettingFragment();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public IPaidLivePresenter createPaidLivePresenter() {
        if (Live.getService() != null) {
            return Live.getService().createPaidLivePresenter();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public IPaidLiveTraceMonitor createPaidLiveTraceMonitor() {
        if (Live.getService() != null) {
            return Live.getService().createPaidLiveTraceMonitor();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public InterfaceC1453760npD createStartLiveFragment() {
        if (Live.getService() != null) {
            return Live.getService().createStartLiveFragment();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public InterfaceC1407520mcd eventBus() {
        if (Live.getService() != null) {
            return Live.getService().eventBus();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public C06AC eventService() {
        if (Live.getService() != null) {
            return Live.getService().eventService();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public IGamecpDependService gamecpDependService() {
        if (Live.getService() != null) {
            return Live.getService().gamecpDependService();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public InterfaceC916060Zpx genOptRecommendHintService() {
        if (Live.getService() != null) {
            return Live.getService().genOptRecommendHintService();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public ILiveAnchorShareService getAnchorShareService() {
        if (Live.getService() != null) {
            return Live.getService().getAnchorShareService();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public IBroadcastMiniGameService getBroadcastMiniGameService() {
        if (Live.getService() != null) {
            return Live.getService().getBroadcastMiniGameService();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public Fragment getCacheListFragment() {
        if (Live.getService() == null) {
            return null;
        }
        return Live.getService().getCacheListFragment();
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public ILiveCloudGameTraceMonitor getCloudGameTraceMonitor() {
        if (Live.getService() != null) {
            return Live.getService().getCloudGameTraceMonitor();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService
    public ICurrentInteractionUiAction getCurrentInteractionUiAction() {
        if (Live.getService() != null) {
            return Live.getService().getCurrentInteractionUiAction();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public Boolean getDiggScoreDegrade() {
        if (Live.getService() != null) {
            return Live.getService().getDiggScoreDegrade();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public InterfaceC902890ZNk getFeatureOuterService() {
        if (Live.getService() != null) {
            return Live.getService().getFeatureOuterService();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public InterfaceC1407530mce getFeedSceneTracer() {
        if (Live.getService() != null) {
            return Live.getService().getFeedSceneTracer();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public IFormatSDKService getFormatSDKService() {
        if (Live.getService() != null) {
            return Live.getService().getFormatSDKService();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public ILiveGameTraceMonitor getGameTraceMonitor() {
        if (Live.getService() != null) {
            return Live.getService().getGameTraceMonitor();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public InterfaceC1407430mcU getInteractStateMonitor() {
        if (Live.getService() != null) {
            return Live.getService().getInteractStateMonitor();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public InterfaceC670190QAk getKtvComponentFeedViewService() {
        if (Live.getService() != null) {
            return Live.getService().getKtvComponentFeedViewService();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public ILiveLifecycle getLifeCycle() {
        if (Live.getService() != null) {
            return Live.getService().getLifeCycle();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public ILiveBrowserService getLiveBrowserService() {
        Lazy lazy = ServiceCache.LIZ;
        return (ILiveBrowserService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(ILiveBrowserService.class);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public List<CallAdapter.Factory> getLiveCallAdapters() {
        if (Live.getService() != null) {
            return Live.getService().getLiveCallAdapters();
        }
        return new ArrayList();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public List<Converter.Factory> getLiveConverters() {
        if (Live.getService() != null) {
            return Live.getService().getLiveConverters();
        }
        return new ArrayList();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public String getLiveCoreVersion() {
        if (Live.getService() != null) {
            return Live.getService().getLiveCoreVersion();
        }
        return "";
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public String getLiveFloatWindowTag() {
        if (Live.getService() != null) {
            return Live.getService().getLiveFloatWindowTag();
        }
        return "";
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public String getLiveFloatWindowTypeForLog() {
        if (Live.getService() != null) {
            return Live.getService().getLiveFloatWindowTypeForLog();
        }
        return "";
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public InterfaceC1640410sgG getLiveGiftPlayControllerManager() {
        if (Live.getService() != null) {
            return Live.getService().getLiveGiftPlayControllerManager();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public ILiveInnerDependentTaskHelper getLiveInnerDependentTaskHelper() {
        if (Live.getService() != null) {
            return Live.getService().getLiveInnerDependentTaskHelper();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public InterfaceC283580AxF getLiveInnerIndependentManage() {
        if (Live.getService() != null) {
            return Live.getService().getLiveInnerIndependentManage();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public List<Interceptor> getLiveInterceptors() {
        if (Live.getService() != null) {
            return Live.getService().getLiveInterceptors();
        }
        return new ArrayList();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public ILiveMessageBridge getLiveMessageBridge() {
        if (Live.getService() != null) {
            return Live.getService().getLiveMessageBridge();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public InterfaceC914390ZnG getLiveMultiTabNewService() {
        if (Live.getService() != null) {
            return Live.getService().getLiveMultiTabNewService();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public InterfaceC926810a7I getLiveMultiTabService() {
        if (Live.getService() != null) {
            return Live.getService().getLiveMultiTabService();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public InterfaceC1292360jct getLiveNetConfigService() {
        if (Live.getService() != null) {
            return Live.getService().getLiveNetConfigService();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public ILiveNetworkPredict getLiveNetworkPredict() {
        if (Live.getService() != null) {
            return Live.getService().getLiveNetworkPredict();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public boolean getLiveNotificationSettingEnableShow() {
        if (Live.getService() != null) {
            return Live.getService().getLiveNotificationSettingEnableShow();
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.bytedance.android.livesdkapi.service.IMiddlewareLiveService
    public C0B36 getLiveOntologyRecord() {
        if (Live.getService() != null) {
            return Live.getService().getLiveOntologyRecord();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public ILivePlayerClientPool getLivePlayerClientPool() {
        if (Live.getService() != null) {
            return Live.getService().getLivePlayerClientPool();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public InterfaceC1407400mcR getLiveRetrofitFacade() {
        if (Live.getService() != null) {
            return Live.getService().getLiveRetrofitFacade();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public ILiveTestService getLiveTestService() {
        if (Live.getService() != null) {
            return Live.getService().getLiveTestService();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public IPerformanceManager getPerformanceManager() {
        Lazy lazy = ServiceCache.LIZ;
        return (IPerformanceManager) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IPerformanceManager.class);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public InterfaceC1407510mcc getPreviewTraceMonitor() {
        if (Live.getService() != null) {
            return Live.getService().getPreviewTraceMonitor();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public long getReplayCacheSize() {
        if (Live.getService() == null) {
            return 0L;
        }
        return Live.getService().getReplayCacheSize();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public InterfaceC2266921DhP getReplayPlayService() {
        if (Live.getService() == null) {
            return null;
        }
        return Live.getService().getReplayPlayService();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public IReplayExternalVideoService getReplayVideoPlayerService() {
        if (Live.getService() == null) {
            return null;
        }
        return Live.getService().getReplayVideoPlayerService();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public InterfaceC1407370mcO getSTIService() {
        if (Live.getService() != null) {
            return Live.getService().getSTIService();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public Long getSensitiveClearAssetSize() {
        if (Live.getService() != null) {
            return Live.getService().getSensitiveClearAssetSize();
        }
        return 0L;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public C0ZTJ getStrategyOuterService() {
        if (Live.getService() != null) {
            return Live.getService().getStrategyOuterService();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public long getUpdatePreviewSelectedTime() {
        if (Live.getService() != null) {
            return Live.getService().getUpdatePreviewSelectedTime();
        }
        return 0L;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public int getUserConsumeLevel() {
        if (Live.getService() != null) {
            return Live.getService().getUserConsumeLevel();
        }
        return -1;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public InterfaceC890390Ype getUserSearchService() {
        if (Live.getService() != null) {
            return Live.getService().getUserSearchService();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public IVSVideoService getVSVideoService() {
        if (Live.getService() == null) {
            return null;
        }
        return Live.getService().getVSVideoService();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public IVideoFloatManager getVideoFloatManager() {
        if (Live.getService() != null) {
            return Live.getService().getVideoFloatManager();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public Set<String> getWatchedRoomIds() {
        if (Live.getService() != null) {
            return Live.getService().getWatchedRoomIds();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public IWidgetLiveService getWidgetLiveService() {
        if (Live.getServiceWithoutInit() != null) {
            return Live.getServiceWithoutInit().getWidgetLiveService();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public InterfaceC2267101Dhh getXTabRoomCacheService() {
        if (Live.getService() != null) {
            return Live.getService().getXTabRoomCacheService();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public Boolean hasLivePlayingMute() {
        if (Live.getService() != null) {
            return Live.getService().hasLivePlayingMute();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public boolean isAudienceLinkEngineOn() {
        if (Live.getService() != null) {
            return Live.getService().isAudienceLinkEngineOn();
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public Boolean isCurrentLivePlayerMute() {
        if (Live.getService() != null) {
            return Live.getService().isCurrentLivePlayerMute();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public boolean isInShop() {
        if (Live.getService() != null) {
            return Live.getService().isInShop();
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public boolean isLiveShareWithImExtra() {
        if (Live.getService() != null) {
            return Live.getService().isLiveShareWithImExtra();
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public boolean isLiveTalkRoomFloatWindowShowing() {
        if (Live.getService() != null) {
            return Live.getService().isLiveTalkRoomFloatWindowShowing();
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public boolean isNeedShowVSCacheEntrance() {
        if (Live.getService() == null) {
            return false;
        }
        return Live.getService().isNeedShowVSCacheEntrance();
    }

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService
    public boolean isRecording() {
        if (Live.getService() != null) {
            return Live.getService().isRecording();
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public InterfaceC1407490mca liveFeedEvent() {
        if (Live.getService() != null) {
            return Live.getService().liveFeedEvent();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public InterfaceC1407500mcb liveLogger() {
        if (Live.getService() != null) {
            return Live.getService().liveLogger();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.bytedance.android.livesdkapi.service.IMiddlewareLiveService
    public ILivePlayerService livePlayerService() {
        if (Live.getService() != null) {
            return Live.getService().livePlayerService();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public List<Object> provideLynxLiveBehaviors() {
        if (Live.getService() != null) {
            return Live.getService().provideLynxLiveBehaviors();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public ILiveRoomService roomService() {
        if (Live.getService() != null) {
            return Live.getService().roomService();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public InterfaceC639530Ow0 startLiveManager() {
        if (Live.getService() != null) {
            return Live.getService().startLiveManager();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public InterfaceC278940Apl getStartLiveRoomIntercepter() {
        if (Live.getService() != null) {
            return Live.getService().getStartLiveRoomIntercepter();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public boolean openLiveRecordByJSB(JSONObject jSONObject) {
        return Live.openLiveRecordByJSB(jSONObject);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void addParamsToFEGlobalProps(Map<String, Object> map) {
        if (Live.getService() != null) {
            Live.getService().addParamsToFEGlobalProps(map);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService
    public void addRecordStatsChangeListener(AnonymousClass0681 anonymousClass0681) {
        if (Live.getService() != null) {
            Live.getService().addRecordStatsChangeListener(anonymousClass0681);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void addXBridgeList(ArrayList<Class<?>> arrayList) {
        if (Live.getService() != null) {
            Live.getService().addXBridgeList(arrayList);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void asyncCommerceGoodsPageStatus(int i) {
        if (Live.getService() != null) {
            Live.getService().asyncCommerceGoodsPageStatus(i);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void blockVSLiveRotate(Boolean bool) {
        if (Live.getService() != null) {
            Live.getService().blockVSLiveRotate(bool);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void changeCoverVisibility(boolean z) {
        if (Live.getService() != null) {
            Live.getService().changeCoverVisibility(z);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void closeRoom(String str) {
        if (Live.getService() != null) {
            Live.getService().closeRoom(str);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void destroyInitStartLiveData(boolean z) {
        if (Live.getService() != null) {
            Live.getService().destroyInitStartLiveData(z);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void forceResumeLivePlayController(String str) {
        if (Live.getService() != null) {
            Live.getService().forceResumeLivePlayController(str);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void getConfigAndStrategyByKeyInt(JSONObject jSONObject) {
        if (Live.getService() != null) {
            Live.getService().getConfigAndStrategyByKeyInt(jSONObject);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public LivePlayerLayoutContext getLivePlayerLayoutContext(LayoutContextCollect layoutContextCollect) {
        return Live.getService().getLivePlayerLayoutContext(layoutContextCollect);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public ILivePlayerPosition getLivePlayerPosition(IRenderView iRenderView) {
        return Live.getService().getLivePlayerPosition(iRenderView);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void initGiftResourceManager(Context context) {
        if (Live.getService() != null) {
            Live.getService().initGiftResourceManager(context);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void initWidgetDefaultPriority(Context context) {
        if (Live.getService() != null) {
            Live.getService().initWidgetDefaultPriority(context);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void injectProtoDecoders(Map<Class, IProtoDecoder> map) {
        if (Live.getService() != null) {
            Live.getService().injectProtoDecoders(map);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void injectRoomControllerProvider(ILiveRoomControllerProvider iLiveRoomControllerProvider) {
        if (Live.getService() != null) {
            Live.getService().injectRoomControllerProvider(iLiveRoomControllerProvider);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public boolean isLayoutSei(String str) {
        return Live.getService().isLayoutSei(str);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void matchRoomOnDismissDialog(String str) {
        if (Live.getService() != null) {
            Live.getService().matchRoomOnDismissDialog(str);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void onLocaleChanged(Locale locale) {
        if (Live.getService() != null) {
            Live.getService().onLocaleChanged(locale);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void openCashVerify(Context context) {
        if (Live.getService() != null) {
            Live.getService().openCashVerify(context);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void openGameCPPlayerRankInstruction(Context context) {
        if (Live.getService() != null) {
            Live.getService().openGameCPPlayerRankInstruction(context);
        }
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public boolean openLiveRecordBySchema(String str) {
        return Live.openLiveRecordBySchema(str);
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public void postDialogSuccess(boolean z) {
        if (Live.getService() != null) {
            Live.getService().postDialogSuccess(z);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void preInitStartLiveData(String... strArr) {
        if (Live.getService() != null) {
            Live.getService().preInitStartLiveData(strArr);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void recordEnterStart(String str) {
        if (Live.getService() != null) {
            Live.getService().recordEnterStart(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public void registerUgDialog(InterfaceC1407340mcL interfaceC1407340mcL) {
        if (Live.getService() != null) {
            Live.getService().registerUgDialog(interfaceC1407340mcL);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void releaseAllPreparedReplayPlayer(Context context) {
        if (Live.getService() == null) {
            return;
        }
        Live.getService().releaseAllPreparedReplayPlayer(context);
    }

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService
    public void removeRecordStatsChangeListener(AnonymousClass0681 anonymousClass0681) {
        if (Live.getService() != null) {
            Live.getService().removeRecordStatsChangeListener(anonymousClass0681);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void sendMessage(boolean z) {
        if (Live.getService() != null) {
            Live.getService().sendMessage(z);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void setAutoUnmute(boolean z) {
        if (Live.getService() != null) {
            Live.getService().setAutoUnmute(z);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void setGyroInitialStatus(int i) {
        if (Live.getService() != null) {
            Live.getService().setGyroInitialStatus(i);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void setIsOnNeedMuteAudioFullPage(boolean z) {
        if (Live.getService() != null) {
            Live.getService().setIsOnNeedMuteAudioFullPage(z);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void setLiveNotificationLogParams(HashMap<String, String> map) {
        if (Live.getService() != null) {
            Live.getService().setLiveNotificationLogParams(map);
        }
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public void setOnNeedMuteAudioFullPage(boolean z) {
        if (Live.getService() != null) {
            Live.getService().setOnNeedMuteAudioFullPage(z);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void stopAndRecycleRoomPlayer(String str) {
        if (Live.getService() != null) {
            Live.getService().stopAndRecycleRoomPlayer(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public void unRegisterUgDialog(InterfaceC1407340mcL interfaceC1407340mcL) {
        if (Live.getService() != null) {
            Live.getService().unRegisterUgDialog(interfaceC1407340mcL);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void unregisterReplayPreRequestListener(Long l) {
        if (Live.getService() == null) {
            return;
        }
        Live.getService().unregisterReplayPreRequestListener(l);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public boolean canHandleScheme(Uri uri) {
        if (Live.getService() != null) {
            return Live.getService().canHandleScheme(uri);
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public Boolean canShowLandeScape(Room room) {
        if (Live.getService() != null) {
            return Live.getService().canShowLandeScape(room);
        }
        return Boolean.FALSE;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public Long clearAppAssetDir(boolean z) {
        if (Live.getService() == null) {
            return 0L;
        }
        return Live.getService().clearAppAssetDir(z);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public InterfaceC819210Vy8 createLiveBgBroadcastFragment(Bundle bundle) {
        if (Live.getService() != null) {
            return Live.getService().createLiveBgBroadcastFragment(bundle);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public InterfaceC1416290mqm createLiveBrowserFragment(Bundle bundle) {
        if (Live.getService() != null) {
            return Live.getService().createLiveBrowserFragment(bundle);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public Fragment createLiveNotificationSettingFragment(Bundle bundle) {
        if (Live.getService() != null) {
            return Live.getService().createLiveNotificationSettingFragment(bundle);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public ILivePreviewContainer createPreviewContainerFragment(Bundle bundle) {
        if (Live.getService() != null) {
            return Live.getService().createPreviewContainerFragment(bundle);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public AbstractC272200Aet createRoomListProvider(C922850a0u c922850a0u) {
        if (Live.getService() != null) {
            return Live.getService().createRoomListProvider(c922850a0u);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public Fragment createTakeTicketFragment(Intent intent) {
        if (Live.getService() != null) {
            return Live.getService().createTakeTicketFragment(intent);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public <T> T createUplinkService(Class<T> cls) {
        if (Live.getService() != null) {
            return (T) Live.getService().createUplinkService(cls);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public ICalendarManager getCalendarManager(Context context) {
        if (Live.getService() != null) {
            return Live.getService().getCalendarManager(context);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public IComponentsAlign getComponentsAlign(AnonymousClass0690 anonymousClass0690) {
        if (Live.getService() != null) {
            return Live.getService().getComponentsAlign(anonymousClass0690);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public Pair<Bitmap, String> getLiveGeckoImgSrc(String str) {
        if (Live.getService() != null) {
            return Live.getService().getLiveGeckoImgSrc(str);
        }
        return new Pair<>(null, "");
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public ILivePlayerView getLivePlayerView(Context context) {
        if (Live.getService() != null) {
            return Live.getService().getLivePlayerView(context);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public int getLiveViewKtvRoomFeedResId(boolean z) {
        if (Live.getService() != null) {
            return Live.getService().getLiveViewKtvRoomFeedResId(z);
        }
        return 0;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public Class getMessageClass(String str) {
        if (Live.getService() != null) {
            return Live.getService().getMessageClass(str);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public int getNotificationIconResId(long j) {
        if (Live.getService() != null) {
            return Live.getService().getNotificationIconResId(j);
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public long getNotificationOppositeValue(long j) {
        if (Live.getService() != null) {
            return Live.getService().getNotificationOppositeValue(j);
        }
        return 3L;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public Object getOriginSettingValue(String str) {
        if (Live.getService() != null) {
            return Live.getService().getOriginSettingValue(str);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public InterfaceC278940Apl getStartLiveRoomIntercepter(Context context) {
        if (Live.getService() != null) {
            return Live.getService().getStartLiveRoomIntercepter(context);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public String getWebOriginSchema(Intent intent) {
        if (Live.getService() != null) {
            return Live.getService().getWebOriginSchema(intent);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public Context initContext(Context context) {
        if (Live.getService() != null) {
            return Live.getService().initContext(context);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public boolean isEnteringLinkmicFloatWindowSameRoom(long j) {
        if (Live.getService() != null) {
            return Live.getService().isEnteringLinkmicFloatWindowSameRoom(j);
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public boolean isMergeVSMediaRoom(IRoom iRoom) {
        if (Live.getService() != null) {
            return Live.getService().isMergeVSMediaRoom(iRoom);
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public boolean isPbRequestEnabled(Request request) {
        if (Live.getService() != null) {
            return Live.getService().isPbRequestEnabled(request);
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public <T> T liveAdService(Class<T> cls) {
        if (Live.getService() != null) {
            return (T) Live.getService().liveAdService(ILiveAdService.class);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public <T> T liveLocalLifeService(Class<T> cls) {
        if (Live.getService() != null) {
            return (T) Live.getService().liveLocalLifeService(ILiveLocalLifeService.class);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public <T> T liveMiniAppService(Class<T> cls) {
        if (Live.getService() != null) {
            return (T) Live.getService().liveMiniAppService(ILiveMiniAppService.class);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public Single<Long> queryLivePushStatus(HashMap<String, String> map) {
        if (Live.getService() != null) {
            return Live.getService().queryLivePushStatus(map);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public long getLocalPlayProgress(long j) {
        Lazy lazy = ServiceCache.LIZ;
        if (((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IVSHistoryProgressService.class) != null) {
            return ((IVSHistoryProgressService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IVSHistoryProgressService.class)).getLocalPlayProgress(j);
        }
        return 0L;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public Observable<Long> getServerPlayProgress(long j) {
        Lazy lazy = ServiceCache.LIZ;
        if (((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IVSHistoryProgressService.class) != null) {
            return ((IVSHistoryProgressService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IVSHistoryProgressService.class)).getServerPlayProgress(j);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public boolean openLiveRecordBySchema(String str, Activity activity) {
        return Live.openLiveRecordBySchema(str, activity);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void addPrefetchInfoToWeb(Intent intent, HashMap<String, String> map) {
        if (Live.getService() != null) {
            Live.getService().addPrefetchInfoToWeb(intent, map);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void addRoomLifecycleObserver(long j, IRoomLifecycleObserver iRoomLifecycleObserver) {
        if (Live.getService() != null) {
            Live.getService().addRoomLifecycleObserver(j, iRoomLifecycleObserver);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void asyncCheckRoomStatus(long j, InterfaceC279930ArM interfaceC279930ArM) {
        if (Live.getService() != null) {
            Live.getService().asyncCheckRoomStatus(j, interfaceC279930ArM);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void changePublishStatus(ILiveRecordService.PublishStatus publishStatus, int i) {
        if (Live.getService() != null) {
            Live.getService().changePublishStatus(publishStatus, i);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void endWatchLiveForCall(boolean z, Function0<Unit> function0) {
        if (Live.getService() != null) {
            Live.getService().endWatchLiveForCall(z, function0);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void fastStartLivePreLoad(FragmentActivity fragmentActivity, FastStartLiveConfig fastStartLiveConfig) {
        if (Live.getService() != null) {
            Live.getService().fastStartLivePreLoad(fragmentActivity, fastStartLiveConfig);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public Map<String, String> filterLiveEvent(String str, Map<String, String> map) {
        if (Live.getService() != null) {
            return Live.getService().filterLiveEvent(str, map);
        }
        return map;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void genCreateRoomTopic(Map<String, String> map, ArrayList<Map<String, String>> arrayList) {
        if (Live.getService() != null) {
            Live.getService().genCreateRoomTopic(map, arrayList);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void getGamePromoteRankSetting(String str, InterfaceC1407190mc6 interfaceC1407190mc6) {
        if (Live.getService() != null) {
            Live.getService().getGamePromoteRankSetting(str, interfaceC1407190mc6);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService
    public <T> T getLiveSettingValue(String str, T t2) {
        if (Live.getService() != null) {
            return (T) Live.getService().getLiveSettingValue(str, t2);
        }
        return t2;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public Pair<Integer, Integer> getSeiVersionAndUILayoutForMultiLink(int i, int i2) {
        return new Pair<>(0, 0);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void joinLiveMatrix(String str, InterfaceC1407300mcH interfaceC1407300mcH) {
        if (Live.getService() != null) {
            Live.getService().joinLiveMatrix(str, interfaceC1407300mcH);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void liveRoomReport(Context context, Bundle bundle) {
        if (Live.getService() != null) {
            Live.getService().liveRoomReport(context, bundle);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void liveVerifyMonitor(String str, JSONObject jSONObject) {
        if (Live.getService() != null) {
            Live.getService().liveVerifyMonitor(str, jSONObject);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void notifyPreviewOrVideoHeadSelected(boolean z, long j) {
        if (Live.getService() != null) {
            Live.getService().notifyPreviewOrVideoHeadSelected(z, j);
        }
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public void openLiveFeedActivity(Context context, HashMap<String, String> map) {
        if (Live.getService() != null) {
            LiveFeedActivity.X3(context, map);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void openLiveForenoticeDialog(Context context, InterfaceC1445490nbs interfaceC1445490nbs) {
        if (Live.getService() != null) {
            Live.getService().openLiveForenoticeDialog(context, interfaceC1445490nbs);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void openWallet(Context context, String str) {
        if (Live.getService() != null) {
            Live.getService().openWallet(context, str);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void preInflateGiftPanelView(Context context, int i) {
        if (Live.getService() != null) {
            Live.getService().preInflateGiftPanelView(context, i);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void preInflateLiveView(Context context, int i) {
        if (Live.getService() != null) {
            Live.getService().preInflateLiveView(context, i);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void preInflateVSView(Context context, int i) {
        if (Live.getService() != null) {
            Live.getService().preInflateVSView(context, i);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void preInflateVSViewAtOnce(Context context, int i) {
        if (Live.getService() != null) {
            Live.getService().preInflateVSViewAtOnce(context, i);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void preInitStartLiveOnComponentCreate(Long l, String... strArr) {
        if (Live.getService() != null) {
            Live.getService().preInitStartLiveOnComponentCreate(l, strArr);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void preOperateNoFilterStatus(boolean z, Bundle bundle) {
        if (Live.getService() != null) {
            Live.getService().preOperateNoFilterStatus(z, bundle);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void preRequestReplayBySchema(String str, boolean z) {
        if (Live.getService() == null) {
            return;
        }
        Live.getService().preRequestVideoBySchema(str, z);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void prepareReplayBackground(long j, ImageModel imageModel) {
        if (Live.getService() == null) {
            return;
        }
        Live.getService().prepareReplayBackground(j, imageModel);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void processPicoRoom(Room room, Context context) {
        if (Live.getService() != null) {
            Live.getService().processPicoRoom(room, context);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void registerReplayPrepareListener(Long l, C073F c073f) {
        if (Live.getService() == null) {
            return;
        }
        Live.getService().registerReplayPrepareListener(l, c073f);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void sendGift(String str, boolean z) {
        if (Live.getService() != null) {
            Live.getService().sendGift(str, z);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void showDefaultNotificationSettingDialog(Context context, String str) {
        if (Live.getService() != null) {
            Live.getService().showDefaultNotificationSettingDialog(context, str);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void startPreviewCardConditionMonitor(FragmentActivity fragmentActivity, Map<String, String> map) {
        if (Live.getService() != null) {
            Live.getService().startPreviewCardConditionMonitor(fragmentActivity, map);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void startPreviewExitGuideConditionMonitor(FragmentActivity fragmentActivity, Map<String, String> map) {
        if (Live.getService() != null) {
            Live.getService().startPreviewExitGuideConditionMonitor(fragmentActivity, map);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void updateBroadcastRoomHashTag(C1445430nbm c1445430nbm, InterfaceC926660a73 interfaceC926660a73) {
        if (Live.getService() != null) {
            Live.getService().updateBroadcastRoomHashTag(c1445430nbm, interfaceC926660a73);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public Observable<Unit> addExternalJsBridgeFactory(String str, AbstractC945640abf abstractC945640abf) {
        if (Live.getService() != null) {
            return Live.getService().addExternalJsBridgeFactory(str, abstractC945640abf);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public Fragment createCommonVerifyFragment(Context context, Bundle bundle) {
        if (Live.getService() != null) {
            return Live.getService().createCommonVerifyFragment(context, bundle);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public Fragment createLiveBroadcastFragment(InterfaceC15942065x interfaceC15942065x, Bundle bundle) {
        if (Live.getService() != null) {
            return Live.getService().createLiveBroadcastFragment(interfaceC15942065x, bundle);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public InterfaceC927350a8A createLiveDistributionController(boolean z, C282550Ava c282550Ava) {
        if (Live.getService() != null) {
            return Live.getService().createLiveDistributionController(z, c282550Ava);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public Fragment createLiveDynamicFragment(long j, Bundle bundle) {
        if (Live.getService() != null) {
            return Live.getService().createLiveDynamicFragment(j, bundle);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public Fragment createLiveLynxFragment(Context context, Bundle bundle) {
        if (Live.getService() != null) {
            return Live.getService().createLiveLynxFragment(context, bundle);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public InterfaceC282640Avj createLiveRoomFragment(long j, Bundle bundle) {
        if (Live.getService() != null) {
            return Live.getService().createLiveRoomFragment(j, bundle);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public Fragment createLiveSubBroadcastFragment(InterfaceC15942065x interfaceC15942065x, Bundle bundle) {
        if (Live.getService() != null) {
            return Live.getService().createLiveSubBroadcastFragment(interfaceC15942065x, bundle);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public C280640AsV getActivityProxy(FragmentActivity fragmentActivity, int i) {
        if (Live.getService() != null) {
            return Live.getService().getActivityProxy(fragmentActivity, i);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public InterfaceC1407480mcZ getBarrageLauncher(Context context, ViewGroup viewGroup) {
        if (Live.getService() != null) {
            return Live.getService().getBarrageLauncher(context, viewGroup);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public Fragment getLiveLynxFragment(Context context, String str) {
        if (Live.getService() != null) {
            return Live.getService().getLiveLynxFragment(context, str);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public Spannable parseEmoji(Spannable spannable, int i) {
        if (Live.getService() != null) {
            return Live.getService().parseEmoji(spannable, i);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public Spannable parseEmojiV2(SpannableString spannableString, int i) {
        if (Live.getService() != null) {
            return Live.getService().parseEmojiV2(spannableString, i);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public <T> T parseLiveStatusPushEvent(byte[] bArr, Class<T> cls) {
        if (Live.getService() != null) {
            return (T) Live.getService().parseLiveStatusPushEvent(bArr, cls);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void preInitStartLiveData(Long l, String... strArr) {
        if (Live.getService() != null) {
            Live.getService().preInitStartLiveData(l, strArr);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public C1407900mdF preload(String str, String str2) {
        if (Live.getService() != null) {
            return Live.getService().preload(str, str2);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public Single<Long> queryRoomId(String str, String str2) {
        if (Live.getService() != null) {
            return Live.getService().queryRoomId(str, str2);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public boolean prePullStream(long j, Bundle bundle) {
        Lazy lazy = ServiceCache.LIZ;
        if (((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(InterfaceC910700ZhJ.class) == null) {
            return false;
        }
        return ((InterfaceC910700ZhJ) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(InterfaceC910700ZhJ.class)).prePullStream(j, bundle);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void saveProgressToLocal(long j, long j2) {
        Lazy lazy = ServiceCache.LIZ;
        if (((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IVSHistoryProgressService.class) != null) {
            ((IVSHistoryProgressService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IVSHistoryProgressService.class)).saveProgressToLocal(j, j2);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void saveProgressToServer(long j, long j2) {
        Lazy lazy = ServiceCache.LIZ;
        if (((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IVSHistoryProgressService.class) != null) {
            ((IVSHistoryProgressService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IVSHistoryProgressService.class)).saveProgressToServer(j, j2);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService
    public boolean handleSchema(Context context, Uri uri) {
        if (!C1500660p2r.LIZ) {
            int i = C1019680cX5.LIZ;
            C1019670cX4.LIZ = C1500660p2r.LIZIZ;
            C1500630p2o c1500630p2o = C1500620p2n.LIZ;
            C1500630p2o contextHolder = C1500660p2r.LIZJ;
            Intrinsics.checkNotNullParameter(contextHolder, "contextHolder");
            C1500620p2n.LIZ = contextHolder;
            C1500660p2r.LIZ = true;
        }
        AbstractC1019690cX6 abstractC1019690cX6 = C1019670cX4.LIZIZ;
        if (abstractC1019690cX6 != null && abstractC1019690cX6.LIZ(context, uri)) {
            return true;
        }
        if (uri != null && LiveInitOptNewAB.LIZLLL()) {
            LiveOuterService.LLLLLLIL().LLLLLIL().getClass();
            Live.preInitLiveInBoot("predicateCanHandleSchema");
            InterfaceC1241640iJ5 interfaceC1241640iJ5 = (InterfaceC1241640iJ5) ServiceManager.getService(InterfaceC1241640iJ5.class);
            if (interfaceC1241640iJ5 != null && !interfaceC1241640iJ5.predicateCanHandle(uri)) {
                return false;
            }
        }
        if (Live.getService() == null) {
            return false;
        }
        return Live.getService().handleSchema(context, uri);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void gamePromoteMonitorLink(int i, String str, Map<String, String> map) {
        if (Live.getService() != null) {
            Live.getService().gamePromoteMonitorLink(i, str, map);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void logNotificationShow(long j, String str, String str2) {
        if (Live.getService() != null) {
            Live.getService().logNotificationShow(j, str, str2);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void matchRoomOnShowDialog(String str, DialogFragment dialogFragment, int i) {
        if (Live.getService() != null) {
            Live.getService().matchRoomOnShowDialog(str, dialogFragment, i);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void notifyCommodityNoFilterStatus(boolean z, boolean z2, ICommodityNoFilterUploadCallBack iCommodityNoFilterUploadCallBack) {
        if (Live.getService() != null) {
            Live.getService().notifyCommodityNoFilterStatus(z, z2, iCommodityNoFilterUploadCallBack);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void observePlayerEventHub(IRoomEventHub iRoomEventHub, LifecycleOwner lifecycleOwner, String str) {
        if (Live.getService() != null) {
            Live.getService().observePlayerEventHub(iRoomEventHub, lifecycleOwner, str);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void onOffsetChanged(float f, int i, long j) {
        if (Live.getService() != null) {
            Live.getService().onOffsetChanged(f, i, j);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void preInitStartLiveDataWithBundle(Bundle bundle, Long l, String... strArr) {
        if (Live.getService() != null) {
            Live.getService().preInitStartLiveDataWithBundle(bundle, l, strArr);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void sendLog(String str, Map<String, String> map, Object... objArr) {
        if (Live.getService() != null) {
            Live.getService().sendLog(str, map, objArr);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void setGamePromoteRankSetting(String str, int i, InterfaceC1407190mc6 interfaceC1407190mc6) {
        if (Live.getService() != null) {
            Live.getService().setGamePromoteRankSetting(str, i, interfaceC1407190mc6);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void startLiveBrowser(String str, Bundle bundle, Context context) {
        if (Live.getService() != null) {
            Live.getService().startLiveBrowser(str, bundle, context);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public Fragment createLiveLynxFragmentWithLifecycle(Context context, Bundle bundle, CommonLifecycle commonLifecycle) {
        if (Live.getService() != null) {
            return Live.getService().createLiveLynxFragmentWithLifecycle(context, bundle, commonLifecycle);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public IPreviewMessageManager createPreviewMessageManager(Context context, long j, Map<String, String> map) {
        if (Live.getService() != null) {
            return Live.getService().createPreviewMessageManager(context, j, map);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public IInteractFeedView getKtvRoomView(Context context, boolean z, int i) {
        if (Live.getService() != null) {
            return Live.getService().getKtvRoomView(context, z, i);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public IMessageManager getMessageManager(long j, Context context, String str) {
        if (Live.getService() != null) {
            return Live.getService().getMessageManager(j, context, str);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public IMessageManager getPersonalPageMessageManager(long j, Context context, Map<String, String> map) {
        if (Live.getService() != null) {
            return Live.getService().getPersonalPageMessageManager(j, context, map);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public IMessageManager getPrivateLetterMessageManager(long j, Context context, Map<String, String> map) {
        if (Live.getService() != null) {
            return Live.getService().getPrivateLetterMessageManager(j, context, map);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public IMessageManager getSearchMessageManager(long j, Context context, Map<String, String> map) {
        if (Live.getService() != null) {
            return Live.getService().getSearchMessageManager(j, context, map);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public IMessageManager getSearchPreviewMessageManager(long j, Context context, Map<String, String> map) {
        if (Live.getService() != null) {
            return Live.getService().getSearchPreviewMessageManager(j, context, map);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public boolean handleSchemaWithCallback(Context context, Uri uri, DialogInterface.OnDismissListener onDismissListener) {
        if (Live.getService() != null) {
            return Live.getService().handleSchemaWithCallback(context, uri, onDismissListener);
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public boolean isFromLiveForPreviewOrVideoHead(boolean z, boolean z2, long j) {
        if (Live.getService() != null) {
            return Live.getService().isFromLiveForPreviewOrVideoHead(z, z2, j);
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void matchRoomOnShowDialog(String str, Dialog dialog, int i) {
        if (Live.getService() != null) {
            Live.getService().matchRoomOnShowDialog(str, dialog, i);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void openLiveForenoticeDetailDialog(Context context, InterfaceC1445490nbs interfaceC1445490nbs, int i) {
        if (Live.getService() != null) {
            Live.getService().openLiveForenoticeDetailDialog(context, interfaceC1445490nbs, i);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public boolean prepareReplayPlayer(String str, Context context, Bundle bundle) {
        if (Live.getService() == null) {
            return false;
        }
        return Live.getService().prepareReplayPlayer(str, context, bundle);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public JSONObject readGeckoFile(String str, String str2, String str3) {
        if (Live.getService() != null) {
            return Live.getService().readGeckoFile(str, str2, str3);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public long readGeckoFileVersion(String str, String str2, String str3) {
        if (Live.getService() != null) {
            return Live.getService().readGeckoFileVersion(str, str2, str3);
        }
        return 0L;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public JSONObject readGeckoFromChannel(String str, String str2, String str3) {
        if (Live.getService() != null) {
            return Live.getService().readGeckoFromChannel(str, str2, str3);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public boolean shouldLivePushPreload(String str, String str2, String str3) {
        if (Live.getService() != null) {
            return Live.getService().shouldLivePushPreload(str, str2, str3);
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public DialogFragment showRechargeDialogExternal(Context context, Bundle bundle, InterfaceC21151517jC interfaceC21151517jC) {
        if (Live.getService() == null) {
            return null;
        }
        return Live.getService().showRechargeDialogExternal(context, bundle, interfaceC21151517jC);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public boolean startAiPredict(String str, JSONObject jSONObject, InterfaceC910970Zhk interfaceC910970Zhk) {
        Lazy lazy = ServiceCache.LIZ;
        InterfaceC912270Zjq interfaceC912270Zjq = (InterfaceC912270Zjq) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(InterfaceC912270Zjq.class);
        if (interfaceC912270Zjq == null) {
            return false;
        }
        return interfaceC912270Zjq.predict(str, jSONObject, interfaceC910970Zhk);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public Single<Map<String, Boolean>> verifyWithDrawCertification(Activity activity, String str, List<String> list) {
        if (Live.getService() != null) {
            return Live.getService().verifyWithDrawCertification(activity, str, list);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public String warmUpRoomPlayer(long j, Bundle bundle, Context context) {
        if (Live.getService() != null) {
            return Live.getService().warmUpRoomPlayer(j, bundle, context);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public Observable<Room> fetchRoomInfo(long j, String str, String str2) {
        LiveRoomInfoApi.LIZ.getClass();
        return C925490a5A.LIZ().fetchUserRoom(j, str, str2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).map(new C1GLA());
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public boolean preCreateSurface(Context context, long j, Bundle bundle) {
        Lazy lazy = ServiceCache.LIZ;
        if (((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(InterfaceC910700ZhJ.class) == null) {
            return false;
        }
        return ((InterfaceC910700ZhJ) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(InterfaceC910700ZhJ.class)).preCreateSurface(context, j, bundle);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void saveFirstShowProgressToLocal(long j, long j2, boolean z) {
        Lazy lazy = ServiceCache.LIZ;
        if (((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IVSHistoryProgressService.class) != null) {
            ((IVSHistoryProgressService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IVSHistoryProgressService.class)).saveFirstShowProgressToLocal(j, j2, z);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void openLiveForenoticeDetailDialog(Context context, InterfaceC1445490nbs interfaceC1445490nbs, int i, String str) {
        if (Live.getService() != null) {
            Live.getService().openLiveForenoticeDetailDialog(context, interfaceC1445490nbs, i, str);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void relevantLiveEnterDrawerFeed(Context context, String str, String str2, Bundle bundle) {
        if (Live.getService() != null) {
            Live.getService().relevantLiveEnterDrawerFeed(context, str, str2, bundle);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public IMessageManager createCustomSceneMessageManager(String str, long j, Context context, Map<String, String> map) {
        if (Live.getService() != null) {
            return Live.getService().createCustomSceneMessageManager(str, j, context, map);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public JSONObject getCommonProps(Context context, String str, Boolean bool, String str2) {
        if (Live.getService() != null) {
            return Live.getService().getCommonProps(context, str, bool, str2);
        }
        return new JSONObject();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void postReportReason(long j, long j2, long j3, String str) {
        if (Live.getService() != null) {
            Live.getService().postReportReason(j, j2, j3, str);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public boolean proxyLiveJsb(Context context, String str, JSONObject jSONObject, InterfaceC1410430mhK interfaceC1410430mhK) {
        if (Live.getService() != null) {
            return Live.getService().proxyLiveJsb(context, str, jSONObject, interfaceC1410430mhK);
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void requestLLPanelIfWatchLater(long j, CompositeDisposable compositeDisposable, String str, Function1<List<C07N2>, Unit> function1) {
        if (Live.getService() != null) {
            Live.getService().requestLLPanelIfWatchLater(j, compositeDisposable, str, function1);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void tryGetReplayRoom(long j, long j2, String str, IEnterReplayCallback iEnterReplayCallback) {
        if (Live.getService() == null) {
            return;
        }
        Live.getService().tryGetReplayRoom(j, j2, str, iEnterReplayCallback);
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public Observable<Room> fetchRoomInfoWithScene(long j, String str, String str2, String str3) {
        LiveRoomInfoApi.LIZ.getClass();
        return C925490a5A.LIZ().fetchUserRoomWithScene(j, str, str2, str3).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).map(new C1GLA());
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public IInteractFeedView getKtvRoomView(View view, Context context, boolean z, int i) {
        if (Live.getService() != null) {
            return Live.getService().getKtvRoomView(view, context, z, i);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public IMessageManager createUnifyMessageManager(int i, int i2, long j, Context context, Map<String, String> map) {
        if (Live.getService() != null) {
            return Live.getService().createUnifyMessageManager(i, i2, j, context, map);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public Observable<C1485210odw> getFollowService(String str, long j, String str2, String str3, HashMap<String, String> map) {
        if (Live.getService() != null) {
            return Live.getService().getFollowService(str, j, str2, str3, map);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void handleShowGamePromoteRankSetting(Context context, int i, String str, Boolean bool, InterfaceC1407190mc6 interfaceC1407190mc6) {
        if (Live.getService() != null) {
            Live.getService().handleShowGamePromoteRankSetting(context, i, str, bool, interfaceC1407190mc6);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void handleShowLinkDistributionSetting(Context context, int i, String str, Boolean bool, InterfaceC310590Bzi interfaceC310590Bzi) {
        if (Live.getService() != null) {
            Live.getService().handleShowLinkDistributionSetting(context, i, str, bool, interfaceC310590Bzi);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void launchMatchTicketShare(Activity activity, Boolean bool, String str, String str2, String str3) {
        if (Live.getService() != null) {
            Live.getService().launchMatchTicketShare(activity, bool, str, str2, str3);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void openShareDialog(Context context, Activity activity, DataCenter dataCenter, Room room, C07RV c07rv) {
        if (Live.getService() != null) {
            Live.getService().openShareDialog(context, activity, dataCenter, room, c07rv);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void preInflateVerticalView(Context context, int i, int i2, Set<String> set, boolean z) {
        if (Live.getService() != null) {
            Live.getService().preInflateVerticalView(context, i, i2, set, z);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void requestLiveAddWatchLater(long j, String str, CompositeDisposable compositeDisposable, String str2, Function1<C07L9, Unit> function1) {
        if (Live.getService() != null) {
            Live.getService().requestLiveAddWatchLater(j, str, compositeDisposable, str2, function1);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void requestLiveCancelWatchLater(long j, String str, CompositeDisposable compositeDisposable, String str2, Function1<C07L9, Unit> function1) {
        if (Live.getService() != null) {
            Live.getService().requestLiveCancelWatchLater(j, str, compositeDisposable, str2, function1);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void showNotificationSettingBottomDialog(Context context, long j, String str, String str2, InterfaceC944200aZL interfaceC944200aZL) {
        if (Live.getService() != null) {
            Live.getService().showNotificationSettingBottomDialog(context, j, str, str2, interfaceC944200aZL);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void verify(Activity activity, String str, Bundle bundle, InterfaceC1236290iAS interfaceC1236290iAS, boolean z) {
        if (Live.getService() != null) {
            Live.getService().verify(activity, str, bundle, interfaceC1236290iAS, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public void notificationSettingModify(Context context, String str, long j, String str2, InterfaceC944200aZL interfaceC944200aZL, boolean z) {
        if (Live.getService() != null) {
            Live.getService().notificationSettingModify(context, str, j, str2, interfaceC944200aZL, z);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void launchMatchShareByRoomId(Context context, String str, int i, String str2, String str3, String str4, boolean z) {
        if (Live.getService() != null) {
            Live.getService().launchMatchShareByRoomId(context, str, i, str2, str3, str4, z);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void walletIntercept(Activity activity, int i, String str, InterfaceC1416190mqc interfaceC1416190mqc, String str2, String str3, boolean z) {
        if (Live.getService() != null) {
            Live.getService().walletIntercept(activity, i, str, interfaceC1416190mqc, str2, str3, z);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void cjPay(Context context, String str, String str2, Map<String, String> map, String str3, Map<String, String> map2, Map<String, String> map3, ILiveCJPayObserver iLiveCJPayObserver) {
        if (Live.getService() != null) {
            Live.getService().cjPay(context, str, str2, map, str3, map2, map3, iLiveCJPayObserver);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public void openRealNameAuth(Activity activity, String str, String str2, String str3, String str4, String str5, String str6, ILiveRealNameCallback iLiveRealNameCallback) {
        if (Live.getService() != null) {
            Live.getService().openRealNameAuth(activity, str, str2, str3, str4, str5, str6, iLiveRealNameCallback);
        }
    }
}
