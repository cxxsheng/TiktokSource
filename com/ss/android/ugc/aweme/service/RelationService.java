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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RelationService implements IRelationService {
    public static final RelationService INSTANCE = new RelationService();
    public final /* synthetic */ IRelationService a = RelationServiceImpl.createIRelationServicebyMonsterPlugin(false);

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final InterfaceC19325910cQ abService() {
        return this.a.abService();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final void addRevertAction(Object revertScene, Object obj, String str, Integer num, List<String> list, Function4<? super Integer, ? super String, Object, ? super List<String>, Unit> revert) {
        Intrinsics.checkNotNullParameter(revertScene, "revertScene");
        Intrinsics.checkNotNullParameter(revert, "revert");
        this.a.addRevertAction(revertScene, obj, str, num, list, revert);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final C115E appArchService() {
        return this.a.appArchService();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final void convertData(C0VWE loginGuideKevaModel) {
        Intrinsics.checkNotNullParameter(loginGuideKevaModel, "loginGuideKevaModel");
        this.a.convertData(loginGuideKevaModel);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final List<LegoTask> createAppLaunchBootFinishTask() {
        return this.a.createAppLaunchBootFinishTask();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final List<LegoTask> createAppLaunchLegoTasks() {
        return this.a.createAppLaunchLegoTasks();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final C055H debugService() {
        return this.a.debugService();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final InterfaceC19331610dL downgradeService() {
        return this.a.downgradeService();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final InterfaceC21437418oD f2fService() {
        return this.a.f2fService();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final InterfaceC1682460tm5 familiarFeedInsertRecommendUserCardManager() {
        return this.a.familiarFeedInsertRecommendUserCardManager();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final InterfaceC1019820cXJ familiarFeedMateCardProvider() {
        return this.a.familiarFeedMateCardProvider();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final InterfaceC1019840cXL familiarFeedMateInsertFrequency() {
        return this.a.familiarFeedMateInsertFrequency();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final InterfaceC1019820cXJ familiarFeedMateListProvider() {
        return this.a.familiarFeedMateListProvider();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final InterfaceC19423310s8 feedService() {
        return this.a.feedService();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final InterfaceC19304210Xl followService() {
        return this.a.followService();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final String getAccessibilityHintWhenFollow(FollowStatus followStatus) {
        return this.a.getAccessibilityHintWhenFollow(followStatus);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final String getAddMateTime(User user) {
        return this.a.getAddMateTime(user);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final C0VKI getAfterLoginRecommendUserDataManager() {
        return this.a.getAfterLoginRecommendUserDataManager();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final int getCurUserDoubleFollowCount() {
        return this.a.getCurUserDoubleFollowCount();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final InterfaceC2251081Cwx getFamiliarInviteService() {
        return this.a.getFamiliarInviteService();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final InterfaceC19338610eT getFeedRecUserCardCommonKeva() {
        return this.a.getFeedRecUserCardCommonKeva();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final InterfaceC19364310ic getFeedRecommendUserExitActionMobHelper() {
        return this.a.getFeedRecommendUserExitActionMobHelper();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final String getFollowCardType(Aweme aweme) {
        return this.a.getFollowCardType(aweme);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final FollowUserButtonTextConfig getFollowUserButtonTextConfig(RecommendScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return this.a.getFollowUserButtonTextConfig(scene);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final InterfaceC1967807gX getGreetingService() {
        return this.a.getGreetingService();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final InterfaceC19303210Xb getGuideEditRemarkNameManager() {
        return this.a.getGuideEditRemarkNameManager();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final InterfaceC19320710ba getGuideLightInteractionAfterFollowRecUserCard() {
        return this.a.getGuideLightInteractionAfterFollowRecUserCard();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final C10Y3 getLogService() {
        return this.a.getLogService();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final AbstractC856610XcG getOtherProfileLoginGuidePopViewTask() {
        return this.a.getOtherProfileLoginGuidePopViewTask();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final InterfaceC1020980cZB getRecFeedCardShowController() {
        return this.a.getRecFeedCardShowController();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final InterfaceC1020980cZB getRecFeedSocialCardShowController() {
        return this.a.getRecFeedSocialCardShowController();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final String getRecUserBigCardAwemeUniqueKey(Aweme aweme) {
        return this.a.getRecUserBigCardAwemeUniqueKey(aweme);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final String getRecUserBigCardTypeKey(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return this.a.getRecUserBigCardTypeKey(eventType);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final InterfaceC19326510cW getRecUserListExitManager() {
        return this.a.getRecUserListExitManager();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final InterfaceC820140Vzd getRecentlyRemovedService() {
        return this.a.getRecentlyRemovedService();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final IRecommendDialogService getRecommendDialogService() {
        return this.a.getRecommendDialogService();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final AbstractC19824012aZ<?> getRecommendUserDialogPopViewTask(String triggerTag) {
        Intrinsics.checkNotNullParameter(triggerTag, "triggerTag");
        return this.a.getRecommendUserDialogPopViewTask(triggerTag);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final C104R getRelationListPerformanceImproveManager() {
        return this.a.getRelationListPerformanceImproveManager();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final InterfaceC19328310co getRelationListPerformanceMonitor() {
        return this.a.getRelationListPerformanceMonitor();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final InterfaceC19378810kx getRelationUtils() {
        return this.a.getRelationUtils();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final int getRevertAssistInfoRightPosition(Map<String, Integer> map, String str, List<String> list) {
        return this.a.getRevertAssistInfoRightPosition(map, str, list);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final String getRevertAssistInfoTargetId() {
        return this.a.getRevertAssistInfoTargetId();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final List<IInterceptor> getRouteInterceptors() {
        return this.a.getRouteInterceptors();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final InterfaceC378750EmM imContactService() {
        return this.a.imContactService();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final boolean isAwemeFamiliar(Aweme aweme) {
        return this.a.isAwemeFamiliar(aweme);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final boolean isAwemeFamiliar(String str) {
        return this.a.isAwemeFamiliar(str);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final boolean isRecUserBigCard(Aweme aweme) {
        return this.a.isRecUserBigCard(aweme);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final boolean isShowProfileNameGuide() {
        return this.a.isShowProfileNameGuide();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final boolean isUnFollowFamiliarVideo(Aweme aweme, String str) {
        return this.a.isUnFollowFamiliarVideo(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final boolean isUserFamiliar(User user) {
        return this.a.isUserFamiliar(user);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final InterfaceC19437510uQ lightInteractionService() {
        return this.a.lightInteractionService();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final void mobFollowCardBind(C19423610sB param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.a.mobFollowCardBind(param);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final boolean mobFollowFromCard(C19423510sA param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return this.a.mobFollowFromCard(param);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final void mobFollowPushOffLineFriends(C19349010g9 param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.a.mobFollowPushOffLineFriends(param);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final void mobRemarkEntranceStatus(User user) {
        this.a.mobRemarkEntranceStatus(user);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final C10VK mobService() {
        return this.a.mobService();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final boolean needMobFollowCardFromFamiliarVideo(Aweme aweme) {
        return this.a.needMobFollowCardFromFamiliarVideo(aweme);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final void onMainPageTabSwitched(String str) {
        this.a.onMainPageTabSwitched(str);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final void onOtherProfileFullUserLoaded(User user, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.a.onOtherProfileFullUserLoaded(user, from);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final InterfaceC19388310mU promoteService() {
        return this.a.promoteService();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public IRelationQRCodeService qrService() {
        return this.a.qrService();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final InterfaceC19378710kw recUserBigCardService() {
        return this.a.recUserBigCardService();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    @Deprecated(message = "预期后面会干掉此 service，请勿新增调用。新增 service 放到 IRecUserService 内")
    public final InterfaceC812220Vmr recUserLegacyService() {
        return this.a.recUserLegacyService();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final InterfaceC192309105g recUserService() {
        return this.a.recUserService();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final InterfaceC19339010eX recommendService() {
        return this.a.recommendService();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final void registerJsb(String str) {
        this.a.registerJsb("XBridgeStarter");
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final InterfaceC19427010sj relationTagService() {
        return this.a.relationTagService();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final InterfaceC19305110Xu remarkNameService() {
        return this.a.remarkNameService();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final String replaceBrand(String str) {
        return this.a.replaceBrand(str);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final InterfaceC2255241D8t rpService() {
        return this.a.rpService();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final void setAutoFollowBackToggleStatus(int i) {
        this.a.setAutoFollowBackToggleStatus(i);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final InterfaceC1142810fjg shakeService() {
        return this.a.shakeService();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final InterfaceC1085040eEV sharePanelEntryService() {
        return this.a.sharePanelEntryService();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final InterfaceC20665015mv shareService() {
        return this.a.shareService();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final boolean shouldShowShowShareHint() {
        return this.a.shouldShowShowShareHint();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final void showRelationInnerPush(C1149230fu2 param, Map<String, String> extraMob, Function1<? super View, Unit> clickCallback) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(extraMob, "extraMob");
        Intrinsics.checkNotNullParameter(clickCallback, "clickCallback");
        this.a.showRelationInnerPush(param, extraMob, clickCallback);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final C0XM0 socialProfileService() {
        return this.a.socialProfileService();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final C10G0 tagService() {
        return this.a.tagService();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final void tryToShowRemoveFansSnackBar(User user, String enterFrom, LifecycleOwner lifecycleOwner, Function1<? super Integer, Unit> removeEvent, Function4<? super Integer, ? super String, Object, ? super List<String>, Unit> revert, Function0<Unit> sendRequest, Object obj, String str, Integer num, List<String> list, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(removeEvent, "removeEvent");
        Intrinsics.checkNotNullParameter(revert, "revert");
        Intrinsics.checkNotNullParameter(sendRequest, "sendRequest");
        this.a.tryToShowRemoveFansSnackBar(user, enterFrom, lifecycleOwner, removeEvent, revert, sendRequest, obj, str, num, list, function0);
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final void updateBackFlowHint() {
        this.a.updateBackFlowHint();
    }

    @Override // com.ss.android.ugc.aweme.service.IRelationService
    public final InterfaceC19369110jO userViewService() {
        return this.a.userViewService();
    }
}
