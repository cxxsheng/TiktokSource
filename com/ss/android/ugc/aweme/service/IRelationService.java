package com.ss.android.ugc.aweme.service;

import X.AbstractC19824012aZ;
import X.AbstractC856610XcG;
import X.C055H;
import X.C0VKI;
import X.C0VWE;
import X.C0XM0;
import X.C104R;
import X.C10G0;
import X.C10VK;
import X.C10Y3;
import X.C1149230fu2;
import X.C115E;
import X.C19349010g9;
import X.C19423510sA;
import X.C19423610sB;
import X.InterfaceC1019820cXJ;
import X.InterfaceC1019840cXL;
import X.InterfaceC1020980cZB;
import X.InterfaceC1085040eEV;
import X.InterfaceC1142810fjg;
import X.InterfaceC1682460tm5;
import X.InterfaceC192309105g;
import X.InterfaceC19303210Xb;
import X.InterfaceC19304210Xl;
import X.InterfaceC19305110Xu;
import X.InterfaceC19320710ba;
import X.InterfaceC19325910cQ;
import X.InterfaceC19326510cW;
import X.InterfaceC19328310co;
import X.InterfaceC19331610dL;
import X.InterfaceC19338610eT;
import X.InterfaceC19339010eX;
import X.InterfaceC19364310ic;
import X.InterfaceC19369110jO;
import X.InterfaceC19378710kw;
import X.InterfaceC19378810kx;
import X.InterfaceC19388310mU;
import X.InterfaceC19423310s8;
import X.InterfaceC19427010sj;
import X.InterfaceC19437510uQ;
import X.InterfaceC1967807gX;
import X.InterfaceC20665015mv;
import X.InterfaceC21437418oD;
import X.InterfaceC2251081Cwx;
import X.InterfaceC2255241D8t;
import X.InterfaceC378750EmM;
import X.InterfaceC812220Vmr;
import X.InterfaceC820140Vzd;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.common.follow.FollowUserButtonTextConfig;
import com.ss.android.ugc.aweme.common.follow.RecommendScene;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.qrcode.IRelationQRCodeService;
import com.ss.android.ugc.aweme.recuserdialog.IRecommendDialogService;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;

/* loaded from: classes33.dex */
public interface IRelationService {
    InterfaceC19325910cQ abService();

    void addRevertAction(Object obj, Object obj2, String str, Integer num, List<String> list, Function4<? super Integer, ? super String, Object, ? super List<String>, Unit> function4);

    C115E appArchService();

    void convertData(C0VWE c0vwe);

    List<LegoTask> createAppLaunchBootFinishTask();

    List<LegoTask> createAppLaunchLegoTasks();

    C055H debugService();

    InterfaceC19331610dL downgradeService();

    InterfaceC21437418oD f2fService();

    InterfaceC1682460tm5 familiarFeedInsertRecommendUserCardManager();

    InterfaceC1019820cXJ familiarFeedMateCardProvider();

    InterfaceC1019840cXL familiarFeedMateInsertFrequency();

    InterfaceC1019820cXJ familiarFeedMateListProvider();

    InterfaceC19423310s8 feedService();

    InterfaceC19304210Xl followService();

    String getAccessibilityHintWhenFollow(FollowStatus followStatus);

    String getAddMateTime(User user);

    C0VKI getAfterLoginRecommendUserDataManager();

    int getCurUserDoubleFollowCount();

    InterfaceC2251081Cwx getFamiliarInviteService();

    InterfaceC19338610eT getFeedRecUserCardCommonKeva();

    InterfaceC19364310ic getFeedRecommendUserExitActionMobHelper();

    String getFollowCardType(Aweme aweme);

    FollowUserButtonTextConfig getFollowUserButtonTextConfig(RecommendScene recommendScene);

    InterfaceC1967807gX getGreetingService();

    InterfaceC19303210Xb getGuideEditRemarkNameManager();

    InterfaceC19320710ba getGuideLightInteractionAfterFollowRecUserCard();

    C10Y3 getLogService();

    AbstractC856610XcG getOtherProfileLoginGuidePopViewTask();

    InterfaceC1020980cZB getRecFeedCardShowController();

    InterfaceC1020980cZB getRecFeedSocialCardShowController();

    String getRecUserBigCardAwemeUniqueKey(Aweme aweme);

    String getRecUserBigCardTypeKey(String str);

    InterfaceC19326510cW getRecUserListExitManager();

    InterfaceC820140Vzd getRecentlyRemovedService();

    IRecommendDialogService getRecommendDialogService();

    AbstractC19824012aZ<?> getRecommendUserDialogPopViewTask(String str);

    C104R getRelationListPerformanceImproveManager();

    InterfaceC19328310co getRelationListPerformanceMonitor();

    InterfaceC19378810kx getRelationUtils();

    int getRevertAssistInfoRightPosition(Map<String, Integer> map, String str, List<String> list);

    String getRevertAssistInfoTargetId();

    List<IInterceptor> getRouteInterceptors();

    InterfaceC378750EmM imContactService();

    boolean isAwemeFamiliar(Aweme aweme);

    boolean isAwemeFamiliar(String str);

    boolean isRecUserBigCard(Aweme aweme);

    boolean isShowProfileNameGuide();

    boolean isUnFollowFamiliarVideo(Aweme aweme, String str);

    boolean isUserFamiliar(User user);

    InterfaceC19437510uQ lightInteractionService();

    void mobFollowCardBind(C19423610sB c19423610sB);

    boolean mobFollowFromCard(C19423510sA c19423510sA);

    void mobFollowPushOffLineFriends(C19349010g9 c19349010g9);

    void mobRemarkEntranceStatus(User user);

    C10VK mobService();

    boolean needMobFollowCardFromFamiliarVideo(Aweme aweme);

    void onMainPageTabSwitched(String str);

    void onOtherProfileFullUserLoaded(User user, String str);

    InterfaceC19388310mU promoteService();

    IRelationQRCodeService qrService();

    InterfaceC19378710kw recUserBigCardService();

    @Deprecated(message = "预期后面会干掉此 service，请勿新增调用。新增 service 放到 IRecUserService 内")
    InterfaceC812220Vmr recUserLegacyService();

    InterfaceC192309105g recUserService();

    InterfaceC19339010eX recommendService();

    void registerJsb(String str);

    InterfaceC19427010sj relationTagService();

    InterfaceC19305110Xu remarkNameService();

    String replaceBrand(String str);

    InterfaceC2255241D8t rpService();

    void setAutoFollowBackToggleStatus(int i);

    InterfaceC1142810fjg shakeService();

    InterfaceC1085040eEV sharePanelEntryService();

    InterfaceC20665015mv shareService();

    boolean shouldShowShowShareHint();

    void showRelationInnerPush(C1149230fu2 c1149230fu2, Map<String, String> map, Function1<? super View, Unit> function1);

    C0XM0 socialProfileService();

    C10G0 tagService();

    void tryToShowRemoveFansSnackBar(User user, String str, LifecycleOwner lifecycleOwner, Function1<? super Integer, Unit> function1, Function4<? super Integer, ? super String, Object, ? super List<String>, Unit> function4, Function0<Unit> function0, Object obj, String str2, Integer num, List<String> list, Function0<Unit> function02);

    void updateBackFlowHint();

    InterfaceC19369110jO userViewService();
}
