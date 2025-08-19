package kotlin.jvm.internal;

import X.C1373505Ja;
import X.C1708210uRc;
import X.C1709360uTT;
import X.C1711350uWg;
import X.C1712830uZ4;
import X.C1712840uZ5;
import X.C1713080uZT;
import X.C1716390ueo;
import X.C1716740ufN;
import X.C1720070ukk;
import X.C1720840ulz;
import X.C1723450uqC;
import X.C1726830uve;
import X.C1730260v1B;
import X.C1733940v77;
import X.C1734370v7o;
import X.C1740710vI2;
import X.C1742490vKu;
import X.C1742510vKw;
import X.C1742570vL2;
import X.C1742740vLJ;
import X.C1742750vLK;
import X.C1742780vLN;
import X.C1742790vLO;
import X.C1747740vTN;
import X.C1748100vTx;
import X.C1750240vXP;
import X.C1750500vXp;
import X.C1752640vbH;
import X.C1753320vcN;
import X.C1754050vdY;
import X.C1849320y7D;
import X.C20433414qf;
import X.C2348771Gq8;
import X.InterfaceC1709990uUU;
import X.InterfaceC1722610uoq;
import X.InterfaceC1866720yZH;
import X.InterfaceC2348781Gq9;
import X.InterfaceC559030LpS;
import Y.ATListenerS640S0100000_34;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bd.im.model.xr.XrMobEnterFrom;
import com.bd.im.model.xr.XrMobEnterMethod;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.store.author.AuthorEmojiListActivity;
import com.ss.android.ugc.aweme.emoji.store.mine.MineEmojiActivity;
import com.ss.android.ugc.aweme.emoji.store.store.EmojiStoreActivity;
import com.ss.android.ugc.aweme.emoji.store.store.search.ui.EmojiStoreSearchActivity;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.fund.redpacket.card.PetFansRedPacketViewHolder;
import com.ss.android.ugc.aweme.im.abtest.ImConBackToBottomSetting;
import com.ss.android.ugc.aweme.im.abtest.PrivateVoidRoleIdBlackList;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.announcement.AnnounceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.pigeondaren.PigeonDarenTipLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.pigeondaren.topbar.PigeonGuideTopBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.transferentity.MoveMessageTopBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.load.SimplePaging;
import com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftServiceManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.birthday.BirthdayBarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.GifRecomReplyLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.newmsgtip.NewMsgTipLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.punish.GroupPunishLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.safetywarning.danger.StrongDangerTopBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.safetywarning.redirecttraffic.RedirectTrafficTipsLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.chatcall.ChatCallCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.feedvoipshareinvite.FeedVoipShareInviteCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.greetmessage.GreetMessageCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.imdynamiccard.IMDynamicCardCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.backreply.BaseReplyMsgViewRightLayout;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.live.model.FeedVoipShareContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.sayhello.SayHelloNewDelegate;
import com.ss.android.ugc.aweme.im.business.chat.root.RipsHalfChatRoomFragment;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupShareAbilityRecallServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatInterruptChatServiceLogic;
import com.ss.android.ugc.aweme.im.format.log.FormatLoggerServiceLogic;
import com.ss.android.ugc.aweme.im.format.rips.personalcard.FormatPersonalCardCellLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMSendMessageResponseMobRefactor;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.feedliveshareinvite.FeedLiveShareInviteCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.flamepetsynopsiscardargee.FlamePetSynopsisCardArgeeCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.flamepetsynopsiscardsend.FlamePetSynopsisCardSendCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.petfansredpacket.PetFansRedPacketCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.gameinvite.OpenPlatformRoomInfoException;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ChatCallContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SayHelloContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.BaseMemberTagModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberActiveTagModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberClubTagModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberFansValueTagModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.TagType;
import com.ss.android.ugc.aweme.im.sdk.widget.AutoRTLImageView;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMEmojiMobOpt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.SearchAdQuestion;
import com.ss.android.ugc.aweme.im.service.model.StartIMSingleCallParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.StreakDataFinder;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.ObservableEmitter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public class ALambdaS971S0100000_34 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS971S0100000_34(InterfaceC559030LpS interfaceC559030LpS, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC559030LpS;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS971S0100000_34(C1712830uZ4 c1712830uZ4, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1712830uZ4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS971S0100000_34(C1712840uZ5 c1712840uZ5, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1712840uZ5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS971S0100000_34(C1733940v77 c1733940v77, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1733940v77;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS971S0100000_34(AuthorEmojiListActivity authorEmojiListActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = authorEmojiListActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS971S0100000_34(EmojiStoreActivity emojiStoreActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = emojiStoreActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS971S0100000_34(EmojiStoreSearchActivity emojiStoreSearchActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = emojiStoreSearchActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS971S0100000_34(PetFansRedPacketViewHolder petFansRedPacketViewHolder, int i) {
        super(2);
        this.$t = i;
        this.l0 = petFansRedPacketViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS971S0100000_34(ActionBarLogic actionBarLogic, int i) {
        super(2);
        this.$t = i;
        this.l0 = actionBarLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS971S0100000_34(AnnounceLogic announceLogic, int i) {
        super(2);
        this.$t = i;
        this.l0 = announceLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS971S0100000_34(PigeonDarenTipLogic pigeonDarenTipLogic, int i) {
        super(2);
        this.$t = i;
        this.l0 = pigeonDarenTipLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS971S0100000_34(PigeonGuideTopBarLogic pigeonGuideTopBarLogic, int i) {
        super(2);
        this.$t = i;
        this.l0 = pigeonGuideTopBarLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS971S0100000_34(MoveMessageTopBarLogic moveMessageTopBarLogic, int i) {
        super(2);
        this.$t = i;
        this.l0 = moveMessageTopBarLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS971S0100000_34(SimplePaging simplePaging, SimplePaging<Object> simplePaging2) {
        super(2);
        this.$t = simplePaging2;
        this.l0 = simplePaging;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS971S0100000_34(DraftServiceManager draftServiceManager, int i) {
        super(2);
        this.$t = i;
        this.l0 = draftServiceManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS971S0100000_34(BirthdayBarUI birthdayBarUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = birthdayBarUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS971S0100000_34(GifRecomReplyLogic gifRecomReplyLogic, int i) {
        super(2);
        this.$t = i;
        this.l0 = gifRecomReplyLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS971S0100000_34(InputLogic inputLogic, int i) {
        super(2);
        this.$t = i;
        this.l0 = inputLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS971S0100000_34(NewMsgTipLogic newMsgTipLogic, int i) {
        super(2);
        this.$t = i;
        this.l0 = newMsgTipLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS971S0100000_34(GroupPunishLogic groupPunishLogic, int i) {
        super(2);
        this.$t = i;
        this.l0 = groupPunishLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS971S0100000_34(StrongDangerTopBarLogic strongDangerTopBarLogic, int i) {
        super(2);
        this.$t = i;
        this.l0 = strongDangerTopBarLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS971S0100000_34(RedirectTrafficTipsLogic redirectTrafficTipsLogic, int i) {
        super(2);
        this.$t = i;
        this.l0 = redirectTrafficTipsLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS971S0100000_34(ChatCallCellUI chatCallCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = chatCallCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS971S0100000_34(FeedVoipShareInviteCellUI feedVoipShareInviteCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = feedVoipShareInviteCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS971S0100000_34(GreetMessageCellUI greetMessageCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = greetMessageCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS971S0100000_34(SayHelloNewDelegate sayHelloNewDelegate, int i) {
        super(2);
        this.$t = i;
        this.l0 = sayHelloNewDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS971S0100000_34(RipsHalfChatRoomFragment ripsHalfChatRoomFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = ripsHalfChatRoomFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS971S0100000_34(GroupShareAbilityRecallServiceLogic groupShareAbilityRecallServiceLogic, int i) {
        super(2);
        this.$t = i;
        this.l0 = groupShareAbilityRecallServiceLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS971S0100000_34(FeedLiveShareInviteCellUI feedLiveShareInviteCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = feedLiveShareInviteCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS971S0100000_34(FlamePetSynopsisCardArgeeCellUI flamePetSynopsisCardArgeeCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = flamePetSynopsisCardArgeeCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS971S0100000_34(PetFansRedPacketCellUI petFansRedPacketCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = petFansRedPacketCellUI;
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
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS971S0100000_34(MineEmojiActivity mineEmojiActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = mineEmojiActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS971S0100000_34(BaseReplyMsgViewRightLayout baseReplyMsgViewRightLayout, int i) {
        super(2);
        this.$t = i;
        this.l0 = baseReplyMsgViewRightLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS971S0100000_34(IMDynamicCardCellUI iMDynamicCardCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = iMDynamicCardCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS971S0100000_34(RipsUI ripsUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = ripsUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS971S0100000_34(FlamePetSynopsisCardSendCellUI flamePetSynopsisCardSendCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = flamePetSynopsisCardSendCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS971S0100000_34(ObservableEmitter observableEmitter, ObservableEmitter<C1730260v1B> observableEmitter2) {
        super(2);
        this.$t = observableEmitter2;
        this.l0 = observableEmitter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS971S0100000_34(List list, List<BaseMemberTagModel> list2) {
        super(2);
        this.$t = list2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS971S0100000_34(FormatPersonalCardCellLogic formatPersonalCardCellLogic, int i) {
        super(2);
        this.$t = i;
        this.l0 = formatPersonalCardCellLogic;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((C1750240vXP) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((C1750240vXP) obj2, "<unused var>");
        IMLog2.LJIIJ(IMModuleTag.IM_TO_PIGEON, "PigeonGuideTopBarLogic_onCreate, requestToShow", null);
        ((PigeonGuideTopBarLogic) aLambdaS971S0100000_34.l0).requestToShow();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((C1709360uTT) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((C1709360uTT) obj2, "<unused var>");
        IMLog.i("MoveMessageTopBarLogic", "assembleState requestToShow");
        ((MoveMessageTopBarLogic) aLambdaS971S0100000_34.l0).requestToShow();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        List append = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(append, "append");
        SimplePaging simplePaging = (SimplePaging) aLambdaS971S0100000_34.l0;
        ALambdaS91S0210000_34 aLambdaS91S0210000_34 = new ALambdaS91S0210000_34(simplePaging, (SimplePaging<Object>) zBooleanValue, (boolean) append, (List<Object>) 2);
        simplePaging.getClass();
        aLambdaS91S0210000_34.invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        List prepend = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(prepend, "prepend");
        SimplePaging simplePaging = (SimplePaging) aLambdaS971S0100000_34.l0;
        ALambdaS91S0210000_34 aLambdaS91S0210000_34 = new ALambdaS91S0210000_34(simplePaging, (SimplePaging<Object>) zBooleanValue, (boolean) prepend, (List<Object>) 3);
        simplePaging.getClass();
        aLambdaS91S0210000_34.invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        ((BirthdayBarUI) aLambdaS971S0100000_34.l0).sendEmoji(iIntValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((C1750500vXp) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((C1750500vXp) obj2, "<unused var>");
        ((GroupPunishLogic) aLambdaS971S0100000_34.l0).requestToShow();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((C1750500vXp) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((C1750500vXp) obj2, "<unused var>");
        ((GroupPunishLogic) aLambdaS971S0100000_34.l0).requestToShow();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((C1720840ulz) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((C1720840ulz) obj2, "<unused var>");
        IMLog.i("StrongDangerTopBarLogic", "assembleState requestToShow");
        ((StrongDangerTopBarLogic) aLambdaS971S0100000_34.l0).requestToShow();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((C1726830uve) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((C1726830uve) obj2, "<unused var>");
        ((RedirectTrafficTipsLogic) aLambdaS971S0100000_34.l0).getIdleTipsApi().onStripShow();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) throws NumberFormatException {
        View view = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        FeedVoipShareInviteCellUI feedVoipShareInviteCellUI = (FeedVoipShareInviteCellUI) aLambdaS971S0100000_34.l0;
        feedVoipShareInviteCellUI.clickCard(feedVoipShareInviteCellUI.currentMessage, false, sessionInfo);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        View view = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        ((FeedVoipShareInviteCellUI) aLambdaS971S0100000_34.l0).startCallFeedShareClick(sessionInfo);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        ((SayHelloNewDelegate) aLambdaS971S0100000_34.l0).LJIIJ(iIntValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        RipsHalfChatRoomFragment ripsHalfChatRoomFragment = (RipsHalfChatRoomFragment) aLambdaS971S0100000_34.l0;
        float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(fFloatValue, 0.0f);
        ripsHalfChatRoomFragment.getClass();
        C1752640vbH.LIZJ(fCoerceAtLeast, fFloatValue2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((InterfaceC559030LpS) aLambdaS971S0100000_34.l0).LJJIFFI(key, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        View it = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        ((FeedLiveShareInviteCellUI) aLambdaS971S0100000_34.l0).clickEnterRoom();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String errMsg = (String) obj2;
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        ((ObservableEmitter) aLambdaS971S0100000_34.l0).onError(new OpenPlatformRoomInfoException(iIntValue, errMsg));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((InterfaceC559030LpS) aLambdaS971S0100000_34.l0).LJJIFFI(key, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        ((RipsUI) aLambdaS971S0100000_34.l0).onActivityResult(((Number) obj).intValue(), (Intent) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        C1720070ukk config = (C1720070ukk) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(config, "config");
        ActionBarLogic.refresh$default((ActionBarLogic) aLambdaS971S0100000_34.l0, config, false, zBooleanValue, false, 10, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        C1753320vcN pre = (C1753320vcN) obj;
        C1753320vcN next = (C1753320vcN) obj2;
        Intrinsics.checkNotNullParameter(pre, "pre");
        Intrinsics.checkNotNullParameter(next, "next");
        ((AnnounceLogic) aLambdaS971S0100000_34.l0).requestToShow();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((C1713080uZT) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((C1713080uZT) obj2, "<unused var>");
        C1754050vdY.LJ().LJJLIIIJLLLLLLLZ(((PigeonDarenTipLogic) aLambdaS971S0100000_34.l0).getSessionInfo().getConversationId());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        List initData = (List) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(initData, "initData");
        IMModuleTag iMModuleTag = IMModuleTag.REFRESH;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pre initialCallback size is ");
        sb.append(initData.size());
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        SimplePaging simplePaging = (SimplePaging) aLambdaS971S0100000_34.l0;
        ALambdaS559S0200000_34 aLambdaS559S0200000_34 = new ALambdaS559S0200000_34(initData, (List<Object>) simplePaging, (SimplePaging<Object>) 14);
        simplePaging.getClass();
        aLambdaS559S0200000_34.invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        View view = (View) obj;
        final int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = view.getContext();
        final C1712840uZ5 c1712840uZ5 = (C1712840uZ5) aLambdaS971S0100000_34.l0;
        new C2348771Gq8(context, new InterfaceC2348781Gq9() { // from class: X.0uZ0
            @Override // X.InterfaceC2348781Gq9
            public final void sendMsg() {
                String str;
                boolean z;
                String str2;
                Emoji emoji;
                String jokerId;
                String conversationId;
                String strRelease;
                String str3;
                String str4;
                int i;
                Object objValueOf;
                int groupRole;
                GroupSessionInfo groupSessionInfo;
                SessionInfo sessionInfo = c1712840uZ5.LIZIZ;
                if (sessionInfo != null && sessionInfo.isGroupChat()) {
                    str = "group";
                } else {
                    str = "private";
                }
                SessionInfo sessionInfo2 = c1712840uZ5.LIZIZ;
                if (sessionInfo2 != null && sessionInfo2.isGroupChat()) {
                    z = true;
                } else {
                    z = false;
                }
                String str5 = "";
                if (!z) {
                    str2 = "";
                } else {
                    SessionInfo sessionInfo3 = c1712840uZ5.LIZIZ;
                    if ((sessionInfo3 instanceof GroupSessionInfo) && (groupSessionInfo = (GroupSessionInfo) sessionInfo3) != null) {
                        groupRole = groupSessionInfo.getGroupRole();
                    } else {
                        groupRole = 0;
                    }
                    if (groupRole == GroupRole.OWNER.getValue()) {
                        str2 = "owner";
                    } else {
                        str2 = "member";
                    }
                }
                C1712920uZD c1712920uZD = c1712840uZ5.LJIIJ;
                if (c1712920uZD == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("data");
                    c1712920uZD = null;
                }
                Integer numLIZIZ = c1712920uZD.LIZIZ();
                if (numLIZIZ != null && numLIZIZ.intValue() == 100202) {
                    C1854550yFe.LJJLIIIJJI("host_active_lead", str, str2);
                } else {
                    C1712920uZD c1712920uZD2 = c1712840uZ5.LJIIJ;
                    if (c1712920uZD2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("data");
                        c1712920uZD2 = null;
                    }
                    Integer numLIZIZ2 = c1712920uZD2.LIZIZ();
                    if (numLIZIZ2 != null && numLIZIZ2.intValue() == 100203) {
                        C1754050vdY.LJ().LIZ.storeInt("has_close_or_ignore_times", 0);
                        C1754050vdY.LJ().LJJLIL(false);
                        C1854550yFe.LJJLIIIJJI("online_greet", str, str2);
                    } else {
                        C1712920uZD c1712920uZD3 = c1712840uZ5.LJIIJ;
                        if (c1712920uZD3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("data");
                            c1712920uZD3 = null;
                        }
                        Integer numLIZIZ3 = c1712920uZD3.LIZIZ();
                        if (numLIZIZ3 != null && numLIZIZ3.intValue() == 100204) {
                            C1854550yFe.LJJLIIIJJI("friend_greeting", str, str2);
                        } else {
                            C1854550yFe.LJJLIIIJJI("enter_group", str, str2);
                        }
                    }
                }
                int i2 = iIntValue;
                if (i2 >= 0 && i2 < C0G0D.LIZ(c1712840uZ5.LJI).size()) {
                    List<? extends Emoji> list = c1712840uZ5.LJI;
                    if (list != null && (emoji = list.get(iIntValue)) != null) {
                        String jokerId2 = emoji.getJokerId();
                        if (jokerId2 == null || jokerId2.length() == 0) {
                            jokerId = "";
                        } else {
                            jokerId = emoji.getJokerId();
                        }
                        new C1854550yFe();
                        SessionInfo sessionInfo4 = c1712840uZ5.LIZIZ;
                        if (sessionInfo4 != null) {
                            conversationId = sessionInfo4.getConversationId();
                        } else {
                            conversationId = null;
                        }
                        C1712840uZ5 c1712840uZ52 = c1712840uZ5;
                        List<? extends Emoji> listSubList = c1712840uZ52.LJI;
                        if (listSubList == null || listSubList.isEmpty() || (i = c1712840uZ52.LJIIJJI) < 0) {
                            strRelease = "";
                        } else {
                            if (i + 1 < listSubList.size()) {
                                listSubList = listSubList.subList(0, c1712840uZ52.LJIIJJI + 1);
                            }
                            int size = listSubList.size();
                            strRelease = "";
                            for (int i3 = 0; i3 < size; i3++) {
                                Emoji emoji2 = listSubList.get(i3);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(strRelease);
                                String jokerId3 = emoji2.getJokerId();
                                if (jokerId3 != null && jokerId3.length() != 0) {
                                    objValueOf = emoji2.getJokerId();
                                } else {
                                    objValueOf = Long.valueOf(emoji2.getId());
                                }
                                sb.append(objValueOf);
                                strRelease = StringBuilderCache.release(sb);
                                if (i3 != listSubList.size() - 1) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(strRelease);
                                    sb2.append(',');
                                    strRelease = StringBuilderCache.release(sb2);
                                }
                            }
                        }
                        C1854550yFe.LLILLIZIL(conversationId, "joker", strRelease, String.valueOf(emoji.getId()), jokerId);
                        C1712840uZ5 c1712840uZ53 = c1712840uZ5;
                        SessionInfo sessionInfo5 = c1712840uZ53.LIZIZ;
                        if (sessionInfo5 != null) {
                            C1724620us5 c1724620us5 = new C1724620us5();
                            c1724620us5.LJIIZILJ = sessionInfo5.getSecondPreviousPage();
                            c1724620us5.LJIJ = sessionInfo5.isPeerStrange();
                            String str6 = c1712840uZ53.LJIIL;
                            if (str6 != null) {
                                str5 = str6;
                            }
                            c1724620us5.LIZIZ = str5;
                            if (ABIMEmojiMobOpt.LIZ()) {
                                if (c1712840uZ53.LIZIZ.getFromHalfScreen()) {
                                    str4 = "chat_half";
                                } else {
                                    str4 = "chat";
                                }
                                c1724620us5.LIZ = str4;
                            }
                            Map<String, String> map = c1724620us5.LJIIJJI;
                            if (ABIMSendMessageResponseMobRefactor.LIZ()) {
                                str3 = "greet";
                            } else {
                                str3 = "click_greet_emoji";
                            }
                            map.put("emoji_from", str3);
                            Map<String, String> map2 = c1724620us5.LJIIJJI;
                            Lazy lazy = EmojiBusinessMobHelper.LIZ;
                            map2.put("emoji_type", EmojiBusinessMobHelper.LJJIII(Integer.valueOf(emoji.getStickerType())));
                            C1724530urw.LIZIZ(c1724620us5, sessionInfo5);
                            C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
                            c1743650vMmLIZIZ.LIZ.LIZIZ = sessionInfo5.getConversationId();
                            c1743650vMmLIZIZ.LJIIJ(EmojiContent.obtain(emoji));
                            c1743650vMmLIZIZ.LJI(c1724620us5);
                            c1743650vMmLIZIZ.LJII();
                        }
                    } else {
                        return;
                    }
                }
                AutoRTLImageView autoRTLImageView = c1712840uZ5.LJII;
                if (autoRTLImageView != null) {
                    autoRTLImageView.performClick();
                }
            }
        }).sendMsg();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) throws NumberFormatException {
        View view = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        FeedVoipShareInviteCellUI feedVoipShareInviteCellUI = (FeedVoipShareInviteCellUI) aLambdaS971S0100000_34.l0;
        Message message = feedVoipShareInviteCellUI.currentMessage;
        FeedVoipShareContent feedVoipShareContent = feedVoipShareInviteCellUI.currentContent;
        boolean z = false;
        if (feedVoipShareContent != null && feedVoipShareContent.getRemoteRoomAlive()) {
            z = true;
        }
        feedVoipShareInviteCellUI.clickCard(message, z, sessionInfo);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        View view = (View) obj;
        final int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = view.getContext();
        final GreetMessageCellUI greetMessageCellUI = (GreetMessageCellUI) aLambdaS971S0100000_34.l0;
        new C2348771Gq8(context, new InterfaceC2348781Gq9() { // from class: X.0uYy
            @Override // X.InterfaceC2348781Gq9
            public final void sendMsg() {
                Message message;
                boolean z;
                String str;
                boolean z2;
                String str2;
                SayHelloContent sayHelloContent;
                int i;
                List<? extends Emoji> list;
                Emoji emoji;
                String jokerId;
                String conversationId;
                String conversationId2;
                String conversationId3;
                SayHelloContent sayHelloContent2;
                int groupRole;
                GroupSessionInfo groupSessionInfo;
                Message message2;
                Message message3 = greetMessageCellUI.currentMessage;
                boolean z3 = true;
                if ((message3 == null || message3.getMsgType() != 1010) && (message = greetMessageCellUI.currentMessage) != null) {
                    C1736770vBg.LIZIZ(message);
                }
                Message message4 = greetMessageCellUI.currentMessage;
                if (message4 != null && message4.getMsgType() == 1011) {
                    z = true;
                } else {
                    z = false;
                }
                if (z || ((message2 = greetMessageCellUI.currentMessage) != null && message2.getMsgType() == 9997)) {
                    greetMessageCellUI.deleteCurrentMessage();
                }
                SessionInfo sessionInfo = greetMessageCellUI.sessionInfo;
                if (sessionInfo != null && sessionInfo.isGroupChat()) {
                    str = "group";
                } else {
                    str = "private";
                }
                SessionInfo sessionInfo2 = greetMessageCellUI.sessionInfo;
                if (sessionInfo2 != null && sessionInfo2.isGroupChat()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                String str3 = "";
                String conversationId4 = null;
                if (!z2) {
                    str2 = "";
                } else {
                    SessionInfo sessionInfo3 = greetMessageCellUI.sessionInfo;
                    if ((sessionInfo3 instanceof GroupSessionInfo) && (groupSessionInfo = (GroupSessionInfo) sessionInfo3) != null) {
                        groupRole = groupSessionInfo.getGroupRole();
                    } else {
                        groupRole = 0;
                    }
                    if (groupRole == GroupRole.OWNER.getValue()) {
                        str2 = "owner";
                    } else {
                        str2 = "member";
                    }
                }
                Message message5 = greetMessageCellUI.currentMessage;
                if (message5 != null && message5.getMsgType() == 1002 && (sayHelloContent2 = greetMessageCellUI.currentContent) != null && sayHelloContent2.getType() == 100202) {
                    EventBusWrapper.post(new C1703330uJk(greetMessageCellUI.sessionInfo));
                    C1854550yFe.LJJLIIIJJI("host_active_lead", str, str2);
                } else {
                    Message message6 = greetMessageCellUI.currentMessage;
                    if (message6 != null && message6.getMsgType() == 1002 && (sayHelloContent = greetMessageCellUI.currentContent) != null && sayHelloContent.getType() == 100203) {
                        EventBusWrapper.post(new C1703320uJj(greetMessageCellUI.sessionInfo));
                        C1754050vdY.LJ().LIZ.storeInt("has_close_or_ignore_times", 0);
                        C1754050vdY.LJ().LJJLIL(false);
                        C1854550yFe.LJJLIIIJJI("online_greet", str, str2);
                    } else {
                        Message message7 = greetMessageCellUI.currentMessage;
                        if (message7 != null && message7.getMsgType() == 1002) {
                            C1854550yFe.LJJLIIIJJI("enter_group", str, str2);
                        }
                    }
                }
                GreetMessageCellUI greetMessageCellUI2 = greetMessageCellUI;
                if (greetMessageCellUI2.currentContent != null && (i = iIntValue) >= 0 && i < C0G0D.LIZ(greetMessageCellUI2.mEmojis).size() && (list = greetMessageCellUI2.mEmojis) != null && (emoji = list.get(i)) != null) {
                    String jokerId2 = emoji.getJokerId();
                    if (jokerId2 == null || jokerId2.length() == 0) {
                        jokerId = "";
                    } else {
                        jokerId = emoji.getJokerId();
                    }
                    Message message8 = greetMessageCellUI2.currentMessage;
                    if (message8 != null && message8.getMsgType() == 9997) {
                        Message message9 = greetMessageCellUI2.currentMessage;
                        if (message9 != null) {
                            conversationId3 = message9.getConversationId();
                        } else {
                            conversationId3 = null;
                        }
                        long jLJ = C1754620veT.LJ(conversationId3);
                        new C1854550yFe();
                        String strValueOf = String.valueOf(jLJ);
                        HashMap map = new HashMap();
                        map.put("to_user_id", strValueOf);
                        C1866710yZG.LJFF("birthday_gif_click", map);
                    } else {
                        new C1854550yFe();
                        Message message10 = greetMessageCellUI2.currentMessage;
                        if (message10 == null || (conversationId = message10.getConversationId()) == null) {
                            conversationId = "";
                        }
                        C1854550yFe.LLILLIZIL(conversationId, "joker", greetMessageCellUI2.getVisibleEmojiIdList(), String.valueOf(emoji.getId()), jokerId);
                    }
                    Message message11 = greetMessageCellUI2.currentMessage;
                    if (message11 == null || message11.getMsgType() != 1010) {
                        z3 = false;
                    }
                    String str4 = "greet";
                    if (z3) {
                        Message message12 = greetMessageCellUI2.currentMessage;
                        if (message12 != null) {
                            conversationId2 = message12.getConversationId();
                        } else {
                            conversationId2 = null;
                        }
                        long jLJ2 = C1754620veT.LJ(conversationId2);
                        C1724620us5 c1724620us5 = new C1724620us5();
                        Map<String, String> map2 = c1724620us5.LJIIJJI;
                        if (!ABIMSendMessageResponseMobRefactor.LIZ()) {
                            str4 = "click_greet_emoji";
                        }
                        map2.put("emoji_from", str4);
                        Map<String, String> map3 = c1724620us5.LJIIJJI;
                        Lazy lazy = EmojiBusinessMobHelper.LIZ;
                        map3.put("emoji_type", EmojiBusinessMobHelper.LJJIII(Integer.valueOf(emoji.getStickerType())));
                        c1724620us5.LIZIZ = "stranger_greeting";
                        SessionInfo sessionInfo4 = greetMessageCellUI2.sessionInfo;
                        if (sessionInfo4 != null) {
                            C1724530urw.LIZIZ(c1724620us5, sessionInfo4);
                        }
                        C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
                        c1743650vMmLIZIZ.LIZJ(String.valueOf(jLJ2));
                        c1743650vMmLIZIZ.LJIIJ(EmojiContent.obtain(emoji));
                        c1743650vMmLIZIZ.LJI(c1724620us5);
                        c1743650vMmLIZIZ.LJII();
                        return;
                    }
                    SessionInfo sessionInfo5 = greetMessageCellUI2.sessionInfo;
                    if (sessionInfo5 != null) {
                        C1724620us5 c1724620us52 = new C1724620us5();
                        c1724620us52.LJIIZILJ = sessionInfo5.getSecondPreviousPage();
                        c1724620us52.LJIJ = sessionInfo5.isPeerStrange();
                        String str5 = greetMessageCellUI2.emojiSituation;
                        if (str5 != null) {
                            str3 = str5;
                        }
                        c1724620us52.LIZIZ = str3;
                        Map<String, String> map4 = c1724620us52.LJIIJJI;
                        if (!ABIMSendMessageResponseMobRefactor.LIZ()) {
                            str4 = "click_greet_emoji";
                        }
                        map4.put("emoji_from", str4);
                        Map<String, String> map5 = c1724620us52.LJIIJJI;
                        Lazy lazy2 = EmojiBusinessMobHelper.LIZ;
                        map5.put("emoji_type", EmojiBusinessMobHelper.LJJIII(Integer.valueOf(emoji.getStickerType())));
                        C1724530urw.LIZIZ(c1724620us52, sessionInfo5);
                        C1743650vMm c1743650vMmLIZIZ2 = C1743660vMn.LIZIZ(null);
                        Message message13 = greetMessageCellUI2.currentMessage;
                        if (message13 != null) {
                            conversationId4 = message13.getConversationId();
                        }
                        c1743650vMmLIZIZ2.LIZ.LIZIZ = conversationId4;
                        c1743650vMmLIZIZ2.LJIIJ(EmojiContent.obtain(emoji));
                        c1743650vMmLIZIZ2.LJI(c1724620us52);
                        c1743650vMmLIZIZ2.LJII();
                        return;
                    }
                    C1724620us5 c1724620us53 = new C1724620us5();
                    Map<String, String> map6 = c1724620us53.LJIIJJI;
                    if (!ABIMSendMessageResponseMobRefactor.LIZ()) {
                        str4 = "click_greet_emoji";
                    }
                    map6.put("emoji_from", str4);
                    Map<String, String> map7 = c1724620us53.LJIIJJI;
                    Lazy lazy3 = EmojiBusinessMobHelper.LIZ;
                    map7.put("emoji_type", EmojiBusinessMobHelper.LJJIII(Integer.valueOf(emoji.getStickerType())));
                    String str6 = greetMessageCellUI2.emojiSituation;
                    if (str6 != null) {
                        str3 = str6;
                    }
                    c1724620us53.LIZIZ = str3;
                    C1743650vMm c1743650vMmLIZIZ3 = C1743660vMn.LIZIZ(null);
                    Message message14 = greetMessageCellUI2.currentMessage;
                    if (message14 != null) {
                        conversationId4 = message14.getConversationId();
                    }
                    c1743650vMmLIZIZ3.LIZ.LIZIZ = conversationId4;
                    c1743650vMmLIZIZ3.LJIIJ(EmojiContent.obtain(emoji));
                    c1743650vMmLIZIZ3.LJI(c1724620us53);
                    c1743650vMmLIZIZ3.LJII();
                }
            }
        }).sendMsg();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        IMDynamicCardCellUI iMDynamicCardCellUI = (IMDynamicCardCellUI) aLambdaS971S0100000_34.l0;
        Message message = iMDynamicCardCellUI.currentMessage;
        if (message != null) {
            message.putLocalCache(iMDynamicCardCellUI.KEY_LOCAL_CACHE_WIDTH, Integer.valueOf(iIntValue));
        }
        IMDynamicCardCellUI iMDynamicCardCellUI2 = (IMDynamicCardCellUI) aLambdaS971S0100000_34.l0;
        Message message2 = iMDynamicCardCellUI2.currentMessage;
        if (message2 != null) {
            message2.putLocalCache(iMDynamicCardCellUI2.KEY_LOCAL_CACHE_HEIGHT, Integer.valueOf(iIntValue2));
        }
        ((IMDynamicCardCellUI) aLambdaS971S0100000_34.l0).resizeCard(iIntValue, iIntValue2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Message message = ((BaseReplyMsgViewRightLayout) aLambdaS971S0100000_34.l0).a;
        if (message != null && jLongValue == message.getIndex()) {
            ((BaseReplyMsgViewRightLayout) aLambdaS971S0100000_34.l0).LIZJ(zBooleanValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        Message message;
        Message message2;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        C1733940v77 c1733940v77 = (C1733940v77) aLambdaS971S0100000_34.l0;
        T t2 = c1733940v77.v2;
        if (t2 != 0 && (message2 = t2.LIZ) != null) {
            message2.putLocalCache(c1733940v77.N4, Integer.valueOf(iIntValue));
        }
        C1733940v77 c1733940v772 = (C1733940v77) aLambdaS971S0100000_34.l0;
        T t3 = c1733940v772.v2;
        if (t3 != 0 && (message = t3.LIZ) != null) {
            message.putLocalCache(c1733940v772.O4, Integer.valueOf(iIntValue2));
        }
        ((C1733940v77) aLambdaS971S0100000_34.l0).o4(iIntValue, iIntValue2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        View view = (View) obj;
        final int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = view.getContext();
        final C1712830uZ4 c1712830uZ4 = (C1712830uZ4) aLambdaS971S0100000_34.l0;
        new C2348771Gq8(context, new InterfaceC2348781Gq9() { // from class: X.0uYz
            @Override // X.InterfaceC2348781Gq9
            public final void sendMsg() {
                String str;
                boolean z;
                String str2;
                BaseContent baseContent;
                int i;
                List<? extends Emoji> list;
                Emoji emoji;
                String jokerId;
                String strRelease;
                int i2;
                Object objValueOf;
                String str3;
                BaseContent baseContent2;
                int groupRole;
                GroupSessionInfo groupSessionInfo;
                if (c1712830uZ4.Z2().getMsgType() != 1010) {
                    C1736770vBg.LIZIZ(c1712830uZ4.Z2());
                }
                if (c1712830uZ4.Z2().getMsgType() == 1011 || c1712830uZ4.Z2().getMsgType() == 9997) {
                    C1712830uZ4 c1712830uZ42 = c1712830uZ4;
                    c1712830uZ42.getClass();
                    EventBusWrapper.post(new C503600JiF(c1712830uZ42.Z2()));
                }
                SessionInfo sessionInfo = c1712830uZ4.n4;
                if (sessionInfo != null && sessionInfo.isGroupChat()) {
                    str = "group";
                } else {
                    str = "private";
                }
                SessionInfo sessionInfo2 = c1712830uZ4.n4;
                if (sessionInfo2 != null && sessionInfo2.isGroupChat()) {
                    z = true;
                } else {
                    z = false;
                }
                String str4 = "";
                if (!z) {
                    str2 = "";
                } else {
                    SessionInfo sessionInfo3 = c1712830uZ4.n4;
                    if ((sessionInfo3 instanceof GroupSessionInfo) && (groupSessionInfo = (GroupSessionInfo) sessionInfo3) != null) {
                        groupRole = groupSessionInfo.getGroupRole();
                    } else {
                        groupRole = 0;
                    }
                    if (groupRole == GroupRole.OWNER.getValue()) {
                        str2 = "owner";
                    } else {
                        str2 = "member";
                    }
                }
                if (c1712830uZ4.Z2().getMsgType() == 1002 && (baseContent2 = c1712830uZ4.C1) != null && baseContent2.getType() == 100202) {
                    EventBusWrapper.post(new C1703330uJk(c1712830uZ4.n4));
                    C1854550yFe.LJJLIIIJJI("host_active_lead", str, str2);
                } else if (c1712830uZ4.Z2().getMsgType() == 1002 && (baseContent = c1712830uZ4.C1) != null && baseContent.getType() == 100203) {
                    EventBusWrapper.post(new C1703320uJj(c1712830uZ4.n4));
                    C1754050vdY.LJ().LIZ.storeInt("has_close_or_ignore_times", 0);
                    C1754050vdY.LJ().LJJLIL(false);
                    C1854550yFe.LJJLIIIJJI("online_greet", str, str2);
                } else if (c1712830uZ4.Z2().getMsgType() == 1002) {
                    C1854550yFe.LJJLIIIJJI("enter_group", str, str2);
                }
                C1712830uZ4 c1712830uZ43 = c1712830uZ4;
                BaseContent baseContent3 = c1712830uZ43.C1;
                if ((baseContent3 instanceof SayHelloContent) && baseContent3 != null && (i = iIntValue) >= 0 && i < C0G0D.LIZ(c1712830uZ43.S4).size() && (list = c1712830uZ43.S4) != null && (emoji = list.get(i)) != null) {
                    String jokerId2 = emoji.getJokerId();
                    if (jokerId2 == null || jokerId2.length() == 0) {
                        jokerId = "";
                    } else {
                        jokerId = emoji.getJokerId();
                    }
                    if (c1712830uZ43.Z2().getMsgType() == 9997) {
                        long jLJ = C1754620veT.LJ(c1712830uZ43.Z2().getConversationId());
                        new C1854550yFe();
                        String strValueOf = String.valueOf(jLJ);
                        HashMap map = new HashMap();
                        map.put("to_user_id", strValueOf);
                        C1866710yZG.LJFF("birthday_gif_click", map);
                    } else {
                        new C1854550yFe();
                        String conversationId = c1712830uZ43.Z2().getConversationId();
                        List<? extends Emoji> listSubList = c1712830uZ43.S4;
                        if (listSubList == null || listSubList.isEmpty() || (i2 = c1712830uZ43.U4) < 0) {
                            strRelease = "";
                        } else {
                            if (i2 + 1 < listSubList.size()) {
                                listSubList = listSubList.subList(0, c1712830uZ43.U4 + 1);
                            }
                            int size = listSubList.size();
                            strRelease = "";
                            for (int i3 = 0; i3 < size; i3++) {
                                Emoji emoji2 = listSubList.get(i3);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(strRelease);
                                String jokerId3 = emoji2.getJokerId();
                                if (jokerId3 != null && jokerId3.length() != 0) {
                                    objValueOf = emoji2.getJokerId();
                                } else {
                                    objValueOf = Long.valueOf(emoji2.getId());
                                }
                                sb.append(objValueOf);
                                strRelease = StringBuilderCache.release(sb);
                                if (i3 != listSubList.size() - 1) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(strRelease);
                                    sb2.append(',');
                                    strRelease = StringBuilderCache.release(sb2);
                                }
                            }
                        }
                        C1854550yFe.LLILLIZIL(conversationId, "joker", strRelease, String.valueOf(emoji.getId()), jokerId);
                    }
                    String str5 = "greet";
                    if (c1712830uZ43.Z2().getMsgType() == 1010) {
                        long jLJ2 = C1754620veT.LJ(c1712830uZ43.Z2().getConversationId());
                        C1724620us5 c1724620us5 = new C1724620us5();
                        Map<String, String> map2 = c1724620us5.LJIIJJI;
                        if (!ABIMSendMessageResponseMobRefactor.LIZ()) {
                            str5 = "click_greet_emoji";
                        }
                        map2.put("emoji_from", str5);
                        Map<String, String> map3 = c1724620us5.LJIIJJI;
                        Lazy lazy = EmojiBusinessMobHelper.LIZ;
                        map3.put("emoji_type", EmojiBusinessMobHelper.LJJIII(Integer.valueOf(emoji.getStickerType())));
                        c1724620us5.LIZIZ = "stranger_greeting";
                        if (ABIMEmojiMobOpt.LIZ()) {
                            SessionInfo sessionInfo4 = c1712830uZ43.n4;
                            if (sessionInfo4 != null && sessionInfo4.getFromHalfScreen()) {
                                str3 = "chat_half";
                            } else {
                                str3 = "chat";
                            }
                            c1724620us5.LIZ = str3;
                        }
                        SessionInfo sessionInfo5 = c1712830uZ43.n4;
                        if (sessionInfo5 != null) {
                            C1724530urw.LIZIZ(c1724620us5, sessionInfo5);
                        }
                        C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
                        c1743650vMmLIZIZ.LIZJ(String.valueOf(jLJ2));
                        c1743650vMmLIZIZ.LJIIJ(EmojiContent.obtain(emoji));
                        c1743650vMmLIZIZ.LJI(c1724620us5);
                        c1743650vMmLIZIZ.LJII();
                        return;
                    }
                    SessionInfo sessionInfo6 = c1712830uZ43.n4;
                    if (sessionInfo6 != null) {
                        C1724620us5 c1724620us52 = new C1724620us5();
                        c1724620us52.LJIIZILJ = sessionInfo6.getSecondPreviousPage();
                        c1724620us52.LJIJ = sessionInfo6.isPeerStrange();
                        String str6 = c1712830uZ43.V4;
                        if (str6 != null) {
                            str4 = str6;
                        }
                        c1724620us52.LIZIZ = str4;
                        Map<String, String> map4 = c1724620us52.LJIIJJI;
                        if (!ABIMSendMessageResponseMobRefactor.LIZ()) {
                            str5 = "click_greet_emoji";
                        }
                        map4.put("emoji_from", str5);
                        Map<String, String> map5 = c1724620us52.LJIIJJI;
                        Lazy lazy2 = EmojiBusinessMobHelper.LIZ;
                        map5.put("emoji_type", EmojiBusinessMobHelper.LJJIII(Integer.valueOf(emoji.getStickerType())));
                        C1724530urw.LIZIZ(c1724620us52, sessionInfo6);
                        C1743650vMm c1743650vMmLIZIZ2 = C1743660vMn.LIZIZ(null);
                        c1743650vMmLIZIZ2.LIZ.LIZIZ = c1712830uZ43.Z2().getConversationId();
                        c1743650vMmLIZIZ2.LJIIJ(EmojiContent.obtain(emoji));
                        c1743650vMmLIZIZ2.LJI(c1724620us52);
                        c1743650vMmLIZIZ2.LJII();
                        return;
                    }
                    C1724620us5 c1724620us53 = new C1724620us5();
                    Map<String, String> map6 = c1724620us53.LJIIJJI;
                    if (!ABIMSendMessageResponseMobRefactor.LIZ()) {
                        str5 = "click_greet_emoji";
                    }
                    map6.put("emoji_from", str5);
                    Map<String, String> map7 = c1724620us53.LJIIJJI;
                    Lazy lazy3 = EmojiBusinessMobHelper.LIZ;
                    map7.put("emoji_type", EmojiBusinessMobHelper.LJJIII(Integer.valueOf(emoji.getStickerType())));
                    String str7 = c1712830uZ43.V4;
                    if (str7 != null) {
                        str4 = str7;
                    }
                    c1724620us53.LIZIZ = str4;
                    C1743650vMm c1743650vMmLIZIZ3 = C1743660vMn.LIZIZ(null);
                    c1743650vMmLIZIZ3.LIZ.LIZIZ = c1712830uZ43.Z2().getConversationId();
                    c1743650vMmLIZIZ3.LJIIJ(EmojiContent.obtain(emoji));
                    c1743650vMmLIZIZ3.LJI(c1724620us53);
                    c1743650vMmLIZIZ3.LJII();
                }
            }
        }).sendMsg();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        PlatformAbility.LIZIZ.getAccount().LJIIJJI((Activity) ((GroupShareAbilityRecallServiceLogic) aLambdaS971S0100000_34.l0).getInjectionAware().get(Activity.class, null), null, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS971S0100000_34 r6, java.lang.Object r7, java.lang.Object r8) {
        /*
            java.util.List r7 = (java.util.List) r7
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r5 = r8.booleanValue()
            java.lang.Object r4 = r6.l0
            com.ss.android.ugc.aweme.emoji.store.author.AuthorEmojiListActivity r4 = (com.ss.android.ugc.aweme.emoji.store.author.AuthorEmojiListActivity) r4
            X.0vKu r3 = r4.j
            if (r3 == 0) goto L3b
            r2 = 0
            if (r7 == 0) goto L42
            boolean r0 = r7.isEmpty()
            if (r0 != 0) goto L42
            r0 = 0
            r1 = 0
            if (r0 != 0) goto L42
            r3.setData(r7)
            if (r7 == 0) goto L2e
            java.lang.Object r0 = r7.get(r2)
            com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources r0 = (com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources) r0
            if (r0 == 0) goto L2e
            com.ss.android.ugc.aweme.emoji.shop.Author r1 = r0.getAuthor()
        L2e:
            r4.l = r1
            r4.X3()
            r3.setShowFooter(r2)
            if (r5 == 0) goto L3e
            r3.resetLoadMoreState()
        L3b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3e:
            r3.LLLLLLLLLL()
            goto L3b
        L42:
            r3.setShowFooter(r2)
            X.0vKu r0 = r4.j
            if (r0 == 0) goto L4c
            r0.resetLoadMoreState()
        L4c:
            X.0vKu r0 = r4.j
            if (r0 == 0) goto L3b
            r0.clearData()
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS971S0100000_34.invoke$0(kotlin.jvm.internal.ALambdaS971S0100000_34, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        List list = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMore: ");
        Integer numValueOf = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        }
        sb.append(numValueOf);
        sb.append(", ");
        sb.append(zBooleanValue);
        StringBuilderCache.release(sb);
        C1742490vKu c1742490vKu = ((AuthorEmojiListActivity) aLambdaS971S0100000_34.l0).j;
        if (c1742490vKu != null) {
            if (list != null && !list.isEmpty()) {
                c1742490vKu.LLLLZI(list);
            }
            if (zBooleanValue) {
                c1742490vKu.resetLoadMoreState();
            } else {
                c1742490vKu.LLLLLLLLLL();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        Boolean boolValueOf;
        C1716740ufN c1716740ufN = (C1716740ufN) obj;
        ((DraftServiceManager) aLambdaS971S0100000_34.l0).g.setValue(TuplesKt.to(c1716740ufN, (Message) obj2));
        IMModuleTag iMModuleTag = IMModuleTag.InputDraft;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("it?.hasDraft() = ");
        if (c1716740ufN != null) {
            boolValueOf = Boolean.valueOf(c1716740ufN.LIZIZ());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (c1716740ufN != null && c1716740ufN.LIZIZ()) {
            DraftServiceManager draftServiceManager = (DraftServiceManager) aLambdaS971S0100000_34.l0;
            c1716740ufN.LIZ.toString();
            draftServiceManager.getClass();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        List list = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        if (list != null && !list.isEmpty()) {
            ((GifRecomReplyLogic) aLambdaS971S0100000_34.l0).switchVisible(true, !r1.isAutoShowFirst);
            ((GifRecomReplyLogic) aLambdaS971S0100000_34.l0).isAutoShowFirst = false;
        } else {
            ((GifRecomReplyLogic) aLambdaS971S0100000_34.l0).setCurrentReplyMsg(null);
            ((GifRecomReplyLogic) aLambdaS971S0100000_34.l0).switchVisible(false, true);
        }
        ((GifRecomReplyLogic) aLambdaS971S0100000_34.l0).getDataChangeEvent().postValue(new C1734370v7o(list, zBooleanValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        List list = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        MineEmojiActivity mineEmojiActivity = (MineEmojiActivity) aLambdaS971S0100000_34.l0;
        C1742510vKw c1742510vKw = mineEmojiActivity.h;
        if (c1742510vKw != null) {
            if (list != null && !list.isEmpty() && 0 == 0) {
                C1742570vL2.LIZIZ("enter_mine_emoji_perf");
                c1742510vKw.setShowFooter(false);
                c1742510vKw.setData(list);
                if (zBooleanValue) {
                    c1742510vKw.resetLoadMoreState();
                } else {
                    c1742510vKw.LLLLLLLLLL();
                }
                if (list == null || list.size() <= 2) {
                    mineEmojiActivity.c4();
                }
            } else {
                c1742510vKw.setShowFooter(false);
                C1742510vKw c1742510vKw2 = mineEmojiActivity.h;
                if (c1742510vKw2 != null) {
                    c1742510vKw2.resetLoadMoreState();
                }
                C1742510vKw c1742510vKw3 = mineEmojiActivity.h;
                if (c1742510vKw3 != null) {
                    c1742510vKw3.clearData();
                }
                mineEmojiActivity.c4();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        C1716390ueo pre = (C1716390ueo) obj;
        C1716390ueo next = (C1716390ueo) obj2;
        Intrinsics.checkNotNullParameter(pre, "pre");
        Intrinsics.checkNotNullParameter(next, "next");
        if (next.LIZIZ()) {
            Handler handler = ((NewMsgTipLogic) aLambdaS971S0100000_34.l0).mHandler;
            if (handler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHandler");
                handler = null;
            }
            QmiHandler.removeCallbacks2(handler, ((NewMsgTipLogic) aLambdaS971S0100000_34.l0).hideBtmNavRunnable);
            Handler handler2 = ((NewMsgTipLogic) aLambdaS971S0100000_34.l0).mHandler;
            if (handler2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHandler");
                handler2 = null;
            }
            handler2.postDelayed(((NewMsgTipLogic) aLambdaS971S0100000_34.l0).hideBtmNavRunnable, ((Number) ImConBackToBottomSetting.LIZIZ.getValue()).longValue());
        }
        if (next.b) {
            IMLog2.LJIIJ(IMModuleTag.CHAT_ROOM, "showNewMsgTips inBottom = false", null);
            ((NewMsgTipLogic) aLambdaS971S0100000_34.l0).getMListLogicApi().setInBottom(false);
        }
        if (pre.b != next.b) {
            ((NewMsgTipLogic) aLambdaS971S0100000_34.l0).mobReportVisible();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS971S0100000_34 r6, java.lang.Object r7, java.lang.Object r8) {
        /*
            java.util.List r7 = (java.util.List) r7
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r5 = r8.booleanValue()
            java.lang.Object r4 = r6.l0
            com.ss.android.ugc.aweme.emoji.store.store.EmojiStoreActivity r4 = (com.ss.android.ugc.aweme.emoji.store.store.EmojiStoreActivity) r4
            X.0vLJ r3 = r4.f
            if (r3 == 0) goto L3b
            boolean r0 = r4.j
            r2 = 0
            r1 = 1
            if (r0 != 0) goto L42
            r4.j = r1
            if (r7 == 0) goto L45
            X.0vL5 r0 = new X.0vL5
            r0.<init>(r1)
            r7.add(r2, r0)
        L22:
            boolean r0 = r7.isEmpty()
            if (r0 != 0) goto L45
            r0 = 0
            if (r0 != 0) goto L45
            java.lang.String r0 = "enter_emoji_store_perf"
            X.C1742570vL2.LIZIZ(r0)
            r3.setData(r7)
            r3.setShowFooter(r1)
            if (r5 == 0) goto L3e
            r3.resetLoadMoreState()
        L3b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3e:
            r3.LLLLLLLLLL()
            goto L3b
        L42:
            if (r7 == 0) goto L45
            goto L22
        L45:
            r3.setShowFooter(r2)
            X.0vLJ r0 = r4.f
            if (r0 == 0) goto L4f
            r0.resetLoadMoreState()
        L4f:
            X.0vLJ r0 = r4.f
            if (r0 == 0) goto L3b
            r0.clearData()
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS971S0100000_34.invoke$3(kotlin.jvm.internal.ALambdaS971S0100000_34, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        BaseMemberTagModel model = (BaseMemberTagModel) obj;
        Map userTagMap = (Map) obj2;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(userTagMap, "userTagMap");
        if (model instanceof GroupMemberActiveTagModel) {
            if (!Intrinsics.areEqual(model, userTagMap.get(Integer.valueOf(TagType.Active.getValue())))) {
                ((List) aLambdaS971S0100000_34.l0).add(model);
            }
        } else if (model instanceof GroupMemberClubTagModel) {
            if (!Intrinsics.areEqual(model, userTagMap.get(Integer.valueOf(TagType.Club.getValue())))) {
                ((List) aLambdaS971S0100000_34.l0).add(model);
            }
        } else if ((model instanceof GroupMemberFansValueTagModel) && !Intrinsics.areEqual(model, userTagMap.get(Integer.valueOf(TagType.FansValue.getValue())))) {
            ((List) aLambdaS971S0100000_34.l0).add(model);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        List list = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMore: ");
        Integer numValueOf = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        }
        sb.append(numValueOf);
        sb.append(", ");
        sb.append(zBooleanValue);
        StringBuilderCache.release(sb);
        C1742740vLJ c1742740vLJ = ((EmojiStoreActivity) aLambdaS971S0100000_34.l0).f;
        if (c1742740vLJ != null) {
            if (list != null && !list.isEmpty()) {
                c1742740vLJ.LLLLZI(list);
            }
            if (zBooleanValue) {
                c1742740vLJ.resetLoadMoreState();
            } else {
                c1742740vLJ.LLLLLLLLLL();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        if (((Number) obj).intValue() == 0) {
            DuxTextView duxTextView = ((PetFansRedPacketCellUI) aLambdaS971S0100000_34.l0).liveStatusTv;
            if (duxTextView != null) {
                duxTextView.setText(R.string.__res_0x7f118029);
            }
            LottieAnimationView lottieAnimationView = ((PetFansRedPacketCellUI) aLambdaS971S0100000_34.l0).liveLottie;
            if (lottieAnimationView != null) {
                lottieAnimationView.cancelAnimation();
            }
            LottieAnimationView lottieAnimationView2 = ((PetFansRedPacketCellUI) aLambdaS971S0100000_34.l0).liveLottie;
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.setProgress(0.0f);
            }
        } else {
            DuxTextView duxTextView2 = ((PetFansRedPacketCellUI) aLambdaS971S0100000_34.l0).liveStatusTv;
            if (duxTextView2 != null) {
                duxTextView2.setText(R.string.__res_0x7f1143f0);
            }
            final PetFansRedPacketCellUI petFansRedPacketCellUI = (PetFansRedPacketCellUI) aLambdaS971S0100000_34.l0;
            LottieAnimationView lottieAnimationView3 = petFansRedPacketCellUI.liveLottie;
            if (lottieAnimationView3 != null) {
                TimonTransmit.android_view_View_post(lottieAnimationView3, new Runnable() { // from class: X.0v7Z
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LottieAnimationView lottieAnimationView4 = petFansRedPacketCellUI.liveLottie;
                        if (lottieAnimationView4 != null) {
                            lottieAnimationView4.playAnimation();
                        }
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        if (((Number) obj).intValue() == 0) {
            DuxTextView duxTextView = ((PetFansRedPacketViewHolder) aLambdaS971S0100000_34.l0).P4;
            if (duxTextView != null) {
                duxTextView.setText(R.string.__res_0x7f118029);
            }
            LottieAnimationView lottieAnimationView = ((PetFansRedPacketViewHolder) aLambdaS971S0100000_34.l0).Q4;
            if (lottieAnimationView != null) {
                lottieAnimationView.cancelAnimation();
            }
            LottieAnimationView lottieAnimationView2 = ((PetFansRedPacketViewHolder) aLambdaS971S0100000_34.l0).Q4;
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.setProgress(0.0f);
            }
        } else {
            DuxTextView duxTextView2 = ((PetFansRedPacketViewHolder) aLambdaS971S0100000_34.l0).P4;
            if (duxTextView2 != null) {
                duxTextView2.setText(R.string.__res_0x7f1143f0);
            }
            final PetFansRedPacketViewHolder petFansRedPacketViewHolder = (PetFansRedPacketViewHolder) aLambdaS971S0100000_34.l0;
            LottieAnimationView lottieAnimationView3 = petFansRedPacketViewHolder.Q4;
            if (lottieAnimationView3 != null) {
                TimonTransmit.android_view_View_post(lottieAnimationView3, new Runnable() { // from class: X.0v7W
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LottieAnimationView lottieAnimationView4 = petFansRedPacketViewHolder.Q4;
                        if (lottieAnimationView4 != null) {
                            lottieAnimationView4.playAnimation();
                        }
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        String queryMsg;
        String queryMsg2;
        C1716740ufN c1716740ufN = (C1716740ufN) obj;
        if (c1716740ufN != null && c1716740ufN.LIZIZ()) {
            ((InputLogic) aLambdaS971S0100000_34.l0).lastDraftContent = c1716740ufN.LIZ.toString();
            ((InputLogic) aLambdaS971S0100000_34.l0)._initDraftEvent.setValue(c1716740ufN);
            ((InputLogic) aLambdaS971S0100000_34.l0).mobForSearchAdQuestion(c1716740ufN);
        } else {
            SearchAdQuestion searchAdQuestion = ((InputLogic) aLambdaS971S0100000_34.l0).getMSessionInfo().getSearchAdQuestion();
            if (searchAdQuestion != null) {
                queryMsg = searchAdQuestion.getQueryMsg();
            } else {
                queryMsg = null;
            }
            if (StringUtilKt.isNotNullOrEmpty(queryMsg)) {
                MutableLiveData<String> recommendQuestion = ((InputLogic) aLambdaS971S0100000_34.l0).getRecommendQuestion();
                SearchAdQuestion searchAdQuestion2 = ((InputLogic) aLambdaS971S0100000_34.l0).getMSessionInfo().getSearchAdQuestion();
                if (searchAdQuestion2 != null) {
                    queryMsg2 = searchAdQuestion2.getQueryMsg();
                } else {
                    queryMsg2 = null;
                }
                recommendQuestion.setValue(queryMsg2);
            }
            DraftApi draftManager = ((InputLogic) aLambdaS971S0100000_34.l0).getDraftManager();
            if (draftManager != null) {
                draftManager.initRecommendQuestion(new ALambdaS918S0100000_34((InputLogic) aLambdaS971S0100000_34.l0, 302));
            }
            ((InputLogic) aLambdaS971S0100000_34.l0).mobForSearchAdQuestion(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        String str;
        XrMobEnterFrom xrMobEnterFrom;
        IMUser singleChatFromUser;
        View it = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        ChatCallCellUI chatCallCellUI = (ChatCallCellUI) aLambdaS971S0100000_34.l0;
        ChatCallContent chatCallContent = chatCallCellUI.content;
        if (chatCallContent != null) {
            if (chatCallContent.isNewStyle()) {
                str = "msg_new";
            } else {
                str = "msg";
            }
            PrivateVoidRoleIdBlackList privateVoidRoleIdBlackList = PrivateVoidRoleIdBlackList.LIZ;
            SessionInfo mSessionInfo = chatCallCellUI.getMSessionInfo();
            privateVoidRoleIdBlackList.getClass();
            if (!PrivateVoidRoleIdBlackList.LIZ(mSessionInfo)) {
                SessionInfo mSessionInfo2 = chatCallCellUI.getMSessionInfo();
                if (mSessionInfo2 != null && mSessionInfo2.getLoadingByHalfScreen()) {
                    xrMobEnterFrom = XrMobEnterFrom.CHAT_HALF;
                } else {
                    xrMobEnterFrom = XrMobEnterFrom.CHAT;
                }
                XrMobParams xrMobParams = new XrMobParams(xrMobEnterFrom.getValue(), XrMobEnterMethod.CHAT_CALL_CARD.getValue(), null, null);
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                InterfaceC1722610uoq xrtcAwemeService = platformAbility.getXrtcAwemeService();
                chatCallCellUI.getMSessionInfo();
                SessionInfo mSessionInfo3 = chatCallCellUI.getMSessionInfo();
                if (mSessionInfo3 != null) {
                    singleChatFromUser = mSessionInfo3.getSingleChatFromUser();
                } else {
                    singleChatFromUser = null;
                }
                xrtcAwemeService.LJJJJZI(new StartIMSingleCallParams(singleChatFromUser, null, null, false, str, "chat", chatCallContent.getCameraOff(), null, null, false, null, null, null, null, null, null, xrMobParams), platformAbility.getXrtcAwemeService().LJJL(chatCallCellUI.getMSessionInfo()), null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        String conversationId;
        C1711350uWg c1711350uWg;
        String text = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(text, "text");
        Context context = ((FormatPersonalCardCellLogic) aLambdaS971S0100000_34.l0).getContext();
        SessionInfo sessionInfo = ((FormatPersonalCardCellLogic) aLambdaS971S0100000_34.l0).getSessionInfo();
        if (sessionInfo == null || (conversationId = sessionInfo.getConversationId()) == null) {
            conversationId = "";
        }
        FormatLoggerServiceLogic formatLoggerServiceLogic = ((FormatPersonalCardCellLogic) aLambdaS971S0100000_34.l0).getFormatLoggerServiceLogic();
        FormatPlayServiceLogic formatPlayServiceLogic = ((FormatPersonalCardCellLogic) aLambdaS971S0100000_34.l0).getFormatPlayServiceLogic();
        if (formatPlayServiceLogic != null) {
            c1711350uWg = formatPlayServiceLogic.e;
        } else {
            c1711350uWg = null;
        }
        C1708210uRc c1708210uRc = new C1708210uRc(context, conversationId, formatLoggerServiceLogic, c1711350uWg);
        TextContent textContentObtain = TextContent.obtain(text);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("persona_button_content", text), TuplesKt.to("persona_button_row", String.valueOf((iIntValue / 2) + 1)), TuplesKt.to("persona_button_column", String.valueOf((iIntValue % 2) + 1)), TuplesKt.to("persona_button", ProfileManager.VERSION));
        final FormatPersonalCardCellLogic formatPersonalCardCellLogic = (FormatPersonalCardCellLogic) aLambdaS971S0100000_34.l0;
        C1708210uRc.LIZ(c1708210uRc, textContentObtain, mapMutableMapOf, new InterfaceC1709990uUU() { // from class: X.0uOD
            @Override // X.InterfaceC1709990uUU
            public final /* synthetic */ void LIZIZ(Conversation conversation, Message message, IMError iMError) {
            }

            @Override // X.InterfaceC1754480veF
            public final /* synthetic */ void LIZJ(Conversation conversation, List list) {
            }

            @Override // X.InterfaceC1754480veF
            public final /* synthetic */ void LIZLLL(Conversation conversation, Message message) {
            }

            @Override // X.InterfaceC1709990uUU
            public final /* synthetic */ void LJ(Conversation conversation, List list, Map map) {
            }

            @Override // X.InterfaceC1709990uUU
            public final void LIZ(Conversation conversation, Message message) {
                FormatInterruptChatServiceLogic formatInterruptChatServiceLogic = formatPersonalCardCellLogic.getFormatInterruptChatServiceLogic();
                if (formatInterruptChatServiceLogic != null) {
                    formatInterruptChatServiceLogic.LJIIZILJ();
                }
                EventBusWrapper.post(new C503580JiD(message));
            }
        }, null, null, null, null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_profile_card_query", ProfileManager.VERSION)), 120);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        String conversationId;
        String string;
        String conversationId2;
        View it = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        String str = "";
        if (!C1373505Ja.LIZIZ(it, 500L) && ((FlamePetSynopsisCardArgeeCellUI) aLambdaS971S0100000_34.l0).getStatus() != 1) {
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            SessionInfo mSessionInfo = ((FlamePetSynopsisCardArgeeCellUI) aLambdaS971S0100000_34.l0).getMSessionInfo();
            if (mSessionInfo != null) {
                conversationId = mSessionInfo.getConversationId();
            } else {
                conversationId = null;
            }
            Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("vaild ");
            sb.append(C1747740vTN.LIZLLL(conversationLJII, 3));
            String strRelease = StringBuilderCache.release(sb);
            if (conversationLJII != null) {
                string = Long.valueOf(conversationLJII.getConversationShortId()).toString();
            } else {
                string = null;
            }
            IMLog.i(C1748100vTx.LIZ(strRelease, "invite_card", string, String.valueOf(((FlamePetSynopsisCardArgeeCellUI) aLambdaS971S0100000_34.l0).getCurrentMessage().getMsgId()), "FlamePetSynopsisCardArgeeViewHolder.kt", "didClick", "邀请卡片点击", 2));
            if (C1747740vTN.LIZLLL(conversationLJII, 3)) {
                DuxToast.showToast(C1740710vI2.LIZJ(), "该功能暂不支持使用", (Drawable) null);
            } else {
                StreakDataFinder streakDataFinder = StreakDataFinder.LIZ;
                SessionInfo mSessionInfo2 = ((FlamePetSynopsisCardArgeeCellUI) aLambdaS971S0100000_34.l0).getMSessionInfo();
                if (mSessionInfo2 != null && (conversationId2 = mSessionInfo2.getConversationId()) != null) {
                    str = conversationId2;
                }
                ALambdaS918S0100000_34 aLambdaS918S0100000_34 = new ALambdaS918S0100000_34((FlamePetSynopsisCardArgeeCellUI) aLambdaS971S0100000_34.l0, 786);
                streakDataFinder.getClass();
                StreakDataFinder.LIZJ(str, aLambdaS918S0100000_34, false);
                str = "to_achievement_detail";
            }
        }
        ((FlamePetSynopsisCardArgeeCellUI) aLambdaS971S0100000_34.l0).mobClick(str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        String conversationId;
        String conversationId2;
        View it = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        SessionInfo mSessionInfo = ((FlamePetSynopsisCardSendCellUI) aLambdaS971S0100000_34.l0).getMSessionInfo();
        String string = null;
        if (mSessionInfo != null) {
            conversationId = mSessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
        if (!C1373505Ja.LIZIZ(it, 500L) && ((FlamePetSynopsisCardSendCellUI) aLambdaS971S0100000_34.l0).getStatus() != 2) {
            StreakDataFinder streakDataFinder = StreakDataFinder.LIZ;
            SessionInfo mSessionInfo2 = ((FlamePetSynopsisCardSendCellUI) aLambdaS971S0100000_34.l0).getMSessionInfo();
            if (mSessionInfo2 == null || (conversationId2 = mSessionInfo2.getConversationId()) == null) {
                conversationId2 = "";
            }
            ALambdaS918S0100000_34 aLambdaS918S0100000_34 = new ALambdaS918S0100000_34((FlamePetSynopsisCardSendCellUI) aLambdaS971S0100000_34.l0, 788);
            streakDataFinder.getClass();
            StreakDataFinder.LIZJ(conversationId2, aLambdaS918S0100000_34, false);
        } else {
            if (conversationLJII != null) {
                string = Long.valueOf(conversationLJII.getConversationShortId()).toString();
            }
            IMLog.i(C1748100vTx.LIZ("content 点击 双击无效拦截", "invite_card", string, String.valueOf(((FlamePetSynopsisCardSendCellUI) aLambdaS971S0100000_34.l0).getCurrentMessage().getMsgId()), "FlamePetSynopsisCardViewHolder.kt", "didClick", "邀请卡片点击", 2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        List list = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        IMLog.i("bjt_test", "loadMore onSuccess");
        if (!((EmojiStoreSearchActivity) aLambdaS971S0100000_34.l0).isFinishing()) {
            EmojiStoreSearchActivity emojiStoreSearchActivity = (EmojiStoreSearchActivity) aLambdaS971S0100000_34.l0;
            if (Intrinsics.areEqual(emojiStoreSearchActivity.o, emojiStoreSearchActivity.p)) {
                C1742750vLK c1742750vLK = null;
                if (list != null && !list.isEmpty()) {
                    C1742750vLK c1742750vLK2 = ((EmojiStoreSearchActivity) aLambdaS971S0100000_34.l0).d;
                    if (c1742750vLK2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("searchResultAdapter");
                        c1742750vLK2 = null;
                    }
                    c1742750vLK2.LLLLZI(list);
                    if (zBooleanValue) {
                        C1742750vLK c1742750vLK3 = ((EmojiStoreSearchActivity) aLambdaS971S0100000_34.l0).d;
                        if (c1742750vLK3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("searchResultAdapter");
                        } else {
                            c1742750vLK = c1742750vLK3;
                        }
                        c1742750vLK.resetLoadMoreState();
                    } else {
                        C1742750vLK c1742750vLK4 = ((EmojiStoreSearchActivity) aLambdaS971S0100000_34.l0).d;
                        if (c1742750vLK4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("searchResultAdapter");
                        } else {
                            c1742750vLK = c1742750vLK4;
                        }
                        c1742750vLK.LLLLLLLLLL();
                    }
                } else {
                    C1742750vLK c1742750vLK5 = ((EmojiStoreSearchActivity) aLambdaS971S0100000_34.l0).d;
                    if (c1742750vLK5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("searchResultAdapter");
                        c1742750vLK5 = null;
                    }
                    c1742750vLK5.resetLoadMoreState();
                    C1742750vLK c1742750vLK6 = ((EmojiStoreSearchActivity) aLambdaS971S0100000_34.l0).d;
                    if (c1742750vLK6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("searchResultAdapter");
                    } else {
                        c1742750vLK = c1742750vLK6;
                    }
                    c1742750vLK.LLLLLLLLLL();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS971S0100000_34 aLambdaS971S0100000_34, Object obj, Object obj2) {
        List list = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        IMLog.i("bjt_test", "refresh onSuccess");
        if (!((EmojiStoreSearchActivity) aLambdaS971S0100000_34.l0).isFinishing()) {
            EmojiStoreSearchActivity emojiStoreSearchActivity = (EmojiStoreSearchActivity) aLambdaS971S0100000_34.l0;
            if (Intrinsics.areEqual(emojiStoreSearchActivity.o, emojiStoreSearchActivity.p)) {
                C1742750vLK c1742750vLK = null;
                if (list != null && !list.isEmpty()) {
                    Lazy lazy = EmojiBusinessMobHelper.LIZ;
                    String searchKey = ((EmojiStoreSearchActivity) aLambdaS971S0100000_34.l0).p;
                    Intrinsics.checkNotNullParameter(searchKey, "searchKey");
                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                    InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
                    C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
                    c1849320y7DLJI.LJJIFFI("enter_from", "store_emoji_tab");
                    c1849320y7DLJI.LJJIFFI("search_query", searchKey);
                    mobEvent.onEventV3("store_emoji_search", c1849320y7DLJI.builder());
                    ((EmojiStoreSearchActivity) aLambdaS971S0100000_34.l0).Z3().setVisibility(0);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : list) {
                        int i = ((C1742780vLN) obj3).LIZ;
                        if (i == 0 || i == 1) {
                            arrayList.add(obj3);
                        }
                    }
                    int size = arrayList.size();
                    C1742750vLK c1742750vLK2 = ((EmojiStoreSearchActivity) aLambdaS971S0100000_34.l0).d;
                    if (c1742750vLK2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("searchResultAdapter");
                        c1742750vLK2 = null;
                    }
                    String searchKey2 = ((EmojiStoreSearchActivity) aLambdaS971S0100000_34.l0).p;
                    c1742750vLK2.getClass();
                    Intrinsics.checkNotNullParameter(searchKey2, "searchKey");
                    c1742750vLK2.A = size;
                    c1742750vLK2.B = new C1742790vLO(searchKey2, false);
                    c1742750vLK2.setData(list);
                    if (!list.isEmpty()) {
                        C1742750vLK c1742750vLK3 = ((EmojiStoreSearchActivity) aLambdaS971S0100000_34.l0).d;
                        if (c1742750vLK3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("searchResultAdapter");
                            c1742750vLK3 = null;
                        }
                        c1742750vLK3.setShowFooter(true);
                        if (zBooleanValue) {
                            C1742750vLK c1742750vLK4 = ((EmojiStoreSearchActivity) aLambdaS971S0100000_34.l0).d;
                            if (c1742750vLK4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("searchResultAdapter");
                            } else {
                                c1742750vLK = c1742750vLK4;
                            }
                            c1742750vLK.resetLoadMoreState();
                        } else {
                            C1742750vLK c1742750vLK5 = ((EmojiStoreSearchActivity) aLambdaS971S0100000_34.l0).d;
                            if (c1742750vLK5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("searchResultAdapter");
                            } else {
                                c1742750vLK = c1742750vLK5;
                            }
                            c1742750vLK.LLLLLLLLLL();
                        }
                    } else {
                        C1742750vLK c1742750vLK6 = ((EmojiStoreSearchActivity) aLambdaS971S0100000_34.l0).d;
                        if (c1742750vLK6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("searchResultAdapter");
                        } else {
                            c1742750vLK = c1742750vLK6;
                        }
                        c1742750vLK.setShowFooter(false);
                    }
                } else {
                    EmojiStoreSearchActivity emojiStoreSearchActivity2 = (EmojiStoreSearchActivity) aLambdaS971S0100000_34.l0;
                    if (!emojiStoreSearchActivity2.j) {
                        DmtDefaultView dmtDefaultView = new DmtDefaultView(emojiStoreSearchActivity2, null);
                        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(emojiStoreSearchActivity2);
                        builder.LJFF(emojiStoreSearchActivity2.getString(R.string.__res_0x7f112b09));
                        builder.LIZJ(emojiStoreSearchActivity2.getString(R.string.__res_0x7f112b08));
                        dmtDefaultView.setStatus(builder.build());
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(dmtDefaultView, new ATListenerS640S0100000_34(emojiStoreSearchActivity2, 6));
                        DmtStatusView statusView = emojiStoreSearchActivity2.getStatusView();
                        DmtStatusView.Builder builder2 = new DmtStatusView.Builder(emojiStoreSearchActivity2);
                        builder2.setEmptyView(dmtDefaultView);
                        statusView.setBuilder(builder2);
                        emojiStoreSearchActivity2.j = true;
                    }
                    emojiStoreSearchActivity2.getStatusView().reset();
                    emojiStoreSearchActivity2.Z3().setVisibility(8);
                    emojiStoreSearchActivity2.getStatusView().setVisibility(0);
                    emojiStoreSearchActivity2.getStatusView().showEmpty();
                }
            }
        }
        return Unit.INSTANCE;
    }
}
