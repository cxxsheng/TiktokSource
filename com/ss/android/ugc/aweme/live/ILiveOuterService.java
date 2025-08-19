package com.ss.android.ugc.aweme.live;

import X.AbstractC1023460cdB;
import X.C039H;
import X.C0LDR;
import X.C0ULR;
import X.C0YBS;
import X.C1023690cdY;
import X.C1092490eQW;
import X.C10935049i;
import X.C1120790fAA;
import X.C1238220iDZ;
import X.C1238340iDl;
import X.C1238990iEo;
import X.C1255380ifF;
import X.C1295040jhD;
import X.C1295050jhE;
import X.C12CX;
import X.C1337000kmt;
import X.C1420650mxo;
import X.C1422980n1Z;
import X.C1489205lX;
import X.C14NM;
import X.C14NT;
import X.C14NW;
import X.C14NX;
import X.C14O7;
import X.C1825880xVP;
import X.C19500211Av;
import X.C19775912Iw;
import X.C19826012at;
import X.C19860912gW;
import X.C19861012gX;
import X.C19862412gl;
import X.C20350814dL;
import X.C20645015jh;
import X.C20645415jl;
import X.C20841816aL;
import X.C21642719gE;
import X.C2209841BUd;
import X.C2246781Cq1;
import X.C2267061Dhd;
import X.C2270271Dmo;
import X.C2322291FoW;
import X.C773740UGr;
import X.C778450UYu;
import X.C795250V1k;
import X.C818810VxU;
import X.C904370ZTc;
import X.C909540ZfR;
import X.C917670ZsY;
import X.C922250Zzw;
import X.C927310a86;
import X.C927800a8t;
import X.C928110a9O;
import X.C941200aUV;
import X.C941570aV6;
import X.C943660aYT;
import X.InterfaceC1295030jhC;
import X.InterfaceC202425142i;
import X.InterfaceC282640Avj;
import X.InterfaceC639530Ow0;
import X.InterfaceC927160a7r;
import X.InterfaceC952790anC;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RemoteViewsService;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.model.longpresspanel.ItemIdentity;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livesdkapi.browse.LiveSubscriberJsEvent;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.lifecycle.ILiveLifecycle;
import com.bytedance.android.livesdkapi.openplatform.IOpenPlatformGameService;
import com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter;
import com.bytedance.android.livesdkapi.paramtransfer.produce.BaseRoomParamsProducer;
import com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper;
import com.bytedance.android.livesdkapi.roomplayer.IRoomLifecycleObserver;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.lynx.tasm.behavior.Behavior;
import com.ss.android.ugc.aweme.ad.TopLiveFilterServiceImp;
import com.ss.android.ugc.aweme.avatarpreview.LiveAvatarPreviewManager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.extendbusiness.FeedLiveAvatarPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import com.ss.android.ugc.aweme.im.live.IMChatProxy;
import com.ss.android.ugc.aweme.im.live.IMLiveStatusViewModel;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.legoImp.request.idle.LiveInitRequest;
import com.ss.android.ugc.aweme.legoImp.task.CommunitySmartClientInitTask;
import com.ss.android.ugc.aweme.legoImp.task.InitLiveServiceTask;
import com.ss.android.ugc.aweme.legoImp.task.LiveAdvancedInitTask;
import com.ss.android.ugc.aweme.legoImp.task.LiveClassPreloadTask;
import com.ss.android.ugc.aweme.legoImp.task.LiveGiftAssetInitTask;
import com.ss.android.ugc.aweme.legoImp.task.LiveLowPriorityInitTask;
import com.ss.android.ugc.aweme.live.extend.FeedLiveBottomExtendModule;
import com.ss.android.ugc.aweme.live.feedpage.CheckLiveStateService;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateManagerV2;
import com.ss.android.ugc.aweme.live.hostbusiness.LiveDouPlusDialog;
import com.ss.android.ugc.aweme.live.hostbusiness.MarqueeQrCodeShareParams;
import com.ss.android.ugc.aweme.live.model.LiveShareTicketResponse;
import com.ss.android.ugc.aweme.live.player.LivePlayHelper;
import com.ss.android.ugc.aweme.live.pullstream.LivePreviewPrePullStrategy;
import com.ss.android.ugc.aweme.live.ui.VSBarView;
import com.ss.android.ugc.aweme.live.util.LivePluginPreloadTask;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.requesttask.idle.FetchLiveSettingRequest;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.xtab.LiveXTabServiceImpl;
import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public interface ILiveOuterService {
    IReplayPlayerHelper LIZ(FrameLayout frameLayout);

    boolean LIZIZ();

    void LIZJ();

    Integer LIZLLL();

    void LJ(Activity activity, String str);

    boolean LJFF();

    C927310a86 LJI(int i, C778450UYu c778450UYu);

    void LJII(Activity activity, C12CX c12cx, Map<String, String> map);

    void LJIIIIZZ();

    void LJIIIZ(C1238220iDZ c1238220iDZ);

    boolean LJIIJ();

    C909540ZfR LJIIJJI();

    boolean LJIIL(long j);

    C19826012at LJIILIIL();

    void LJIILJJIL(int i);

    void LJIILL();

    C19500211Av LJIILLIIL(Context context);

    C1255380ifF LJIIZILJ();

    void LJIJ();

    void LJIJI(Object obj, TextExtraStruct textExtraStruct, Aweme aweme, String str);

    void LJIJJ();

    void LJIJJLI(Aweme aweme);

    IPaidLivePresenter LJIL();

    void LJJ(FragmentActivity fragmentActivity, ShareParams shareParams);

    C2322291FoW LJJI();

    CommunitySmartClientInitTask LJJIFFI();

    boolean LJJII(String str);

    void LJJIII();

    void LJJIIJ();

    void LJJIIJZLJL();

    C19860912gW LJJIIZ(String str, JSONObject jSONObject);

    Aweme LJJIIZI(C1023690cdY c1023690cdY);

    void LJJIJ();

    void LJJIJIIJI(Class cls, C1825880xVP c1825880xVP);

    void LJJIJIIJIL(Context context, String str, String str2, Map map, String str3, Map map2, Map map3, C1422980n1Z c1422980n1Z);

    void LJJIJIL(Function1<Boolean, Unit> function1);

    void LJJIJL(long j);

    void LJJIJLIJ();

    void LJJIL(Aweme aweme, Room room, Bundle bundle, String str);

    boolean LJJIZ();

    OptionAction LJJJ(Object obj);

    void LJJJI();

    InterfaceC202425142i LJJJIL();

    C2267061Dhd LJJJJ();

    C773740UGr LJJJJI();

    void LJJJJIZL();

    LivePluginPreloadTask LJJJJJ();

    void LJJJJJL(Context context, Boolean bool, String str, String str2, String str3);

    boolean LJJJJL();

    void LJJJJLI();

    void LJJJJLL();

    C1420650mxo LJJJJZ();

    void LJJJJZI();

    void LJJJLIIL(InterfaceC282640Avj interfaceC282640Avj);

    void LJJJLL(long j, LiveType liveType);

    void LJJJLZIJ(Context context, Long l, String str, Bundle bundle);

    void LJJJZ(JSONObject jSONObject, JSONObject jSONObject2);

    C039H LJJL();

    MarqueeQrCodeShareParams LJJLI();

    void LJJLIIIIJ(Context context, int i, String str, String str2, String str3);

    void LJJLIIIJ(View view, String str, Map<String, String> map);

    C2246781Cq1 LJJLIIIJILLIZJL();

    void LJJLIIIJJI(String str);

    void LJJLIIIJJIZ(DmtTextView dmtTextView, Float f);

    BehaviorSubject LJJLIIIJL(Boolean bool, Boolean bool2);

    void LJJLIIIJLJLI();

    void LJJLIIIJLLLLLLLZ(Bundle bundle);

    String LJJLIIJ();

    void LJJLIL();

    C1489205lX LJJLJ();

    void LJJLJLI(Context context, InterfaceC927160a7r interfaceC927160a7r, Aweme aweme, String str);

    void LJJLL();

    void LJJZ(C943660aYT c943660aYT);

    Class<? extends Activity> LJJZZI();

    void LJJZZIII();

    int LJL(Aweme aweme, String str);

    C0YBS LJLI();

    Boolean LJLIIIL(Aweme aweme, String str);

    boolean LJLIIL(String str);

    boolean LJLIL();

    void LJLILLLLZI();

    C795250V1k LJLJI();

    void LJLJJI(Context context, Aweme aweme, String str, String str2, String str3, String str4, String str5, String str6);

    Class<? extends RemoteViewsService> LJLJJL();

    C1295040jhD LJLJJLL();

    long LJLJL();

    FeedLiveAvatarPresenter LJLJLJ();

    FetchLiveSettingRequest LJLJLLL();

    FeedLiveBottomExtendModule LJLL();

    List<String> LJLLI();

    C904370ZTc LJLLILLLL();

    InitLiveServiceTask LJLLJ();

    boolean LJLLL(String str);

    boolean LJLLLL();

    boolean LJLLLLLL();

    void LJLZ();

    List<String> LJZ();

    LivePlayHelper LJZI(Runnable runnable);

    void LJZL();

    VSBarView LL(Context context);

    C20841816aL LLD();

    C14O7 LLF();

    void LLFF(Aweme aweme, String str);

    Class<? extends FragmentActivity> LLFFF();

    PublishCallback LLFII();

    InterfaceC282640Avj LLFZ(IFeedViewHolder iFeedViewHolder);

    void LLI();

    C941200aUV LLIFFJFJJ();

    Pair LLII();

    void LLIIII();

    void LLIIIILZ(Bundle bundle);

    void LLIIIJ();

    CheckLiveStateService LLIIIL();

    C927310a86 LLIIIZ(int i);

    boolean LLIIJI();

    String LLIIJLIL();

    Boolean LLIIL();

    void LLIILII();

    void LLIILZL();

    void LLIIZ(boolean z, boolean z2, Context context, C1120790fAA c1120790fAA);

    C0LDR LLIL(FragmentActivity fragmentActivity);

    void LLILII(Context context, Aweme aweme, Long l);

    void LLILIL(View view);

    void LLILL();

    BehaviorSubject LLILLIZIL(Boolean bool);

    boolean LLILLJJLI();

    boolean LLILLL(Context context, String str, JSONObject jSONObject, C14NW c14nw);

    ILiveDouPlusService LLILZ();

    CheckLiveStateService LLILZIL();

    View LLILZLL(Context context, String str, String str2, String str3);

    LiveAvatarPreviewManager LLIZ(Context context);

    boolean LLIZLLLIL();

    void LLJ(C1238340iDl c1238340iDl);

    C19861012gX LLJI(String str, JSONObject jSONObject);

    void LLJIJIL();

    C14NM LLJILJIL();

    LiveInitRequest LLJILJILJ();

    boolean LLJILLL(long j);

    C1337000kmt LLJJ(AbstractC1023460cdB abstractC1023460cdB);

    void LLJJI();

    Observable<LiveShareTicketResponse> LLJJIII(long j, long j2);

    boolean LLJJIJI(String str);

    void LLJJIJIIJIL();

    LiveAdvancedInitTask LLJJIJIL();

    C19862412gl LLJJJ();

    void LLJJJIL();

    C1295040jhD LLJJJJ();

    Class LLJJJJJIL();

    void LLJJJJLIIL();

    boolean LLJJL(C917670ZsY c917670ZsY);

    void LLJJLIIIJLLLLLLLZ();

    LiveDouPlusDialog LLJL(Context context, String str);

    boolean LLJLIL();

    void LLJLILLLLZIIL();

    List<Object> LLJLL(Object obj);

    C941570aV6 LLJLLIL();

    IMLiveStatusViewModel LLJLLL(FragmentActivity fragmentActivity);

    <T> T LLJZ(String str, T t2, Type type, Boolean bool);

    void LLJZIJLIL();

    C20645015jh LLL();

    C2270271Dmo LLLF();

    ILive LLLFF();

    Map<String, String> LLLFFI();

    Class<? extends FragmentActivity> LLLFZ();

    C21642719gE LLLI();

    C2209841BUd LLLII();

    void LLLIIII(long j, long j2);

    C818810VxU LLLIIIIL();

    void LLLIIIL(long j);

    LiveClassPreloadTask LLLIIL();

    LiveStateManagerV2 LLLIILIL();

    void LLLIL(Activity activity, String str, String str2, String str3, String str4, String str5, String str6, C14NX c14nx);

    void LLLILZ();

    Integer LLLILZJ(Aweme aweme);

    C927800a8t LLLILZLLLI();

    C20645415jl LLLIZZ();

    LiveLowPriorityInitTask LLLJ();

    long LLLJIL(long j);

    C0ULR LLLJL();

    boolean LLLL(Room room, LivePreviewPrePullStrategy livePreviewPrePullStrategy);

    C928110a9O LLLLII();

    Object LLLLIIIILLL(Object obj, String str);

    void LLLLIIL(long j);

    void LLLLIILL();

    LiveXTabServiceImpl LLLLIILLL();

    void LLLLIL();

    IMChatProxy LLLLILI(FragmentActivity fragmentActivity);

    boolean LLLLJ();

    void LLLLJI(View view);

    C10935049i LLLLL(Context context);

    C1295050jhE LLLLLIL();

    LiveGiftAssetInitTask LLLLLILLIL();

    List<LegoComponent> LLLLLJIL();

    C1092490eQW LLLLLJLJLL(Object obj, ItemIdentity itemIdentity, boolean z, Object obj2, boolean z2);

    void LLLLLL();

    void addRoomLifecycleObserver(long j, IRoomLifecycleObserver iRoomLifecycleObserver);

    void blockVSLiveRotate(Boolean bool);

    void checkAndFinishBroadcastActivityBefore();

    BaseRoomParamsProducer createRoomParamsProducer(String str, Object obj);

    void ecOpenSchema(Context context, String str, Bundle bundle);

    void endWatchLiveForCall(boolean z, Function0<Unit> function0);

    void genCreateRoomTopic(Map<String, String> map, ArrayList<Map<String, String>> arrayList);

    C19775912Iw getCloudGameTraceMonitor();

    TopLiveFilterServiceImp getFilterService();

    C20350814dL getGameTraceMonitor();

    void getIndependentTaskManager();

    ILive getLive();

    String getLiveCoreVersion();

    String getLiveDomain();

    void getLiveFeedParamService();

    ILiveLifecycle getLiveLifeCycle();

    Class<? extends FragmentActivity> getLivePlayActivityClass();

    Pair<Integer, String> getLivePushOpenType();

    C922250Zzw getLiveRecommendToFiendsService();

    InterfaceC1295030jhC getLiveSettingService();

    <T> T getLiveSettingValue(String str, T t2);

    void getLiveSmartClientManager();

    IOpenPlatformGameService getOpenPlatformGameService();

    int getRenderThreadId();

    void getStrategyOuterService();

    int getTabPosition(String str);

    long getUpdatePreviewSelectedTime();

    int getUserConsumeLevel();

    Boolean hasLivePlayingMute();

    boolean inLivingRoom();

    void initGiftResourceCache();

    void initGiftResourceManager(Context context);

    boolean isAudienceLinkEngineOn();

    Boolean isCurrentLivePlayerMute();

    boolean isInShop();

    boolean isLiveAvailable();

    boolean isLivePushPreloadInTask(C1238990iEo c1238990iEo);

    boolean isLiveShareWithImExtra();

    boolean isSmartSDKInit();

    boolean isStreaming();

    Boolean isWidgetInPreloadList(Class cls);

    void loadLynxSoLib(View view);

    void matchRoomOnDismissDialog(String str);

    void matchRoomOnShowDialog(String str, DialogFragment dialogFragment, int i);

    void notifyIMFansManagePageDestory();

    void onEffectiveConnectionTypeChanged(int i);

    void onPacketLossComputed(int i, double d, double d2, double d3, double d4);

    void onRTTOrThroughputEstimatesComputed(int i, int i2, int i3);

    void onTTNetDetectResult(String str);

    void openSoloKtvSharePanel(Activity activity, Bundle bundle);

    boolean preEnterRoomCheck(Context context, long j, Bundle bundle);

    void preloadView(Context context);

    Map<String, IJavaMethod> provideIJavaMethods(WeakReference<Context> weakReference, IESJsBridge iESJsBridge);

    List<Behavior> provideLynxLiveBehaviors();

    Observable<LiveSubscriberJsEvent> registerJsEventSubscriber(String str);

    void registerLivePushPreloadTaskListener(C1238990iEo c1238990iEo, InterfaceC952790anC interfaceC952790anC);

    void restoreVideoRecordActivity(Context context);

    void sendUrgeRequest(String str, List<String> list, String str2, Function1<String, Unit> function1);

    void shareDirect(Activity activity, ShareParams shareParams, C14NT c14nt);

    void showLiveDisLikePopView(Room room, Context context, String str, String str2, String str3, Long l, Long l2, String str4);

    boolean showUserCellularEnable();

    InterfaceC639530Ow0 startLiveManager();

    void syncAssetsList();

    void tryPreloadMultiLinkResource();

    void uploadAlogInternal(long j, long j2, String str);
}
