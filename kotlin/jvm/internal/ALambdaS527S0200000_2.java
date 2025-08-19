package kotlin.jvm.internal;

import X.C04J0;
import X.C04JB;
import X.C04JL;
import X.C04JT;
import X.C04JU;
import X.C04OA;
import X.C04Q9;
import X.C04QE;
import X.C058Z;
import X.C05PZ;
import X.C0NLR;
import X.C1116204Ib;
import X.C1119504Ji;
import X.C1120404Jr;
import X.C1128804Mx;
import X.C1128904My;
import X.C1132404Oh;
import X.C1214150hak;
import X.C122J;
import X.C1284004tX;
import X.C1285004th;
import X.C1421305aa;
import X.C1429105bq;
import X.C1446805eh;
import X.C1494105mK;
import X.C1499605nD;
import X.C1501005nR;
import X.C1621630sBy;
import X.C2239711Cec;
import X.C2239721Ced;
import X.C394640FSp;
import X.C606350Nja;
import X.C826900WPd;
import X.InterfaceC1116404Id;
import X.InterfaceC1162204Zt;
import X.InterfaceC1390905Ps;
import X.InterfaceC1421205aZ;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS390S0100000_2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.store.status.LazyStatusView;
import com.bytedance.android.ec.window.base.status.WindowLazyStatusView;
import com.bytedance.android.gamecp.business.comment.adapter.GamePromoteCommentDetailViewHolder;
import com.bytedance.android.gamecp.business.comment.data.GamePromoteCommentViewModel;
import com.bytedance.android.gamecp.business.gamedetail.view.comment.GamePromoteCommentDetailAdapterV2;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.live.broadcast.category.ui.PreviewCategorySearchFragment;
import com.bytedance.android.live.broadcast.preview.container.PaidLiveTryDurationSelectView;
import com.bytedance.android.live.broadcastgame.opengame.control.OpenPlatformControlService;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.boot.room.engin.room.AbsRoomEngine;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.boot.room.engin.session.AbsSessionEngine;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.preview.LiveEndSessionBackToPreviewBusiness;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.settingpanel.item.PermissionGrantedItem;
import com.bytedance.android.livesdk.interactivity.api.anchorsetting.PrivilegeSettingDetailDialog;
import com.bytedance.android.livesdk.room.LiveSessionStateManager;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.android.livesdk.room.state.ContainerScrollLifecycle;
import com.bytedance.android.livesdk.room.state.LiveRoomNewState;
import com.bytedance.android.livesdk.room.state.LiveSessionState;
import com.bytedance.android.livesdk.utils.DialogUIHelper;
import com.bytedance.android.uicomponent.toast.UIToastUtil;
import com.bytedance.dux.panel.header.BasicPanelHeader;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.gamecp.cloudgame_impl.dialog.CloudGameSimpleDialog;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.comment.model.ImageModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.protection.widgets.phone_number.TeenChooseCountryDialog;
import com.ss.android.ugc.aweme.compliance.protection.widgets.phone_number.TeenPhoneNumberInputView;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.DownLoadUtils;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.adapter.DownloadingAdapter;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.fragment.DownloadingFragment;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.share.long_click.FeedQuickSharePopupWindow;
import com.ss.android.ugc.aweme.following.group.groupDialog.GroupAdapter;
import com.ss.android.ugc.aweme.following.qa.QuestionAnswerDetailBottomSheet;
import com.ss.android.ugc.aweme.following.qa.QuestionAnswerUtil;
import com.ss.android.ugc.aweme.fund.transfer.widget.TalkbackKeyboardView;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupShowDialogServiceLogic;
import com.ss.android.ugc.aweme.im.business.enterschoolyeardialog.VerifyStudentDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.create.publc.PublicGroupCreateRulesDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.create.publc.servicegroup.ChooseMemberLimitFragment;
import com.ss.android.ugc.aweme.im.group.impl.business.create.publc.servicegroup.ServiceGroupCreateChooseMemberLimitBlock;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.ChooseMemberLimitData;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.MemberLimitDataResponse;
import com.ss.android.ugc.aweme.im.sdk.debug.msgmock.pic.ImPictureMsgMockFragment;
import com.ss.android.ugc.aweme.mix.download.CompilationDownloadActivity;
import com.ss.android.ugc.aweme.newdetail.component.feed.ugc.CommentTabUgcFlowFeedView;
import com.ss.android.ugc.aweme.notification.general.more.NotificationMoreDialog;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem;
import com.ss.android.ugc.aweme.poi.ui.comment.PoiCommentDialogFragment;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.ui.LottieActionButton;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes23.dex */
public class ALambdaS527S0200000_2 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS527S0200000_2(C04J0 c04j0, AbsRoomEngine absRoomEngine, int i) {
        super(0);
        this.$t = i;
        this.l0 = c04j0;
        this.l1 = absRoomEngine;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS527S0200000_2(C1128804Mx c1128804Mx, LiveEndSessionBackToPreviewBusiness liveEndSessionBackToPreviewBusiness, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1128804Mx;
        this.l1 = liveEndSessionBackToPreviewBusiness;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS527S0200000_2(C1285004th c1285004th, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1285004th;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS527S0200000_2(C1421305aa c1421305aa, ImageModel imageModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1421305aa;
        this.l0 = imageModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS527S0200000_2(C1429105bq c1429105bq, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1429105bq;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS527S0200000_2(C0NLR c0nlr, LazyStatusView lazyStatusView, int i) {
        super(0);
        this.$t = i;
        this.l1 = c0nlr;
        this.l0 = lazyStatusView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS527S0200000_2(C606350Nja c606350Nja, WindowLazyStatusView windowLazyStatusView, int i) {
        super(0);
        this.$t = i;
        this.l1 = c606350Nja;
        this.l0 = windowLazyStatusView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS527S0200000_2(Context context, PaidLiveTryDurationSelectView paidLiveTryDurationSelectView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = paidLiveTryDurationSelectView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS527S0200000_2(Context context, TeenPhoneNumberInputView teenPhoneNumberInputView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = teenPhoneNumberInputView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS527S0200000_2(View view, PreviewCategorySearchFragment previewCategorySearchFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = previewCategorySearchFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS527S0200000_2(View view, PublicGroupCreateRulesDialog publicGroupCreateRulesDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = publicGroupCreateRulesDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS527S0200000_2(TextView textView, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = textView;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS527S0200000_2(LottieAnimationView lottieAnimationView, LottieActionButton lottieActionButton, int i) {
        super(0);
        this.$t = i;
        this.l0 = lottieAnimationView;
        this.l1 = lottieActionButton;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS527S0200000_2(GamePromoteCommentDetailAdapterV2 gamePromoteCommentDetailAdapterV2, GamePromoteCommentDetailViewHolder gamePromoteCommentDetailViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l1 = gamePromoteCommentDetailAdapterV2;
        this.l0 = gamePromoteCommentDetailViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS527S0200000_2(GamePromoteCommentDetailAdapterV2 gamePromoteCommentDetailAdapterV2, Long l, int i) {
        super(0);
        this.$t = i;
        this.l1 = gamePromoteCommentDetailAdapterV2;
        this.l0 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS527S0200000_2(OpenPlatformControlService.OpenCertificateManager.CertificateDialog certificateDialog, OpenPlatformControlService.OpenCertificateManager.CertificateDialog certificateDialog2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = certificateDialog;
        this.l0 = certificateDialog2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS527S0200000_2(AbsRoomEngine absRoomEngine, C04J0 c04j0, int i) {
        super(0);
        this.$t = i;
        this.l1 = absRoomEngine;
        this.l0 = c04j0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS527S0200000_2(AbsSessionEngine absSessionEngine, C1128904My c1128904My, int i) {
        super(0);
        this.$t = i;
        this.l1 = absSessionEngine;
        this.l0 = c1128904My;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS527S0200000_2(AbsSessionEngine absSessionEngine, C04OA c04oa, int i) {
        super(0);
        this.$t = i;
        this.l1 = absSessionEngine;
        this.l0 = c04oa;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS527S0200000_2(PermissionGrantedItem.AnchorRelationShipOpt anchorRelationShipOpt, LiveSwitchButton liveSwitchButton, int i) {
        super(0);
        this.$t = i;
        this.l1 = anchorRelationShipOpt;
        this.l0 = liveSwitchButton;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS527S0200000_2(CloudGameSimpleDialog cloudGameSimpleDialog, CloudGameSimpleDialog cloudGameSimpleDialog2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = cloudGameSimpleDialog;
        this.l0 = cloudGameSimpleDialog2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS527S0200000_2(DownloadingFragment downloadingFragment, DownloadingFragment downloadingFragment2, Task<List<Aweme>> task) {
        super(0);
        this.$t = task;
        this.l1 = downloadingFragment;
        this.l0 = downloadingFragment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS527S0200000_2(FeedQuickSharePopupWindow feedQuickSharePopupWindow, C058Z c058z, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedQuickSharePopupWindow;
        this.l0 = c058z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS527S0200000_2(QuestionAnswerDetailBottomSheet questionAnswerDetailBottomSheet, LinearLayout linearLayout, int i) {
        super(0);
        this.$t = i;
        this.l1 = questionAnswerDetailBottomSheet;
        this.l0 = linearLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS527S0200000_2(GroupShowDialogServiceLogic groupShowDialogServiceLogic, Conversation conversation, int i) {
        super(0);
        this.$t = i;
        this.l1 = groupShowDialogServiceLogic;
        this.l0 = conversation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS527S0200000_2(CommentTabUgcFlowFeedView commentTabUgcFlowFeedView, PoiUgcFeedItem poiUgcFeedItem, int i) {
        super(0);
        this.$t = i;
        this.l1 = commentTabUgcFlowFeedView;
        this.l0 = poiUgcFeedItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS527S0200000_2(NotificationMoreDialog notificationMoreDialog, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = notificationMoreDialog;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS527S0200000_2(List list, List<C2239721Ced> list2, ImPictureMsgMockFragment imPictureMsgMockFragment) {
        super(0);
        this.$t = imPictureMsgMockFragment;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS527S0200000_2(Function1 function1, Function1<? super Bitmap, Unit> function12, Bitmap bitmap) {
        super(0);
        this.$t = bitmap;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS527S0200000_2(Function3 function3, Function3<? super Boolean, ? super String, ? super String, Unit> function32, Context context) {
        super(0);
        this.$t = context;
        this.l1 = function3;
        this.l0 = function32;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS527S0200000_2(Ref.BooleanRef booleanRef, PoiCommentDialogFragment poiCommentDialogFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = booleanRef;
        this.l1 = poiCommentDialogFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this);
            case 40:
                return invoke$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this);
            case 48:
                return invoke$48(this);
            case 49:
                return invoke$49(this);
            case 50:
                return invoke$50(this);
            case 51:
                return invoke$51(this);
            case 52:
                return invoke$52(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        return new TeenChooseCountryDialog((Context) aLambdaS527S0200000_2.l0, (TeenPhoneNumberInputView) aLambdaS527S0200000_2.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        ((PublicGroupCreateRulesDialog) aLambdaS527S0200000_2.l1).setupContentViewHeight();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        ((Function1) aLambdaS527S0200000_2.l1).invoke((Bitmap) aLambdaS527S0200000_2.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        ((Function1) aLambdaS527S0200000_2.l0).invoke((View) aLambdaS527S0200000_2.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        ((GamePromoteCommentDetailAdapterV2) aLambdaS527S0200000_2.l1).LLLLLIL(((GamePromoteCommentDetailViewHolder) aLambdaS527S0200000_2.l0).getAdapterPosition(), ((GamePromoteCommentDetailViewHolder) aLambdaS527S0200000_2.l0).getPosition(), false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        C122J.LIZIZ((CloudGameSimpleDialog) aLambdaS527S0200000_2.l1);
        ((Function0) aLambdaS527S0200000_2.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        C122J.LIZIZ((CloudGameSimpleDialog) aLambdaS527S0200000_2.l1);
        ((Function0) aLambdaS527S0200000_2.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        InterfaceC1421205aZ interfaceC1421205aZ = ((C1421305aa) aLambdaS527S0200000_2.l1).c;
        if (interfaceC1421205aZ != null) {
            interfaceC1421205aZ.LIZIZ((ImageModel) aLambdaS527S0200000_2.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        return View.inflate(BasicPanelHeader.LIZ((C1285004th) aLambdaS527S0200000_2.l1, (Context) aLambdaS527S0200000_2.l0), R.layout.__res_0x7f0d09d3, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        ((OpenPlatformControlService.OpenCertificateManager.CertificateDialog) aLambdaS527S0200000_2.l1).dismiss();
        ((Function0) aLambdaS527S0200000_2.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        CommentTabUgcFlowFeedView commentTabUgcFlowFeedView = (CommentTabUgcFlowFeedView) aLambdaS527S0200000_2.l1;
        Context context = commentTabUgcFlowFeedView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        commentTabUgcFlowFeedView.LJJLIIIJ(context, (PoiUgcFeedItem) aLambdaS527S0200000_2.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        ((NotificationMoreDialog) aLambdaS527S0200000_2.l1).dismiss();
        SmartRouter.buildRoute((Context) aLambdaS527S0200000_2.l0, ((NotificationMoreDialog) aLambdaS527S0200000_2.l1).menuSchema).open();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        if (((LottieAnimationView) aLambdaS527S0200000_2.l0).isSelected()) {
            ((LottieActionButton) aLambdaS527S0200000_2.l1).getClass();
        } else {
            ((LottieActionButton) aLambdaS527S0200000_2.l1).getClass();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        return View.inflate(BasicPanelHeader.LIZ((C1429105bq) aLambdaS527S0200000_2.l1, (Context) aLambdaS527S0200000_2.l0), R.layout.__res_0x7f0d44ea, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        ((Function3) aLambdaS527S0200000_2.l1).invoke(Boolean.TRUE, null, null);
        UIToastUtil.showTextToast$default(UIToastUtil.LIZ, (Context) aLambdaS527S0200000_2.l0, R.string.__res_0x7f11afa7, 0, false, false, 28, (Object) null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        ((Function3) aLambdaS527S0200000_2.l1).invoke(Boolean.TRUE, null, null);
        UIToastUtil.showTextToast$default(UIToastUtil.LIZ, (Context) aLambdaS527S0200000_2.l0, R.string.__res_0x7f11afac, 0, false, false, 28, (Object) null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        Bundle bundle;
        C1132404Oh c1132404Oh = ((AbsRoomEngine) aLambdaS527S0200000_2.l1).e;
        C1120404Jr c1120404Jr = LiveRoomNewState.Companion;
        ContainerLifecycle containerLifecycle = ContainerLifecycle.ON_SAVE_INSTANCE_STATE;
        C04J0 c04j0 = (C04J0) aLambdaS527S0200000_2.l0;
        if (c04j0 != null) {
            bundle = c04j0.LJFF;
        } else {
            bundle = null;
        }
        C04JL c04jl = new C04JL(bundle);
        c1120404Jr.getClass();
        c1132404Oh.transition(C1120404Jr.LIZIZ(containerLifecycle, c04jl));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        C1119504Ji c1119504Ji;
        C1132404Oh c1132404Oh = ((AbsRoomEngine) aLambdaS527S0200000_2.l1).e;
        C1120404Jr c1120404Jr = LiveRoomNewState.Companion;
        ContainerLifecycle containerLifecycle = ContainerLifecycle.ON_PICTURE_IN_PICTURE_MODE_CHANGED;
        C04J0 c04j0 = (C04J0) aLambdaS527S0200000_2.l0;
        if (c04j0 != null) {
            c1119504Ji = c04j0.LJI;
        } else {
            c1119504Ji = null;
        }
        c1120404Jr.getClass();
        c1132404Oh.transition(C1120404Jr.LIZIZ(containerLifecycle, c1119504Ji));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        View view;
        AbsRoomEngine absRoomEngine = (AbsRoomEngine) aLambdaS527S0200000_2.l1;
        C1116204Ib c1116204Ib = absRoomEngine.b;
        if (c1116204Ib != null) {
            C04J0 c04j0 = (C04J0) aLambdaS527S0200000_2.l0;
            if (c04j0 != null) {
                view = c04j0.LIZIZ;
            } else {
                view = null;
            }
            c1116204Ib.LJIIJJI = view;
        }
        C1132404Oh c1132404Oh = absRoomEngine.e;
        C1120404Jr c1120404Jr = LiveRoomNewState.Companion;
        ContainerLifecycle containerLifecycle = ContainerLifecycle.ON_CREATE_VIEW;
        c1120404Jr.getClass();
        c1132404Oh.transition(C1120404Jr.LIZ(containerLifecycle));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        View view;
        AbsRoomEngine absRoomEngine = (AbsRoomEngine) aLambdaS527S0200000_2.l1;
        C1116204Ib c1116204Ib = absRoomEngine.b;
        if (c1116204Ib != null) {
            C04J0 c04j0 = (C04J0) aLambdaS527S0200000_2.l0;
            if (c04j0 != null) {
                view = c04j0.LIZIZ;
            } else {
                view = null;
            }
            c1116204Ib.LJIIJJI = view;
        }
        C1132404Oh c1132404Oh = absRoomEngine.e;
        C1120404Jr c1120404Jr = LiveRoomNewState.Companion;
        ContainerLifecycle containerLifecycle = ContainerLifecycle.ON_VIEW_CREATE;
        c1120404Jr.getClass();
        c1132404Oh.transition(C1120404Jr.LIZ(containerLifecycle));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        Boolean bool;
        C04J0 c04j0 = (C04J0) aLambdaS527S0200000_2.l0;
        if (c04j0 != null && (bool = c04j0.LIZ) != null) {
            AbsRoomEngine absRoomEngine = (AbsRoomEngine) aLambdaS527S0200000_2.l1;
            boolean zBooleanValue = bool.booleanValue();
            InterfaceC1116404Id interfaceC1116404IdLIZIZ = absRoomEngine.LIZIZ();
            if (interfaceC1116404IdLIZIZ != null) {
                interfaceC1116404IdLIZIZ.re(zBooleanValue);
            }
        }
        C1132404Oh c1132404Oh = ((AbsRoomEngine) aLambdaS527S0200000_2.l1).e;
        C1120404Jr c1120404Jr = LiveRoomNewState.Companion;
        ContainerLifecycle containerLifecycle = ContainerLifecycle.ON_RESUME;
        c1120404Jr.getClass();
        c1132404Oh.transition(C1120404Jr.LIZ(containerLifecycle));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        Boolean bool;
        C1132404Oh c1132404Oh = ((AbsRoomEngine) aLambdaS527S0200000_2.l1).e;
        C1120404Jr c1120404Jr = LiveRoomNewState.Companion;
        ContainerLifecycle containerLifecycle = ContainerLifecycle.ON_PAUSE;
        c1120404Jr.getClass();
        c1132404Oh.transition(C1120404Jr.LIZ(containerLifecycle));
        C04J0 c04j0 = (C04J0) aLambdaS527S0200000_2.l0;
        if (c04j0 != null && (bool = c04j0.LIZ) != null) {
            AbsRoomEngine absRoomEngine = (AbsRoomEngine) aLambdaS527S0200000_2.l1;
            boolean zBooleanValue = bool.booleanValue();
            InterfaceC1116404Id interfaceC1116404IdLIZIZ = absRoomEngine.LIZIZ();
            if (interfaceC1116404IdLIZIZ != null) {
                interfaceC1116404IdLIZIZ.re(zBooleanValue);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        Bundle bundle;
        LiveSessionStateManager liveSessionStateManager = ((AbsSessionEngine) aLambdaS527S0200000_2.l1).LIZIZ;
        C04Q9 c04q9 = LiveSessionState.Companion;
        ContainerLifecycle containerLifecycle = ContainerLifecycle.ON_SAVE_INSTANCE_STATE;
        C04OA c04oa = (C04OA) aLambdaS527S0200000_2.l0;
        if (c04oa != null) {
            bundle = c04oa.LIZJ;
        } else {
            bundle = null;
        }
        C04JL c04jl = new C04JL(bundle);
        c04q9.getClass();
        Intrinsics.checkNotNullParameter(containerLifecycle, "containerLifecycle");
        LiveSessionState liveSessionState = LiveSessionState.SESSION_CONTAINER_STATE_CHANGED;
        liveSessionState.setContainerLifecycle(containerLifecycle);
        liveSessionState.setExtraContainerData(c04jl);
        liveSessionStateManager.transition(liveSessionState);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        Bundle bundle;
        LiveSessionStateManager liveSessionStateManager = ((AbsSessionEngine) aLambdaS527S0200000_2.l1).LIZIZ;
        C04Q9 c04q9 = LiveSessionState.Companion;
        ContainerLifecycle containerLifecycle = ContainerLifecycle.ON_ACTIVITY_CREATED;
        C04OA c04oa = (C04OA) aLambdaS527S0200000_2.l0;
        if (c04oa != null) {
            bundle = c04oa.LIZJ;
        } else {
            bundle = null;
        }
        C04JL c04jl = new C04JL(bundle);
        c04q9.getClass();
        Intrinsics.checkNotNullParameter(containerLifecycle, "containerLifecycle");
        LiveSessionState liveSessionState = LiveSessionState.SESSION_CONTAINER_STATE_CHANGED;
        liveSessionState.setContainerLifecycle(containerLifecycle);
        liveSessionState.setExtraContainerData(c04jl);
        liveSessionStateManager.transition(liveSessionState);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        View view;
        C04JT c04jtLIZJ = ((AbsSessionEngine) aLambdaS527S0200000_2.l1).LIZJ();
        if (c04jtLIZJ != null) {
            C04OA c04oa = (C04OA) aLambdaS527S0200000_2.l0;
            if (c04oa != null) {
                view = c04oa.LIZ;
            } else {
                view = null;
            }
            c04jtLIZJ.o31(view);
        }
        LiveSessionStateManager liveSessionStateManager = ((AbsSessionEngine) aLambdaS527S0200000_2.l1).LIZIZ;
        C04Q9 c04q9 = LiveSessionState.Companion;
        ContainerLifecycle containerLifecycle = ContainerLifecycle.ON_CREATE_VIEW;
        c04q9.getClass();
        liveSessionStateManager.transition(C04Q9.LIZ(containerLifecycle));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        Configuration configuration;
        LiveSessionStateManager liveSessionStateManager = ((AbsSessionEngine) aLambdaS527S0200000_2.l1).LIZIZ;
        C04Q9 c04q9 = LiveSessionState.Companion;
        ContainerLifecycle containerLifecycle = ContainerLifecycle.ON_CONFIGURATION_CHANGED;
        C04OA c04oa = (C04OA) aLambdaS527S0200000_2.l0;
        if (c04oa != null) {
            configuration = c04oa.LIZIZ;
        } else {
            configuration = null;
        }
        C04JB c04jb = new C04JB(configuration, Boolean.FALSE);
        c04q9.getClass();
        Intrinsics.checkNotNullParameter(containerLifecycle, "containerLifecycle");
        LiveSessionState liveSessionState = LiveSessionState.SESSION_CONTAINER_STATE_CHANGED;
        liveSessionState.setContainerLifecycle(containerLifecycle);
        liveSessionState.setExtraContainerData(c04jb);
        liveSessionStateManager.transition(liveSessionState);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        LiveSessionStateManager liveSessionStateManager = ((AbsSessionEngine) aLambdaS527S0200000_2.l1).LIZIZ;
        C04Q9 c04q9 = LiveSessionState.Companion;
        ContainerScrollLifecycle containerLifecycle = ContainerScrollLifecycle.ON_PAGE_SCROLL_STATE_CHANGED;
        C1128904My c1128904My = (C1128904My) aLambdaS527S0200000_2.l0;
        c04q9.getClass();
        Intrinsics.checkNotNullParameter(containerLifecycle, "containerLifecycle");
        LiveSessionState liveSessionState = LiveSessionState.SESSION_CONTAINER_SCROLL_CHANGED;
        liveSessionState.setContainerScrollStateChanged(containerLifecycle);
        liveSessionState.setExtraContainerData(c1128904My);
        liveSessionStateManager.transition(liveSessionState);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        LiveSessionStateManager liveSessionStateManager = ((AbsSessionEngine) aLambdaS527S0200000_2.l1).LIZIZ;
        C04Q9 c04q9 = LiveSessionState.Companion;
        ContainerScrollLifecycle containerLifecycle = ContainerScrollLifecycle.ON_PAGE_SELECTED;
        C1128904My c1128904My = (C1128904My) aLambdaS527S0200000_2.l0;
        c04q9.getClass();
        Intrinsics.checkNotNullParameter(containerLifecycle, "containerLifecycle");
        LiveSessionState liveSessionState = LiveSessionState.SESSION_CONTAINER_SCROLL_CHANGED;
        liveSessionState.setContainerScrollStateChanged(containerLifecycle);
        liveSessionState.setExtraContainerData(c1128904My);
        liveSessionStateManager.transition(liveSessionState);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        C1128904My c1128904My;
        Integer num;
        C1128804Mx c1128804Mx = (C1128804Mx) aLambdaS527S0200000_2.l0;
        if ((c1128804Mx instanceof C1128904My) && (c1128904My = (C1128904My) c1128804Mx) != null && (num = c1128904My.LIZIZ) != null && num.intValue() != 0) {
            LiveEndSessionBackToPreviewBusiness liveEndSessionBackToPreviewBusiness = (LiveEndSessionBackToPreviewBusiness) aLambdaS527S0200000_2.l1;
            if (!liveEndSessionBackToPreviewBusiness.b) {
                liveEndSessionBackToPreviewBusiness.b = true;
                EventBus.getDefault().post(new C04QE());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        LiveSwitchButton liveSwitchButton;
        TextView textView = (TextView) aLambdaS527S0200000_2.l1;
        if (textView != null) {
            textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061e81));
        }
        View view = (View) aLambdaS527S0200000_2.l0;
        if (view != null && (liveSwitchButton = (LiveSwitchButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wwk)) != null) {
            liveSwitchButton.setSwitchBackgroundColor(C1621630sBy.LJ(R.color.__res_0x7f061e88));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        NextLiveData<Integer> nextLiveData;
        OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
        OfflineActiveDownloadManager.LJJIJ((Aweme) aLambdaS527S0200000_2.l0);
        String aid = ((Aweme) aLambdaS527S0200000_2.l0).getAid();
        if (aid != null) {
            DownLoadUtils.LIZ.getClass();
            DownLoadUtils.LJFF(aid);
        }
        C1501005nR c1501005nR = (C1501005nR) ((DownloadingAdapter.DownloadingItemViewHolder) aLambdaS527S0200000_2.l1).i.getValue();
        if (c1501005nR != null && (nextLiveData = c1501005nR.a) != null) {
            nextLiveData.setValue(2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        NextLiveData<Integer> nextLiveData;
        ALambdaS833S0100000_2 aLambdaS833S0100000_2 = new ALambdaS833S0100000_2((Task) aLambdaS527S0200000_2.l0, (Task<List<Aweme>>) 255);
        boolean z = C1499605nD.LIZ;
        if (C1499605nD.LIZ) {
            Task.callInBackground(new ACallableS390S0100000_2((Function0) aLambdaS833S0100000_2, 4));
        } else {
            Task.call(new ACallableS390S0100000_2((Function0) aLambdaS833S0100000_2, 4));
        }
        C1501005nR c1501005nRVV = ((DownloadingFragment) aLambdaS527S0200000_2.l1).vV();
        if (c1501005nRVV != null && (nextLiveData = c1501005nRVV.a) != null) {
            nextLiveData.setValue(2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        ((GroupAdapter) aLambdaS527S0200000_2.l0).a.onItemClick(((GroupAdapter.GroupItemViewHolder) aLambdaS527S0200000_2.l1).b.isChecked(), ((GroupAdapter.GroupItemViewHolder) aLambdaS527S0200000_2.l1).c);
        ((GroupAdapter) aLambdaS527S0200000_2.l0).b.get(((GroupAdapter.GroupItemViewHolder) aLambdaS527S0200000_2.l1).getAdapterPosition()).LIZIZ = ((GroupAdapter.GroupItemViewHolder) aLambdaS527S0200000_2.l1).b.isChecked();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        Object tag;
        String string;
        InterfaceC1390905Ps interfaceC1390905Ps;
        View view = (View) aLambdaS527S0200000_2.l0;
        if (view == null || (tag = view.getTag()) == null || (string = tag.toString()) == null || (interfaceC1390905Ps = ((TalkbackKeyboardView) aLambdaS527S0200000_2.l1).b) == null) {
            return null;
        }
        interfaceC1390905Ps.onInput(string);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        OfflineReportEvent.LJIILIIL(((Set) aLambdaS527S0200000_2.l0).size(), 3, "compilation_download");
        OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
        OfflineActiveDownloadManager.LJIIL(CollectionsKt___CollectionsKt.toList((Set) aLambdaS527S0200000_2.l0));
        DuxCheckBox duxCheckBoxY3 = ((CompilationDownloadActivity) aLambdaS527S0200000_2.l1).Y3();
        if (duxCheckBoxY3 != null) {
            duxCheckBoxY3.setChecked(false);
        }
        ((CompilationDownloadActivity) aLambdaS527S0200000_2.l1).setResult(1);
        ((CompilationDownloadActivity) aLambdaS527S0200000_2.l1).finish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        Integer num;
        C1132404Oh c1132404Oh = ((AbsRoomEngine) aLambdaS527S0200000_2.l1).e;
        C1120404Jr c1120404Jr = LiveRoomNewState.Companion;
        ContainerLifecycle containerLifecycle = ContainerLifecycle.ON_PAGE_SCROLL_STATE_CHANGED_CALL_BACK;
        C04J0 c04j0 = (C04J0) aLambdaS527S0200000_2.l0;
        if (c04j0 != null) {
            num = c04j0.LIZLLL;
        } else {
            num = null;
        }
        C1128904My c1128904My = new C1128904My(num, 2);
        c1120404Jr.getClass();
        c1132404Oh.transition(C1120404Jr.LIZIZ(containerLifecycle, c1128904My));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        InterfaceC1162204Zt<Double> interfaceC1162204ZtDl1;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtBl1;
        GamePromoteCommentDetailAdapterV2 gamePromoteCommentDetailAdapterV2 = (GamePromoteCommentDetailAdapterV2) aLambdaS527S0200000_2.l1;
        long jLongValue = ((Long) aLambdaS527S0200000_2.l0).longValue();
        gamePromoteCommentDetailAdapterV2.getClass();
        ToastUtil.LIZIZ(C826900WPd.LJIIJ(R.string.__res_0x7f119820), 0);
        gamePromoteCommentDetailAdapterV2.LLLLLLL(jLongValue);
        GamePromoteCommentViewModel gamePromoteCommentViewModel = gamePromoteCommentDetailAdapterV2.f5481m;
        if (gamePromoteCommentViewModel != null && !gamePromoteCommentViewModel.isCleared()) {
            GamePromoteCommentViewModel gamePromoteCommentViewModel2 = gamePromoteCommentDetailAdapterV2.f5481m;
            if (gamePromoteCommentViewModel2 != null && (interfaceC1162204ZtBl1 = gamePromoteCommentViewModel2.bl1()) != null) {
                interfaceC1162204ZtBl1.setValue(3);
            }
            GamePromoteCommentViewModel gamePromoteCommentViewModel3 = gamePromoteCommentDetailAdapterV2.f5481m;
            if (gamePromoteCommentViewModel3 != null && (interfaceC1162204ZtDl1 = gamePromoteCommentViewModel3.dl1()) != null) {
                interfaceC1162204ZtDl1.setValue(Double.valueOf(0.0d));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        Boolean bool;
        C04JB c04jb;
        DataCenter dataCenter;
        C1116204Ib c1116204Ib = ((AbsRoomEngine) aLambdaS527S0200000_2.l1).b;
        Configuration configuration = null;
        if (c1116204Ib != null && (dataCenter = c1116204Ib.LJIIZILJ) != null) {
            bool = (Boolean) dataCenter.get("DATA_PICTURE_MODE", (String) Boolean.FALSE);
        } else {
            bool = null;
        }
        C1132404Oh c1132404Oh = ((AbsRoomEngine) aLambdaS527S0200000_2.l1).e;
        C1120404Jr c1120404Jr = LiveRoomNewState.Companion;
        ContainerLifecycle containerLifecycle = ContainerLifecycle.ON_CONFIGURATION_CHANGED;
        C04J0 c04j0 = (C04J0) aLambdaS527S0200000_2.l0;
        if (c04j0 != null && (c04jb = c04j0.LJII) != null) {
            configuration = c04jb.LIZ;
        }
        C04JB c04jb2 = new C04JB(configuration, bool);
        c1120404Jr.getClass();
        c1132404Oh.transition(C1120404Jr.LIZIZ(containerLifecycle, c04jb2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        TextView textView;
        TextView textView2;
        View view = ((PermissionGrantedItem.AnchorRelationShipOpt) aLambdaS527S0200000_2.l1).LIZ;
        if (view != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.aj8)) != null) {
            textView2.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061e81));
        }
        View view2 = ((PermissionGrantedItem.AnchorRelationShipOpt) aLambdaS527S0200000_2.l1).LIZ;
        if (view2 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.aj6)) != null) {
            textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061e78));
        }
        LiveSwitchButton liveSwitchButton = (LiveSwitchButton) aLambdaS527S0200000_2.l0;
        if (liveSwitchButton != null) {
            liveSwitchButton.setSwitchBackgroundColor(C1621630sBy.LJ(R.color.__res_0x7f061e88));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        C0NLR c0nlr = (C0NLR) aLambdaS527S0200000_2.l1;
        View viewInflate = PluginResourcesKt.inflate(c0nlr.getQContext().context(), R.layout.__res_0x7f0d0f3e, (LazyStatusView) aLambdaS527S0200000_2.l0, false);
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.y6x)).setImageResource(R.drawable.__res_0x7f081b9c);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.y6w);
        textView.setText(PluginResourcesKt.string(c0nlr.getQContext().context(), R.string.__res_0x7f11379b));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(c0nlr, 927));
        return viewInflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        C606350Nja c606350Nja = (C606350Nja) aLambdaS527S0200000_2.l1;
        View viewInflate = PluginResourcesKt.inflate(c606350Nja.getQContext().context(), R.layout.__res_0x7f0d0ef3, (WindowLazyStatusView) aLambdaS527S0200000_2.l0, false);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.g3n);
        ResourceHelper.Companion companion = ResourceHelper.Companion;
        Context context = viewInflate.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setText(companion.getString(context, R.string.__res_0x7f1118aa, new Object[0]));
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.g3k);
        Context context2 = viewInflate.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        textView2.setText(companion.getString(context2, R.string.__res_0x7f1118a8, new Object[0]));
        return viewInflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        C606350Nja c606350Nja = (C606350Nja) aLambdaS527S0200000_2.l1;
        View viewInflate = PluginResourcesKt.inflate(c606350Nja.getQContext().context(), R.layout.__res_0x7f0d0ef1, (WindowLazyStatusView) aLambdaS527S0200000_2.l0, false);
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.y6x)).setImageResource(R.drawable.__res_0x7f081b9c);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.y6w);
        textView.setText(PluginResourcesKt.string(c606350Nja.getQContext().context(), R.string.__res_0x7f11379b));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(c606350Nja, 976));
        return viewInflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS527S0200000_2 r3) {
        /*
            kotlin.Lazy r0 = com.bytedance.android.live.broadcast.utils.PaidLiveBroadcastUtils.LIZ
            java.lang.Object r0 = r3.l0
            android.content.Context r0 = (android.content.Context) r0
            int r2 = com.bytedance.android.live.broadcast.utils.PaidLiveBroadcastUtils.LIZJ(r0)
            if (r2 <= 0) goto L23
            java.lang.Object r0 = r3.l1
            com.bytedance.android.live.broadcast.preview.container.PaidLiveTryDurationSelectView r0 = (com.bytedance.android.live.broadcast.preview.container.PaidLiveTryDurationSelectView) r0
            java.util.List r1 = r0.getDurationItemList()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L23
        L1e:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            return r0
        L23:
            java.lang.Object r0 = r3.l1
            com.bytedance.android.live.broadcast.preview.container.PaidLiveTryDurationSelectView r0 = (com.bytedance.android.live.broadcast.preview.container.PaidLiveTryDurationSelectView) r0
            java.util.List r1 = r0.getDurationItemList()
            r0 = 180(0xb4, float:2.52E-43)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L51
            java.lang.Object r0 = r3.l1
            com.bytedance.android.live.broadcast.preview.container.PaidLiveTryDurationSelectView r0 = (com.bytedance.android.live.broadcast.preview.container.PaidLiveTryDurationSelectView) r0
            java.util.List r1 = r0.getDurationItemList()
            java.lang.String r0 = "access$getDurationItemList(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L51
            int r2 = r0.intValue()
            goto L1e
        L51:
            r2 = 180(0xb4, float:2.52E-43)
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS527S0200000_2.invoke$3(kotlin.jvm.internal.ALambdaS527S0200000_2):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        FeedQuickSharePopupWindow feedQuickSharePopupWindow = (FeedQuickSharePopupWindow) aLambdaS527S0200000_2.l1;
        TextView textView = ((C058Z) aLambdaS527S0200000_2.l0).LJ;
        feedQuickSharePopupWindow.getClass();
        Intrinsics.checkNotNullParameter(textView, "<this>");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(textView, new int[2]);
        float f = 1 - 1.0f;
        float f2 = 2;
        int width = (int) (r0[0] - ((textView.getWidth() * f) / f2));
        FeedQuickSharePopupWindow feedQuickSharePopupWindow2 = (FeedQuickSharePopupWindow) aLambdaS527S0200000_2.l1;
        TextView textView2 = ((C058Z) aLambdaS527S0200000_2.l0).LIZIZ;
        feedQuickSharePopupWindow2.getClass();
        Intrinsics.checkNotNullParameter(textView2, "<this>");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(textView2, new int[2]);
        int width2 = width - ((int) (r0[0] - ((f * textView2.getWidth()) / f2)));
        TextView textView3 = ((C058Z) aLambdaS527S0200000_2.l0).LIZIZ;
        textView3.setTranslationX(textView3.getTranslationX() + width2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        String str = ((QuestionAnswerDetailBottomSheet) aLambdaS527S0200000_2.l1).enterFrom;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "wenda_detail");
        eventMapBuilderNewBuilder.appendParam("to_user_id", (String) null);
        eventMapBuilderNewBuilder.appendParam("previous_page", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("wenda_ask_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.qa.QuestionAnswerMobHelper", "com.ss.android.ugc.aweme.following.qa.QuestionAnswerMobHelper", "mobAskClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
        Context context = ((LinearLayout) aLambdaS527S0200000_2.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        QuestionAnswerDetailBottomSheet questionAnswerDetailBottomSheet = (QuestionAnswerDetailBottomSheet) aLambdaS527S0200000_2.l1;
        QuestionAnswerUtil.LIZJ(context, 0, null, "wenda_detail", questionAnswerDetailBottomSheet.enterFrom, questionAnswerDetailBottomSheet.outerAwemeGid);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        C1446805eh c1446805eh = ChooseMemberLimitFragment.Companion;
        MemberLimitDataResponse menuList = (MemberLimitDataResponse) aLambdaS527S0200000_2.l0;
        ChooseMemberLimitData value = ((ServiceGroupCreateChooseMemberLimitBlock) aLambdaS527S0200000_2.l1).D.getValue();
        C394640FSp c394640FSp = ((ServiceGroupCreateChooseMemberLimitBlock) aLambdaS527S0200000_2.l1).d;
        Intrinsics.checkNotNull(c394640FSp);
        FragmentManager fragmentManager = c394640FSp.LIZIZ();
        ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2((ServiceGroupCreateChooseMemberLimitBlock) aLambdaS527S0200000_2.l1, 252);
        c1446805eh.getClass();
        Intrinsics.checkNotNullParameter(menuList, "menuList");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        ChooseMemberLimitFragment chooseMemberLimitFragment = new ChooseMemberLimitFragment();
        Bundle bundle = new Bundle();
        c1446805eh.getClass();
        bundle.putSerializable(ChooseMemberLimitFragment.KEY_MENU_LIST, menuList);
        if (value != null) {
            bundle.putSerializable(ChooseMemberLimitFragment.KEY_CHOSEN, value);
        }
        chooseMemberLimitFragment.setArguments(bundle);
        chooseMemberLimitFragment.setDismissCallBack(aLambdaS886S0100000_2);
        chooseMemberLimitFragment.show(fragmentManager, ChooseMemberLimitFragment.TAG_CHOOSE_MEMBER_LIMIT);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        AppCompatEditText appCompatEditText;
        ViewGroup.LayoutParams layoutParams;
        Editable text;
        if (!((Ref.BooleanRef) aLambdaS527S0200000_2.l0).element && ((appCompatEditText = (AppCompatEditText) ((PoiCommentDialogFragment) aLambdaS527S0200000_2.l1)._$_findCachedViewById(R.id.hx2)) == null || (text = appCompatEditText.getText()) == null || text.length() == 0)) {
            View view_$_findCachedViewById = ((PoiCommentDialogFragment) aLambdaS527S0200000_2.l1)._$_findCachedViewById(R.id.hx2);
            if (view_$_findCachedViewById != null) {
                layoutParams = view_$_findCachedViewById.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = (int) ((PoiCommentDialogFragment) aLambdaS527S0200000_2.l1).getResources().getDimension(R.dimen.__res_0x7f07093e);
                }
            } else {
                layoutParams = null;
            }
            View view_$_findCachedViewById2 = ((PoiCommentDialogFragment) aLambdaS527S0200000_2.l1)._$_findCachedViewById(R.id.hx2);
            if (view_$_findCachedViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById2, layoutParams);
            }
            ((Ref.BooleanRef) aLambdaS527S0200000_2.l0).element = true;
        }
        C1494105mK c1494105mK = ((PoiCommentDialogFragment) aLambdaS527S0200000_2.l1).viewModel;
        if (c1494105mK == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1494105mK = null;
        }
        if (!c1494105mK.f) {
            c1494105mK.f = true;
            c1494105mK.Yk1("click_comment_bar_tag", null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        Boolean bool;
        Boolean bool2;
        boolean zBooleanValue;
        Boolean bool3;
        InterfaceC1116404Id interfaceC1116404IdLIZIZ = ((AbsRoomEngine) aLambdaS527S0200000_2.l1).LIZIZ();
        if (interfaceC1116404IdLIZIZ != null) {
            C04J0 c04j0 = (C04J0) aLambdaS527S0200000_2.l0;
            if (c04j0 != null && (bool3 = c04j0.LJ) != null) {
                zBooleanValue = bool3.booleanValue();
            } else {
                zBooleanValue = false;
            }
            interfaceC1116404IdLIZIZ.Fg1(zBooleanValue);
        }
        C04J0 c04j02 = (C04J0) aLambdaS527S0200000_2.l0;
        if (c04j02 != null && (bool2 = c04j02.LIZ) != null) {
            AbsRoomEngine absRoomEngine = (AbsRoomEngine) aLambdaS527S0200000_2.l1;
            boolean zBooleanValue2 = bool2.booleanValue();
            InterfaceC1116404Id interfaceC1116404IdLIZIZ2 = absRoomEngine.LIZIZ();
            if (interfaceC1116404IdLIZIZ2 != null) {
                interfaceC1116404IdLIZIZ2.re(zBooleanValue2);
            }
        }
        C1132404Oh c1132404Oh = ((AbsRoomEngine) aLambdaS527S0200000_2.l1).e;
        C1120404Jr c1120404Jr = LiveRoomNewState.Companion;
        ContainerLifecycle containerLifecycle = ContainerLifecycle.ON_SET_USER_VISIBLE_HINT;
        C04J0 c04j03 = (C04J0) aLambdaS527S0200000_2.l0;
        if (c04j03 != null) {
            bool = c04j03.LJ;
        } else {
            bool = null;
        }
        C04JU c04ju = new C04JU(bool);
        c1120404Jr.getClass();
        c1132404Oh.transition(C1120404Jr.LIZIZ(containerLifecycle, c04ju));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        ImageView imageView;
        TextView textView;
        ImageView imageView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view = (View) aLambdaS527S0200000_2.l0;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w_3_res_0x7f0a9870)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0866d9));
        }
        View view2 = ((PreviewCategorySearchFragment) aLambdaS527S0200000_2.l1).getView();
        if (view2 != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._2ba_res_0x7f0ab83f)) != null) {
            textView2.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061e81));
            textView2.setTextSize(0, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b41));
        }
        View view3 = (View) aLambdaS527S0200000_2.l0;
        if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.peg)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0862f9));
        }
        View view4 = (View) aLambdaS527S0200000_2.l0;
        if (view4 != null && (imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.s0f)) != null) {
            imageView2.setImageDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086912));
        }
        View view5 = (View) aLambdaS527S0200000_2.l0;
        if (view5 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.w8e)) != null) {
            textView.setHintTextColor(C1621630sBy.LJ(R.color.__res_0x7f061e78));
            textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061e81));
        }
        View view6 = (View) aLambdaS527S0200000_2.l0;
        if (view6 != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.w_x_res_0x7f0a986a)) != null) {
            imageView.setImageDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086b71));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView;
        TextView textView2;
        View view = (View) aLambdaS527S0200000_2.l0;
        if (view != null) {
            view.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0866d9));
        }
        DialogUIHelper.INSTANCE.updateTitleView((TextView) ((PrivilegeSettingDetailDialog) aLambdaS527S0200000_2.l1)._$_findCachedViewById(R.id.uqk));
        View view_$_findCachedViewById = ((PrivilegeSettingDetailDialog) aLambdaS527S0200000_2.l1)._$_findCachedViewById(R.id.uqk);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setAlpha(1.0f);
        }
        ImageView imageView = (ImageView) ((PrivilegeSettingDetailDialog) aLambdaS527S0200000_2.l1)._$_findCachedViewById(R.id.uqi);
        if (imageView != null) {
            imageView.setImageDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086fdb));
        }
        int[] iArr = {R.id.jcm, R.id.mv__res_0x7f0a56ae, R.id.h_t_res_0x7f0a3981};
        View view2 = (View) aLambdaS527S0200000_2.l0;
        int i = 0;
        int i2 = 0;
        do {
            int i3 = iArr[i2];
            if (view2 != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, i3)) != null) {
                DialogUIHelper.INSTANCE.updateTextColor(textView2, C1621630sBy.LJ(R.color.__res_0x7f061e87));
            }
            i2++;
        } while (i2 < 3);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        PrivilegeSettingDetailDialog privilegeSettingDetailDialog = (PrivilegeSettingDetailDialog) aLambdaS527S0200000_2.l1;
        linkedHashMap.putAll(privilegeSettingDetailDialog.getId2followMap());
        linkedHashMap.putAll(privilegeSettingDetailDialog.getId2liveMap());
        linkedHashMap.putAll(privilegeSettingDetailDialog.getId2fansMap());
        View view3 = (View) aLambdaS527S0200000_2.l0;
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (view3 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, iIntValue)) != null) {
                DialogUIHelper.INSTANCE.updateTextColor(textView, C1621630sBy.LJ(R.color.__res_0x7f061e81));
            }
        }
        int[] iArr2 = {R.id.oz3, R.id.ue6};
        View view4 = (View) aLambdaS527S0200000_2.l0;
        do {
            int i4 = iArr2[i];
            if (view4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, i4)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(C1621630sBy.LJ(R.color.__res_0x7f061e79));
            }
            i++;
        } while (i < 2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        C05PZ c05pz = VerifyStudentDialog.Companion;
        String conversationId = null;
        FragmentActivity fragmentActivity = (FragmentActivity) ((GroupShowDialogServiceLogic) aLambdaS527S0200000_2.l1).getInjectionAware().get(FragmentActivity.class, null);
        Conversation conversation = (Conversation) aLambdaS527S0200000_2.l0;
        c05pz.getClass();
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        if (fragmentActivity.getSupportFragmentManager().findFragmentByTag("verify_student_dialog") == null) {
            VerifyStudentDialog verifyStudentDialog = new VerifyStudentDialog();
            if (conversation != null) {
                Bundle bundle = new Bundle();
                bundle.putString("KEY_CONVERSATION_ID", conversation.getConversationId());
                bundle.putString("KEY_ENTER_FROM", "");
                verifyStudentDialog.setArguments(bundle);
            }
            verifyStudentDialog.show(fragmentActivity.getSupportFragmentManager(), "verify_student_dialog");
        } else {
            Fragment fragmentFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag("verify_student_dialog");
            Intrinsics.checkNotNull(fragmentFindFragmentByTag, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
            DialogFragment dialogFragment = (DialogFragment) fragmentFindFragmentByTag;
            if (!dialogFragment.isVisible() && !dialogFragment.isAdded()) {
                Bundle bundle2 = new Bundle();
                if (conversation != null) {
                    conversationId = conversation.getConversationId();
                }
                bundle2.putString("KEY_CONVERSATION_ID", conversationId);
                bundle2.putString("KEY_ENTER_FROM", "");
                dialogFragment.setArguments(bundle2);
                dialogFragment.show(fragmentActivity.getSupportFragmentManager(), "verify_student_dialog");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        Integer numValueOf;
        int size;
        C2239711Cec c2239711Cec;
        ImPictureMsgMockFragment.Companion.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateUI size ");
        List list = (List) aLambdaS527S0200000_2.l0;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        List list2 = (List) aLambdaS527S0200000_2.l0;
        int i = 0;
        if (list2 != null && list2.size() > 0 && (c2239711Cec = ((ImPictureMsgMockFragment) aLambdaS527S0200000_2.l1).picMockDebugAdapter) != null) {
            List<C2239721Ced> list3 = (List) aLambdaS527S0200000_2.l0;
            Intrinsics.checkNotNull(list3);
            c2239711Cec.setData(list3);
        }
        DmtTextView dmtTextView = ((ImPictureMsgMockFragment) aLambdaS527S0200000_2.l1).baseInfoTv;
        if (dmtTextView != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("图片基本信息(");
            List list4 = (List) aLambdaS527S0200000_2.l0;
            if (list4 != null) {
                size = list4.size();
            } else {
                size = 0;
            }
            sb2.append(size);
            sb2.append(')');
            dmtTextView.setText(StringBuilderCache.release(sb2));
        }
        DmtTextView dmtTextView2 = ((ImPictureMsgMockFragment) aLambdaS527S0200000_2.l1).baseInfoTv;
        if (dmtTextView2 != null) {
            List list5 = (List) aLambdaS527S0200000_2.l0;
            if (list5 != null && list5.size() == 0) {
                i = 8;
            }
            dmtTextView2.setVisibility(i);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS527S0200000_2 aLambdaS527S0200000_2) {
        View view;
        int iLJIIL;
        int iLJIIL2;
        ViewGroup rowOne = ((C1284004tX) aLambdaS527S0200000_2.l1).getRowOne();
        if (rowOne != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(rowOne);
        }
        ViewGroup rowSecond = ((C1284004tX) aLambdaS527S0200000_2.l1).getRowSecond();
        if (rowSecond != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(rowSecond);
        }
        ViewGroup rowSecond2 = ((C1284004tX) aLambdaS527S0200000_2.l1).getRowSecond();
        if (rowSecond2 != null) {
            rowSecond2.setVisibility(8);
        }
        ((ImageView) ((C1284004tX) aLambdaS527S0200000_2.l1).LIZ()).setVisibility(8);
        List<TextView> subViewList = ((C1284004tX) aLambdaS527S0200000_2.l1).getSubViewList();
        if (subViewList != null && !subViewList.isEmpty()) {
            List<View> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) ((C1284004tX) aLambdaS527S0200000_2.l1).getSubViewList());
            if (Intrinsics.areEqual(((View) CollectionsKt___CollectionsKt.last(mutableList)).getTag(), (Object) 999)) {
                view = (View) CollectionsKt__MutableCollectionsKt.removeLast(mutableList);
            } else {
                view = null;
            }
            int measuredWidth = 0;
            int i = -1;
            int i2 = 0;
            for (View view2 : mutableList) {
                int i3 = i2 + 1;
                view2.measure(0, 0);
                int measuredWidth2 = view2.getMeasuredWidth();
                if (i2 > 0) {
                    iLJIIL2 = PandaViewUtils.LJIIL(6.0f);
                } else {
                    iLJIIL2 = 0;
                }
                int i4 = measuredWidth2 + iLJIIL2 + measuredWidth;
                if (i4 > ((C1284004tX) aLambdaS527S0200000_2.l1).getWidth()) {
                    break;
                }
                i = i2;
                i2 = i3;
                measuredWidth = i4;
            }
            if (((C1284004tX) aLambdaS527S0200000_2.l1).getNeedCollapse() && i < mutableList.size() - 1) {
                while (((C1284004tX) aLambdaS527S0200000_2.l1).getMoreIcWidth() + measuredWidth > ((C1284004tX) aLambdaS527S0200000_2.l1).getWidth() && i > 0) {
                    measuredWidth -= ((View) mutableList.get(i)).getMeasuredWidth() + PandaViewUtils.LJIIL(6.0f);
                    i--;
                }
            }
            if (i >= 0) {
                int i5 = 0;
                while (true) {
                    ViewGroup rowOne2 = ((C1284004tX) aLambdaS527S0200000_2.l1).getRowOne();
                    if (rowOne2 != null && rowOne2.getChildCount() > 0) {
                        C1214150hak.LJI((View) mutableList.get(i5), PandaViewUtils.LJIIL(6.0f));
                    } else {
                        C1214150hak.LJI((View) mutableList.get(i5), 0);
                    }
                    ((TextView) mutableList.get(i5)).setGravity(17);
                    ViewGroup rowOne3 = ((C1284004tX) aLambdaS527S0200000_2.l1).getRowOne();
                    if (rowOne3 != null) {
                        rowOne3.addView((View) mutableList.get(i5));
                    }
                    if (i5 == i) {
                        break;
                    }
                    i5++;
                }
                int size = mutableList.size();
                for (int i6 = i + 1; i6 < size; i6++) {
                    ViewGroup rowSecond3 = ((C1284004tX) aLambdaS527S0200000_2.l1).getRowSecond();
                    if (rowSecond3 != null && rowSecond3.getChildCount() == 0) {
                        C1214150hak.LJI((View) mutableList.get(i6), 0);
                        if (((C1284004tX) aLambdaS527S0200000_2.l1).getNeedCollapse()) {
                            ((ImageView) ((C1284004tX) aLambdaS527S0200000_2.l1).LIZ()).setVisibility(0);
                            ViewGroup rowSecond4 = ((C1284004tX) aLambdaS527S0200000_2.l1).getRowSecond();
                            if (rowSecond4 != null) {
                                rowSecond4.setVisibility(8);
                            }
                        } else {
                            ViewGroup rowSecond5 = ((C1284004tX) aLambdaS527S0200000_2.l1).getRowSecond();
                            if (rowSecond5 != null) {
                                rowSecond5.setVisibility(0);
                            }
                        }
                    } else {
                        C1214150hak.LJI((View) mutableList.get(i6), PandaViewUtils.LJIIL(6.0f));
                    }
                    ((TextView) mutableList.get(i6)).setGravity(17);
                    ViewGroup rowSecond6 = ((C1284004tX) aLambdaS527S0200000_2.l1).getRowSecond();
                    if (rowSecond6 != null) {
                        rowSecond6.addView((View) mutableList.get(i6));
                    }
                }
            }
            ViewGroup rowSecond7 = ((C1284004tX) aLambdaS527S0200000_2.l1).getRowSecond();
            if (rowSecond7 != null && rowSecond7.getChildCount() == 0 && (view instanceof TextView)) {
                TextView textView = (TextView) view;
                textView.setText("");
                textView.measure(0, 0);
                int measuredWidth3 = textView.getMeasuredWidth();
                if (mutableList.size() > 0) {
                    iLJIIL = PandaViewUtils.LJIIL(6.0f);
                } else {
                    iLJIIL = 0;
                }
                int i7 = measuredWidth + measuredWidth3 + iLJIIL;
                if (i7 <= ((C1284004tX) aLambdaS527S0200000_2.l1).getWidth()) {
                    float width = ((C1284004tX) aLambdaS527S0200000_2.l1).getWidth() - i7;
                    if (textView.getPaint().measureText(((C1284004tX) aLambdaS527S0200000_2.l1).getContext().getString(R.string.__res_0x7f116128, textView.getTag(R.id.u1z))) < width) {
                        textView.setText(((C1284004tX) aLambdaS527S0200000_2.l1).getContext().getString(R.string.__res_0x7f116128, textView.getTag(R.id.u1z)));
                    } else if (textView.getPaint().measureText(((C1284004tX) aLambdaS527S0200000_2.l1).getContext().getString(R.string.__res_0x7f116129)) < width) {
                        textView.setText(((C1284004tX) aLambdaS527S0200000_2.l1).getContext().getString(R.string.__res_0x7f116129));
                    } else if (textView.getPaint().measureText(((C1284004tX) aLambdaS527S0200000_2.l1).getContext().getString(R.string.__res_0x7f11612a)) < width) {
                        textView.setText(((C1284004tX) aLambdaS527S0200000_2.l1).getContext().getString(R.string.__res_0x7f11612a));
                    }
                    ViewGroup rowOne4 = ((C1284004tX) aLambdaS527S0200000_2.l1).getRowOne();
                    if (rowOne4 != null) {
                        rowOne4.addView(view);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS527S0200000_2(View view, TalkbackKeyboardView talkbackKeyboardView, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = talkbackKeyboardView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS527S0200000_2(View view, PrivilegeSettingDetailDialog privilegeSettingDetailDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = privilegeSettingDetailDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS527S0200000_2(Aweme aweme, DownloadingAdapter.DownloadingItemViewHolder downloadingItemViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = downloadingItemViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS527S0200000_2(MemberLimitDataResponse memberLimitDataResponse, ServiceGroupCreateChooseMemberLimitBlock serviceGroupCreateChooseMemberLimitBlock, int i) {
        super(0);
        this.$t = i;
        this.l0 = memberLimitDataResponse;
        this.l1 = serviceGroupCreateChooseMemberLimitBlock;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS527S0200000_2(Set set, Set<? extends Aweme> set2, CompilationDownloadActivity compilationDownloadActivity) {
        super(0);
        this.$t = compilationDownloadActivity;
        this.l0 = set;
        this.l1 = set2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS527S0200000_2(View view, C1284004tX c1284004tX, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = c1284004tX;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS527S0200000_2(GroupAdapter groupAdapter, GroupAdapter.GroupItemViewHolder groupItemViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = groupAdapter;
        this.l1 = groupItemViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS527S0200000_2(Function1 function1, Function1<? super View, Unit> function12, View view) {
        super(0);
        this.$t = view;
        this.l0 = function1;
        this.l1 = function12;
    }
}
