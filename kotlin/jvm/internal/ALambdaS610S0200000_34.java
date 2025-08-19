package kotlin.jvm.internal;

import X.AbstractC1722650uou;
import X.C1702080uHj;
import X.C1723450uqC;
import X.C1725140usv;
import X.C1725180usz;
import X.C1725200ut1;
import X.C1725270ut8;
import X.C1733690v6i;
import X.C1733990v7C;
import X.C1739620vGH;
import X.C1739790vGY;
import X.C1744610vOK;
import X.C1745020vOz;
import X.C1748790vV4;
import X.C1753230vcE;
import X.C1753320vcN;
import X.C1AYK;
import X.C1AYN;
import X.C20433414qf;
import X.InterfaceC1702290uI4;
import X.InterfaceC1725230ut4;
import X.InterfaceC1733720v6l;
import Y.AComparatorS72S0000000_19;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.view.BigEmoticonHolder;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketChatViewModel;
import com.ss.android.ugc.aweme.im.business.chat.feature.announcement.AnnounceLogicNew;
import com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.threadmsg.ThreadAnchorData;
import com.ss.android.ugc.aweme.im.business.chat.feature.msganchor.threadmsg.ThreadMsgAnchorLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.tickle.manager.TickleRecallHelper;
import com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.PriorityChatStickTopBarModel;
import com.ss.android.ugc.aweme.im.business.chat.foundation.dynamicarea.DynamicAreaUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.group.fansgroup.viewmodel.AnnouncementInfo;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.action.PhotoMessageSenderAction;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.action.VideoMessageSenderAction;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.tagsetting.picker.TagApplicationCellRender;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseredpacketnewstyle.BaseRedPacketNewStyleCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.shareredpacket.ShareRedPacketCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseRedPacketContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RedPacketContent;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.DynamicAreaInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.group.model.TagApplication;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.PriorityQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.functions.Function2;

