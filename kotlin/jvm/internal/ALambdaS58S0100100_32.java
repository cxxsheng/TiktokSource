package kotlin.jvm.internal;

import X.AbstractC1443570nYm;
import X.AbstractC1604340rk5;
import X.AbstractC1607270roo;
import X.C07YC;
import X.C0C4M;
import X.C1443580nYn;
import X.C1486800ogV;
import X.C1576730r1Y;
import X.C1577000r1z;
import X.C1578730r4m;
import X.C1578830r4w;
import X.C1578840r4x;
import X.C1578850r4y;
import X.C1578880r51;
import X.C1578890r52;
import X.C1578900r53;
import X.C1579400r5r;
import X.C1579700r6L;
import X.C1579790r6U;
import X.C1579830r6Y;
import X.C1591370rPA;
import X.C1591690rPg;
import X.C1591740rPl;
import X.C15979067i;
import X.C1600910reY;
import X.C1601800rfz;
import X.C1605150rlO;
import X.C1605160rlP;
import X.C1605270rla;
import X.C1607250rom;
import X.C1607260ron;
import X.C1611560rvj;
import X.C1621630sBy;
import X.C1624890sHE;
import X.C1626770sKG;
import X.C1636640saB;
import X.C1638160scd;
import X.C21223317um;
import X.C21233017wL;
import X.C21248617yr;
import X.C2582009xP;
import X.C2582309xS;
import X.C2582509xU;
import X.C2598009zz;
import X.C266750AQs;
import X.C637200OsF;
import X.C941030aUE;
import X.C944890aaS;
import X.InterfaceC1486810ogW;
import X.InterfaceC1578860r4z;
import X.InterfaceC1579000r5D;
import X.InterfaceC1579180r5V;
import X.InterfaceC1591810rPs;
import X.InterfaceC1592060rQH;
import X.InterfaceC15980067j;
import X.InterfaceC1641580si9;
import X.InterfaceC1642330sjM;
import X.InterfaceC1702406ep;
import X.InterfaceC21118017dn;
import X.InterfaceC21118217dp;
import Y.AConsumerS119S0100000_32;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.SystemClock;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.message.IItemShareMessage;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.message.IVideoShareMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.fifa.core.IChannelLinkService;
import com.bytedance.android.live.liveinteract.revenue.paid.profilecard.PaidProfileCardControlWidget;
import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.android.live.profit.format.voicechat.trace.VoiceChatTraceStep;
import com.bytedance.android.live.room.api.messagewindow.builder.card.CardMountingsBuilder;
import com.bytedance.android.live.room.api.messagewindow.identity.CardTypeAndPriority;
import com.bytedance.android.live.room.incentiveinfo.datamonitor.AnchorTrafficSupportDataChangeMonitor;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ceremony.view.CeremonyPrizeNoticeWidget;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftMarketingInfo;
import com.bytedance.android.livesdk.gift.model.IGiftSceneConfig;
import com.bytedance.android.livesdk.gift.model.IGiftTopic;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftDialogStateDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftListSortDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftTopicDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.business.toolbar.ToolbarGiftBehavior;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.RoomChatChannelCreator;
import com.bytedance.android.livesdk.interactivity.api.comment.data.VideoCommentShareResponse;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityTraceMonitor;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRoomStatValueNode;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPageChangeSource;
import com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannel;
import com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannelManager;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChannelLinkerSeatListView;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChannelMemberManagerDialog;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChatChannelMemberSettingDialog;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChatChannelOwnerSettingDialog;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.invite.ChannelEmptyWidget;
import com.bytedance.android.livesdk.interactivity.comment.input.VideoCommentPreviewFragment;
import com.bytedance.android.livesdk.interactivity.comment.input.VideoCommentSearchFragment;
import com.bytedance.android.livesdk.interactivity.comment.share.InteractivityShareAppLogger;
import com.bytedance.android.livesdk.interactivity.interactive.LiveInteractiveAnnieXHelper;
import com.bytedance.android.livesdk.interactivity.interactive.LiveInteractiveHelper;
import com.bytedance.android.livesdk.interactivity.publicscreen.panel.ChatLikeLinkedHashMap;
import com.bytedance.android.livesdk.interactivity.publicscreen.panel.item.LikeItem;
import com.bytedance.android.livesdk.interactivity.publicscreen.panel.model.ChatOptionResponse;
import com.bytedance.android.livesdk.interactivity.zdanmaku.simplewidget.PortraitSimpleZDanmakuPresenter;
import com.bytedance.android.livesdk.interactivity.zdanmaku.simplewidget.PortraitSimpleZDanmakuWidget;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.android.livesdk.utils.AnAnimator;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.live.zdanmaku.DanmakuController;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public class ALambdaS58S0100100_32 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS58S0100100_32) kotlin.jvm.internal.ALambdaS58S0100100_32.j1 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS58S0100100_32) kotlin.jvm.internal.ALambdaS58S0100100_32.l0 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS58S0100100_32, kotlin.jvm.internal.Lambda] */
    public ALambdaS58S0100100_32(long j, long j2, C941030aUE<C1578880r51> c941030aUE) {
        long j3;
        Object obj;
        lambda.$t = c941030aUE;
        lambda.j1 = j3;
        lambda.l0 = obj;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0100100_32(long j, InterfaceC1592060rQH interfaceC1592060rQH, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = interfaceC1592060rQH;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0100100_32(long j, PaidProfileCardControlWidget paidProfileCardControlWidget, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = paidProfileCardControlWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0100100_32(long j, ChatChannelManager chatChannelManager, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = chatChannelManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0100100_32(long j, ChannelLinkerSeatListView channelLinkerSeatListView, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = channelLinkerSeatListView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0100100_32(long j, ChannelMemberManagerDialog channelMemberManagerDialog, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = channelMemberManagerDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0100100_32(long j, ChatChannelMemberSettingDialog chatChannelMemberSettingDialog, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = chatChannelMemberSettingDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0100100_32(long j, ChatChannelOwnerSettingDialog chatChannelOwnerSettingDialog, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = chatChannelOwnerSettingDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0100100_32(long j, VideoCommentPreviewFragment videoCommentPreviewFragment, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = videoCommentPreviewFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0100100_32(long j, Throwable th, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0100100_32(C2582309xS c2582309xS, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = c2582309xS;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0100100_32(C1611560rvj c1611560rvj, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1611560rvj;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0100100_32(PaidProfileCardControlWidget paidProfileCardControlWidget, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = paidProfileCardControlWidget;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0100100_32(AnchorTrafficSupportDataChangeMonitor anchorTrafficSupportDataChangeMonitor, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = anchorTrafficSupportDataChangeMonitor;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0100100_32(CeremonyPrizeNoticeWidget ceremonyPrizeNoticeWidget, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = ceremonyPrizeNoticeWidget;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0100100_32(IGift iGift, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = iGift;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0100100_32(GiftDialogStateDataStore giftDialogStateDataStore, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = giftDialogStateDataStore;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0100100_32(GiftTopicDataStore giftTopicDataStore, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = giftTopicDataStore;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0100100_32(ToolbarGiftBehavior toolbarGiftBehavior, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = toolbarGiftBehavior;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0100100_32(RoomChatChannelCreator roomChatChannelCreator, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = roomChatChannelCreator;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0100100_32(ChannelEmptyWidget channelEmptyWidget, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = channelEmptyWidget;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0100100_32(LiveInteractiveAnnieXHelper liveInteractiveAnnieXHelper, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = liveInteractiveAnnieXHelper;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0100100_32(LikeItem likeItem, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = likeItem;
        this.j1 = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS58S0100100_32 aLambdaS58S0100100_32, Object obj) {
        InterfaceC1578860r4z it = (InterfaceC1578860r4z) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.L1(aLambdaS58S0100100_32.j1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS58S0100100_32 aLambdaS58S0100100_32, Object obj) {
        InterfaceC1579000r5D interfaceC1579000r5DLIZIZ = ((RoomChatChannelCreator) aLambdaS58S0100100_32.l0).LIZIZ();
        if (interfaceC1579000r5DLIZIZ != null) {
            interfaceC1579000r5DLIZIZ.EY0(aLambdaS58S0100100_32.j1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS58S0100100_32 aLambdaS58S0100100_32, Object obj) {
        InterfaceC1578860r4z it = (InterfaceC1578860r4z) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long j = aLambdaS58S0100100_32.j1;
        T data = ((C941030aUE) aLambdaS58S0100100_32.l0).data;
        Intrinsics.checkNotNullExpressionValue(data, "data");
        it.F1(j, (C1578880r51) data);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS58S0100100_32 aLambdaS58S0100100_32, Object obj) {
        InterfaceC1578860r4z it = (InterfaceC1578860r4z) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.Bb(aLambdaS58S0100100_32.j1, (Throwable) aLambdaS58S0100100_32.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS58S0100100_32 aLambdaS58S0100100_32, Object obj) {
        InterfaceC1578860r4z it = (InterfaceC1578860r4z) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long j = aLambdaS58S0100100_32.j1;
        T data = ((C941030aUE) aLambdaS58S0100100_32.l0).data;
        Intrinsics.checkNotNullExpressionValue(data, "data");
        it.Ab(j, (C1578890r52) data);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS58S0100100_32 aLambdaS58S0100100_32, Object obj) {
        InterfaceC1578860r4z it = (InterfaceC1578860r4z) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long j = aLambdaS58S0100100_32.j1;
        T data = ((C941030aUE) aLambdaS58S0100100_32.l0).data;
        Intrinsics.checkNotNullExpressionValue(data, "data");
        it.Ab(j, (C1578890r52) data);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS58S0100100_32 aLambdaS58S0100100_32, Object obj) {
        C1611560rvj c1611560rvj = (C1611560rvj) aLambdaS58S0100100_32.l0;
        long j = aLambdaS58S0100100_32.j1;
        c1611560rvj.LJ = false;
        c1611560rvj.LIZJ = System.currentTimeMillis();
        c1611560rvj.LIZLLL = j;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS58S0100100_32 aLambdaS58S0100100_32, Object obj) {
        ((GiftExtraRepo) aLambdaS58S0100100_32.l0).LJJ(CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(aLambdaS58S0100100_32.j1)), "updateExtraIfNeeded", null, AFLambdaS330S0000000_32.get$arr$(139));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS58S0100100_32 aLambdaS58S0100100_32, Object obj) {
        CardMountingsBuilder assemble = (CardMountingsBuilder) obj;
        Intrinsics.checkNotNullParameter(assemble, "$this$assemble");
        DataCenter dataCenter = ((PaidProfileCardControlWidget) aLambdaS58S0100100_32.l0).dataCenter;
        CardTypeAndPriority cardTypeAndPriority = CardTypeAndPriority.PaidProfile;
        CardMountingsBuilder.LIZ(assemble, dataCenter, cardTypeAndPriority.getType(), cardTypeAndPriority.getPriority(), null, 24);
        assemble.LJI = new ALambdaS58S0100100_32(aLambdaS58S0100100_32.j1, (PaidProfileCardControlWidget) aLambdaS58S0100100_32.l0, 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS58S0100100_32 aLambdaS58S0100100_32, Object obj) {
        IChannelLinkService iChannelLinkService;
        AbstractC1443570nYm abstractC1443570nYm = (AbstractC1443570nYm) obj;
        Intrinsics.checkNotNull(abstractC1443570nYm);
        Object objLIZIZ = C1579790r6U.LIZIZ(abstractC1443570nYm);
        if ((objLIZIZ instanceof IChannelLinkService) && (iChannelLinkService = (IChannelLinkService) objLIZIZ) != null && iChannelLinkService.LJII() == aLambdaS58S0100100_32.j1) {
            ((ChannelLinkerSeatListView) aLambdaS58S0100100_32.l0).D1(iChannelLinkService);
        } else {
            ChannelLinkerSeatListView channelLinkerSeatListView = (ChannelLinkerSeatListView) aLambdaS58S0100100_32.l0;
            channelLinkerSeatListView.x = null;
            channelLinkerSeatListView.D.clear();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS58S0100100_32 aLambdaS58S0100100_32, Object obj) {
        IChannelLinkService iChannelLinkService;
        AbstractC1443570nYm abstractC1443570nYm = (AbstractC1443570nYm) obj;
        Intrinsics.checkNotNull(abstractC1443570nYm);
        Object objLIZIZ = C1579790r6U.LIZIZ(abstractC1443570nYm);
        if ((objLIZIZ instanceof IChannelLinkService) && (iChannelLinkService = (IChannelLinkService) objLIZIZ) != null && iChannelLinkService.LJII() == aLambdaS58S0100100_32.j1) {
            ((ChannelMemberManagerDialog) aLambdaS58S0100100_32.l0).bindLinkService(iChannelLinkService);
        } else {
            ((ChannelMemberManagerDialog) aLambdaS58S0100100_32.l0).unBindLinkService();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS58S0100100_32 aLambdaS58S0100100_32, Object obj) {
        IChannelLinkService iChannelLinkService;
        AbstractC1443570nYm abstractC1443570nYm = (AbstractC1443570nYm) obj;
        Intrinsics.checkNotNull(abstractC1443570nYm);
        Object objLIZIZ = C1579790r6U.LIZIZ(abstractC1443570nYm);
        if ((objLIZIZ instanceof IChannelLinkService) && (iChannelLinkService = (IChannelLinkService) objLIZIZ) != null && iChannelLinkService.LJII() == aLambdaS58S0100100_32.j1) {
            ((ChatChannelMemberSettingDialog) aLambdaS58S0100100_32.l0).bindLinkService(iChannelLinkService);
        } else {
            ((ChatChannelMemberSettingDialog) aLambdaS58S0100100_32.l0).unBindLinkService();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS58S0100100_32 aLambdaS58S0100100_32, Object obj) {
        IChannelLinkService iChannelLinkService;
        AbstractC1443570nYm abstractC1443570nYm = (AbstractC1443570nYm) obj;
        Intrinsics.checkNotNull(abstractC1443570nYm);
        Object objLIZIZ = C1579790r6U.LIZIZ(abstractC1443570nYm);
        if ((objLIZIZ instanceof IChannelLinkService) && (iChannelLinkService = (IChannelLinkService) objLIZIZ) != null && iChannelLinkService.LJII() == aLambdaS58S0100100_32.j1) {
            ((ChatChannelOwnerSettingDialog) aLambdaS58S0100100_32.l0).bindLinkService(iChannelLinkService);
        } else {
            ((ChatChannelOwnerSettingDialog) aLambdaS58S0100100_32.l0).unBindLinkService();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS58S0100100_32 aLambdaS58S0100100_32, Object obj) {
        ChannelEmptyWidget channelEmptyWidget = (ChannelEmptyWidget) aLambdaS58S0100100_32.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load recommend contacts success. num=");
        sb.append(((List) obj).size());
        sb.append(" cost=");
        sb.append(System.currentTimeMillis() - aLambdaS58S0100100_32.j1);
        channelEmptyWidget.Ig(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS58S0100100_32 aLambdaS58S0100100_32, Object obj) {
        ((VideoCommentSearchFragment) aLambdaS58S0100100_32.l0).mCurrentSendVideoId.remove(Long.valueOf(aLambdaS58S0100100_32.j1));
        ExceptionUtils.handleException(((VideoCommentSearchFragment) aLambdaS58S0100100_32.l0).getContext(), (Throwable) obj);
        C0C4M c0c4m = ((VideoCommentSearchFragment) aLambdaS58S0100100_32.l0).callback;
        if (c0c4m != null) {
            c0c4m.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS58S0100100_32 aLambdaS58S0100100_32, Object obj) {
        AnchorTrafficSupportDataChangeMonitor anchorTrafficSupportDataChangeMonitor = (AnchorTrafficSupportDataChangeMonitor) aLambdaS58S0100100_32.l0;
        C1605160rlP c1605160rlP = anchorTrafficSupportDataChangeMonitor.i.get(Long.valueOf(aLambdaS58S0100100_32.j1));
        if (c1605160rlP == null) {
            c1605160rlP = ((AnchorTrafficSupportDataChangeMonitor) aLambdaS58S0100100_32.l0).h;
        }
        anchorTrafficSupportDataChangeMonitor.LJFF(C1605150rlO.LIZIZ(c1605160rlP));
        ((AnchorTrafficSupportDataChangeMonitor) aLambdaS58S0100100_32.l0).f6159m.put(Long.valueOf(aLambdaS58S0100100_32.j1), Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS58S0100100_32 aLambdaS58S0100100_32, Object obj) {
        C1605160rlP c1605160rlP = ((C1605270rla) aLambdaS58S0100100_32.l0).l.get(Long.valueOf(aLambdaS58S0100100_32.j1));
        if (c1605160rlP != null) {
            ((C1605270rla) aLambdaS58S0100100_32.l0).LJFF(C1605150rlO.LIZIZ(c1605160rlP));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS58S0100100_32 aLambdaS58S0100100_32, Object obj) {
        C1624890sHE lifecycle = (C1624890sHE) obj;
        Intrinsics.checkNotNullParameter(lifecycle, "$this$lifecycle");
        if (C07YC.LIZJ()) {
            lifecycle.LIZIZ = new ALambdaS83S0100100_32(lifecycle, aLambdaS58S0100100_32.j1, 0);
            lifecycle.LJ = new ALambdaS837S0100000_6((PaidProfileCardControlWidget) aLambdaS58S0100100_32.l0, 115);
            lifecycle.LIZJ = new ALambdaS837S0100000_6((PaidProfileCardControlWidget) aLambdaS58S0100100_32.l0, 116);
            lifecycle.LIZLLL = new ALambdaS837S0100000_6((PaidProfileCardControlWidget) aLambdaS58S0100100_32.l0, 117);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS58S0100100_32 aLambdaS58S0100100_32, Object obj) {
        Object next;
        InterfaceC21118017dn mutateExternal = (InterfaceC21118017dn) obj;
        Intrinsics.checkNotNullParameter(mutateExternal, "$this$mutateExternal");
        long jLongValue = ((GiftTopicDataStore) aLambdaS58S0100100_32.l0).LJIJ().getFirst().longValue();
        InterfaceC21118217dp<GiftTopicDataStore, Pair<Long, IGiftTopic>> interfaceC21118217dpLJIILIIL = ((GiftTopicDataStore) aLambdaS58S0100100_32.l0).LJIILIIL();
        Long lValueOf = Long.valueOf(jLongValue);
        List<IGiftTopic> listLIZ = ((GiftTopicDataStore) aLambdaS58S0100100_32.l0).e.LIZ(jLongValue);
        long j = aLambdaS58S0100100_32.j1;
        Iterator<T> it = listLIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((IGiftTopic) next).getId() == j) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        mutateExternal.LIZ(interfaceC21118217dpLJIILIIL, new Pair(lValueOf, next));
        ((GiftTopicDataStore) aLambdaS58S0100100_32.l0).r.onNext(Long.valueOf(aLambdaS58S0100100_32.j1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS58S0100100_32 aLambdaS58S0100100_32, Object obj) {
        AbstractC1607270roo abstractC1607270roo = (AbstractC1607270roo) obj;
        long j = aLambdaS58S0100100_32.j1;
        InterfaceC1592060rQH interfaceC1592060rQH = (InterfaceC1592060rQH) aLambdaS58S0100100_32.l0;
        if (abstractC1607270roo instanceof C1607250rom) {
            C1591690rPg c1591690rPg = (C1591690rPg) ((C1607250rom) abstractC1607270roo).LIZIZ;
            C1591370rPA.LIZLLL(PSRoomStatValueNode.HistoryMessageFetchCostTime, System.currentTimeMillis() - j);
            interfaceC1592060rQH.LIZ(new C1591740rPl(c1591690rPg, null));
        } else if (abstractC1607270roo instanceof C1607260ron) {
            String message = ((C1607260ron) abstractC1607270roo).LIZIZ.getMessage();
            if (message == null) {
                message = "Unknown";
            }
            interfaceC1592060rQH.LIZ(new C1591740rPl(null, message));
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS58S0100100_32 aLambdaS58S0100100_32, Object obj) {
        Throwable th = (Throwable) obj;
        String reason = C1578840r4x.LIZ(th);
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create failed, reason is ");
        sb.append(reason);
        C1578850r4y.LIZIZ(StringBuilderCache.release(sb));
        Boolean bool = C1578830r4w.LIZ;
        long j = aLambdaS58S0100100_32.j1;
        int iLJFF = C1578830r4w.LJFF(th);
        String strLJI = C1578830r4w.LJI(th);
        long jLIZLLL = C1578830r4w.LIZLLL(Long.valueOf(j));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(MiPushCommandMessage.KEY_REASON, C1578830r4w.LJ(th));
        C944890aaS c944890aaS = new C944890aaS(iLJFF, strLJI, jLIZLLL, linkedHashMap);
        c944890aaS.LIZ(InteractivityMonitor.Event.ChatChannelCreate);
        Boolean reportTraceEnable = C1578830r4w.LIZ;
        Intrinsics.checkNotNullExpressionValue(reportTraceEnable, "reportTraceEnable");
        if (reportTraceEnable.booleanValue()) {
            c944890aaS.LIZIZ(InteractivityTraceMonitor.Event.ChatChannelCreate);
        }
        ((ChatChannelManager) aLambdaS58S0100100_32.l0).getClass();
        ChatChannelManager.jl1(th);
        ((ChatChannelManager) aLambdaS58S0100100_32.l0).cl1(new ALambdaS916S0100000_32(th, 567));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS58S0100100_32 r8, java.lang.Object r9) throws org.json.JSONException {
        /*
            java.lang.Object r7 = r8.l0
            com.bytedance.android.live.profit.format.voicechat.trace.VoiceChatTraceStep r7 = (com.bytedance.android.live.profit.format.voicechat.trace.VoiceChatTraceStep) r7
            long r0 = android.os.SystemClock.uptimeMillis()
            long r2 = r8.j1
            long r0 = r0 - r2
            org.json.JSONObject r8 = new org.json.JSONObject
            r8.<init>()
            java.lang.String r2 = "duration"
            r8.put(r2, r0)
            com.bytedance.android.live.profit.format.voicechat.trace.VoiceChatTraceStep r0 = com.bytedance.android.live.profit.format.voicechat.trace.VoiceChatTraceStep.SEND_GIFT
            r6 = 1
            if (r7 == r0) goto L4f
            r0 = 1
            r5 = 0
            if (r0 == 0) goto L4f
            if (r7 == 0) goto L4f
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L31
            com.google.gson.Gson r0 = com.bytedance.android.live.GsonHelper.get()     // Catch: java.lang.Throwable -> L31
            java.lang.String r0 = r0.toJson(r9)     // Catch: java.lang.Throwable -> L31
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L31
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L31
            goto L44
        L31:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.l.pro9.for.voi1.tra2.VoiceChatNetworkMonitor"
            java.lang.String r0 = "onNetworkSuccess"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L44:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L4b
            r5 = r1
        L4b:
            org.json.JSONObject r5 = (org.json.JSONObject) r5
            if (r5 != 0) goto L53
        L4f:
            org.json.JSONObject r5 = com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.json()
        L53:
            X.C21233017wL.LIZIZ(r7, r8, r5, r6)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS58S0100100_32.invoke$3(kotlin.jvm.internal.ALambdaS58S0100100_32, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS58S0100100_32 aLambdaS58S0100100_32, Object obj) {
        AnAnimator play = (AnAnimator) obj;
        Intrinsics.checkNotNullParameter(play, "$this$play");
        play.setTargets(CollectionsKt__CollectionsJVMKt.listOf(((AbstractC1604340rk5) aLambdaS58S0100100_32.l0).LIZ));
        play.setDuration(aLambdaS58S0100100_32.j1);
        play.setInterpolator(((AbstractC1604340rk5) aLambdaS58S0100100_32.l0).LIZLLL);
        ((AbstractC1604340rk5) aLambdaS58S0100100_32.l0).LIZJ().invoke(play);
        play.setOnStart(new ALambdaS863S0100000_32((AbstractC1604340rk5) aLambdaS58S0100100_32.l0, 263));
        play.setOnEnd(new ALambdaS83S0100100_32((AbstractC1604340rk5) aLambdaS58S0100100_32.l0, aLambdaS58S0100100_32.j1, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS58S0100100_32 aLambdaS58S0100100_32, Object obj) {
        C1601800rfz<C1600910reY> c1601800rfz;
        PortraitSimpleZDanmakuPresenter portraitSimpleZDanmakuPresenter;
        PortraitSimpleZDanmakuWidget portraitSimpleZDanmakuWidget = (PortraitSimpleZDanmakuWidget) aLambdaS58S0100100_32.l0;
        long j = aLambdaS58S0100100_32.j1;
        portraitSimpleZDanmakuWidget.getClass();
        if (C637200OsF.LIZ() && (c1601800rfz = portraitSimpleZDanmakuWidget.c) != null && c1601800rfz.LIZJ() == 0 && (portraitSimpleZDanmakuPresenter = portraitSimpleZDanmakuWidget.e) != null && ((LinkedList) portraitSimpleZDanmakuPresenter.c.LIZJ).size() == 0) {
            C637200OsF.LIZJ("player and presenter is empty");
        } else {
            C637200OsF.LIZJ("onDanmakuTimeout");
            long jCurrentTimeMillis = System.currentTimeMillis();
            final C1601800rfz<C1600910reY> c1601800rfz2 = portraitSimpleZDanmakuWidget.c;
            if (c1601800rfz2 != null) {
                final ALambdaS3S0000200_32 aLambdaS3S0000200_32 = new ALambdaS3S0000200_32(j, jCurrentTimeMillis, 1);
                final ALambdaS3S0000200_32 aLambdaS3S0000200_322 = new ALambdaS3S0000200_32(j, jCurrentTimeMillis, 2);
                c1601800rfz2.ia(new Runnable() { // from class: X.0rg5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        DanmakuController<T> danmakuController = c1601800rfz2.LJI;
                        Function1 function1 = aLambdaS3S0000200_32;
                        final Function1 function12 = aLambdaS3S0000200_322;
                        CollectionsKt__MutableCollectionsKt.removeAll(danmakuController.LJ, new ALambdaS916S0100000_32(function1, 991));
                        CollectionsKt__MutableCollectionsKt.removeAll(danmakuController.LIZJ, new Function1<Object, Boolean>() { // from class: com.bytedance.live.zdanmaku.DanmakuController$clearBufferDanmaku$2
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Boolean invoke(Object it) {
                                Function1 function13 = function12;
                                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                                return Boolean.valueOf(((Boolean) function13.invoke(it)).booleanValue());
                            }
                        });
                    }
                });
            }
            PortraitSimpleZDanmakuPresenter portraitSimpleZDanmakuPresenter2 = portraitSimpleZDanmakuWidget.e;
            if (portraitSimpleZDanmakuPresenter2 != null) {
                portraitSimpleZDanmakuPresenter2.c.LJIILIIL(j, jCurrentTimeMillis);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS58S0100100_32 aLambdaS58S0100100_32, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        VoiceChatTraceStep voiceChatTraceStep = (VoiceChatTraceStep) aLambdaS58S0100100_32.l0;
        long jUptimeMillis = SystemClock.uptimeMillis() - aLambdaS58S0100100_32.j1;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("duration", jUptimeMillis);
        if (th != null) {
            if (th instanceof CustomApiServerException) {
                CustomApiServerException customApiServerException = (CustomApiServerException) th;
                String errorMsg = customApiServerException.getErrorMsg();
                if (errorMsg == null) {
                    errorMsg = "";
                }
                jSONObject.put("error_msg", errorMsg);
                jSONObject.put("error_code", String.valueOf(customApiServerException.getErrorCode()));
                jSONObject.put("log_id", customApiServerException.getXTtLogId());
            } else {
                jSONObject.put("stack_trace", ExceptionsKt__ExceptionsKt.stackTraceToString(th));
            }
        }
        C21233017wL.LIZIZ(voiceChatTraceStep, jSONObject, UtilityKotlinExtentionsKt.json(), -1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS58S0100100_32 aLambdaS58S0100100_32, Object obj) {
        AnchorTrafficSupportDataChangeMonitor anchorTrafficSupportDataChangeMonitor = (AnchorTrafficSupportDataChangeMonitor) aLambdaS58S0100100_32.l0;
        C1605160rlP c1605160rlP = anchorTrafficSupportDataChangeMonitor.i.get(Long.valueOf(aLambdaS58S0100100_32.j1));
        if (c1605160rlP == null) {
            c1605160rlP = ((AnchorTrafficSupportDataChangeMonitor) aLambdaS58S0100100_32.l0).h;
        }
        anchorTrafficSupportDataChangeMonitor.LJFF(C1605150rlO.LIZIZ(c1605160rlP));
        ((AnchorTrafficSupportDataChangeMonitor) aLambdaS58S0100100_32.l0).f6159m.put(Long.valueOf(aLambdaS58S0100100_32.j1), Boolean.FALSE);
        ((AnchorTrafficSupportDataChangeMonitor) aLambdaS58S0100100_32.l0).i.remove(Long.valueOf(aLambdaS58S0100100_32.j1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0syI, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS58S0100100_32 aLambdaS58S0100100_32, Object obj) {
        String str;
        IGiftSceneConfig iGiftSceneConfigLJIILLIIL;
        C1443580nYn it = (C1443580nYn) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ?? r4 = new Object() { // from class: X.0syI

            @SerializedName("gift_scene_marketing_info")
            public String LIZ;

            @SerializedName("scene_marketing_info")
            public IGiftMarketingInfo LIZIZ;

            @SerializedName("gift_sort_scene")
            public String LIZJ;

            public final void LIZ(String str2) {
                this.LIZ = str2;
            }

            public final void LIZIZ(String str2) {
                this.LIZJ = str2;
            }

            public final void LIZJ(IGiftMarketingInfo iGiftMarketingInfo) {
                this.LIZIZ = iGiftMarketingInfo;
            }
        };
        GiftDialogStateDataStore giftDialogStateDataStore = (GiftDialogStateDataStore) aLambdaS58S0100100_32.l0;
        long j = aLambdaS58S0100100_32.j1;
        GiftListSortDataStore giftListSortDataStore = giftDialogStateDataStore.l;
        IGiftMarketingInfo giftMarketingInfo = null;
        if (giftListSortDataStore.LJIIJJI() && giftListSortDataStore.h.contains(Long.valueOf(j))) {
            str = giftListSortDataStore.j;
        } else {
            str = null;
        }
        r4.LIZ(str);
        r4.LIZIZ(giftDialogStateDataStore.l.k);
        if (giftDialogStateDataStore.l.LJIIJ(j) && (iGiftSceneConfigLJIILLIIL = giftDialogStateDataStore.g.LJIILLIIL(giftDialogStateDataStore.l.k)) != null) {
            giftMarketingInfo = iGiftSceneConfigLJIILLIIL.getGiftMarketingInfo();
        }
        r4.LIZJ(giftMarketingInfo);
        return r4;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS58S0100100_32 aLambdaS58S0100100_32, Object obj) {
        long roomId;
        IRoom room;
        IRoom room2;
        IGift iGiftLJIIIIZZ = (IGift) aLambdaS58S0100100_32.l0;
        IBaseUser owner = null;
        if (iGiftLJIIIIZZ != null || (iGiftLJIIIIZZ = GiftManagerKt.LJIIIIZZ(aLambdaS58S0100100_32.j1, null)) != null) {
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1641580si9 interfaceC1641580si9 = (InterfaceC1641580si9) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1641580si9.class);
            InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
            InterfaceC1486810ogW interfaceC1486810ogW = (InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class);
            IGiftMessage iGiftMessage = (IGiftMessage) ((FlexModel) C21248617yr.LIZLLL(IGiftMessage.class));
            ICommonMessageData iCommonMessageData = (ICommonMessageData) ((FlexModel) C21248617yr.LIZLLL(ICommonMessageData.class));
            if (interfaceC1642330sjM != null && (room2 = interfaceC1642330sjM.k6()) != null) {
                roomId = room2.getRoomId();
            } else {
                roomId = 0;
            }
            iCommonMessageData.setRoomId(roomId);
            iCommonMessageData.setMessageId(System.currentTimeMillis());
            iCommonMessageData.setShowMsg(true);
            iCommonMessageData.setDescribe(iGiftLJIIIIZZ.getDescribe());
            iGiftMessage.setCommonData(iCommonMessageData);
            iGiftMessage.setFromUser(interfaceC1486810ogW.getCurrentUser());
            iGiftMessage.setRepeatCount(1L);
            iGiftMessage.setGiftId(iGiftLJIIIIZZ.getId());
            if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.k6()) != null) {
                owner = room.getOwner();
            }
            iGiftMessage.setToUser(owner);
            iGiftMessage.setComboCount(1L);
            iGiftMessage.setGroupCount(1L);
            iGiftMessage.setLocal(true);
            iGiftMessage.setSendGiftTime(System.currentTimeMillis());
            iGiftMessage.setGift(iGiftLJIIIIZZ);
            iGiftMessage.setCount(1L);
            iGiftMessage.setClientGiftSource(1);
            if (interfaceC1641580si9 != null) {
                interfaceC1641580si9.n6(iGiftMessage, false);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS58S0100100_32 aLambdaS58S0100100_32, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        View view = ((ToolbarGiftBehavior) aLambdaS58S0100100_32.l0).k;
        if (view != null) {
            C1638160scd.LJ(view);
        }
        if (bitmap != null && !bitmap.isRecycled()) {
            View view2 = ((ToolbarGiftBehavior) aLambdaS58S0100100_32.l0).k;
            if (view2 != null) {
                view2.setBackground(new BitmapDrawable(C1621630sBy.LJIJI(), bitmap));
            }
            View view3 = ((ToolbarGiftBehavior) aLambdaS58S0100100_32.l0).p;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            ((ToolbarGiftBehavior) aLambdaS58S0100100_32.l0).N.setValue(new Pair<>(5, 0));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("gift dynamic Icon LoadSuccess,cost: ");
            sb.append(System.currentTimeMillis() - aLambdaS58S0100100_32.j1);
            C21223317um.LIZ("VS_TOOLBAR", StringBuilderCache.release(sb));
        } else {
            C21223317um.LIZJ(4, "VS_TOOLBAR", "gift dynamic Icon load error", null);
            ((ToolbarGiftBehavior) aLambdaS58S0100100_32.l0).LJJIIJ();
            ((ToolbarGiftBehavior) aLambdaS58S0100100_32.l0).N.setValue(new Pair<>(5, 1));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS58S0100100_32 aLambdaS58S0100100_32, Object obj) {
        long jLongValue;
        long jLongValue2;
        String str;
        IBaseUser iBaseUser;
        String string;
        VideoCommentShareResponse videoCommentShareResponse;
        IText iText;
        VideoCommentShareResponse videoCommentShareResponse2;
        Long l;
        VideoCommentShareResponse videoCommentShareResponse3;
        Long l2;
        VideoCommentShareResponse videoCommentShareResponse4;
        Long l3;
        VideoCommentShareResponse videoCommentShareResponse5;
        VideoCommentShareResponse videoCommentShareResponse6;
        VideoCommentShareResponse videoCommentShareResponse7;
        Long l4;
        VideoCommentShareResponse videoCommentShareResponse8;
        Long l5;
        C941030aUE c941030aUE = (C941030aUE) obj;
        IVideoShareMessage iVideoShareMessage = (IVideoShareMessage) ((FlexModel) C21248617yr.LIZLLL(IVideoShareMessage.class));
        long jLongValue3 = 0;
        if (c941030aUE != null && (videoCommentShareResponse8 = (VideoCommentShareResponse) c941030aUE.data) != null && (l5 = videoCommentShareResponse8.d) != null) {
            jLongValue = l5.longValue();
        } else {
            jLongValue = 0;
        }
        iVideoShareMessage.setItemId(jLongValue);
        if (c941030aUE != null && (videoCommentShareResponse7 = (VideoCommentShareResponse) c941030aUE.data) != null && (l4 = videoCommentShareResponse7.f) != null) {
            jLongValue2 = l4.longValue();
        } else {
            jLongValue2 = 0;
        }
        iVideoShareMessage.setItemType(jLongValue2);
        String string2 = null;
        if (c941030aUE != null && (videoCommentShareResponse6 = (VideoCommentShareResponse) c941030aUE.data) != null) {
            str = videoCommentShareResponse6.e;
        } else {
            str = null;
        }
        iVideoShareMessage.setTitle(str);
        if (c941030aUE != null && (videoCommentShareResponse5 = (VideoCommentShareResponse) c941030aUE.data) != null) {
            iBaseUser = videoCommentShareResponse5.c;
        } else {
            iBaseUser = null;
        }
        iVideoShareMessage.setBaseUser(iBaseUser);
        if (c941030aUE != null && (videoCommentShareResponse4 = (VideoCommentShareResponse) c941030aUE.data) != null && (l3 = videoCommentShareResponse4.d) != null) {
            string = l3.toString();
        } else {
            string = null;
        }
        iVideoShareMessage.setItemIdStr(string);
        if (c941030aUE != null && (videoCommentShareResponse3 = (VideoCommentShareResponse) c941030aUE.data) != null && (l2 = videoCommentShareResponse3.f) != null) {
            string2 = l2.toString();
        }
        iVideoShareMessage.setItemTypeStr(string2);
        iVideoShareMessage.setMessageMethod("WebcastVideoShareMessage");
        if (c941030aUE != null && (videoCommentShareResponse2 = (VideoCommentShareResponse) c941030aUE.data) != null && (l = videoCommentShareResponse2.b) != null) {
            jLongValue3 = l.longValue();
        }
        ICommonMessageData iCommonMessageData = (ICommonMessageData) ((FlexModel) C21248617yr.LIZLLL(ICommonMessageData.class));
        iCommonMessageData.setRoomId(aLambdaS58S0100100_32.j1);
        iCommonMessageData.setMessageId(jLongValue3);
        if (c941030aUE != null && (videoCommentShareResponse = (VideoCommentShareResponse) c941030aUE.data) != null && (iText = videoCommentShareResponse.g) != null) {
            iCommonMessageData.setDisplayText(iText);
        }
        iCommonMessageData.setShowMsg(true);
        iCommonMessageData.setMethod("WebcastVideoShareMessage");
        iVideoShareMessage.setBaseMessage(iCommonMessageData);
        iVideoShareMessage.setPin(((VideoCommentPreviewFragment) aLambdaS58S0100100_32.l0).mVideoNeedPinTop);
        C0C4M c0c4m = ((VideoCommentPreviewFragment) aLambdaS58S0100100_32.l0).callback;
        if (c0c4m != null) {
            c0c4m.LIZJ(iVideoShareMessage);
        }
        ((VideoCommentPreviewFragment) aLambdaS58S0100100_32.l0).logVideoCommentPreviewSendSuccess();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS58S0100100_32 aLambdaS58S0100100_32, Object obj) {
        String strLJJIII;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        IMessageManager value;
        C941030aUE c941030aUE = (C941030aUE) obj;
        C2582009xP c2582009xP = (C2582009xP) c941030aUE.data;
        if (c2582009xP != null) {
            FlexModel flexModel = (FlexModel) C21248617yr.LIZLLL(IItemShareMessage.class);
            C2582309xS c2582309xS = (C2582309xS) aLambdaS58S0100100_32.l0;
            long j = aLambdaS58S0100100_32.j1;
            IItemShareMessage iItemShareMessage = (IItemShareMessage) flexModel;
            ICommonMessageData iCommonMessageData = (ICommonMessageData) ((FlexModel) C21248617yr.LIZLLL(ICommonMessageData.class));
            iCommonMessageData.setCreateTime(System.currentTimeMillis());
            iCommonMessageData.setRoomId(j);
            iCommonMessageData.setMessageId(-1L);
            iCommonMessageData.setShowMsg(true);
            iCommonMessageData.setMethod("WebcastItemShareMessage");
            iCommonMessageData.setMessageId(c2582009xP.LIZLLL);
            iItemShareMessage.setBaseMessage(iCommonMessageData);
            iItemShareMessage.setShareText(c2582009xP.LIZ);
            iItemShareMessage.setItemStyle(c2582009xP.LIZIZ);
            iItemShareMessage.setPublicAreaCommon(c2582009xP.LIZJ);
            iItemShareMessage.setTrackingParams(c2582309xS.LJIIIIZZ);
            iItemShareMessage.setMessageMethod("WebcastItemShareMessage");
            IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
            if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (interfaceC1702406epLJIIL = roomDataContext.LJIIL()) != null && (value = interfaceC1702406epLJIIL.getValue()) != null) {
                value.insertMessage(iItemShareMessage, true);
            }
            C2582309xS item = (C2582309xS) aLambdaS58S0100100_32.l0;
            Intrinsics.checkNotNullParameter(item, "item");
            InteractivityShareAppLogger interactivityShareAppLogger = InteractivityShareAppLogger.LIZ;
            ALambdaS916S0100000_32 aLambdaS916S0100000_32 = new ALambdaS916S0100000_32(item, 712);
            interactivityShareAppLogger.getClass();
            C1577000r1z.LIZ("livesdk_audience_live_message", aLambdaS916S0100000_32);
        } else {
            RequestError requestError = c941030aUE.error;
            if (requestError == null || (strLJJIII = requestError.prompts) == null) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b35d);
            }
            ToastUtil.centerToast(strLJJIII);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS58S0100100_32 aLambdaS58S0100100_32, Object obj) {
        JSONObject json = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(json, "json");
        ((LiveInteractiveAnnieXHelper) aLambdaS58S0100100_32.l0).LJIILIIL("H5_roomStatusChange", json);
        if (((LiveInteractiveAnnieXHelper) aLambdaS58S0100100_32.l0).g != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(((LiveInteractiveAnnieXHelper) aLambdaS58S0100100_32.l0).hashCode());
            sb.append("]notify vs sei event, sei time: ");
            sb.append(aLambdaS58S0100100_32.j1);
            C1636640saB.LIZ(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('[');
            sb2.append(((LiveInteractiveAnnieXHelper) aLambdaS58S0100100_32.l0).hashCode());
            sb2.append("]notify vs sei event, data: ");
            sb2.append(json);
            C1636640saB.LIZ(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append('[');
            sb3.append(((LiveInteractiveAnnieXHelper) aLambdaS58S0100100_32.l0).hashCode());
            sb3.append("]vs sei event");
            String toastMessage = StringBuilderCache.release(sb3);
            Intrinsics.checkNotNullParameter(toastMessage, "toastMessage");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS58S0100100_32 aLambdaS58S0100100_32, Object obj) {
        JSONObject json = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(json, "json");
        ((LiveInteractiveHelper) aLambdaS58S0100100_32.l0).LJIILIIL("H5_roomStatusChange", json);
        if (((LiveInteractiveHelper) aLambdaS58S0100100_32.l0).g != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(((LiveInteractiveHelper) aLambdaS58S0100100_32.l0).hashCode());
            sb.append("]notify vs sei event, sei time: ");
            sb.append(aLambdaS58S0100100_32.j1);
            C1636640saB.LIZ(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('[');
            sb2.append(((LiveInteractiveHelper) aLambdaS58S0100100_32.l0).hashCode());
            sb2.append("]notify vs sei event, data: ");
            sb2.append(json);
            C1636640saB.LIZ(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append('[');
            sb3.append(((LiveInteractiveHelper) aLambdaS58S0100100_32.l0).hashCode());
            sb3.append("]vs sei event");
            String toastMessage = StringBuilderCache.release(sb3);
            Intrinsics.checkNotNullParameter(toastMessage, "toastMessage");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS58S0100100_32 aLambdaS58S0100100_32, Object obj) {
        String str;
        ChatOptionResponse chatOptionResponse;
        C2582509xU c2582509xU;
        long j;
        C2582509xU c2582509xU2;
        C2582509xU c2582509xU3;
        C941030aUE c941030aUE = (C941030aUE) obj;
        if (c941030aUE != null && (chatOptionResponse = (ChatOptionResponse) c941030aUE.data) != null && (c2582509xU = chatOptionResponse.e) != null) {
            LikeItem likeItem = (LikeItem) aLambdaS58S0100100_32.l0;
            long j2 = aLambdaS58S0100100_32.j1;
            ChatLikeLinkedHashMap chatLikeLinkedHashMap = likeItem.LJIIZILJ;
            boolean z = false;
            if (chatLikeLinkedHashMap != null && chatLikeLinkedHashMap.containsKey((Object) Long.valueOf(c2582509xU.b))) {
                C2582509xU c2582509xU4 = (C2582509xU) likeItem.LJIIZILJ.get((Object) Long.valueOf(c2582509xU.b));
                if (c2582509xU4 != null) {
                    c2582509xU4.d = c2582509xU.d;
                }
                ChatLikeLinkedHashMap chatLikeLinkedHashMap2 = likeItem.LJIIZILJ;
                C2598009zz c2598009zz = new C2598009zz();
                c2598009zz.LIZ = Long.valueOf(c2582509xU.c);
                c2598009zz.LIZIZ = Long.valueOf(c2582509xU.f);
                chatLikeLinkedHashMap2.putLikeCount(j2, c2598009zz);
            } else {
                ChatLikeLinkedHashMap chatLikeLinkedHashMap3 = likeItem.LJIIZILJ;
                if (chatLikeLinkedHashMap3 != null) {
                    chatLikeLinkedHashMap3.put(Long.valueOf(c2582509xU.b), c2582509xU);
                }
            }
            ChatLikeLinkedHashMap chatLikeLinkedHashMap4 = likeItem.LJIIZILJ;
            if (chatLikeLinkedHashMap4 != null && (c2582509xU3 = (C2582509xU) chatLikeLinkedHashMap4.get((Object) Long.valueOf(c2582509xU.b))) != null && c2582509xU3.d) {
                z = true;
            }
            likeItem.LJII = z;
            ChatLikeLinkedHashMap chatLikeLinkedHashMap5 = likeItem.LJIIZILJ;
            if (chatLikeLinkedHashMap5 != null && (c2582509xU2 = (C2582509xU) chatLikeLinkedHashMap5.get((Object) Long.valueOf(c2582509xU.b))) != null) {
                j = c2582509xU2.c;
            } else {
                j = 0;
            }
            likeItem.LJIIIZ = j;
            likeItem.LJIIIIZZ(Long.valueOf(c2582509xU.b));
            likeItem.LJII(likeItem.LJIIIZ);
            likeItem.LJI(likeItem.LJII);
        }
        ChatOptionResponse chatOptionResponse2 = (ChatOptionResponse) c941030aUE.data;
        if (chatOptionResponse2 != null && (str = chatOptionResponse2.f) != null) {
            ToastUtil.centerToast(str);
        }
        ((LikeItem) aLambdaS58S0100100_32.l0).LJIIIIZZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS58S0100100_32 aLambdaS58S0100100_32, Object obj) {
        final CeremonyPrizeNoticeWidget ceremonyPrizeNoticeWidget = (CeremonyPrizeNoticeWidget) aLambdaS58S0100100_32.l0;
        long j = aLambdaS58S0100100_32.j1;
        ceremonyPrizeNoticeWidget.uh();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(ceremonyPrizeNoticeWidget.Jg(), "alpha", 0.0f, 1.0f);
        ceremonyPrizeNoticeWidget.h = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setDuration(C1626770sKG.LIZ.getValue().LIZ);
        }
        ObjectAnimator objectAnimator = ceremonyPrizeNoticeWidget.h;
        if (objectAnimator != null) {
            TimonTransmit.android_animation_Animator_addListener(objectAnimator, new Animator.AnimatorListener() { // from class: X.0sKD
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ceremonyPrizeNoticeWidget.Jg().setVisibility(0);
                }
            });
        }
        ObjectAnimator objectAnimator2 = ceremonyPrizeNoticeWidget.h;
        if (objectAnimator2 != null) {
            objectAnimator2.start();
        }
        Disposable disposable = ceremonyPrizeNoticeWidget.g;
        if (disposable != null) {
            disposable.dispose();
        }
        ceremonyPrizeNoticeWidget.g = Observable.timer(j, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(ceremonyPrizeNoticeWidget, 150), 110), new AConsumerS119S0100000_32((Function1) AFLambdaS383S0000000_25.get$arr$(97), 110));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0149  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$10(kotlin.jvm.internal.ALambdaS58S0100100_32 r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS58S0100100_32.invoke$10(kotlin.jvm.internal.ALambdaS58S0100100_32, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS58S0100100_32 aLambdaS58S0100100_32, Object obj) {
        long j;
        Object next;
        String string;
        InterfaceC1579180r5V interfaceC1579180r5VPB;
        boolean z;
        String string2;
        C1579700r6L c1579700r6L;
        C941030aUE c941030aUE = (C941030aUE) obj;
        C1579830r6Y c1579830r6Y = (C1579830r6Y) c941030aUE.data;
        if (c1579830r6Y != null && (c1579700r6L = c1579830r6Y.LIZ) != null) {
            j = c1579700r6L.LIZIZ;
        } else {
            j = 0;
        }
        Iterator it = ((ArrayList) ((ChatChannelManager) aLambdaS58S0100100_32.l0).g).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((InterfaceC1579180r5V) next).getChannelId() == j) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC1579180r5V interfaceC1579180r5V = (InterfaceC1579180r5V) next;
        if (interfaceC1579180r5V != null && !interfaceC1579180r5V.LJIIZILJ()) {
            ((ChatChannelManager) aLambdaS58S0100100_32.l0).hl1(j, false);
        }
        String str = "0";
        if (((ChatChannelManager) aLambdaS58S0100100_32.l0).PB(j) != null) {
            ChatChannelManager chatChannelManager = (ChatChannelManager) aLambdaS58S0100100_32.l0;
            if (C1576730r1Y.LIZIZ(chatChannelManager.b, chatChannelManager.a) && (interfaceC1579180r5VPB = ((ChatChannelManager) aLambdaS58S0100100_32.l0).PB(j)) != null) {
                String strValueOf = String.valueOf(interfaceC1579180r5VPB.LJIIL());
                if (((Boolean) interfaceC1579180r5VPB.LIZ().c).booleanValue()) {
                    z = true;
                } else {
                    z = false;
                }
                C266750AQs c266750AQsLJIILIIL = interfaceC1579180r5VPB.LJIILIIL();
                if (c266750AQsLJIILIIL != null && (string2 = Long.valueOf(c266750AQsLJIILIIL.LIZ).toString()) != null) {
                    str = string2;
                }
                C1578900r53.LIZ("join", false, z, interfaceC1579180r5VPB.LJIIZILJ(), strValueOf, str, String.valueOf(interfaceC1579180r5VPB.getChannelId()), String.valueOf(interfaceC1579180r5VPB.LIZLLL()));
            }
            ((ChatChannelManager) aLambdaS58S0100100_32.l0).sI0(j, PublicScreenAreaPageChangeSource.ChannelJoin);
            ((ChatChannelManager) aLambdaS58S0100100_32.l0).cl1(AFLambdaS390S0000000_32.get$arr$(257));
        } else {
            ChatChannel chatChannelZk1 = ChatChannelManager.Zk1((ChatChannelManager) aLambdaS58S0100100_32.l0, ((C1579830r6Y) c941030aUE.data).LIZ, true, 0L, 12);
            if (chatChannelZk1 != null) {
                long j2 = aLambdaS58S0100100_32.j1;
                ChatChannelManager chatChannelManager2 = (ChatChannelManager) aLambdaS58S0100100_32.l0;
                C1578850r4y.LJIIIZ(chatChannelZk1);
                Boolean bool = C1578830r4w.LIZ;
                C1578830r4w.LJIIIZ(chatChannelZk1, c941030aUE.logId, j2);
                if (C1576730r1Y.LIZIZ(chatChannelManager2.b, chatChannelManager2.a)) {
                    String strValueOf2 = String.valueOf(chatChannelZk1.e);
                    PropertyOwner<Boolean> propertyOwner = chatChannelZk1.f6596t;
                    propertyOwner.getClass();
                    boolean zBooleanValue = propertyOwner.c.booleanValue();
                    C266750AQs c266750AQs = chatChannelZk1.i;
                    if (c266750AQs != null && (string = Long.valueOf(c266750AQs.LIZ).toString()) != null) {
                        str = string;
                    }
                    C1578900r53.LIZ("join", false, zBooleanValue, chatChannelZk1.k, strValueOf2, str, String.valueOf(chatChannelZk1.a), String.valueOf(chatChannelZk1.f));
                }
                chatChannelManager2.sI0(chatChannelZk1.a, PublicScreenAreaPageChangeSource.ChannelJoin);
                chatChannelManager2.cl1(new ALambdaS505S0200000_32((InterfaceC1579180r5V) chatChannelZk1, (InterfaceC1579180r5V) c941030aUE, (C941030aUE<C1579400r5r>) 158));
                chatChannelManager2.g80(chatChannelZk1.a);
                chatChannelManager2.kl1();
                C1578730r4m.LJFF();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0100100_32(GiftExtraRepo giftExtraRepo, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = giftExtraRepo;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0100100_32(VoiceChatTraceStep voiceChatTraceStep, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = voiceChatTraceStep;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0100100_32(VideoCommentSearchFragment videoCommentSearchFragment, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = videoCommentSearchFragment;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0100100_32(AbstractC1604340rk5 abstractC1604340rk5, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = abstractC1604340rk5;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0100100_32(C1605270rla c1605270rla, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1605270rla;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0100100_32(ChatChannelManager chatChannelManager, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = chatChannelManager;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0100100_32(PortraitSimpleZDanmakuWidget portraitSimpleZDanmakuWidget, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = portraitSimpleZDanmakuWidget;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0100100_32(LiveInteractiveHelper liveInteractiveHelper, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = liveInteractiveHelper;
        this.j1 = j;
    }
}
