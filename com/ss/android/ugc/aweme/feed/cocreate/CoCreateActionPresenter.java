package com.ss.android.ugc.aweme.feed.cocreate;

import X.C03BK;
import X.C0WJU;
import X.C0YR2;
import X.C1067490dmC;
import X.C1079320e5H;
import X.C10W6;
import X.C1667410tNo;
import X.C1690690tzM;
import X.C16EO;
import X.C19358710hi;
import X.C19358810hj;
import X.C19471010zp;
import X.C1994307ko;
import X.C21618419cJ;
import X.C23571095i;
import X.C2401111IsM;
import X.C562730LvQ;
import X.InterfaceC1067450dm8;
import X.InterfaceC1067480dmB;
import X.InterfaceC19319110bK;
import X.InterfaceC19359610hr;
import Y.AActionS570S0100000_2;
import Y.ACListenerS113S0300000_44;
import Y.ACListenerS541S0100000_13;
import Y.AConsumerS131S0100000_44;
import Y.AFunctionS476S0100000_44;
import android.app.Activity;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.cocreate.CoCreateActionPresenter;
import com.ss.android.ugc.aweme.feed.cocreate.model.CoCreatorActionRespState;
import com.ss.android.ugc.aweme.feed.cocreate.model.CoCreatorInvitationAction;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.service.INearbyService;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.ugc.aweme.CoCreatorStruct;
import com.ss.ugc.aweme.CooperationInfoStruct;
import io.reactivex.Maybe;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.maybe.MaybeFlatten;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.AFLambdaS426S0000000_13;
import kotlin.jvm.internal.ALambdaS169S1100000_44;
import kotlin.jvm.internal.ALambdaS517S0200000_44;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class CoCreateActionPresenter {
    public final FragmentActivity LIZ;
    public final Aweme LIZIZ;
    public final HashMap<String, String> LIZJ;
    public final FeedParam LIZLLL;
    public final VideoItemParams LJ;
    public final Lazy LJFF;
    public DuxBasicPanel LJI;
    public String LJII;
    public String LJIIIIZZ;
    public boolean LJIIIZ;
    public final CoCreateVM LJIIJ;

    public final boolean LIZ() {
        return Intrinsics.areEqual(AccountProxyService.get().userService().getCurUserId(), this.LIZIZ.getAuthorUid());
    }

    public final String LIZJ() {
        String eventType = this.LIZLLL.getEventType();
        if (!Intrinsics.areEqual(eventType, "message") && !Intrinsics.areEqual(eventType, "chat")) {
            return "other";
        }
        String eventType2 = this.LIZLLL.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType2, "getEventType(...)");
        return eventType2;
    }

    public final void LJI() {
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(this.LIZ);
        duxAlertDialogBuilder.horizontalButton();
        duxAlertDialogBuilder.title("好友受邀方式");
        duxAlertDialogBuilder.message("你发布的公开作品，共创者可通过「消息-服务通知-抖音创作者中心」接受邀请；你也可分享本作品至私信，方便对方接受邀请");
        duxAlertDialogBuilder.autoDismiss(true);
        duxAlertDialogBuilder.verticalButton();
        duxAlertDialogBuilder.positiveButton("我知道了", AFLambdaS426S0000000_13.get$arr$(19));
        DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
        TextView messageView = duxAlertDialogBuild.getMessageView();
        if (messageView != null) {
            messageView.setMaxLines(UserPublishActiveness.INVALID_VALUE);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuild);
    }

    public final void LJ(CoCreatorInvitationAction coCreatorInvitationAction) {
        String uid;
        String str;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        User author = this.LIZIZ.getAuthor();
        if (author == null || (uid = author.getUid()) == null) {
            uid = "";
        }
        eventMapBuilder.appendParam("to_user_id", uid);
        eventMapBuilder.appendParam("group_id", this.LIZIZ.getAid());
        eventMapBuilder.appendParam("from_page", LIZJ());
        eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) this.LIZJ);
        if (coCreatorInvitationAction == CoCreatorInvitationAction.Accept) {
            str = "accept_co_publish_invite";
        } else {
            str = "reject_co_publish_invite";
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.cocreate.CoCreateActionPresenter", "com.ss.android.ugc.aweme.feed.cocreate.CoCreateActionPresenter", "mobInvitationAction", "(Lcom/ss/android/ugc/aweme/feed/cocreate/model/CoCreatorInvitationAction;)V", "0");
    }

    public final void LIZIZ(final CoCreatorStruct coCreatorStruct) {
        String vsResultId;
        int type;
        String previousPage;
        String repostFromGroupId;
        String str;
        C562730LvQ c562730LvQ = C1994307ko.b;
        FragmentActivity fragmentActivity = this.LIZ;
        c562730LvQ.getClass();
        if (TextUtils.isEmpty(C562730LvQ.LIZ(fragmentActivity).getVsResultId())) {
            vsResultId = C16EO.LIZIZ(this.LIZIZ);
        } else {
            vsResultId = C562730LvQ.LIZ(this.LIZ).getVsResultId();
        }
        this.LIZIZ.getIsForcePlaced();
        FollowUserEvent followUserEvent = new FollowUserEvent();
        C1067490dmC c1067490dmC = InterfaceC1067480dmB.h1;
        InterfaceC1067450dm8 interfaceC1067450dm8LIZIZ = C1079320e5H.LIZIZ(this.LIZ, this.LIZLLL.getEventType(), this.LIZIZ.getAid());
        c1067490dmC.getClass();
        int i = 0;
        followUserEvent.LJIJJ(C1067490dmC.LIZJ(interfaceC1067450dm8LIZIZ), new String[0]);
        String scene = this.LIZLLL.getScene();
        Intrinsics.checkNotNullExpressionValue(scene, "getScene(...)");
        if (!TextUtils.isEmpty(scene)) {
            followUserEvent.LJJJJI = scene;
        }
        if (C1667410tNo.LIZLLL(this.LIZIZ)) {
            followUserEvent.LJLJJLL = C1667410tNo.LIZIZ(this.LIZIZ);
            followUserEvent.LJLJJL = "trailer_prop_like";
        }
        if (!TextUtils.isEmpty(this.LIZLLL.getScene())) {
            followUserEvent.LJJJJI = this.LIZLLL.getScene();
        }
        if (!TextUtils.isEmpty(this.LIZLLL.getSearchPage())) {
            followUserEvent.LIZLLL("search_page", this.LIZLLL.getSearchPage());
        }
        for (Map.Entry<String, String> entry : this.LIZJ.entrySet()) {
            followUserEvent.LIZLLL(entry.getKey(), entry.getValue());
        }
        INearbyService iNearbyServiceLIZIZ = NearbyServiceImpl.LIZIZ();
        Aweme aweme = this.LIZIZ;
        if (aweme.fromNearbyBar != null && C2401111IsM.LIZIZ.LLILII(aweme)) {
            type = 31;
        } else if (this.LIZIZ.getRelationLabel() == null) {
            type = -1;
        } else {
            RelationDynamicLabel relationLabel = this.LIZIZ.getRelationLabel();
            Intrinsics.checkNotNull(relationLabel);
            type = relationLabel.getType();
        }
        if (((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration() > 0) {
            followUserEvent.LIZLLL("interact_video_progress", String.valueOf((((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition() * 1.0f) / ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration()));
        }
        if (this.LIZIZ.isCopyRightLongVideo()) {
            ILongVideoPlusService.LIZ.getClass();
            followUserEvent.appendExtraParams(ILongVideoPlusService.Companion.LIZ().LJIJJ(null, this.LIZIZ, this.LIZLLL.getEventType()));
        }
        followUserEvent.LIZLLL("co_publish_author_id", C21618419cJ.LJFF(this.LIZIZ, this.LIZLLL));
        followUserEvent.LIZJ = this.LIZLLL.getEventType();
        if (TextUtils.isEmpty(this.LIZLLL.getPreviousPage())) {
            previousPage = this.LIZLLL.getEventType();
        } else {
            previousPage = this.LIZLLL.getPreviousPage();
        }
        followUserEvent.LJJJJZI = previousPage;
        followUserEvent.LJJJLIIL = this.LIZLLL.getPreviousPagePosition();
        followUserEvent.LJJLIIIJILLIZJL = this.LIZIZ.isForwardAweme() ? 1 : 0;
        String repostFromUserId = "";
        if (!this.LIZIZ.isForwardAweme()) {
            repostFromGroupId = "";
        } else {
            repostFromGroupId = this.LIZIZ.getRepostFromGroupId();
        }
        followUserEvent.LJJLIIIJJI = repostFromGroupId;
        if (this.LIZIZ.isForwardAweme()) {
            repostFromUserId = this.LIZIZ.getRepostFromUserId();
        }
        followUserEvent.LJJLIIIJJIZ = repostFromUserId;
        followUserEvent.LJJLI = "co_publish_panel";
        followUserEvent.LJJJJIZL(this.LIZLLL.getPageType(), this.LIZIZ);
        followUserEvent.LJJIIZI = C16EO.LIZIZ(this.LIZIZ);
        C562730LvQ c562730LvQ2 = C1994307ko.b;
        FragmentActivity fragmentActivity2 = this.LIZ;
        c562730LvQ2.getClass();
        followUserEvent.LJJIL = C562730LvQ.LIZ(fragmentActivity2).getSearchId();
        followUserEvent.LJJIZ = C562730LvQ.LIZ(this.LIZ).getVsEnterFrom();
        followUserEvent.LJJJ = C562730LvQ.LIZ(this.LIZ).getVsEntranceType();
        followUserEvent.LJJJI = C562730LvQ.LIZ(this.LIZ).getVsSessionId();
        followUserEvent.LJJJIL = vsResultId;
        followUserEvent.LJLJL = this.LIZLLL.getFromGroupId();
        if (iNearbyServiceLIZIZ.LLLLLILLIL().LIZ(this.LIZIZ)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        followUserEvent.LJJJJLI = str;
        followUserEvent.LJJJJJL = iNearbyServiceLIZIZ.LLLLLILLIL().LIZLLL(this.LIZIZ, TokenCert.Companion.with("bpea-nearby_base_list_frag_panel_follow_user_get_mob_distance_from_cache"));
        followUserEvent.LJLLI = iNearbyServiceLIZIZ.getCurrentCityCode();
        if (this.LIZIZ.isFamiliar() && !C10W6.LJIIL(this.LIZIZ)) {
            i = 1;
        }
        followUserEvent.LLF = i;
        followUserEvent.LJLLLL = type;
        String str2 = coCreatorStruct.uid;
        followUserEvent.LJJJLL = str2;
        followUserEvent.LLFII = str2;
        followUserEvent.appendExtraParams(C0YR2.LIZLLL(this.LIZIZ, "follow", this.LIZLLL.getEnterFrom()));
        followUserEvent.appendExtraParams(CoCreatorUtils.LIZ(this.LIZIZ));
        followUserEvent.appendExtraParams(this.LIZJ);
        if (MusicCardExtKt.LIZIZ(this.LIZIZ)) {
            followUserEvent.appendExtraParams(C03BK.LIZ(this.LIZIZ));
        }
        followUserEvent.post();
        InterfaceC19319110bK interfaceC19319110bKLIZJ = C19471010zp.LIZIZ.LIZJ();
        interfaceC19319110bKLIZJ.LJIIIZ(new InterfaceC19359610hr(this) { // from class: X.19bM
            public final /* synthetic */ CoCreateActionPresenter b;

            @Override // X.InterfaceC19359610hr
            public final void onFollowFail(Exception exc) {
                if (exc != null) {
                    C819590Vyk.LJFF(this.b.LIZ, exc, R.string.__res_0x7f11316d);
                }
            }

            @Override // X.InterfaceC19359610hr
            public final void onFollowSuccess(FollowStatus followStatus) {
                coCreatorStruct.followStatus = followStatus.getFollowStatus();
            }

            {
                this.b = this;
            }
        });
        int followFromPre = BaseListFragmentPanel.getFollowFromPre(this.LIZIZ, this.LIZLLL, this.LIZ);
        C19358810hj c19358810hj = new C19358810hj();
        c19358810hj.LIZJ(String.valueOf(coCreatorStruct.uid));
        c19358810hj.LIZIZ(coCreatorStruct.secUid);
        c19358810hj.LIZ.LIZJ = 1;
        c19358810hj.LIZ.LJI = this.LIZLLL.getEventType();
        String aid = this.LIZIZ.getAid();
        C19358710hi c19358710hi = c19358810hj.LIZ;
        c19358710hi.LJII = aid;
        c19358710hi.LJIIJJI = coCreatorStruct.followerStatus;
        c19358710hi.LJ = followFromPre;
        int followFrom = BaseListFragmentPanel.getFollowFrom(this.LIZIZ, this.LIZLLL, this.LIZ);
        C19358710hi c19358710hi2 = c19358810hj.LIZ;
        c19358710hi2.LIZLLL = followFrom;
        c19358710hi2.LJIILJJIL = followFromPre;
        c19358710hi2.LJIIJJI = coCreatorStruct.followerStatus;
        interfaceC19319110bKLIZJ.LJIIZILJ(c19358810hj.LIZ());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CoCreateActionPresenter(VideoItemParams videoItemParams, HashMap<String, String> mobParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Activity activityP = videoItemParams.mFeedContext.getActivityP();
        Intrinsics.checkNotNull(activityP, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        Aweme aweme = videoItemParams.getAweme();
        Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
        FeedParam feedParamLJJ = videoItemParams.LJJ();
        Intrinsics.checkNotNullExpressionValue(feedParamLJJ, "getFeedParam(...)");
        this((FragmentActivity) activityP, aweme, mobParams, feedParamLJJ, videoItemParams);
    }

    public final void LIZLLL(final CoCreatorInvitationAction action, Function1 onRequest) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(onRequest, "onRequest");
        if (!NetworkUtils.isNetworkAvailable(this.LIZ)) {
            DuxToast.showText(this.LIZ, R.string.__res_0x7f111a11);
            return;
        }
        String aid = this.LIZIZ.getAid();
        if (aid == null) {
            return;
        }
        Maybe maybeObserveOn = Single.create(new SingleOnSubscribe() { // from class: X.19cG
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Boolean> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                CoCreateActionPresenter coCreateActionPresenter = this.LIZ;
                CoCreatorInvitationAction coCreatorInvitationAction = action;
                coCreateActionPresenter.getClass();
                int i = C0WJU.LIZ[coCreatorInvitationAction.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        if (((Keva) coCreateActionPresenter.LJFF.getValue()).getBoolean("co_creator_accept_confirm", false)) {
                            coCreateActionPresenter.LJ(coCreatorInvitationAction);
                            it.onSuccess(Boolean.TRUE);
                            return;
                        }
                        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(coCreateActionPresenter.LIZ);
                        duxAlertDialogBuilder.horizontalButton();
                        duxAlertDialogBuilder.title("接受邀请须知");
                        duxAlertDialogBuilder.autoDismiss(true);
                        duxAlertDialogBuilder.body(new C1384005Nb(coCreateActionPresenter.LIZ, coCreateActionPresenter.LIZIZ));
                        DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, "取消", new ACListenerS541S0100000_13(it, 2), (ButtonStyleController.TextColorType) null, 4, (Object) null);
                        DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, "确定接受", new ACListenerS113S0300000_44(coCreateActionPresenter, coCreatorInvitationAction, it, 1), (ButtonStyleController.TextColorType) null, 4, (Object) null);
                        duxAlertDialogBuilder.show();
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                DuxAlertDialogBuilder duxAlertDialogBuilder2 = new DuxAlertDialogBuilder(coCreateActionPresenter.LIZ);
                duxAlertDialogBuilder2.horizontalButton();
                duxAlertDialogBuilder2.title("拒绝成为共创者？");
                duxAlertDialogBuilder2.message("拒绝后无法撤回，将向共创邀请人发送拒绝通知。");
                duxAlertDialogBuilder2.horizontalButton();
                DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder2, "取消", new ACListenerS541S0100000_13(it, 1), (ButtonStyleController.TextColorType) null, 4, (Object) null);
                duxAlertDialogBuilder2.positiveButton("确定拒绝", new ACListenerS113S0300000_44(coCreateActionPresenter, coCreatorInvitationAction, it, 0), ButtonStyleController.TextColorType.Negative);
                duxAlertDialogBuilder2.show();
            }
        }).doOnSuccess(new AConsumerS131S0100000_44((Function1) new ALambdaS885S0100000_1(onRequest, (Function1<? super Boolean, Unit>) 152), 43)).toMaybe().observeOn(Schedulers.io());
        AFunctionS476S0100000_44 aFunctionS476S0100000_44 = new AFunctionS476S0100000_44(new ALambdaS169S1100000_44(aid, action, 2), 4);
        maybeObserveOn.getClass();
        ObjectHelper.requireNonNull(aFunctionS476S0100000_44, "mapper is null");
        new MaybeFlatten(maybeObserveOn, aFunctionS476S0100000_44).observeOn(AndroidSchedulers.mainThread()).doFinally(new AActionS570S0100000_2(onRequest, 3)).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS517S0200000_44(this, action, 23), 43), new AConsumerS131S0100000_44((Function1) new ALambdaS517S0200000_44(this, action, 24), 43));
    }

    public final void LJFF(BaseResponse resp, CoCreatorInvitationAction action) {
        String str;
        String str2;
        String aid;
        Object objValueOf;
        String str3;
        List<CoCreatorStruct> list;
        Intrinsics.checkNotNullParameter(resp, "resp");
        Intrinsics.checkNotNullParameter(action, "action");
        int i = resp.status_code;
        boolean z = true;
        if (i == 0) {
            FragmentActivity fragmentActivity = this.LIZ;
            int i2 = C0WJU.LIZ[action.ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    str3 = "你已成为作品共创者";
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                str3 = "已拒绝邀请";
            }
            DuxToast.showText(fragmentActivity, str3);
            CooperationInfoStruct cooperationInfoStruct = this.LIZIZ.cooperationInfo;
            if (cooperationInfoStruct != null && (list = cooperationInfoStruct.coCreators) != null) {
                for (CoCreatorStruct coCreatorStruct : list) {
                    if (Intrinsics.areEqual(String.valueOf(coCreatorStruct.uid), AccountProxyService.get().userService().getCurUserId())) {
                        coCreatorStruct.inviteStatus = action.getValue();
                    }
                }
            }
        } else if (i == CoCreatorActionRespState.StatusCodePrivacy.getValue()) {
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(this.LIZ);
            duxAlertDialogBuilder.message("投稿人账号、你的账号、本作品均处于公开状态时，你才能接受本邀请。请修改后重试。");
            duxAlertDialogBuilder.title("暂无法接受本邀请");
            duxAlertDialogBuilder.autoDismiss(true);
            duxAlertDialogBuilder.verticalButton();
            duxAlertDialogBuilder.positiveButton("我知道了", AFLambdaS417S0000000_4.get$arr$(51));
            DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
            TextView messageView = duxAlertDialogBuild.getMessageView();
            if (messageView != null) {
                messageView.setMaxLines(UserPublishActiveness.INVALID_VALUE);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuild);
        } else {
            String str4 = resp.status_msg;
            if (str4 == null || !StringUtilKt.isNotNullOrEmpty(str4)) {
                str4 = "网络异常";
            }
            DuxToast.showText(this.LIZ, str4);
        }
        int i3 = resp.status_code;
        String strLIZJ = LIZJ();
        int i4 = resp.error_code;
        if (action == CoCreatorInvitationAction.Accept) {
            str = ProfileManager.VERSION;
        } else {
            str = "2";
        }
        Aweme aweme = this.LIZIZ;
        BaseResponse.ServerTimeExtra serverTimeExtra = resp.extra;
        if (serverTimeExtra != null) {
            str2 = serverTimeExtra.logid;
        } else {
            str2 = null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", i3);
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        jSONObject.put("enter_from", strLIZJ);
        jSONObject.put("op_type", str);
        jSONObject.put("error_code", i4);
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        jSONObject.put("aweme_id", aid);
        String curUserId = AccountProxyService.get().userService().getCurUserId();
        if (curUserId == null) {
            curUserId = "";
        }
        jSONObject.put("uid", curUserId);
        if (aweme == null) {
            objValueOf = "";
        } else {
            objValueOf = Integer.valueOf(aweme.getAwemeType());
        }
        jSONObject.put("aweme_type", objValueOf);
        if (str2 == null) {
            str2 = "";
        }
        jSONObject.put("logid", str2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("monitorInvite: ");
        sb.append(jSONObject);
        ALog.d("CoCreateMonitor", StringBuilderCache.release(sb));
        ApmAgent.monitorEvent("co_create_invite", jSONObject, null, null);
        Aweme aweme2 = this.LIZIZ;
        if (resp.status_code != 0) {
            z = false;
        }
        C23571095i c23571095i = new C23571095i(aweme2, action, z);
        this.LJIIJ.a.postValue(c23571095i);
        EventBusWrapper.post(c23571095i);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x027c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(com.ss.ugc.aweme.CoCreatorStruct r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 852
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.cocreate.CoCreateActionPresenter.LJII(com.ss.ugc.aweme.CoCreatorStruct, java.lang.String):void");
    }

    public CoCreateActionPresenter(FragmentActivity context, Aweme aweme, HashMap<String, String> mobParams, FeedParam feedParam, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        this.LIZ = context;
        this.LIZIZ = aweme;
        this.LIZJ = mobParams;
        this.LIZLLL = feedParam;
        this.LJ = videoItemParams;
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(117));
        this.LJIIJ = (CoCreateVM) ViewModelProviders.of(context).get(CoCreateVM.class);
    }
}