/* loaded from: classes29.dex */
public class ALambdaS610S0200000_34 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS610S0200000_34(View view, View view2, BaseRedPacketNewStyleCellUI<S> baseRedPacketNewStyleCellUI) {
        super(2);
        this.$t = baseRedPacketNewStyleCellUI;
        this.l0 = view;
        this.l1 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS610S0200000_34(View view, ShareRedPacketCellUI shareRedPacketCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = view;
        this.l1 = shareRedPacketCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS610S0200000_34(Conversation conversation, ThreadMsgAnchorLogic threadMsgAnchorLogic, int i) {
        super(2);
        this.$t = i;
        this.l0 = conversation;
        this.l1 = threadMsgAnchorLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS610S0200000_34(ThreadMsgAnchorLogic threadMsgAnchorLogic, Message message, int i) {
        super(2);
        this.$t = i;
        this.l1 = threadMsgAnchorLogic;
        this.l0 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS610S0200000_34(TickleRecallHelper tickleRecallHelper, Message message, int i) {
        super(2);
        this.$t = i;
        this.l1 = tickleRecallHelper;
        this.l0 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS610S0200000_34(BasicViewHolder basicViewHolder, BasicViewHolder<T> basicViewHolder2, C1702080uHj c1702080uHj) {
        super(2);
        this.$t = c1702080uHj;
        this.l1 = basicViewHolder;
        this.l0 = basicViewHolder2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS610S0200000_34(PhotoMessageSenderAction photoMessageSenderAction, C1744610vOK c1744610vOK, int i) {
        super(2);
        this.$t = i;
        this.l1 = photoMessageSenderAction;
        this.l0 = c1744610vOK;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS610S0200000_34(VideoMessageSenderAction videoMessageSenderAction, C1744610vOK c1744610vOK, int i) {
        super(2);
        this.$t = i;
        this.l1 = videoMessageSenderAction;
        this.l0 = c1744610vOK;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS610S0200000_34(TagApplicationCellRender tagApplicationCellRender, TagApplication tagApplication, int i) {
        super(2);
        this.$t = i;
        this.l1 = tagApplicationCellRender;
        this.l0 = tagApplication;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS610S0200000_34(List list, List<? extends Emoji> list2, C1733690v6i c1733690v6i) {
        super(2);
        this.$t = c1733690v6i;
        this.l0 = list;
        this.l1 = list2;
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS610S0200000_34(DynamicAreaUI dynamicAreaUI, DynamicAreaInfoResponse dynamicAreaInfoResponse, int i) {
        super(2);
        this.$t = i;
        this.l1 = dynamicAreaUI;
        this.l0 = dynamicAreaInfoResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS610S0200000_34(C1725140usv c1725140usv, C1725180usz c1725180usz, int i) {
        super(2);
        this.$t = i;
        this.l1 = c1725140usv;
        this.l0 = c1725180usz;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS610S0200000_34 aLambdaS610S0200000_34, Object obj, Object obj2) {
        BaseEmoji emoji = (BaseEmoji) obj;
        MotionEvent event = (MotionEvent) obj2;
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(event, "event");
        ((C1739620vGH) aLambdaS610S0200000_34.l1).LLLZIL((BigEmoticonHolder) ((RecyclerView.ViewHolder) aLambdaS610S0200000_34.l0), emoji, event);
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS610S0200000_34 aLambdaS610S0200000_34, Object obj, Object obj2) {
        BaseEmoji emoji = (BaseEmoji) obj;
        MotionEvent event = (MotionEvent) obj2;
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(event, "event");
        ((C1739790vGY) aLambdaS610S0200000_34.l1).LLLZIL((BigEmoticonHolder) ((RecyclerView.ViewHolder) aLambdaS610S0200000_34.l0), emoji, event);
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS610S0200000_34 aLambdaS610S0200000_34, Object obj, Object obj2) {
        C1753230vcE pre = (C1753230vcE) obj;
        C1753230vcE next = (C1753230vcE) obj2;
        Intrinsics.checkNotNullParameter(pre, "pre");
        Intrinsics.checkNotNullParameter(next, "next");
        ((ChatStickTopBarLogic) aLambdaS610S0200000_34.l1).checkShouldShow((PriorityQueue) aLambdaS610S0200000_34.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS610S0200000_34 aLambdaS610S0200000_34, Object obj, Object obj2) {
        C1753230vcE pre = (C1753230vcE) obj;
        C1753230vcE next = (C1753230vcE) obj2;
        Intrinsics.checkNotNullParameter(pre, "pre");
        Intrinsics.checkNotNullParameter(next, "next");
        ((ChatStickTopBarLogic) aLambdaS610S0200000_34.l1).checkShouldShow((PriorityQueue) aLambdaS610S0200000_34.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS610S0200000_34 aLambdaS610S0200000_34, Object obj, Object obj2) {
        C1753230vcE pre = (C1753230vcE) obj;
        C1753230vcE next = (C1753230vcE) obj2;
        Intrinsics.checkNotNullParameter(pre, "pre");
        Intrinsics.checkNotNullParameter(next, "next");
        ((ChatStickTopBarLogic) aLambdaS610S0200000_34.l1).checkShouldShow((PriorityQueue) aLambdaS610S0200000_34.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS610S0200000_34 aLambdaS610S0200000_34, Object obj, Object obj2) {
        C1753230vcE pre = (C1753230vcE) obj;
        C1753230vcE next = (C1753230vcE) obj2;
        Intrinsics.checkNotNullParameter(pre, "pre");
        Intrinsics.checkNotNullParameter(next, "next");
        ((ChatStickTopBarLogic) aLambdaS610S0200000_34.l1).checkShouldShow((PriorityQueue) aLambdaS610S0200000_34.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS610S0200000_34 aLambdaS610S0200000_34, Object obj, Object obj2) {
        C1753230vcE pre = (C1753230vcE) obj;
        C1753230vcE next = (C1753230vcE) obj2;
        Intrinsics.checkNotNullParameter(pre, "pre");
        Intrinsics.checkNotNullParameter(next, "next");
        ((ChatStickTopBarLogic) aLambdaS610S0200000_34.l1).checkShouldShow((PriorityQueue) aLambdaS610S0200000_34.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS610S0200000_34 aLambdaS610S0200000_34, Object obj, Object obj2) {
        C1753230vcE pre = (C1753230vcE) obj;
        C1753230vcE next = (C1753230vcE) obj2;
        Intrinsics.checkNotNullParameter(pre, "pre");
        Intrinsics.checkNotNullParameter(next, "next");
        ((ChatStickTopBarLogic) aLambdaS610S0200000_34.l1).checkShouldShow((PriorityQueue) aLambdaS610S0200000_34.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS610S0200000_34 aLambdaS610S0200000_34, Object obj, Object obj2) {
        C1753230vcE pre = (C1753230vcE) obj;
        C1753230vcE next = (C1753230vcE) obj2;
        Intrinsics.checkNotNullParameter(pre, "pre");
        Intrinsics.checkNotNullParameter(next, "next");
        ((ChatStickTopBarLogic) aLambdaS610S0200000_34.l1).checkShouldShow((PriorityQueue) aLambdaS610S0200000_34.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS610S0200000_34 aLambdaS610S0200000_34, Object obj, Object obj2) {
        AbstractC1722650uou abstractC1722650uou = (AbstractC1722650uou) obj;
        ((Boolean) obj2).booleanValue();
        DynamicAreaUI dynamicAreaUI = (DynamicAreaUI) aLambdaS610S0200000_34.l1;
        dynamicAreaUI.currentDynamicAreaView = abstractC1722650uou;
        if (abstractC1722650uou != null) {
            abstractC1722650uou.LIZ(dynamicAreaUI, (DynamicAreaInfoResponse) aLambdaS610S0200000_34.l0);
            abstractC1722650uou.LIZLLL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS610S0200000_34 aLambdaS610S0200000_34, Object obj, Object obj2) {
        BaseContent ct = (BaseContent) obj;
        String inlineStr = (String) obj2;
        Intrinsics.checkNotNullParameter(ct, "ct");
        Intrinsics.checkNotNullParameter(inlineStr, "inlineStr");
        ((PhotoMessageSenderAction) aLambdaS610S0200000_34.l1).LIZJ((C1744610vOK) aLambdaS610S0200000_34.l0, ct, inlineStr, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS610S0200000_34 aLambdaS610S0200000_34, Object obj, Object obj2) {
        BaseContent ct = (BaseContent) obj;
        String inlineStr = (String) obj2;
        Intrinsics.checkNotNullParameter(ct, "ct");
        Intrinsics.checkNotNullParameter(inlineStr, "inlineStr");
        ((VideoMessageSenderAction) aLambdaS610S0200000_34.l1).LIZJ((C1744610vOK) aLambdaS610S0200000_34.l0, ct, inlineStr, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS610S0200000_34 aLambdaS610S0200000_34, Object obj, Object obj2) {
        if (((Boolean) obj).booleanValue()) {
            ((C1725140usv) aLambdaS610S0200000_34.l1).LIZLLL((C1725180usz) aLambdaS610S0200000_34.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS610S0200000_34 aLambdaS610S0200000_34, Object obj, Object obj2) {
        if (((Boolean) obj).booleanValue()) {
            ((C1725140usv) aLambdaS610S0200000_34.l1).LIZLLL((C1725270ut8) aLambdaS610S0200000_34.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS610S0200000_34 aLambdaS610S0200000_34, Object obj, Object obj2) {
        if (((Boolean) obj).booleanValue()) {
            ((C1725140usv) aLambdaS610S0200000_34.l1).LIZLLL((InterfaceC1725230ut4) aLambdaS610S0200000_34.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS610S0200000_34 aLambdaS610S0200000_34, Object obj, Object obj2) {
        if (((Boolean) obj).booleanValue()) {
            ((C1725140usv) aLambdaS610S0200000_34.l1).LIZJ.postValue((InterfaceC1725230ut4) aLambdaS610S0200000_34.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS610S0200000_34 aLambdaS610S0200000_34, Object obj, Object obj2) {
        if (((Boolean) obj).booleanValue()) {
            ((C1725140usv) aLambdaS610S0200000_34.l1).LIZJ.postValue((InterfaceC1725230ut4) aLambdaS610S0200000_34.l0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS610S0200000_34(C1725140usv c1725140usv, C1725270ut8 c1725270ut8, int i) {
        super(2);
        this.$t = i;
        this.l1 = c1725140usv;
        this.l0 = c1725270ut8;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS610S0200000_34 aLambdaS610S0200000_34, Object obj, Object obj2) {
        if (((Boolean) obj).booleanValue()) {
            IMLog2.LJIIJ(IMModuleTag.MESSAGE_ANCHOR, "jumpToSpecifiedMsg success", null);
            ((ThreadMsgAnchorLogic) aLambdaS610S0200000_34.l1).onJumpSpecifiedMsgFinished((Message) aLambdaS610S0200000_34.l0, true);
        } else {
            IMLog2.LJIIJ(IMModuleTag.MESSAGE_ANCHOR, "jumpToSpecifiedMsg failed", null);
            ((ThreadMsgAnchorLogic) aLambdaS610S0200000_34.l1).onJumpSpecifiedMsgFinished((Message) aLambdaS610S0200000_34.l0, false);
        }
        ((ThreadMsgAnchorLogic) aLambdaS610S0200000_34.l1).isLoadingMsg = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS610S0200000_34 aLambdaS610S0200000_34, Object obj, Object obj2) {
        if (((Boolean) obj).booleanValue()) {
            IMLog2.LJIIJ(IMModuleTag.MESSAGE_ANCHOR, "jumpToSpecifiedMsg success", null);
            ((ThreadMsgAnchorLogic) aLambdaS610S0200000_34.l1).onJumpSpecifiedMsgFinished((Message) aLambdaS610S0200000_34.l0, true);
        } else {
            IMLog2.LJIIJ(IMModuleTag.MESSAGE_ANCHOR, "jumpToSpecifiedMsg failed", null);
            ((ThreadMsgAnchorLogic) aLambdaS610S0200000_34.l1).onJumpSpecifiedMsgFinished((Message) aLambdaS610S0200000_34.l0, false);
        }
        ((ThreadMsgAnchorLogic) aLambdaS610S0200000_34.l1).isLoadingMsg = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS610S0200000_34 aLambdaS610S0200000_34, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((C1753320vcN) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((C1753320vcN) obj2, "<unused var>");
        ((AnnounceLogicNew) aLambdaS610S0200000_34.l1).performShow((AnnouncementInfo) aLambdaS610S0200000_34.l0);
        ((AnnounceLogicNew) aLambdaS610S0200000_34.l1).getAggregationBarApi().onChildUpdated(((AnnounceLogicNew) aLambdaS610S0200000_34.l1).getAggregationSubType(), 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS610S0200000_34 aLambdaS610S0200000_34, Object obj, Object obj2) {
        C1702080uHj c1702080uHj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        if (Intrinsics.areEqual(((BasicViewHolder) aLambdaS610S0200000_34.l1).Z2(), (Message) obj) && (c1702080uHj = (C1702080uHj) aLambdaS610S0200000_34.l0) != null) {
            c1702080uHj.LJ = zBooleanValue;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS610S0200000_34 aLambdaS610S0200000_34, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        String str = ((TagApplicationCellRender) aLambdaS610S0200000_34.l1).LIZLLL;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TagApplicationCellRender tagApplicationCellRender = (TagApplicationCellRender) aLambdaS610S0200000_34.l1;
        linkedHashMap.putAll(tagApplicationCellRender.LJIILL((TagApplication) aLambdaS610S0200000_34.l0, tagApplicationCellRender.LJIILLIIL(), false));
        linkedHashMap.put("action_type", "cancel_add");
        C1748790vV4.LIZ(str, linkedHashMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS610S0200000_34 aLambdaS610S0200000_34, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        String str = ((TagApplicationCellRender) aLambdaS610S0200000_34.l1).LIZLLL;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TagApplicationCellRender tagApplicationCellRender = (TagApplicationCellRender) aLambdaS610S0200000_34.l1;
        linkedHashMap.putAll(tagApplicationCellRender.LJIILL((TagApplication) aLambdaS610S0200000_34.l0, tagApplicationCellRender.LJIILLIIL(), false));
        linkedHashMap.put("action_type", "cancel_delete");
        C1748790vV4.LIZ(str, linkedHashMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS610S0200000_34 aLambdaS610S0200000_34, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        ((C1725140usv) aLambdaS610S0200000_34.l1).LJ.clear();
        int i = 4;
        ((C1725140usv) aLambdaS610S0200000_34.l1).LIZJ.postValue(new C1725200ut1(i, ((C1725200ut1) ((InterfaceC1725230ut4) aLambdaS610S0200000_34.l0)).LIZIZ, (String) obj2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS610S0200000_34 aLambdaS610S0200000_34, Object obj, Object obj2) {
        if (((Boolean) obj).booleanValue()) {
            ((C1725140usv) aLambdaS610S0200000_34.l1).LJ.clear();
            ((C1725140usv) aLambdaS610S0200000_34.l1).LIZJ.postValue((InterfaceC1725230ut4) aLambdaS610S0200000_34.l0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS610S0200000_34(AnnounceLogicNew announceLogicNew, AnnouncementInfo announcementInfo, int i) {
        super(2);
        this.$t = i;
        this.l1 = announceLogicNew;
        this.l0 = announcementInfo;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS610S0200000_34 aLambdaS610S0200000_34, Object obj, Object obj2) {
        Message message = (Message) obj2;
        if (((Boolean) obj).booleanValue()) {
            long rootMessageId = ((Conversation) aLambdaS610S0200000_34.l0).getRootMessageId();
            Conversation conversation = (Conversation) aLambdaS610S0200000_34.l0;
            ThreadAnchorData threadAnchorData = new ThreadAnchorData(rootMessageId, message, conversation, Long.valueOf(conversation.getUnreadDemoteTime()), Integer.valueOf(((Conversation) aLambdaS610S0200000_34.l0).getThreadImportantUnreadBadgeCount()));
            ((ThreadMsgAnchorLogic) aLambdaS610S0200000_34.l1).anchorDataList.add(0, threadAnchorData);
            CopyOnWriteArrayList<ThreadAnchorData> copyOnWriteArrayList = ((ThreadMsgAnchorLogic) aLambdaS610S0200000_34.l1).anchorDataList;
            if (copyOnWriteArrayList.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(copyOnWriteArrayList, new AComparatorS72S0000000_19(39));
            }
            ThreadMsgAnchorLogic threadMsgAnchorLogic = (ThreadMsgAnchorLogic) aLambdaS610S0200000_34.l1;
            MapModeKtxKt.runOnUiThread(threadMsgAnchorLogic, 0L, new ALambdaS559S0200000_34(threadAnchorData, threadMsgAnchorLogic, 26));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS610S0200000_34 aLambdaS610S0200000_34, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        TickleRecallHelper tickleRecallHelper = (TickleRecallHelper) aLambdaS610S0200000_34.l1;
        Message message = (Message) aLambdaS610S0200000_34.l0;
        tickleRecallHelper.getClass();
        if (!TickleRecallHelper.LIZ(message)) {
            C1745020vOz.LJII(ApplicationUtil.INSTANCE.getApplication(), R.string.__res_0x7f114bc5, 0, 12);
            dialog.dismiss();
        } else {
            TickleRecallHelper tickleRecallHelper2 = (TickleRecallHelper) aLambdaS610S0200000_34.l1;
            Message message2 = (Message) aLambdaS610S0200000_34.l0;
            tickleRecallHelper2.getClass();
            TickleRecallHelper.LIZIZ(message2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS610S0200000_34 aLambdaS610S0200000_34, Object obj, Object obj2) {
        View view = (View) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(view, "view");
        if (iIntValue >= 0 && iIntValue < ((List) aLambdaS610S0200000_34.l0).size()) {
            String displayName = ((Emoji) ((List) aLambdaS610S0200000_34.l0).get(iIntValue)).getDisplayName();
            if (displayName == null) {
                displayName = "";
            }
            InterfaceC1733720v6l interfaceC1733720v6l = ((C1733690v6i) aLambdaS610S0200000_34.l1).LJ;
            if (interfaceC1733720v6l != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(displayName);
                sb.append(displayName);
                sb.append(displayName);
                interfaceC1733720v6l.onSendStaticEmoji(StringBuilderCache.release(sb));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS610S0200000_34(C1739790vGY c1739790vGY, RecyclerView.ViewHolder viewHolder, int i) {
        super(2);
        this.$t = i;
        this.l1 = c1739790vGY;
        this.l0 = viewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS610S0200000_34(C1739620vGH c1739620vGH, RecyclerView.ViewHolder viewHolder, int i) {
        super(2);
        this.$t = i;
        this.l1 = c1739620vGH;
        this.l0 = viewHolder;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS610S0200000_34 aLambdaS610S0200000_34, Object obj, Object obj2) {
        boolean z;
        FragmentActivity fragmentActivity;
        String conversationId;
        String groupType;
        View it = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        View itemView = (View) aLambdaS610S0200000_34.l0;
        if (itemView == null) {
            itemView = ((ShareRedPacketCellUI) aLambdaS610S0200000_34.l1).getItemView();
        }
        if (!NoDoubleClickUtils.isDoubleClick(itemView)) {
            InterfaceC1702290uI4 messageHandle = ((ShareRedPacketCellUI) aLambdaS610S0200000_34.l1).getMessageHandle();
            if (messageHandle != null && !messageHandle.LIZJ()) {
                z = true;
            } else {
                z = false;
            }
            GroupSessionInfo groupSessionInfo = null;
            Integer numValueOf = null;
            Integer numValueOf2 = null;
            if (z) {
                IMLog.e("ShareRedPacketViewHolder", "open redPacket double click or view invalid: false");
                ShareRedPacketCellUI shareRedPacketCellUI = (ShareRedPacketCellUI) aLambdaS610S0200000_34.l1;
                RedPacketContent redPacketContent = shareRedPacketCellUI.content;
                if (!(redPacketContent instanceof BaseRedPacketContent)) {
                    redPacketContent = null;
                }
                Message currentMessage = shareRedPacketCellUI.getCurrentMessage();
                if (redPacketContent != null) {
                    numValueOf = Integer.valueOf(redPacketContent.getRedPacketType());
                }
                C1AYN.LJIIL(currentMessage, numValueOf, "open redPacket double click or view invalid");
            } else {
                Context context = itemView.getContext();
                if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                    RedPacketChatViewModel redPacketChatViewModelLIZ = C1733990v7C.LIZ(fragmentActivity);
                    if (redPacketChatViewModelLIZ != null && redPacketChatViewModelLIZ.isLoading()) {
                        IMLog.e("ShareRedPacketViewHolder", "open redPacket loading now");
                        ShareRedPacketCellUI shareRedPacketCellUI2 = (ShareRedPacketCellUI) aLambdaS610S0200000_34.l1;
                        RedPacketContent redPacketContent2 = shareRedPacketCellUI2.content;
                        if (!(redPacketContent2 instanceof BaseRedPacketContent)) {
                            redPacketContent2 = null;
                        }
                        Message currentMessage2 = shareRedPacketCellUI2.getCurrentMessage();
                        if (redPacketContent2 != null) {
                            numValueOf2 = Integer.valueOf(redPacketContent2.getRedPacketType());
                        }
                        C1AYN.LJIIL(currentMessage2, numValueOf2, "open redPacket loading now");
                    } else {
                        Message currentMessage3 = ((ShareRedPacketCellUI) aLambdaS610S0200000_34.l1).getCurrentMessage();
                        ShareRedPacketCellUI shareRedPacketCellUI3 = (ShareRedPacketCellUI) aLambdaS610S0200000_34.l1;
                        RedPacketContent redPacketContent3 = shareRedPacketCellUI3.content;
                        if ((redPacketContent3 instanceof BaseRedPacketContent) && redPacketContent3 != null) {
                            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                            SessionInfo mSessionInfo = shareRedPacketCellUI3.getMSessionInfo();
                            if (mSessionInfo != null) {
                                conversationId = mSessionInfo.getConversationId();
                            } else {
                                conversationId = null;
                            }
                            c20433414qfLIZ.LJII(conversationId);
                            SessionInfo mSessionInfo2 = shareRedPacketCellUI3.getMSessionInfo();
                            if (mSessionInfo2 instanceof GroupSessionInfo) {
                                groupSessionInfo = (GroupSessionInfo) mSessionInfo2;
                            }
                            String str = "";
                            if (groupSessionInfo == null || (groupType = groupSessionInfo.getGroupType()) == null) {
                                groupType = "";
                            }
                            C1AYN.LJIILL(currentMessage3, redPacketContent3, true, groupType);
                            String orderNo = redPacketContent3.getOrderNo();
                            if (TextUtils.isEmpty(orderNo)) {
                                IMLog.e("ShareRedPacketViewHolder", "open redPacket orderNumber invalid");
                                C1AYN.LJIIL(shareRedPacketCellUI3.getCurrentMessage(), Integer.valueOf(redPacketContent3.getRedPacketType()), "orderNumber invalid");
                            } else {
                                if (orderNo != null) {
                                    str = orderNo;
                                }
                                C1AYK.LJ(fragmentActivity, currentMessage3, str, new ALambdaS918S0100000_34(shareRedPacketCellUI3, 798), new ALambdaS507S0200000_34(shareRedPacketCellUI3, redPacketContent3, 104));
                            }
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS610S0200000_34(C1725140usv c1725140usv, InterfaceC1725230ut4 interfaceC1725230ut4, int i) {
        super(2);
        this.$t = i;
        this.l1 = c1725140usv;
        this.l0 = interfaceC1725230ut4;
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x01ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$27(kotlin.jvm.internal.ALambdaS610S0200000_34 r9, java.lang.Object r10, java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 580
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS610S0200000_34.invoke$27(kotlin.jvm.internal.ALambdaS610S0200000_34, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS610S0200000_34(ChatStickTopBarLogic chatStickTopBarLogic, ChatStickTopBarLogic chatStickTopBarLogic2, PriorityQueue<PriorityChatStickTopBarModel> priorityQueue) {
        super(2);
        this.$t = priorityQueue;
        this.l1 = chatStickTopBarLogic;
        this.l0 = chatStickTopBarLogic2;
    }
}
