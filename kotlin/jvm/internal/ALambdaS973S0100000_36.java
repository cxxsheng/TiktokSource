package kotlin.jvm.internal;

import X.AbstractC1123630fEk;
import X.AbstractC1814990xDq;
import X.AbstractC1838200xpH;
import X.C06SA;
import X.C0FQE;
import X.C0KHD;
import X.C0LKR;
import X.C0MRZ;
import X.C1055570dSy;
import X.C1070370dqq;
import X.C1084600eDn;
import X.C1376980lpN;
import X.C1451405fR;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1748690vUu;
import X.C1754270vdu;
import X.C1822560xQ3;
import X.C1830460xcn;
import X.C1833540xhl;
import X.C1835000xk7;
import X.C1835810xlQ;
import X.C1837720xoV;
import X.C1838210xpI;
import X.C1838650xq0;
import X.C1838770xqC;
import X.C1838810xqG;
import X.C1838820xqH;
import X.C1839320xr5;
import X.C1839430xrG;
import X.C1842280xvr;
import X.C1844970y0C;
import X.C1848800y6N;
import X.C1854550yFe;
import X.C1857800yKt;
import X.C1857810yKu;
import X.C1857930yL6;
import X.C1863900yUj;
import X.C1864010yUu;
import X.C20433414qf;
import X.C20538815Ih;
import X.C575850MbU;
import X.C619602Nb;
import X.C817760Vvn;
import X.InterfaceC1811570x8K;
import X.InterfaceC1829040xaV;
import X.InterfaceC1838030xp0;
import X.InterfaceC1838040xp1;
import X.InterfaceC1838970xqW;
import X.InterfaceC1839630xra;
import X.InterfaceC1840010xsC;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.fusion.AvCallViewDelegate;
import com.bytedance.android.xr.fusion.IXrPreviewUIEventCallback;
import com.bytedance.android.xr.fusion.view.XrCallingSceneDispatcher;
import com.bytedance.android.xr.fusion.view.XrFeedShareSceneDispatcher;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService;
import com.bytedance.android.xrtc.proxy.XrtcSdkProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.account.utils.ToastUtils;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.fund.redpacket.adpter.BaseAdapter;
import com.ss.android.ugc.aweme.fund.redpacket.panel.RedPacketDetailPanel;
import com.ss.android.ugc.aweme.im.business.chat.feature.follow.FollowTopBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.safetywarning.skyeye.SkyEyeBarLogic;
import com.ss.android.ugc.aweme.im.group.impl.business.dispatch.comment.CommentGroupChatPanelLauncher;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.invite.PublicGroupInvitePickerLauncher;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupDescFragment;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupInfoEditFragment;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.topbar.IncentiveTopbarLogic;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.bullet.xbridge.idlbridges.ImPresentGroupPanelMethodIDL;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.root.group.CreateGroupJsbDialog;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.root.group.CreateNewGroupDialog;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.RefreshFrom;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.AddCreatorFansGroupActivity;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.SelfFansGroupListFragment;
import com.ss.android.ugc.aweme.im.sdk.group.recommend.NormalGroupRecommendManager;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.ServiceTabListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.BusinessSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.multtab.MultiTabIndicatorUI;
import com.ss.android.ugc.aweme.im.sdk.relations.core.SortWeightRelationModel;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.action.ShareChainAction;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ShareFeedMorePickerLauncher;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoContactSelectHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoCreateGroupPanelHelper;
import com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectV1Fragment;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.mission.WorkBenchMissionFragment;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.mission.view.WorkBenchMissionFitPanel2;
import com.ss.android.ugc.aweme.im.service.SelectGroupChatStatus;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.GroupCreateFrom;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.ShareParams;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.sessionlist.model.BaseCellModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorEffectPanelComponent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes31.dex */
public class ALambdaS973S0100000_36 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS973S0100000_36(C575850MbU c575850MbU, int i) {
        super(2);
        this.$t = i;
        this.l0 = c575850MbU;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS973S0100000_36(C1838650xq0 c1838650xq0, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1838650xq0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS973S0100000_36(C1844970y0C c1844970y0C, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1844970y0C;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS973S0100000_36(Context context, int i) {
        super(2);
        this.$t = i;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS973S0100000_36(AvCallViewDelegate avCallViewDelegate, int i) {
        super(2);
        this.$t = i;
        this.l0 = avCallViewDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS973S0100000_36(XrFeedShareSceneDispatcher xrFeedShareSceneDispatcher, int i) {
        super(2);
        this.$t = i;
        this.l0 = xrFeedShareSceneDispatcher;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS973S0100000_36(Message message, int i) {
        super(2);
        this.$t = i;
        this.l0 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS973S0100000_36(RedPacketDetailPanel redPacketDetailPanel, int i) {
        super(2);
        this.$t = i;
        this.l0 = redPacketDetailPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS973S0100000_36(FollowTopBarLogic followTopBarLogic, int i) {
        super(2);
        this.$t = i;
        this.l0 = followTopBarLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS973S0100000_36(SkyEyeBarLogic skyEyeBarLogic, int i) {
        super(2);
        this.$t = i;
        this.l0 = skyEyeBarLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS973S0100000_36(CommentGroupChatPanelLauncher commentGroupChatPanelLauncher, int i) {
        super(2);
        this.$t = i;
        this.l0 = commentGroupChatPanelLauncher;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS973S0100000_36(GroupDescFragment groupDescFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = groupDescFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS973S0100000_36(GroupInfoEditFragment groupInfoEditFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = groupInfoEditFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS973S0100000_36(IncentiveTopbarLogic incentiveTopbarLogic, int i) {
        super(2);
        this.$t = i;
        this.l0 = incentiveTopbarLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS973S0100000_36(ImPresentGroupPanelMethodIDL imPresentGroupPanelMethodIDL, int i) {
        super(2);
        this.$t = i;
        this.l0 = imPresentGroupPanelMethodIDL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS973S0100000_36(CreateGroupJsbDialog createGroupJsbDialog, int i) {
        super(2);
        this.$t = i;
        this.l0 = createGroupJsbDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS973S0100000_36(CreateNewGroupDialog createNewGroupDialog, int i) {
        super(2);
        this.$t = i;
        this.l0 = createNewGroupDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS973S0100000_36(AddCreatorFansGroupActivity addCreatorFansGroupActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = addCreatorFansGroupActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS973S0100000_36(ServiceTabListLogic serviceTabListLogic, int i) {
        super(2);
        this.$t = i;
        this.l0 = serviceTabListLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS973S0100000_36(SortWeightRelationModel sortWeightRelationModel, int i) {
        super(2);
        this.$t = i;
        this.l0 = sortWeightRelationModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS973S0100000_36(ShareChainAction shareChainAction, int i) {
        super(2);
        this.$t = i;
        this.l0 = shareChainAction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS973S0100000_36(ShareFeedMorePickerLauncher shareFeedMorePickerLauncher, int i) {
        super(2);
        this.$t = i;
        this.l0 = shareFeedMorePickerLauncher;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS973S0100000_36(MangoCreateGroupPanelHelper mangoCreateGroupPanelHelper, int i) {
        super(2);
        this.$t = i;
        this.l0 = mangoCreateGroupPanelHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS973S0100000_36(WorkBenchMissionFragment workBenchMissionFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = workBenchMissionFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS973S0100000_36(Callback callback, Callback<Boolean> callback2) {
        super(2);
        this.$t = callback2;
        this.l0 = callback;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            case 32:
                return invoke$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj, obj2);
            case 40:
                return invoke$40(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS973S0100000_36(SelfFansGroupListFragment selfFansGroupListFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = selfFansGroupListFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS973S0100000_36(MultiTabIndicatorUI multiTabIndicatorUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = multiTabIndicatorUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS973S0100000_36(XrCallingSceneDispatcher xrCallingSceneDispatcher, int i) {
        super(2);
        this.$t = i;
        this.l0 = xrCallingSceneDispatcher;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS973S0100000_36(PublicGroupInvitePickerLauncher publicGroupInvitePickerLauncher, int i) {
        super(2);
        this.$t = i;
        this.l0 = publicGroupInvitePickerLauncher;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS973S0100000_36(SessionListLogic sessionListLogic, int i) {
        super(2);
        this.$t = i;
        this.l0 = sessionListLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS973S0100000_36(ADVEditorEffectPanelComponent aDVEditorEffectPanelComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = aDVEditorEffectPanelComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS973S0100000_36(ContactSelectFragment contactSelectFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = contactSelectFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS973S0100000_36(CreateGroupAndShareSelectV1Fragment createGroupAndShareSelectV1Fragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = createGroupAndShareSelectV1Fragment;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((Context) obj, "<unused var>");
        C1833540xhl c1833540xhl = ((CommentGroupChatPanelLauncher) aLambdaS973S0100000_36.l0).e;
        c1833540xhl.setBackground(ContextCompat.getDrawable(c1833540xhl.getContext(), R.color.__res_0x7f060004));
        return c1833540xhl;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        C06SA c06sa = ((GroupDescFragment) aLambdaS973S0100000_36.l0).e;
        if (c06sa != null) {
            c06sa.x(-9999, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((GroupDescFragment) aLambdaS973S0100000_36.l0).AV();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((C1857800yKt) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((C1857800yKt) obj2, "<unused var>");
        ((IncentiveTopbarLogic) aLambdaS973S0100000_36.l0).requestToHide();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((C1857800yKt) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((C1857800yKt) obj2, "<unused var>");
        ((IncentiveTopbarLogic) aLambdaS973S0100000_36.l0).requestToShow();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object obj2) {
        AbstractC1838200xpH status = (AbstractC1838200xpH) obj;
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) obj2;
        Intrinsics.checkNotNullParameter(status, "status");
        if ((status instanceof C1070370dqq) && bottomSheetDialog != null) {
            bottomSheetDialog.dismiss();
        }
        ((ImPresentGroupPanelMethodIDL) aLambdaS973S0100000_36.l0).LIZ(status);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object obj2) {
        AbstractC1838200xpH status = (AbstractC1838200xpH) obj;
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) obj2;
        Intrinsics.checkNotNullParameter(status, "status");
        if ((status instanceof C1070370dqq) && bottomSheetDialog != null) {
            bottomSheetDialog.dismiss();
        }
        ((ImPresentGroupPanelMethodIDL) aLambdaS973S0100000_36.l0).LIZ(status);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((SelfFansGroupListFragment) aLambdaS973S0100000_36.l0).IV().sl1();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        C1863900yUj tab = (C1863900yUj) obj2;
        Intrinsics.checkNotNullParameter(tab, "tab");
        ((MultiTabIndicatorUI) aLambdaS973S0100000_36.l0).getIndicatorClickedEvent().setValue(new C1864010yUu(iIntValue, tab));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object obj2) {
        AbstractC1838200xpH callbackStatus = (AbstractC1838200xpH) obj;
        InterfaceC1838970xqW interfaceC1838970xqW = (InterfaceC1838970xqW) obj2;
        Intrinsics.checkNotNullParameter(callbackStatus, "callbackStatus");
        MangoCreateGroupPanelHelper mangoCreateGroupPanelHelper = (MangoCreateGroupPanelHelper) aLambdaS973S0100000_36.l0;
        Function2<AbstractC1838200xpH, InterfaceC1838970xqW, Unit> function2 = mangoCreateGroupPanelHelper.LJI;
        if (function2 != null) {
            InterfaceC1838970xqW interfaceC1838970xqW2 = mangoCreateGroupPanelHelper.LJFF;
            if (interfaceC1838970xqW2 != null) {
                interfaceC1838970xqW = interfaceC1838970xqW2;
            }
            function2.invoke(callbackStatus, interfaceC1838970xqW);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((BaseCellModel.ClickActionModel) obj, "<unused var>");
        Context context = (Context) aLambdaS973S0100000_36.l0;
        if (context != null) {
            ToastUtils.showToast(context, R.string.__res_0x7f1130d2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((C1857810yKu) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((C1857810yKu) obj2, "<unused var>");
        IMLog iMLog = IMLog.LIZ;
        ((FollowTopBarLogic) aLambdaS973S0100000_36.l0).requestToShow();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((C1857810yKu) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((C1857810yKu) obj2, "<unused var>");
        IMLog iMLog = IMLog.LIZ;
        ((FollowTopBarLogic) aLambdaS973S0100000_36.l0).requestToShow();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((C1857930yL6) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((C1857930yL6) obj2, "<unused var>");
        IMLog.i("skyEye try show config");
        ((SkyEyeBarLogic) aLambdaS973S0100000_36.l0).requestToShow();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object obj2) {
        IXrPreviewUIEventCallback iXrPreviewUIEventCallback;
        View view = (View) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(view, "view");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onScreenClick isDoubleClick:");
        sb.append(zBooleanValue);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrCallingSceneDispatcher", StringBuilderCache.release(sb), 1);
        if (!zBooleanValue && (iXrPreviewUIEventCallback = ((XrCallingSceneDispatcher) aLambdaS973S0100000_36.l0).h) != null) {
            iXrPreviewUIEventCallback.onPreviewUIEvent(IXrPreviewUIEventCallback.XrPreviewUIEvent.SCREEN_CLICK.getValue(), view);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object obj2) {
        String str;
        AbstractC1123630fEk abstractC1123630fEk = (AbstractC1123630fEk) obj2;
        Intrinsics.checkNotNullParameter((Context) obj, "<unused var>");
        if (abstractC1123630fEk != null) {
            str = abstractC1123630fEk.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, ((PublicGroupInvitePickerLauncher) aLambdaS973S0100000_36.l0).g)) {
            return C817760Vvn.LJFF(R.string.__res_0x7f113d89);
        }
        if (Intrinsics.areEqual(str, ((PublicGroupInvitePickerLauncher) aLambdaS973S0100000_36.l0).h)) {
            return C817760Vvn.LJFF(R.string.__res_0x7f113d88);
        }
        return C817760Vvn.LJFF(R.string.__res_0x7f113d8a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object obj2) {
        IXrPreviewUIEventCallback iXrPreviewUIEventCallback;
        View view = (View) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(view, "view");
        if (!zBooleanValue && (iXrPreviewUIEventCallback = ((XrFeedShareSceneDispatcher) aLambdaS973S0100000_36.l0).j) != null) {
            iXrPreviewUIEventCallback.onPreviewUIEvent(IXrPreviewUIEventCallback.XrPreviewUIEvent.SCREEN_CLICK.getValue(), view);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object obj2) {
        String id = (String) obj;
        BusinessSessionInteract session = (BusinessSessionInteract) obj2;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(session, "session");
        session.LJIIJJI(((ServiceTabListLogic) aLambdaS973S0100000_36.l0).getInteractContext());
        BusinessSessionInteract businessSessionInteract = ((ServiceTabListLogic) aLambdaS973S0100000_36.l0).getBusinessInteractMap().get(id);
        if (businessSessionInteract != null) {
            session.LJIIIIZZ(businessSessionInteract);
        }
        ((ServiceTabListLogic) aLambdaS973S0100000_36.l0).getBusinessInteractMap().put(id, session);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object obj2) {
        String id = (String) obj;
        BusinessSessionInteract session = (BusinessSessionInteract) obj2;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(session, "session");
        session.LJIIJJI(((SessionListLogic) aLambdaS973S0100000_36.l0).getInteractContext());
        SessionInteract sessionInteract = ((SessionListLogic) aLambdaS973S0100000_36.l0).getSessionInteracts().get(id);
        if (sessionInteract != null) {
            session.LJIIIIZZ(sessionInteract);
        }
        ((SessionListLogic) aLambdaS973S0100000_36.l0).getSessionInteracts().put(id, session);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object obj2) {
        AbstractC1838200xpH callbackStatus = (AbstractC1838200xpH) obj;
        Intrinsics.checkNotNullParameter(callbackStatus, "callbackStatus");
        if (callbackStatus instanceof C1070370dqq) {
            NormalGroupRecommendManager normalGroupRecommendManager = NormalGroupRecommendManager.LIZ;
            String uniqueIdentifier = ((C1844970y0C) aLambdaS973S0100000_36.l0).l.getUniqueIdentifier();
            normalGroupRecommendManager.getClass();
            NormalGroupRecommendManager.LJ(uniqueIdentifier, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object obj2) {
        InterfaceC1840010xsC interfaceC1840010xsC;
        AbstractC1838200xpH callbackStatus = (AbstractC1838200xpH) obj;
        Intrinsics.checkNotNullParameter(callbackStatus, "callbackStatus");
        if ((callbackStatus instanceof C1070370dqq) && (interfaceC1840010xsC = ((ShareFeedMorePickerLauncher) aLambdaS973S0100000_36.l0).f10832t) != null) {
            Bundle bundle = new Bundle();
            ShareFeedMorePickerLauncher shareFeedMorePickerLauncher = (ShareFeedMorePickerLauncher) aLambdaS973S0100000_36.l0;
            bundle.putStringArray("conversation_ids", new String[]{((C1070370dqq) callbackStatus).LIZJ});
            bundle.putString("im_share_enter_method", shareFeedMorePickerLauncher.h);
            interfaceC1840010xsC.LIZJ(bundle);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object obj2) {
        String key = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(key, "key");
        ((ADVEditorEffectPanelComponent) aLambdaS973S0100000_36.l0).A0().M31().isCache().put(key, Boolean.valueOf(zBooleanValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object obj2) {
        Integer num;
        InterfaceC1838040xp1 interfaceC1838040xp1;
        InterfaceC1838030xp0 interfaceC1838030xp0LIZIZ;
        Context contextLIZJ;
        AbstractC1838200xpH status = (AbstractC1838200xpH) obj;
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) obj2;
        Intrinsics.checkNotNullParameter(status, "status");
        if ((status instanceof C1070370dqq) && (contextLIZJ = C1740710vI2.LIZJ()) != null) {
            DuxToast.showText(contextLIZJ, R.string.__res_0x7f113dd8);
        }
        status.LIZIZ = GroupCreateFrom.MAIN_BTN;
        Function2<AbstractC1838200xpH, BottomSheetDialog, Unit> function2 = ((C1838650xq0) aLambdaS973S0100000_36.l0).LJ;
        if (function2 != null) {
            function2.invoke(status, bottomSheetDialog);
        }
        if ((status instanceof C1838210xpI) && (num = C1838210xpI.LIZLLL) != null) {
            Intrinsics.checkNotNull(num);
            if (String.valueOf(num.intValue()).length() == 4 && (interfaceC1838040xp1 = ((C1838650xq0) aLambdaS973S0100000_36.l0).LIZ) != null && (interfaceC1838030xp0LIZIZ = interfaceC1838040xp1.LIZIZ()) != null) {
                interfaceC1838030xp0LIZIZ.finish();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object obj2) {
        InterfaceC1838030xp0 interfaceC1838030xp0LIZIZ;
        Dialog dialog;
        Context context = (Context) obj;
        IMConversation member = (IMConversation) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(member, "member");
        InterfaceC1839630xra interfaceC1839630xra = ((CommentGroupChatPanelLauncher) aLambdaS973S0100000_36.l0).h.LJ;
        if (interfaceC1839630xra != null) {
            String conversationId = member.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            long conversationShortId = member.getConversationShortId();
            String strValueOf = String.valueOf(member.getGroupType());
            String conversationName = member.getConversationName();
            Intrinsics.checkNotNullExpressionValue(conversationName, "getConversationName(...)");
            interfaceC1839630xra.LIZIZ(new C1055570dSy(conversationId, conversationShortId, strValueOf, conversationName));
        }
        InterfaceC1838040xp1 interfaceC1838040xp1 = ((CommentGroupChatPanelLauncher) aLambdaS973S0100000_36.l0).b;
        if (interfaceC1838040xp1 != null && (interfaceC1838030xp0LIZIZ = interfaceC1838040xp1.LIZIZ()) != null && (dialog = interfaceC1838030xp0LIZIZ.dialog()) != null) {
            C1451405fR.LIZIZ(dialog);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object obj2) {
        Conversation conversationLIZIZ;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ConversationModelImpl conversationModelImpl = ((GroupInfoEditFragment) aLambdaS973S0100000_36.l0).s;
        if (conversationModelImpl != null && (conversationLIZIZ = conversationModelImpl.LIZIZ()) != null) {
            GroupInfoEditFragment groupInfoEditFragment = (GroupInfoEditFragment) aLambdaS973S0100000_36.l0;
            String str = groupInfoEditFragment.f10621t;
            if (str != null && Intrinsics.areEqual(str, "live_fans_group")) {
                C06SA c06sa = groupInfoEditFragment.c;
                if (c06sa != null) {
                    c06sa.x(-9999, null);
                }
            } else {
                C06SA c06sa2 = groupInfoEditFragment.c;
                if (c06sa2 != null) {
                    c06sa2.x(-9998, conversationLIZIZ);
                }
            }
        } else {
            C06SA c06sa3 = ((GroupInfoEditFragment) aLambdaS973S0100000_36.l0).c;
            if (c06sa3 != null) {
                c06sa3.x(-9999, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object obj2) {
        Long lValueOf;
        boolean zIsStickTop;
        IMContact iMContact = (IMContact) obj;
        IMContact iMContact2 = (IMContact) obj2;
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        ((SortWeightRelationModel) aLambdaS973S0100000_36.l0).getClass();
        Conversation conversationLJII = c20433414qfLIZ.LJII(SortWeightRelationModel.LJIIL(iMContact));
        C20433414qf c20433414qfLIZ2 = C1723450uqC.LIZ();
        ((SortWeightRelationModel) aLambdaS973S0100000_36.l0).getClass();
        Conversation conversationLJII2 = c20433414qfLIZ2.LJII(SortWeightRelationModel.LJIIL(iMContact2));
        Long lValueOf2 = null;
        if (!(iMContact instanceof IMUser)) {
            iMContact = null;
        }
        boolean zIsStickTop2 = false;
        if (iMContact != null) {
            if (conversationLJII != null) {
                zIsStickTop = conversationLJII.isStickTop();
            } else {
                zIsStickTop = false;
            }
            iMContact.setStickTop(zIsStickTop);
        }
        if ((iMContact2 instanceof IMUser) && iMContact2 != null) {
            if (conversationLJII2 != null) {
                zIsStickTop2 = conversationLJII2.isStickTop();
            }
            iMContact2.setStickTop(zIsStickTop2);
        }
        if (conversationLJII != null) {
            lValueOf = Long.valueOf(conversationLJII.getSortOrder());
        } else {
            lValueOf = null;
        }
        if (conversationLJII2 != null) {
            lValueOf2 = Long.valueOf(conversationLJII2.getSortOrder());
        }
        int i = -ComparisonsKt__ComparisonsKt.compareValues(lValueOf, lValueOf2);
        if (i == 0) {
            i = -ComparisonsKt__ComparisonsKt.compareValues(conversationLJII, conversationLJII2);
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object msgContent) {
        int iIntValue = ((Number) obj).intValue();
        Intrinsics.checkNotNullParameter(msgContent, "msgContent");
        C1837720xoV c1837720xoV = C1837720xoV.LIZ;
        long sender = ((Message) aLambdaS973S0100000_36.l0).getSender();
        String secSender = ((Message) aLambdaS973S0100000_36.l0).getSecSender();
        Intrinsics.checkNotNullExpressionValue(secSender, "getSecSender(...)");
        long msgId = ((Message) aLambdaS973S0100000_36.l0).getMsgId();
        String uuid = ((Message) aLambdaS973S0100000_36.l0).getUuid();
        Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
        String conversationId = ((Message) aLambdaS973S0100000_36.l0).getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL();
        if (iXrtcSdkInquireServiceLIZLLL != null) {
            iXrtcSdkInquireServiceLIZLLL.LJJJ(sender, secSender, msgId, uuid, iIntValue, msgContent, conversationId);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object obj2) {
        Integer num;
        C1839430xrG c1839430xrG;
        Context contextLIZJ;
        AbstractC1838200xpH callbackStatus = (AbstractC1838200xpH) obj;
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) obj2;
        Intrinsics.checkNotNullParameter(callbackStatus, "callbackStatus");
        ((ContactSelectFragment) aLambdaS973S0100000_36.l0).S = true;
        C1376980lpN.LIZIZ();
        if ((callbackStatus instanceof C1070370dqq) && (contextLIZJ = C1740710vI2.LIZJ()) != null) {
            DuxToast.showText(contextLIZJ, R.string.__res_0x7f113dd8);
        }
        callbackStatus.LIZIZ = GroupCreateFrom.MAIN_BTN;
        ContactSelectFragment contactSelectFragment = (ContactSelectFragment) aLambdaS973S0100000_36.l0;
        ContactParams contactParams = contactSelectFragment.r;
        if (contactParams != null && (c1839430xrG = contactParams.LJIILL) != null) {
            Function2<? super AbstractC1838200xpH, ? super BottomSheetDialog, Unit> function2 = c1839430xrG.LIZJ;
            if (function2 != null) {
                function2.invoke(callbackStatus, bottomSheetDialog);
            }
            Function2<? super AbstractC1838200xpH, ? super InterfaceC1838970xqW, Unit> function22 = c1839430xrG.LIZLLL;
            if (function22 != null) {
                function22.invoke(callbackStatus, contactSelectFragment.TV());
            }
        }
        ContactSelectFragment contactSelectFragment2 = (ContactSelectFragment) aLambdaS973S0100000_36.l0;
        contactSelectFragment2.getClass();
        if ((callbackStatus instanceof C1838210xpI) && contactSelectFragment2.ZV() && (num = C1838210xpI.LIZLLL) != null) {
            Intrinsics.checkNotNull(num);
            if (String.valueOf(num.intValue()).length() == 4) {
                contactSelectFragment2.PV();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object obj2) {
        final long jLongValue;
        AbstractC1838200xpH abstractC1838200xpH = (AbstractC1838200xpH) obj;
        InterfaceC1838970xqW interfaceC1838970xqW = (InterfaceC1838970xqW) obj2;
        if (abstractC1838200xpH instanceof C1070370dqq) {
            final C1070370dqq c1070370dqq = (C1070370dqq) abstractC1838200xpH;
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(c1070370dqq.LIZJ);
            if (conversationLJII == null) {
                final ALambdaS509S0200000_36 aLambdaS509S0200000_36 = new ALambdaS509S0200000_36(interfaceC1838970xqW, (C575850MbU) aLambdaS973S0100000_36.l0, 67);
                Long l = c1070370dqq.LIZLLL;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                C1723450uqC.LIZ().LJJ(jLongValue, new IRequestListener<Conversation>() { // from class: X.0xly
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        Function1<IMConversation, Unit> function1 = aLambdaS509S0200000_36;
                        if (function1 != null) {
                            IMConversation iMConversation = new IMConversation();
                            C1070370dqq c1070370dqq2 = c1070370dqq;
                            long j = jLongValue;
                            iMConversation.setConversationId(c1070370dqq2.LIZJ);
                            iMConversation.setConversationShortId(j);
                            iMConversation.setConversationType(IMEnum.ConversationType.GROUP_CHAT);
                            function1.invoke(iMConversation);
                        }
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Conversation conversation) {
                        Conversation conversation2 = conversation;
                        if (conversation2 != null) {
                            Function1<IMConversation, Unit> function1 = aLambdaS509S0200000_36;
                            if (function1 != null) {
                                function1.invoke(ConversationExtKt.LLLF(conversation2));
                                return;
                            }
                            return;
                        }
                        Function1<IMConversation, Unit> function12 = aLambdaS509S0200000_36;
                        if (function12 == null) {
                            return;
                        }
                        IMConversation iMConversation = new IMConversation();
                        C1070370dqq c1070370dqq2 = c1070370dqq;
                        long j = jLongValue;
                        iMConversation.setConversationId(c1070370dqq2.LIZJ);
                        iMConversation.setConversationShortId(j);
                        iMConversation.setConversationType(IMEnum.ConversationType.GROUP_CHAT);
                        function12.invoke(iMConversation);
                    }
                }, c1070370dqq.LIZJ);
            } else {
                MangoContactSelectHelper.LIZJ(ConversationExtKt.LLLF(conversationLJII), interfaceC1838970xqW, (C575850MbU) aLambdaS973S0100000_36.l0);
            }
        } else {
            MangoContactSelectHelper.LIZJ(null, interfaceC1838970xqW, (C575850MbU) aLambdaS973S0100000_36.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object msgContent) {
        ((Number) obj).intValue();
        Intrinsics.checkNotNullParameter(msgContent, "msgContent");
        C1837720xoV c1837720xoV = C1837720xoV.LIZ;
        ((Message) aLambdaS973S0100000_36.l0).getSender();
        String secSender = ((Message) aLambdaS973S0100000_36.l0).getSecSender();
        Intrinsics.checkNotNullExpressionValue(secSender, "getSecSender(...)");
        ((Message) aLambdaS973S0100000_36.l0).getMsgId();
        String uuid = ((Message) aLambdaS973S0100000_36.l0).getUuid();
        Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
        String conversationId = ((Message) aLambdaS973S0100000_36.l0).getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        IXrtcSdkInquireService iXrtcSdkInquireServiceLIZLLL = XrtcSdkProxy.LIZLLL();
        if (iXrtcSdkInquireServiceLIZLLL != null) {
            iXrtcSdkInquireServiceLIZLLL.LJJIJ(secSender, uuid, msgContent, conversationId);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object obj2) {
        Integer numValueOf;
        List<InterfaceC1829040xaV> list = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        RedPacketDetailPanel redPacketDetailPanel = (RedPacketDetailPanel) aLambdaS973S0100000_36.l0;
        if (redPacketDetailPanel.K) {
            BaseAdapter<? extends RecyclerView.ViewHolder> baseAdapterLJIJJLI = redPacketDetailPanel.LJIJJLI();
            baseAdapterLJIJJLI.getClass();
            if (list != null && !list.isEmpty()) {
                baseAdapterLJIJJLI.getData().clear();
                baseAdapterLJIJJLI.getData().addAll(list);
                baseAdapterLJIJJLI.b = zBooleanValue;
                baseAdapterLJIJJLI.notifyItemRangeChanged(0, list.size(), list);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setDataAfterLoadMore invalid: ");
                sb.append(baseAdapterLJIJJLI.getData().size());
                sb.append(", ");
                if (list != null) {
                    numValueOf = Integer.valueOf(list.size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                C0MRZ.LIZIZ("BaseAdapter", StringBuilderCache.release(sb));
            }
            ((RedPacketDetailPanel) aLambdaS973S0100000_36.l0).K = false;
        } else {
            redPacketDetailPanel.LJIJJLI().LLLLJI(list, zBooleanValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object obj2) {
        XrRoomInfo xrRoomInfo;
        AbstractC1814990xDq abstractC1814990xDq;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        if (!zBooleanValue && (xrRoomInfo = ((AvCallViewDelegate) aLambdaS973S0100000_36.l0).e) != null && xrRoomInfo.LJJIIZI() && !((AvCallViewDelegate) aLambdaS973S0100000_36.l0).LJJJLZIJ()) {
            if (((AvCallViewDelegate) aLambdaS973S0100000_36.l0).LJJJLL()) {
                ((AvCallViewDelegate) aLambdaS973S0100000_36.l0).LJJJJJ();
            } else {
                InterfaceC1811570x8K interfaceC1811570x8K = ((AvCallViewDelegate) aLambdaS973S0100000_36.l0).I;
                if (interfaceC1811570x8K != null && interfaceC1811570x8K.isShowing()) {
                    InterfaceC1811570x8K interfaceC1811570x8K2 = ((AvCallViewDelegate) aLambdaS973S0100000_36.l0).I;
                    if (interfaceC1811570x8K2 != null) {
                        interfaceC1811570x8K2.LIZJ(AFLambdaS302S0000000_6.get$arr$(311), true);
                    }
                } else {
                    XrRoomInfo xrRoomInfo2 = ((AvCallViewDelegate) aLambdaS973S0100000_36.l0).e;
                    if (xrRoomInfo2 != null && (abstractC1814990xDq = xrRoomInfo2.LJJIIZ) != null && abstractC1814990xDq.LJFF()) {
                        ((AvCallViewDelegate) aLambdaS973S0100000_36.l0).LJJIIZI(!r1.p, true);
                    } else {
                        AvCallViewDelegate avCallViewDelegate = (AvCallViewDelegate) aLambdaS973S0100000_36.l0;
                        if (avCallViewDelegate.p) {
                            avCallViewDelegate.LJJIIZI(false, true);
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object obj2) {
        boolean zBooleanValue;
        String str;
        String str2;
        ((Boolean) obj).booleanValue();
        new C1854550yFe();
        ShareParams shareParams = ((ShareChainAction) aLambdaS973S0100000_36.l0).LJFF;
        SharePackage sharePackage = shareParams.c;
        List<IMContact> list = shareParams.b;
        Intrinsics.checkNotNull(list);
        IMContact iMContact = list.get(0);
        Boolean bool = ((ShareChainAction) aLambdaS973S0100000_36.l0).LJFF.h;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        Map<String, String> map = ((ShareChainAction) aLambdaS973S0100000_36.l0).LJFF.g;
        String str3 = "";
        if (map == null || (str = map.get("platform")) == null) {
            str = "";
        }
        C1854550yFe.LLILZ(sharePackage, iMContact, zBooleanValue, false, str);
        ShareChainAction shareChainAction = (ShareChainAction) aLambdaS973S0100000_36.l0;
        ShareParams shareParams2 = shareChainAction.LJFF;
        SharePackage sharePackage2 = shareParams2.c;
        if (sharePackage2 != null) {
            String str4 = shareParams2.e;
            if (str4 == null) {
                str4 = "";
            }
            List<IMContact> list2 = shareParams2.b;
            Intrinsics.checkNotNull(list2);
            C1848800y6N.LJLJLLL(sharePackage2, str4, list2, shareChainAction.LJFF.g);
        }
        ShareParams shareParams3 = ((ShareChainAction) aLambdaS973S0100000_36.l0).LJFF;
        SharePackage sharePackage3 = shareParams3.c;
        if (sharePackage3 != null) {
            List<IMContact> list3 = shareParams3.b;
            Map<String, String> map2 = shareParams3.g;
            if (map2 != null && (str2 = map2.get("share_way")) != null) {
                str3 = str2;
            }
            C1084600eDn.LIZIZ(sharePackage3, list3, str3, false, ((ShareChainAction) aLambdaS973S0100000_36.l0).LJFF.g, 4);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object obj2) {
        String name;
        AbstractC1838200xpH status = (AbstractC1838200xpH) obj;
        Intrinsics.checkNotNullParameter(status, "status");
        if (status instanceof C1070370dqq) {
            C1070370dqq c1070370dqq = (C1070370dqq) status;
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(c1070370dqq.LIZJ);
            if (conversationLJII != null) {
                Callback<C1842280xvr> callback = ((CreateGroupAndShareSelectV1Fragment) aLambdaS973S0100000_36.l0).M;
                if (callback != null) {
                    C1842280xvr c1842280xvr = new C1842280xvr();
                    c1842280xvr.LIZ = SelectGroupChatStatus.WECHAT_CREATE.getValue();
                    String conversationId = conversationLJII.getConversationId();
                    Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                    c1842280xvr.LIZJ(conversationId);
                    ConversationCoreInfo coreInfo = conversationLJII.getCoreInfo();
                    if (coreInfo == null || (name = coreInfo.getName()) == null) {
                        name = "";
                    }
                    c1842280xvr.LIZLLL(name);
                    c1842280xvr.LJ(String.valueOf(conversationLJII.getConversationShortId()));
                    c1842280xvr.LIZIZ(ConversationExtKt.LJJJJ(conversationLJII));
                    callback.run(c1842280xvr);
                }
            } else {
                Callback<C1842280xvr> callback2 = ((CreateGroupAndShareSelectV1Fragment) aLambdaS973S0100000_36.l0).M;
                if (callback2 != null) {
                    C1842280xvr c1842280xvr2 = new C1842280xvr();
                    c1842280xvr2.LIZ = SelectGroupChatStatus.WECHAT_CREATE.getValue();
                    String str = c1070370dqq.LIZJ;
                    if (str != null) {
                        c1842280xvr2.LIZJ(str);
                    }
                    Long l = c1070370dqq.LIZLLL;
                    if (l != null) {
                        c1842280xvr2.LJ(String.valueOf(l.longValue()));
                    }
                    String str2 = c1070370dqq.LJFF;
                    if (str2 != null) {
                        c1842280xvr2.LIZIZ(str2);
                    }
                    callback2.run(c1842280xvr2);
                }
            }
            ((CreateGroupAndShareSelectV1Fragment) aLambdaS973S0100000_36.l0).K = true;
            EventBusWrapper.post(new C1839320xr5());
            FragmentActivity activity = ((CreateGroupAndShareSelectV1Fragment) aLambdaS973S0100000_36.l0).getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object obj2) {
        boolean z;
        Object next;
        String str;
        List<? extends IMContact> list = (List) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(list, "list");
        boolean z2 = true;
        if (C1838810xqG.LIZIZ.LJFF(list) != null) {
            z = true;
        } else {
            z = false;
            Iterator<T> it = list.iterator();
            do {
                next = null;
                if (!it.hasNext()) {
                    break;
                }
                next = it.next();
                C1838810xqG c1838810xqG = C1838810xqG.LIZIZ;
            } while (!(!Intrinsics.areEqual(C1838820xqH.LIZ((IMContact) next), C0FQE.LIZ())));
            IMContact iMContact = (IMContact) next;
            if (iMContact != null && iMContact.getDisplayAvatar() != null && C619602Nb.LIZIZ(iMContact.getDisplayAvatar().getUrlList())) {
                C1838810xqG c1838810xqG2 = C1838810xqG.LIZIZ;
                List<String> urlList = iMContact.getDisplayAvatar().getUrlList();
                if (urlList == null || (str = urlList.get(0)) == null) {
                    str = "";
                }
                c1838810xqG2.LIZLLL(str);
                c1838810xqG2.LJ(C1838770xqC.LJIIIIZZ(iMContact));
            }
            ((Callback) aLambdaS973S0100000_36.l0).run(Boolean.valueOf(z2));
            return Unit.INSTANCE;
        }
        z2 = z;
        ((Callback) aLambdaS973S0100000_36.l0).run(Boolean.valueOf(z2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object obj2) {
        List<Object> list;
        C20538815Ih c20538815Ih;
        List<Object> list2;
        List<Object> list3;
        List list4 = (List) obj;
        ((Boolean) obj2).booleanValue();
        if (list4 != null && !list4.isEmpty()) {
            ((WorkBenchMissionFragment) aLambdaS973S0100000_36.l0).getStatusView().reset(true);
            WorkBenchMissionFragment workBenchMissionFragment = (WorkBenchMissionFragment) aLambdaS973S0100000_36.l0;
            C20538815Ih c20538815Ih2 = workBenchMissionFragment.q;
            if (c20538815Ih2 != null && (list3 = c20538815Ih2.b) != null) {
                list3.remove(workBenchMissionFragment.IV().k);
            }
            WorkBenchMissionFragment workBenchMissionFragment2 = (WorkBenchMissionFragment) aLambdaS973S0100000_36.l0;
            C20538815Ih c20538815Ih3 = workBenchMissionFragment2.q;
            if (c20538815Ih3 != null && (list = c20538815Ih3.b) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : list4) {
                    if (!list.contains(obj3)) {
                        arrayList.add(obj3);
                    }
                }
                if (C1748690vUu.LIZIZ(arrayList) && (c20538815Ih = workBenchMissionFragment2.q) != null && (list2 = c20538815Ih.b) != null) {
                    list2.addAll(workBenchMissionFragment2.IV().k, arrayList);
                }
            }
            C20538815Ih c20538815Ih4 = ((WorkBenchMissionFragment) aLambdaS973S0100000_36.l0).q;
            if (c20538815Ih4 != null) {
                c20538815Ih4.notifyDataSetChanged();
            }
        } else {
            ((WorkBenchMissionFragment) aLambdaS973S0100000_36.l0).getClass();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object obj2) {
        Integer numValueOf;
        List list = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        BaseAdapter<? extends RecyclerView.ViewHolder> baseAdapterLJIJJLI = ((RedPacketDetailPanel) aLambdaS973S0100000_36.l0).LJIJJLI();
        baseAdapterLJIJJLI.getClass();
        if (list != null && !list.isEmpty() && list.size() > baseAdapterLJIJJLI.getData().size()) {
            int size = baseAdapterLJIJJLI.getData().size();
            baseAdapterLJIJJLI.getData().clear();
            baseAdapterLJIJJLI.getData().addAll(list);
            baseAdapterLJIJJLI.b = zBooleanValue;
            baseAdapterLJIJJLI.notifyItemRangeInserted(size, list.size() - size);
            baseAdapterLJIJJLI.notifyItemChanged(baseAdapterLJIJJLI.getItemCount() - 1);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setDataAfterLoadMore invalid: ");
            sb.append(baseAdapterLJIJJLI.getData().size());
            sb.append(", ");
            if (list != null) {
                numValueOf = Integer.valueOf(list.size());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            C0MRZ.LIZIZ("BaseAdapter", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object obj2) {
        boolean z;
        String str;
        String conversationId;
        String str2;
        String statusMsg;
        CheckMsgInfo checkMsgInfoLIZ;
        String conversationId2;
        String str3;
        String conversationId3;
        String str4;
        Conversation conversation = (Conversation) obj;
        C1835810xlQ c1835810xlQ = (C1835810xlQ) obj2;
        if (c1835810xlQ != null && c1835810xlQ.LIZIZ == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && c1835810xlQ.LIZ == 0) {
            ((CreateGroupJsbDialog) aLambdaS973S0100000_36.l0).setCreateNewConversation(conversation);
            ((CreateGroupJsbDialog) aLambdaS973S0100000_36.l0).setStatusCodeForCallback(0);
            Conversation mConversation = ((CreateGroupJsbDialog) aLambdaS973S0100000_36.l0).getMConversation();
            if (mConversation != null) {
                conversationId2 = mConversation.getConversationId();
            } else {
                conversationId2 = null;
            }
            C1835000xk7<?, ?> createParams = ((CreateGroupJsbDialog) aLambdaS973S0100000_36.l0).getCreateParams();
            if (createParams != null) {
                str3 = createParams.LJIIJ;
            } else {
                str3 = null;
            }
            C1848800y6N.LJJIJ(conversationId2, "success", str3, null, null, null, null, null, null, null, null, null, null, 131056);
            DuxToast.showToast(((CreateGroupJsbDialog) aLambdaS973S0100000_36.l0).getContext(), "群聊创建成功", (Drawable) null);
            ((CreateGroupJsbDialog) aLambdaS973S0100000_36.l0).dismissAllowingStateLoss();
            IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
            Context context = ((CreateGroupJsbDialog) aLambdaS973S0100000_36.l0).getContext();
            if (context == null) {
                context = C1740710vI2.LIZJ();
            }
            C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeGroup.getIntValue());
            if (conversation != null) {
                conversationId3 = conversation.getConversationId();
            } else {
                conversationId3 = null;
            }
            c0lkr.LIZLLL = conversationId3;
            c0lkr.LJI = ((CreateGroupJsbDialog) aLambdaS973S0100000_36.l0).getMEnterFrom();
            C1835000xk7<?, ?> createParams2 = ((CreateGroupJsbDialog) aLambdaS973S0100000_36.l0).getCreateParams();
            if (createParams2 != null) {
                str4 = createParams2.LJIIJ;
            } else {
                str4 = null;
            }
            c0lkr.LJII = str4;
            EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
            CreateGroupJsbDialog createGroupJsbDialog = (CreateGroupJsbDialog) aLambdaS973S0100000_36.l0;
            businessExtra.setEnterFromEnum(9);
            businessExtra.setMultiActivity(Boolean.TRUE);
            C1835000xk7<?, ?> createParams3 = createGroupJsbDialog.getCreateParams();
            if (createParams3 != null) {
                businessExtra.setActionType(createParams3.LJIIL);
            }
            String realOpenSchema = createGroupJsbDialog.getRealOpenSchema();
            if (realOpenSchema != null) {
                businessExtra.setOpenSchema(realOpenSchema);
            }
            c0lkr.LJIIIIZZ = businessExtra;
            iChatRoomServiceLIZIZ.LJJLIIIJJI(context, c0lkr.LIZ(), null);
        } else {
            ((CreateGroupJsbDialog) aLambdaS973S0100000_36.l0).setStatusCodeForCallback(7);
            CreateGroupJsbDialog createGroupJsbDialog2 = (CreateGroupJsbDialog) aLambdaS973S0100000_36.l0;
            if (c1835810xlQ == null || (str = c1835810xlQ.LIZJ) == null) {
                str = "";
            }
            createGroupJsbDialog2.setErrorMsg(str);
            ((TextView) ((CreateGroupJsbDialog) aLambdaS973S0100000_36.l0)._$_findCachedViewById(R.id.ev__res_0x7f0a23e8)).setEnabled(true);
            Conversation mConversation2 = ((CreateGroupJsbDialog) aLambdaS973S0100000_36.l0).getMConversation();
            if (mConversation2 != null) {
                conversationId = mConversation2.getConversationId();
            } else {
                conversationId = null;
            }
            C1835000xk7<?, ?> createParams4 = ((CreateGroupJsbDialog) aLambdaS973S0100000_36.l0).getCreateParams();
            if (createParams4 != null) {
                str2 = createParams4.LJIIJ;
            } else {
                str2 = null;
            }
            C1848800y6N.LJJIJ(conversationId, "fail", str2, null, null, null, null, null, null, null, null, null, null, 131056);
            Context context2 = ((CreateGroupJsbDialog) aLambdaS973S0100000_36.l0).getContext();
            if (c1835810xlQ == null || (checkMsgInfoLIZ = c1835810xlQ.LIZ()) == null || (statusMsg = checkMsgInfoLIZ.getStatusMsg()) == null) {
                statusMsg = "创建失败，请稍后再试";
            }
            DuxToast.showToast(context2, statusMsg, (Drawable) null);
        }
        ((CreateGroupJsbDialog) aLambdaS973S0100000_36.l0).updateRecommendGroupCellState();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object obj2) {
        boolean z;
        String statusMsg;
        CheckMsgInfo checkMsgInfoLIZ;
        String conversationId;
        String conversationId2;
        Conversation conversation = (Conversation) obj;
        C1835810xlQ c1835810xlQ = (C1835810xlQ) obj2;
        if (c1835810xlQ != null && c1835810xlQ.LIZIZ == 0) {
            z = true;
        } else {
            z = false;
        }
        String conversationId3 = null;
        String str = ProfileManager.VERSION;
        if (z && c1835810xlQ.LIZ == 0) {
            Conversation mConversation = ((CreateNewGroupDialog) aLambdaS973S0100000_36.l0).getMConversation();
            if (mConversation != null) {
                conversationId = mConversation.getConversationId();
            } else {
                conversationId = null;
            }
            if (!((CreateNewGroupDialog) aLambdaS973S0100000_36.l0)._$_findCachedViewById(R.id.checkbox).isSelected()) {
                str = "0";
            }
            C1848800y6N.LJJIJ(conversationId, "success", "action_bar", str, null, null, null, null, null, null, null, null, null, 131056);
            Context context = ((CreateNewGroupDialog) aLambdaS973S0100000_36.l0).getContext();
            Intrinsics.checkNotNull(context);
            C1745020vOz.LJIIIIZZ(context, "群聊创建成功", 0, 12);
            ((CreateNewGroupDialog) aLambdaS973S0100000_36.l0).dismissAllowingStateLoss();
            IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
            Context context2 = ((CreateNewGroupDialog) aLambdaS973S0100000_36.l0).getContext();
            if (context2 == null) {
                context2 = C1740710vI2.LIZJ();
            }
            C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeGroup.getIntValue());
            if (conversation != null) {
                conversationId2 = conversation.getConversationId();
            } else {
                conversationId2 = null;
            }
            c0lkr.LIZLLL = conversationId2;
            c0lkr.LJI = "message";
            c0lkr.LJII = "create_group";
            EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
            businessExtra.setEnterFromEnum(9);
            businessExtra.setMultiActivity(Boolean.TRUE);
            c0lkr.LJIIIIZZ = businessExtra;
            iChatRoomServiceLIZIZ.LJJLIIIJJI(context2, c0lkr.LIZ(), null);
        } else {
            ((TextView) ((CreateNewGroupDialog) aLambdaS973S0100000_36.l0)._$_findCachedViewById(R.id.ev__res_0x7f0a23e8)).setEnabled(true);
            Conversation mConversation2 = ((CreateNewGroupDialog) aLambdaS973S0100000_36.l0).getMConversation();
            if (mConversation2 != null) {
                conversationId3 = mConversation2.getConversationId();
            }
            if (!((CreateNewGroupDialog) aLambdaS973S0100000_36.l0)._$_findCachedViewById(R.id.checkbox).isSelected()) {
                str = "0";
            }
            C1848800y6N.LJJIJ(conversationId3, "fail", "action_bar", str, null, null, null, null, null, null, null, null, null, 131056);
            Context context3 = ((CreateNewGroupDialog) aLambdaS973S0100000_36.l0).getContext();
            if (c1835810xlQ == null || (checkMsgInfoLIZ = c1835810xlQ.LIZ()) == null || (statusMsg = checkMsgInfoLIZ.getStatusMsg()) == null) {
                statusMsg = "创建失败，请稍后再试";
            }
            C1745020vOz.LJIIIIZZ(context3, statusMsg, 0, 12);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object obj2) {
        int iIntValue;
        Integer statusCode;
        int i;
        int iIntValue2;
        Integer statusCode2;
        Conversation conversation = (Conversation) obj;
        C1835810xlQ c1835810xlQ = (C1835810xlQ) obj2;
        AddCreatorFansGroupActivity addCreatorFansGroupActivity = (AddCreatorFansGroupActivity) aLambdaS973S0100000_36.l0;
        int iIntValue3 = 0;
        addCreatorFansGroupActivity.A = false;
        String str = "";
        if (conversation != null) {
            IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
            C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeGroup.getIntValue());
            c0lkr.LIZLLL = conversation.getConversationId();
            c0lkr.LJI = addCreatorFansGroupActivity.F;
            c0lkr.LJII = "create_fan_group";
            EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
            businessExtra.setEnterFromEnum(18);
            businessExtra.setEnterChatCreateGroupType("100");
            c0lkr.LJIIIIZZ = businessExtra;
            c0lkr.LIZIZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_chat_create_group_type", "100")));
            iChatRoomServiceLIZIZ.LJJLIIIJJI(addCreatorFansGroupActivity, c0lkr.LIZ(), null);
            CheckMsgInfo checkMsgInfoH4 = addCreatorFansGroupActivity.h4(c1835810xlQ);
            if (c1835810xlQ != null) {
                if (checkMsgInfoH4 != null && (statusCode2 = checkMsgInfoH4.getStatusCode()) != null) {
                    iIntValue2 = statusCode2.intValue();
                } else {
                    iIntValue2 = 0;
                }
                c1835810xlQ.LJFF = iIntValue2;
                i = c1835810xlQ.LIZ;
            } else {
                i = 0;
            }
            if (checkMsgInfoH4 != null) {
                Integer statusCode3 = checkMsgInfoH4.getStatusCode();
                if (statusCode3 != null) {
                    iIntValue3 = statusCode3.intValue();
                } else {
                    Integer statusCode4 = checkMsgInfoH4.getStatusCode();
                    if (statusCode4 != null) {
                        iIntValue3 = statusCode4.intValue();
                    }
                }
            }
            addCreatorFansGroupActivity.d4(1, i, iIntValue3, "");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create group successfully conversationId ");
            sb.append(conversation.getConversationId());
            sb.append(" errorInfo ");
            sb.append(c1835810xlQ);
            IMLog.i("AddCreatorFansGroup", StringBuilderCache.release(sb));
            addCreatorFansGroupActivity.finish();
            EventBusWrapper.post(new C1830460xcn(RefreshFrom.CREATE_FANS_GROUP.getValue(), conversation.getConversationId(), null));
        } else {
            int iIntValue4 = -1;
            if (c1835810xlQ != null) {
                if (c1835810xlQ.LIZLLL != 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("create group fail1 the error ");
                    sb2.append(c1835810xlQ);
                    IMLog.e("AddCreatorFansGroup", StringBuilderCache.release(sb2));
                    CheckMsgInfo checkMsgInfoH42 = addCreatorFansGroupActivity.h4(c1835810xlQ);
                    if (checkMsgInfoH42 != null && (statusCode = checkMsgInfoH42.getStatusCode()) != null) {
                        iIntValue = statusCode.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    c1835810xlQ.LJFF = iIntValue;
                    int i2 = c1835810xlQ.LIZ;
                    if (checkMsgInfoH42 != null) {
                        Integer statusCode5 = checkMsgInfoH42.getStatusCode();
                        if (statusCode5 != null) {
                            iIntValue4 = statusCode5.intValue();
                        }
                        String statusMsg = checkMsgInfoH42.getStatusMsg();
                        if (statusMsg != null) {
                            str = statusMsg;
                        }
                    }
                    addCreatorFansGroupActivity.d4(0, i2, iIntValue4, str);
                } else {
                    String string = addCreatorFansGroupActivity.getString(R.string.__res_0x7f113dfe);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    C1745020vOz.LJIIIIZZ(addCreatorFansGroupActivity, string, 0, 12);
                    c1835810xlQ.LJFF = -1;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("create group fail2 the error ");
                    sb3.append(c1835810xlQ);
                    IMLog.e("AddCreatorFansGroup", StringBuilderCache.release(sb3));
                    addCreatorFansGroupActivity.d4(0, c1835810xlQ.LIZ, -1, string);
                }
            }
        }
        ((View) ((AddCreatorFansGroupActivity) aLambdaS973S0100000_36.l0).c.getValue()).setVisibility(8);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0145  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$30(kotlin.jvm.internal.ALambdaS973S0100000_36 r9, java.lang.Object r10, java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 437
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS973S0100000_36.invoke$30(kotlin.jvm.internal.ALambdaS973S0100000_36, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS973S0100000_36 aLambdaS973S0100000_36, Object obj, Object obj2) {
        boolean z;
        List<Object> list;
        List<Object> list2 = (List) obj;
        ((Boolean) obj2).booleanValue();
        if (list2 != null && !list2.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            WorkBenchMissionFragment workBenchMissionFragment = (WorkBenchMissionFragment) aLambdaS973S0100000_36.l0;
            workBenchMissionFragment.getStatusView().reset();
            workBenchMissionFragment.getStatusView().showEmpty();
            ((View) workBenchMissionFragment.j.getValue()).setVisibility(8);
        } else {
            ((WorkBenchMissionFragment) aLambdaS973S0100000_36.l0).getStatusView().reset(true);
            C20538815Ih c20538815Ih = ((WorkBenchMissionFragment) aLambdaS973S0100000_36.l0).q;
            if (c20538815Ih != null && (list = c20538815Ih.b) != null) {
                list.clear();
            }
            C20538815Ih c20538815Ih2 = ((WorkBenchMissionFragment) aLambdaS973S0100000_36.l0).q;
            if (c20538815Ih2 != null) {
                Intrinsics.checkNotNullParameter(list2, "<set-?>");
                c20538815Ih2.b = list2;
            }
            C20538815Ih c20538815Ih3 = ((WorkBenchMissionFragment) aLambdaS973S0100000_36.l0).q;
            if (c20538815Ih3 != null) {
                c20538815Ih3.notifyDataSetChanged();
            }
        }
        WorkBenchMissionFragment workBenchMissionFragment2 = (WorkBenchMissionFragment) aLambdaS973S0100000_36.l0;
        ((View) workBenchMissionFragment2.j.getValue()).setVisibility(8);
        WorkBenchMissionFitPanel2 workBenchMissionFitPanel2 = workBenchMissionFragment2.n;
        if (workBenchMissionFitPanel2 != null) {
            if (workBenchMissionFragment2.IV().j) {
                workBenchMissionFitPanel2.setVisibility(0);
            } else {
                workBenchMissionFitPanel2.setVisibility(8);
            }
            workBenchMissionFitPanel2.LIZJ();
        }
        WorkBenchMissionFragment workBenchMissionFragment3 = (WorkBenchMissionFragment) aLambdaS973S0100000_36.l0;
        if (workBenchMissionFragment3.IV().f == 0 && workBenchMissionFragment3.IV().g == 0) {
            Context context = workBenchMissionFragment3.getContext();
            if (context != null) {
                ((TextView) workBenchMissionFragment3.k.getValue()).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
            }
            ((AppCompatTextView) workBenchMissionFragment3.l.getValue()).setBackgroundResource(R.drawable.im_ic_filter_normal);
        } else {
            Context context2 = workBenchMissionFragment3.getContext();
            if (context2 != null) {
                ((TextView) workBenchMissionFragment3.k.getValue()).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.TextPrimary));
            }
            ((AppCompatTextView) workBenchMissionFragment3.l.getValue()).setBackgroundResource(R.drawable.im_ic_filter_highlight);
        }
        ((RecyclerView) ((WorkBenchMissionFragment) aLambdaS973S0100000_36.l0).g.getValue()).scrollToPosition(0);
        WorkBenchMissionFragment workBenchMissionFragment4 = (WorkBenchMissionFragment) aLambdaS973S0100000_36.l0;
        if (workBenchMissionFragment4.o) {
            workBenchMissionFragment4.o = false;
            workBenchMissionFragment4.JV(true);
        }
        C0KHD.LIZIZ(1);
        return Unit.INSTANCE;
    }
}
