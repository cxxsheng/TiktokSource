package kotlin.jvm.internal;

import X.AbstractC19783912Ly;
import X.AbstractC293880BXb;
import X.C0AYT;
import X.C0B9E;
import X.C0C58;
import X.C0C62;
import X.C0CB7;
import X.C0CKT;
import X.C0PRG;
import X.C0PWP;
import X.C12M5;
import X.C1621630sBy;
import X.C267220ASn;
import X.C268680AYd;
import X.C269830Ab4;
import X.C269880Ab9;
import X.C297100Bdx;
import X.C297120Bdz;
import X.C307640Bux;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C310440BzT;
import X.C313670CBe;
import X.C316620CMn;
import X.C649390PSk;
import X.C650330PWa;
import X.C652510Pbq;
import X.C652520Pbr;
import X.C653580PdZ;
import X.C660770PpA;
import X.C936650aNA;
import X.C936660aNB;
import X.C941030aUE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702406ep;
import Y.AConsumerS93S0100000_5;
import Y.AOSubscribeS359S0200000_6;
import android.content.Context;
import android.util.Log;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseFeedMonitorExt;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.model.api.GetKtvSingingHotResultResponse;
import com.bytedance.android.live.ktv.common.model.api.GetOrderedSongListResponse;
import com.bytedance.android.live.ktv.common.model.api.GetSungSongListResponse;
import com.bytedance.android.live.ktv.common.model.api.GetUserFollowRelationResponse;
import com.bytedance.android.live.ktv.common.model.api.GroupData;
import com.bytedance.android.live.ktv.common.model.api.GroupUser;
import com.bytedance.android.live.ktv.common.model.api.InGroupInfoResponse;
import com.bytedance.android.live.ktv.common.model.api.KtvUserSongContributorRankResponse;
import com.bytedance.android.live.ktv.common.model.api.KtvUserWeeklyHotRankResponse;
import com.bytedance.android.live.ktv.common.model.api.SungSongInfo;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.live.liveinteract.digitavatar.DigitAvatarEmojiDialog;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingListResponse;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingListUser;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomEmojiListResponse;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseDynamicEmoji;
import com.bytedance.android.live.liveinteract.videotalk.utils.panel.MultiLinkLynxEmojiPanelActionHandler;
import com.bytedance.android.live.liveinteract.voicechat.subtitle.LinkmicSubtitleBusinessWidget;
import com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter;
import com.bytedance.android.live.livepkaudience.presenter.PkAudienceApplyListPresenter;
import com.bytedance.android.live.soloktv.model.TemplateListResponseData;
import com.bytedance.android.live.soloktv.model.TemplateResponseData;
import com.bytedance.android.live.soloktv.template.resource.TemplateResourceDownloader;
import com.bytedance.android.live.soloktv.viewmodel.PracticeSongViewModel;
import com.bytedance.android.livesdk.backupsei.core.BackupSeiProducer2;
import com.bytedance.android.livesdk.chatroom.model.interact.IAudioSubtitleOpenResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.IGetUserWaitingRankResult;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.base.view.KtvGroupListDialogFragment;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.anchor.KtvComponentAnchorLogicWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.audience.KtvComponentAudienceLogicWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.core.strategey.KtvComponentSingleBroadcastStrategy;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model.KtvComponentSetting;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model.UpdateMultiChorusSettingResponse;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.vm.KtvChallengeSettingViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvGroupViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomAnchorController;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel;
import com.bytedance.android.livesdk.message.model.KtvMicLabelAnimData;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.KtvUserSingingHotMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes51.dex */
public class ALambdaS34S0100100_5 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S0100100_5(long j, DigitAvatarEmojiDialog digitAvatarEmojiDialog, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = digitAvatarEmojiDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S0100100_5(long j, LinkPkUserInfoCenter linkPkUserInfoCenter, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = linkPkUserInfoCenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S0100100_5(long j, PkAudienceApplyListPresenter pkAudienceApplyListPresenter, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = pkAudienceApplyListPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S0100100_5(long j, PracticeSongViewModel practiceSongViewModel, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = practiceSongViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S0100100_5(long j, KtvComponentAnchorLogicWidget ktvComponentAnchorLogicWidget, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = ktvComponentAnchorLogicWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S0100100_5(long j, KtvRoomAnchorController ktvRoomAnchorController, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = ktvRoomAnchorController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S0100100_5(long j, KtvRoomViewModel ktvRoomViewModel, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = ktvRoomViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS34S0100100_5) kotlin.jvm.internal.ALambdaS34S0100100_5.j1 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS34S0100100_5) kotlin.jvm.internal.ALambdaS34S0100100_5.l0 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS34S0100100_5, kotlin.jvm.internal.Lambda] */
    public ALambdaS34S0100100_5(long j, long j2, Function1<? super AbstractC19783912Ly, Unit> function1) {
        long j3;
        Object obj;
        lambda.$t = function1;
        lambda.j1 = j3;
        lambda.l0 = obj;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS34S0100100_5) kotlin.jvm.internal.ALambdaS34S0100100_5.j1 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS34S0100100_5) kotlin.jvm.internal.ALambdaS34S0100100_5.l0 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS34S0100100_5, kotlin.jvm.internal.Lambda] */
    public ALambdaS34S0100100_5(long j, long j2, Function3<? super String, ? super Integer, ? super String, Unit> function3) {
        long j3;
        Object obj;
        lambda.$t = function3;
        lambda.j1 = j3;
        lambda.l0 = obj;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S0100100_5(KtvGroupListDialogFragment ktvGroupListDialogFragment, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = ktvGroupListDialogFragment;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S0100100_5(KtvComponentAudienceLogicWidget ktvComponentAudienceLogicWidget, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = ktvComponentAudienceLogicWidget;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S0100100_5(KtvChallengeSettingViewModel ktvChallengeSettingViewModel, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = ktvChallengeSettingViewModel;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0000: IPUT (r6 I:int), (r2 I:kotlin.jvm.internal.ALambdaS34S0100100_5) kotlin.jvm.internal.ALambdaS34S0100100_5.$t int, block:B:2:0x0000 */
    public ALambdaS34S0100100_5(Function1 function1, Function1<? super C12M5<IGetUserWaitingRankResult>, Unit> function12, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l0 = function1;
        this.j1 = function12;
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
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            case 40:
                return invoke$40(this, obj);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj);
            case 48:
                return invoke$48(this, obj);
            case 49:
                return invoke$49(this, obj);
            case 50:
                return invoke$50(this, obj);
            case 51:
                return invoke$51(this, obj);
            case 52:
                return invoke$52(this, obj);
            case 53:
                return invoke$53(this, obj);
            case 54:
                return invoke$54(this, obj);
            case 55:
                return invoke$55(this, obj);
            case 56:
                return invoke$56(this, obj);
            case 57:
                return invoke$57(this, obj);
            case 58:
                return invoke$58(this, obj);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj);
            case 60:
                return invoke$60(this, obj);
            case 61:
                return invoke$61(this, obj);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj);
            case 64:
                return invoke$64(this, obj);
            case 65:
                return invoke$65(this, obj);
            case 66:
                return invoke$66(this, obj);
            case 67:
                return invoke$67(this, obj);
            case 68:
                return invoke$68(this, obj);
            case 69:
                return invoke$69(this, obj);
            case 70:
                return invoke$70(this, obj);
            case 71:
                return invoke$71(this, obj);
            case 72:
                return invoke$72(this, obj);
            case 73:
                return invoke$73(this, obj);
            case 74:
                return invoke$74(this, obj);
            case 75:
                return invoke$75(this, obj);
            case 76:
                return invoke$76(this, obj);
            case 77:
                return invoke$77(this, obj);
            case 78:
                return invoke$78(this, obj);
            case 79:
                return invoke$79(this, obj);
            case 80:
                return invoke$80(this, obj);
            case 81:
                return invoke$81(this, obj);
            case 82:
                return invoke$82(this, obj);
            case 83:
                return invoke$83(this, obj);
            case 84:
                return invoke$84(this, obj);
            case 85:
                return invoke$85(this, obj);
            case 86:
                return invoke$86(this, obj);
            case 87:
                return invoke$87(this, obj);
            case 88:
                return invoke$88(this, obj);
            case 89:
                return invoke$89(this, obj);
            case 90:
                return invoke$90(this, obj);
            case 91:
                return invoke$91(this, obj);
            case 92:
                return invoke$92(this, obj);
            case 93:
                return invoke$93(this, obj);
            case 94:
                return invoke$94(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        AbstractC19783912Ly abstractC19783912Ly = (AbstractC19783912Ly) obj;
        C649390PSk.LIZIZ(LinkMonitorData.ApiAddFavorite, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, abstractC19783912Ly.logId);
        ((Function1) aLambdaS34S0100100_5.l0).invoke(abstractC19783912Ly);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        C649390PSk.LIZIZ(LinkMonitorData.ApiGetSearchSug, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, c12m5.logId);
        ((Function1) aLambdaS34S0100100_5.l0).invoke(c12m5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Throwable th = (Throwable) obj;
        C649390PSk.LIZ(LinkMonitorData.ApiGetSearchSug, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, th);
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        C649390PSk.LIZIZ(LinkMonitorData.ApiGetSongList, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, c12m5.logId);
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(c12m5);
        function1.invoke(c12m5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        C649390PSk.LIZIZ(LinkMonitorData.ApiGetTabList, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, c12m5.logId);
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(c12m5);
        function1.invoke(c12m5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        AbstractC19783912Ly abstractC19783912Ly = (AbstractC19783912Ly) obj;
        C649390PSk.LIZIZ(LinkMonitorData.ApiPinSong, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, abstractC19783912Ly.logId);
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(abstractC19783912Ly);
        function1.invoke(abstractC19783912Ly);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        AbstractC19783912Ly abstractC19783912Ly = (AbstractC19783912Ly) obj;
        C649390PSk.LIZIZ(LinkMonitorData.ApiRemoveSong, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, abstractC19783912Ly.logId);
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(abstractC19783912Ly);
        function1.invoke(abstractC19783912Ly);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        C649390PSk.LIZIZ(LinkMonitorData.ApiAddSong, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, c12m5.logId);
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(c12m5);
        function1.invoke(c12m5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        C649390PSk.LIZIZ(LinkMonitorData.ApiSearchSong, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, c12m5.logId);
        ((Function1) aLambdaS34S0100100_5.l0).invoke(c12m5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        C649390PSk.LIZIZ(LinkMonitorData.ApiGetTuningInfo, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, c12m5.logId);
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(c12m5);
        function1.invoke(c12m5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        int iLJ = C309430Bxq.LJ();
        long j = aLambdaS34S0100100_5.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIII(iLJ, 1, 2, j, th);
        DigitAvatarEmojiDialog digitAvatarEmojiDialog = (DigitAvatarEmojiDialog) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(th);
        digitAvatarEmojiDialog.onGetInteractEmojiListFailed(th);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) throws JSONException {
        C12M5 c12m5 = (C12M5) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str = (String) ((Ref.ObjectRef) aLambdaS34S0100100_5.l0).element;
        long j = aLambdaS34S0100100_5.j1;
        Intrinsics.checkNotNull(c12m5);
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJIJI(j, str, c12m5);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) throws JSONException {
        C12M5 c12m5 = (C12M5) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str = (String) ((Ref.ObjectRef) aLambdaS34S0100100_5.l0).element;
        long j = aLambdaS34S0100100_5.j1;
        Intrinsics.checkNotNull(c12m5);
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJIJI(j, str, c12m5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Throwable th = (Throwable) obj;
        C649390PSk.LIZ(LinkMonitorData.ApiAddSong, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, th);
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) throws JSONException {
        C12M5 c12m5 = (C12M5) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str = (String) ((Ref.ObjectRef) aLambdaS34S0100100_5.l0).element;
        long j = aLambdaS34S0100100_5.j1;
        Intrinsics.checkNotNull(c12m5);
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJIJI(j, str, c12m5);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) throws JSONException {
        C12M5 c12m5 = (C12M5) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str = (String) ((Ref.ObjectRef) aLambdaS34S0100100_5.l0).element;
        long j = aLambdaS34S0100100_5.j1;
        Intrinsics.checkNotNull(c12m5);
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJIJI(j, str, c12m5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        AbstractC19783912Ly abstractC19783912Ly = (AbstractC19783912Ly) obj;
        C649390PSk.LIZIZ(LinkMonitorData.ApiDelFavorite, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, abstractC19783912Ly.logId);
        ((Function1) aLambdaS34S0100100_5.l0).invoke(abstractC19783912Ly);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        C649390PSk.LIZIZ(LinkMonitorData.ApiGetHotWords, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, c12m5.logId);
        ((Function1) aLambdaS34S0100100_5.l0).invoke(c12m5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        C649390PSk.LIZIZ(LinkMonitorData.ApiKtvListActivityStatus, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, c12m5.logId);
        ((Function1) aLambdaS34S0100100_5.l0).invoke(c12m5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        C649390PSk.LIZIZ(LinkMonitorData.ApiGetHighScoreSongList, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, c12m5.logId);
        ((Function1) aLambdaS34S0100100_5.l0).invoke(c12m5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Throwable th = (Throwable) obj;
        C649390PSk.LIZ(LinkMonitorData.ApiGetHotWords, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, th);
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        C649390PSk.LIZIZ(LinkMonitorData.ApiListenSongList, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, c12m5.logId);
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(c12m5);
        function1.invoke(c12m5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Throwable th = (Throwable) obj;
        C649390PSk.LIZ(LinkMonitorData.ApiAddFavorite, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, th);
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Throwable th = (Throwable) obj;
        C649390PSk.LIZ(LinkMonitorData.ApiGetSongList, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, th);
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Throwable th = (Throwable) obj;
        C649390PSk.LIZ(LinkMonitorData.ApiGetTabList, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, th);
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Throwable th = (Throwable) obj;
        C649390PSk.LIZ(LinkMonitorData.ApiPinSong, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, th);
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Throwable th = (Throwable) obj;
        C649390PSk.LIZ(LinkMonitorData.ApiRemoveSong, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, th);
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Throwable th = (Throwable) obj;
        C649390PSk.LIZ(LinkMonitorData.ApiSearchSong, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, th);
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Throwable th = (Throwable) obj;
        C649390PSk.LIZ(LinkMonitorData.ApiGetTuningInfo, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, th);
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) throws JSONException {
        C12M5 c12m5 = (C12M5) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        int iLJ = C309430Bxq.LJ();
        long j = aLambdaS34S0100100_5.j1;
        Intrinsics.checkNotNull(c12m5);
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIIJ(iLJ, 1, 2, j, c12m5);
        DigitAvatarEmojiDialog digitAvatarEmojiDialog = (DigitAvatarEmojiDialog) aLambdaS34S0100100_5.l0;
        DATA data = c12m5.LIZJ;
        Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomEmojiListResponse");
        digitAvatarEmojiDialog.onGetInteractEmojiListSuccess((ITalkRoomEmojiListResponse) data);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        C12M5 response = (C12M5) obj;
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(response);
        function1.invoke(response);
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS34S0100100_5.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        Intrinsics.checkNotNullParameter(response, "response");
        TalkRoomBusinessFullLinkMonitor.LJJLIIIIJ(LinkMonitorData.GetUserWaitingOffsetData, TalkRoomBusinessFullLinkMonitor.LJIIIZ(j), response.logId, new JSONObject());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        int iLJ = C309430Bxq.LJ();
        long j = aLambdaS34S0100100_5.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIII(iLJ, 1, 4, j, th);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error when get emoji id e:");
        sb.append(th);
        ALogger.e("quick_interact_service", StringBuilderCache.release(sb));
        ((Function1) aLambdaS34S0100100_5.l0).invoke(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        MultiLinkLynxEmojiPanelActionHandler.h = false;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        TalkRoomBaseDynamicEmoji talkRoomBaseDynamicEmoji = (TalkRoomBaseDynamicEmoji) aLambdaS34S0100100_5.l0;
        long j = talkRoomBaseDynamicEmoji.emojiId;
        int i = talkRoomBaseDynamicEmoji.emojiType;
        long j2 = aLambdaS34S0100100_5.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLJJLL(i, j, j2, th);
        MultiLinkLynxEmojiPanelActionHandler multiLinkLynxEmojiPanelActionHandler = MultiLinkLynxEmojiPanelActionHandler.a;
        Intrinsics.checkNotNull(th);
        multiLinkLynxEmojiPanelActionHandler.LJIIIIZZ(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        MultiLinkLynxEmojiPanelActionHandler.h = false;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        TalkRoomBaseDynamicEmoji talkRoomBaseDynamicEmoji = (TalkRoomBaseDynamicEmoji) aLambdaS34S0100100_5.l0;
        long j = talkRoomBaseDynamicEmoji.emojiId;
        int i = talkRoomBaseDynamicEmoji.emojiType;
        long j2 = aLambdaS34S0100100_5.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLJJLL(i, j, j2, th);
        C0CB7.LJLJI(th, true);
        MultiLinkLynxEmojiPanelActionHandler multiLinkLynxEmojiPanelActionHandler = MultiLinkLynxEmojiPanelActionHandler.a;
        Intrinsics.checkNotNull(th);
        multiLinkLynxEmojiPanelActionHandler.LJIIIIZZ(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) throws JSONException {
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long id = ((LinkmicSubtitleBusinessWidget) aLambdaS34S0100100_5.l0).getRoom().getId();
        long j = aLambdaS34S0100100_5.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("room_id", id);
        TalkRoomBusinessFullLinkMonitor.LJJLI(LinkMonitorData.AudioSubtitleOepnMonitorData, TalkRoomBusinessFullLinkMonitor.LJIIIZ(j), (Throwable) obj, jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS34S0100100_5.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIL(j, throwable);
        ((LinkPkUserInfoCenter) aLambdaS34S0100100_5.l0).getClass();
        ALogger.stacktrace(6, "ttlive_link", throwable.getStackTrace());
        ((LinkPkUserInfoCenter) aLambdaS34S0100100_5.l0).l = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        C941030aUE c941030aUE = (C941030aUE) obj;
        long j = aLambdaS34S0100100_5.j1;
        String logId = c941030aUE.logId;
        Intrinsics.checkNotNullExpressionValue(logId, "logId");
        C316620CMn.LJJ(j, logId);
        WaitingListResponse waitingListResponse = (WaitingListResponse) c941030aUE.data;
        if (waitingListResponse != null) {
            PkAudienceApplyListPresenter pkAudienceApplyListPresenter = (PkAudienceApplyListPresenter) aLambdaS34S0100100_5.l0;
            List<WaitingListUser> mWaitingUserInfo = waitingListResponse.getMWaitingUserInfo();
            if (mWaitingUserInfo != null) {
                ArrayList<LinkPlayerInfo> arrayListLJI = C267220ASn.LJI(mWaitingUserInfo);
                AbstractC293880BXb abstractC293880BXb = (AbstractC293880BXb) pkAudienceApplyListPresenter.LIZIZ;
                if (abstractC293880BXb != null) {
                    abstractC293880BXb.zV(arrayListLJI);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        C652520Pbr.LIZ.LJIIJ(LinkMonitorData.ApiSoloKtvAnchorGetSongInfo, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, c12m5.logId, new JSONObject());
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(c12m5);
        function1.invoke(c12m5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Throwable th = (Throwable) obj;
        C652520Pbr.LIZ.LJI(LinkMonitorData.ApiSoloKtvAnchorGetSongInfo, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, th, new JSONObject());
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        C652520Pbr.LIZ.LJIIJ(LinkMonitorData.ApiJumpRealTimeChorusRoom, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, c12m5.logId, new JSONObject());
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(c12m5);
        function1.invoke(c12m5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Throwable th = (Throwable) obj;
        C652520Pbr.LIZ.LJI(LinkMonitorData.ApiJumpRealTimeChorusRoom, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, th, new JSONObject());
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        C652520Pbr.LIZ.LJIIJ(LinkMonitorData.ApiSoloKtvGetPersonalKaraokeData, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, c12m5.logId, new JSONObject());
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(c12m5);
        function1.invoke(c12m5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Throwable th = (Throwable) obj;
        C652520Pbr.LIZ.LJI(LinkMonitorData.ApiSoloKtvGetPersonalKaraokeData, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, th, new JSONObject());
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        C652520Pbr.LIZ.LJIIJ(LinkMonitorData.ApiSoloKtvSyncPersonalKaraokeTabList, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, c12m5.logId, new JSONObject());
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(c12m5);
        function1.invoke(c12m5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Throwable th = (Throwable) obj;
        C652520Pbr.LIZ.LJI(LinkMonitorData.ApiSoloKtvSyncPersonalKaraokeTabList, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, th, new JSONObject());
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestStartSing error,");
        sb.append(th.getMessage());
        ALogger.e("PracticeSongModel", StringBuilderCache.release(sb));
        C652520Pbr.LIZ.LJI(LinkMonitorData.ApiSoloKtvPersonalKaraokeStart, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, th, new JSONObject());
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        if (function1 != null) {
            Intrinsics.checkNotNull(th);
            function1.invoke(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Throwable th = (Throwable) obj;
        C652520Pbr.LIZ.LJI(LinkMonitorData.ApiSoloKtvGetTemplateList, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, th, new JSONObject());
        ((PracticeSongViewModel) aLambdaS34S0100100_5.l0).y.setValue(Boolean.FALSE);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getKaraokeLyricTemplateList template error, logId=");
        sb.append(BaseFeedMonitorExt.INSTANCE.getLogId(th));
        ALogger.e("PracticeSongViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Throwable th = (Throwable) obj;
        C649390PSk.LIZ(LinkMonitorData.ApiDelFavorite, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, th);
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        C936660aNB c936660aNB = ((BackupSeiProducer2) aLambdaS34S0100100_5.l0).LIZ;
        long j = aLambdaS34S0100100_5.j1;
        c936660aNB.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        JSONObject jSONObject = new JSONObject();
        C0CKT.LJJII(th, jSONObject);
        jSONObject.put("duration", jCurrentTimeMillis);
        c936660aNB.LIZ(jSONObject);
        C0CKT.LIZ.LJJ(LinkMonitorData.BackupSeiUploadApi, C0CKT.LJIIZILJ(), jCurrentTimeMillis, th, jSONObject, false);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.BackupSei, MultiTraceData$TraceEvent.BackupSei, "backup_sei_upload_failure", 0, null, jSONObject, 88);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        C0PRG.LIZIZ.LJIIJ(LinkMonitorData.ApiWantToListen, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, c12m5.logId, new JSONObject());
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(c12m5);
        function1.invoke(c12m5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Throwable th = (Throwable) obj;
        C0PRG.LIZIZ.LJI(LinkMonitorData.ApiWantToListen, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, th, new JSONObject());
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        C0PRG.LIZIZ.LJIIJ(LinkMonitorData.ApiChooseSong, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, c12m5.logId, new JSONObject());
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(c12m5);
        function1.invoke(c12m5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Throwable th = (Throwable) obj;
        C0PRG.LIZIZ.LJI(LinkMonitorData.ApiChooseSong, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, th, new JSONObject());
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        C0PRG.LIZIZ.LJIIJ(LinkMonitorData.ApiListenSongList, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, c12m5.logId, new JSONObject());
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(c12m5);
        function1.invoke(c12m5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Throwable th = (Throwable) obj;
        C0PRG.LIZIZ.LJI(LinkMonitorData.ApiListenSongList, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, th, new JSONObject());
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        C0PRG.LIZIZ.LJIIJ(LinkMonitorData.ApiGetMultiChorusWaitingList, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, c12m5.logId, new JSONObject());
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(c12m5);
        function1.invoke(c12m5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Throwable th = (Throwable) obj;
        C0PRG.LIZIZ.LJI(LinkMonitorData.ApiGetMultiChorusWaitingList, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, th, new JSONObject());
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        C0PRG.LIZIZ.LJIIJ(LinkMonitorData.ApiGetSongWaitingList, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, c12m5.logId, new JSONObject());
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(c12m5);
        function1.invoke(c12m5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Throwable th = (Throwable) obj;
        C0PRG.LIZIZ.LJI(LinkMonitorData.ApiGetSongWaitingList, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, th, new JSONObject());
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        C0PRG.LIZIZ.LJIIJ(LinkMonitorData.ApiWanToSingSongList, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, c12m5.logId, new JSONObject());
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(c12m5);
        function1.invoke(c12m5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Throwable th = (Throwable) obj;
        C0PRG.LIZIZ.LJI(LinkMonitorData.ApiWanToSingSongList, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, th, new JSONObject());
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Throwable th = (Throwable) obj;
        C649390PSk.LIZ(LinkMonitorData.ApiKtvListActivityStatus, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, th);
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Throwable th = (Throwable) obj;
        C649390PSk.LIZ(LinkMonitorData.ApiGetHighScoreSongList, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, th);
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Throwable th = (Throwable) obj;
        C0PRG.LIZIZ.LJI(LinkMonitorData.ApiGetOrderedSongList, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, th, new JSONObject());
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) throws JSONException {
        int size;
        C12M5 c12m5 = (C12M5) obj;
        JSONObject jSONObject = new JSONObject();
        List<SungSongInfo> sungSongInfos = ((GetSungSongListResponse) c12m5.LIZJ).getSungSongInfos();
        if (sungSongInfos != null) {
            size = sungSongInfos.size();
        } else {
            size = 0;
        }
        jSONObject.put("count", size);
        C0PRG.LIZIZ.LJIIJ(LinkMonitorData.ApiGetOrderedSongList, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, c12m5.logId, jSONObject);
        ((Function1) aLambdaS34S0100100_5.l0).invoke(c12m5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Throwable th = (Throwable) obj;
        C0PRG.LIZIZ.LJI(LinkMonitorData.ApiGetOrderedSongList, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, th, new JSONObject());
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        C0PRG.LIZIZ.LJIIJ(LinkMonitorData.ApiJumpRealTimeChorusRoom, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, c12m5.logId, new JSONObject());
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(c12m5);
        function1.invoke(c12m5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Throwable th = (Throwable) obj;
        C0PRG.LIZIZ.LJI(LinkMonitorData.ApiJumpRealTimeChorusRoom, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, th, new JSONObject());
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Throwable th = (Throwable) obj;
        ((KtvComponentAudienceLogicWidget) aLambdaS34S0100100_5.l0).e = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvComponentAudienceLogicWidget: fetchKtvComponentSetting, failure, logId=");
        sb.append(C269830Ab4.LIZJ(th));
        ALogger.w("KtvComponent_MergeMode", StringBuilderCache.release(sb));
        C0PRG.LIZIZ.LJI(LinkMonitorData.APIGetKtvComponentSetting, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, th, new JSONObject());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvComponentSingleBroadcastStrategy: add_song_prepare_apply_permit, failure, logId=");
        sb.append(C269830Ab4.LIZJ(th));
        ALogger.w("KtvComponent_MergeMode", StringBuilderCache.release(sb));
        ExceptionUtils.handleException(((KtvComponentSingleBroadcastStrategy) aLambdaS34S0100100_5.l0).a.getContext(), th);
        C0PRG.LIZIZ.LJI(LinkMonitorData.ApiAddSongPrepareApplyPermit, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, th, new JSONObject());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        C0PRG.LIZIZ.LJIIJ(LinkMonitorData.APIUpdateKtvComponentSetting, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, c12m5.logId, new JSONObject());
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(c12m5);
        function1.invoke(c12m5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Throwable th = (Throwable) obj;
        C0PRG.LIZIZ.LJI(LinkMonitorData.APIUpdateKtvComponentSetting, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, th, new JSONObject());
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        C0PRG.LIZIZ.LJIIJ(LinkMonitorData.APIUpdateKtvComponentSetting, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, c12m5.logId, new JSONObject());
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(c12m5);
        function1.invoke(c12m5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Throwable th = (Throwable) obj;
        C0PRG.LIZIZ.LJI(LinkMonitorData.APIUpdateKtvComponentSetting, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, th, new JSONObject());
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        ToastUtil.centerToast("获取群信息失败");
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getGroupInfo error");
        sb.append(", invoke class :");
        sb.append(KtvGroupViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
        C0PRG.LIZIZ.LJI(LinkMonitorData.ApiGetGroupInfo, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, (Throwable) obj, new JSONObject());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Throwable th = (Throwable) obj;
        C649390PSk.LIZ(LinkMonitorData.ApiListenSongList, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, th);
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        C0PRG.LIZIZ.LJIIJ(LinkMonitorData.ApiGetUserWeeklyHotRankPos, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, c12m5.logId, new JSONObject());
        KtvUserWeeklyHotRankResponse ktvUserWeeklyHotRankResponse = (KtvUserWeeklyHotRankResponse) c12m5.LIZJ;
        if (ktvUserWeeklyHotRankResponse != null) {
            final int rank = ktvUserWeeklyHotRankResponse.getRank();
            KtvRoomViewModel ktvRoomViewModel = (KtvRoomViewModel) aLambdaS34S0100100_5.l0;
            ktvRoomViewModel.i.postValue(Integer.valueOf(rank));
            C307640Bux.LIZIZ(ktvRoomViewModel.g, new Function1<KtvMicLabelAnimData, KtvMicLabelAnimData>() { // from class: com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel$getKtvUserWeeklyHotRank$1$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ KtvMicLabelAnimData invoke(KtvMicLabelAnimData ktvMicLabelAnimData) {
                    KtvMicLabelAnimData setState = ktvMicLabelAnimData;
                    Intrinsics.checkNotNullParameter(setState, "$this$setState");
                    return KtvMicLabelAnimData.copy$default(setState, false, null, null, null, Integer.valueOf(rank), null, false, null, null, 495, null);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getSingerFollowState exception");
        sb.append(", invoke class :");
        sb.append(KtvRoomViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
        C0PRG.LIZIZ.LJI(LinkMonitorData.ApiGetUserFollowRelation, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, (Throwable) obj, new JSONObject());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) throws JSONException {
        long versionId;
        C12M5 c12m5 = (C12M5) obj;
        LinkmicSubtitleBusinessWidget linkmicSubtitleBusinessWidget = (LinkmicSubtitleBusinessWidget) aLambdaS34S0100100_5.l0;
        IAudioSubtitleOpenResponse iAudioSubtitleOpenResponse = (IAudioSubtitleOpenResponse) c12m5.LIZJ;
        if (iAudioSubtitleOpenResponse != null) {
            versionId = iAudioSubtitleOpenResponse.getVersionId();
        } else {
            versionId = 0;
        }
        linkmicSubtitleBusinessWidget.f = versionId;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long id = ((LinkmicSubtitleBusinessWidget) aLambdaS34S0100100_5.l0).getRoom().getId();
        long j = aLambdaS34S0100100_5.j1;
        Intrinsics.checkNotNull(c12m5);
        talkRoomBusinessFullLinkMonitor.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("room_id", id);
        TalkRoomBusinessFullLinkMonitor.LJJLIIIIJ(LinkMonitorData.AudioSubtitleOepnMonitorData, TalkRoomBusinessFullLinkMonitor.LJIIIZ(j), c12m5.logId, jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Throwable th = (Throwable) obj;
        int iLIZ = C0B9E.LIZ(th);
        String strLIZIZ = C0B9E.LIZIZ(th);
        C652520Pbr.LIZ.LJI(LinkMonitorData.ApiSoloKtvGetPersonalKaraokeMediaInfo, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, th, new JSONObject());
        ((Function3) aLambdaS34S0100100_5.l0).invoke(null, Integer.valueOf(iLIZ), strLIZIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestPersonalKaraokeMediaInfo error,");
        sb.append(th.getMessage());
        ALogger.e("PracticeSongModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) throws JSONException {
        C941030aUE c941030aUE = (C941030aUE) obj;
        long jCurrentTimeMillis = System.currentTimeMillis();
        BackupSeiProducer2 backupSeiProducer2 = (BackupSeiProducer2) aLambdaS34S0100100_5.l0;
        if (jCurrentTimeMillis - backupSeiProducer2.LJ > BackupSeiProducer2.LJII) {
            C936660aNB c936660aNB = backupSeiProducer2.LIZ;
            long j = aLambdaS34S0100100_5.j1;
            String logId = c941030aUE.logId;
            Intrinsics.checkNotNullExpressionValue(logId, "logId");
            c936660aNB.getClass();
            long jCurrentTimeMillis2 = System.currentTimeMillis() - j;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("log_id", logId);
            jSONObject.put("duration", jCurrentTimeMillis2);
            c936660aNB.LIZ(jSONObject);
            C0CKT.LJJIFFI(LinkMonitorData.BackupSeiUploadApi, null, jCurrentTimeMillis2, logId, jSONObject, 98);
            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.BackupSei, MultiTraceData$TraceEvent.BackupSei, "backup_sei_upload_success", 0, null, jSONObject, 88);
            ((BackupSeiProducer2) aLambdaS34S0100100_5.l0).LJ = System.currentTimeMillis();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) throws JSONException {
        String strLJIJJ;
        long jLJIILIIL;
        KtvMusic music;
        KtvMusic music2;
        C12M5 c12m5 = (C12M5) obj;
        GetOrderedSongListResponse getOrderedSongListResponse = (GetOrderedSongListResponse) c12m5.LIZJ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("count", getOrderedSongListResponse.getListIfs().size());
        GetOrderedSongListResponse.ListInfo listInfo = (GetOrderedSongListResponse.ListInfo) CollectionsKt___CollectionsKt.getOrNull(getOrderedSongListResponse.getListIfs(), 0);
        if (listInfo == null || (music2 = listInfo.getMusic()) == null || (strLJIJJ = music2.LJIJJ()) == null) {
            strLJIJJ = "";
        }
        jSONObject.put("first_music_title", strLJIJJ);
        GetOrderedSongListResponse.ListInfo listInfo2 = (GetOrderedSongListResponse.ListInfo) CollectionsKt___CollectionsKt.getOrNull(getOrderedSongListResponse.getListIfs(), 0);
        if (listInfo2 != null && (music = listInfo2.getMusic()) != null) {
            jLJIILIIL = music.LJIILIIL();
        } else {
            jLJIILIIL = 0;
        }
        jSONObject.put("first_music_id", jLJIILIIL);
        C0PRG.LIZIZ.LJIIJ(LinkMonitorData.ApiGetOrderedSongList, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, c12m5.logId, jSONObject);
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(c12m5);
        function1.invoke(c12m5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getKtvGroupUser error ");
        sb.append(th.getMessage());
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append("KtvGroupListDialogFragment");
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        C0PRG.LIZIZ.LJI(LinkMonitorData.ApiGetLinkmicGroupUser, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, th, new JSONObject());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Boolean audienceSingEnable;
        C12M5 c12m5 = (C12M5) obj;
        C0PRG.LIZIZ.LJIIJ(LinkMonitorData.APIGetKtvComponentSetting, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, c12m5.logId, new JSONObject());
        C650330PWa.n.getClass();
        MutableLiveData mutableLiveDataLIZIZ = C268680AYd.LIZIZ();
        if (mutableLiveDataLIZIZ != null) {
            C307640Bux.LIZIZ(mutableLiveDataLIZIZ, new ALambdaS889S0100000_5(c12m5, (C12M5<KtvComponentSetting>) 149));
        }
        ((KtvComponentAnchorLogicWidget) aLambdaS34S0100100_5.l0).vh("room_continue", ((KtvComponentSetting) c12m5.LIZJ).getAudienceSingEnable(), false, null, null, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvComponentAnchorLogicWidget: fetchKtvComponentSetting, success, audienceSingEnable=");
        KtvComponentSetting ktvComponentSetting = (KtvComponentSetting) c12m5.LIZJ;
        if (ktvComponentSetting != null) {
            audienceSingEnable = ktvComponentSetting.getAudienceSingEnable();
        } else {
            audienceSingEnable = null;
        }
        sb.append(audienceSingEnable);
        sb.append(", logId=");
        sb.append(c12m5.logId);
        ALogger.w("KtvComponent_MergeMode", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJIILIIL = C313670CBe.LIZJ().LJIILIIL();
        if (interfaceC1162204ZtLJIILIIL != null) {
            interfaceC1162204ZtLJIILIIL.setValue(Boolean.TRUE);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvComponentSingleBroadcastStrategy: add_song_prepare_apply, success, logId=");
        sb.append(c12m5.logId);
        ALogger.w("KtvComponent_MergeMode", StringBuilderCache.release(sb));
        ((KtvComponentSingleBroadcastStrategy) aLambdaS34S0100100_5.l0).c = true;
        C0C58.LJIIL().LJJIJIL = 114;
        C0PRG.LIZIZ.LJIIJ(LinkMonitorData.ApiAddSongPrepareApply, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, c12m5.logId, new JSONObject());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) throws JSONException {
        C12M5 c12m5 = (C12M5) obj;
        C0PRG.LIZIZ.LJIIJ(LinkMonitorData.APIUpdateKtvComponentSetting, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, c12m5.logId, new JSONObject());
        String logId = c12m5.logId;
        Boolean multiChorusEnable = ((UpdateMultiChorusSettingResponse) c12m5.LIZJ).getMultiChorusEnable();
        Intrinsics.checkNotNullParameter(logId, "logId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("logId", logId);
        if (multiChorusEnable != null) {
            jSONObject.put("chorusEnable", multiChorusEnable.booleanValue());
        }
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.KTV, MultiTraceData$TraceEvent.KtvFeatureSwitch, "ktvChorusSetting", 0, null, jSONObject, 88);
        Function1 function1 = (Function1) aLambdaS34S0100100_5.l0;
        Intrinsics.checkNotNull(c12m5);
        function1.invoke(c12m5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Throwable th = (Throwable) obj;
        String strValueOf = String.valueOf(th.getMessage());
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strValueOf);
        sb.append(", invoke class :");
        sb.append(KtvGroupViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
        C0PRG.LIZIZ.LJI(LinkMonitorData.ApiGroupInvite, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, th, new JSONObject());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getKtvSingingHotResult exception: ");
        sb.append(th.getStackTrace());
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(KtvRoomAnchorController.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        C0PRG.LIZIZ.LJI(LinkMonitorData.ApiGetSingingHotResult, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, th, new JSONObject());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Boolean boolValueOf;
        GetUserFollowRelationResponse getUserFollowRelationResponse;
        C12M5 c12m5 = (C12M5) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getSingerFollowState, isFollow: ");
        if (c12m5 != null && (getUserFollowRelationResponse = (GetUserFollowRelationResponse) c12m5.LIZJ) != null) {
            boolValueOf = Boolean.valueOf(getUserFollowRelationResponse.isFollow());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(KtvRoomViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        C0PRG.LIZIZ.LJIIJ(LinkMonitorData.ApiGetUserFollowRelation, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, c12m5.logId, new JSONObject());
        ((KtvRoomViewModel) aLambdaS34S0100100_5.l0).l.setValue(Boolean.valueOf(((GetUserFollowRelationResponse) c12m5.LIZJ).isFollow()));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        long curSongHot;
        int curSongLevel;
        C12M5 c12m5 = (C12M5) obj;
        C0PRG.LIZIZ.LJIIJ(LinkMonitorData.ApiGetUserSongContributorRank, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, c12m5.logId, new JSONObject());
        KtvUserSingingHotMessage ktvUserSingingHotMessage = new KtvUserSingingHotMessage();
        KtvUserSongContributorRankResponse ktvUserSongContributorRankResponse = (KtvUserSongContributorRankResponse) c12m5.LIZJ;
        if (ktvUserSongContributorRankResponse != null) {
            curSongHot = ktvUserSongContributorRankResponse.getCurSongHot();
        } else {
            curSongHot = 0;
        }
        ktvUserSingingHotMessage.hot = curSongHot;
        KtvUserSongContributorRankResponse ktvUserSongContributorRankResponse2 = (KtvUserSongContributorRankResponse) c12m5.LIZJ;
        if (ktvUserSongContributorRankResponse2 != null) {
            curSongLevel = (int) ktvUserSongContributorRankResponse2.getCurSongLevel();
        } else {
            curSongLevel = 0;
        }
        ktvUserSingingHotMessage.hotLevel = curSongLevel;
        ktvUserSingingHotMessage.hotStatus = KtvUserSingingHotMessage.FIRST_ENTER_FLAG;
        ((KtvRoomViewModel) aLambdaS34S0100100_5.l0).j.postValue(new C0AYT(ktvUserSingingHotMessage.hotStatus, ktvUserSingingHotMessage.hotLevel, ktvUserSingingHotMessage.hot));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        String templateStr;
        C660770PpA c660770PpA;
        C12M5 c12m5 = (C12M5) obj;
        C652520Pbr.LIZ.LJIIJ(LinkMonitorData.ApiSoloKtvGetTemplateList, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, c12m5.logId, new JSONObject());
        ((PracticeSongViewModel) aLambdaS34S0100100_5.l0).y.setValue(Boolean.FALSE);
        try {
            ArrayList arrayList = new ArrayList();
            List<TemplateResponseData> templateList = ((TemplateListResponseData) c12m5.LIZJ).getTemplateList();
            if (templateList != null) {
                for (TemplateResponseData templateResponseData : templateList) {
                    if (templateResponseData != null && (templateStr = templateResponseData.getTemplateStr()) != null && (c660770PpA = (C660770PpA) GsonHelper.get().fromJson(templateStr, C660770PpA.class)) != null) {
                        arrayList.add(c660770PpA);
                    }
                }
            }
            new TemplateResourceDownloader().LIZIZ(arrayList);
            C653580PdZ.G.getClass();
            C652510Pbq.LIZ().C = arrayList;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.sol.vie1.PracticeSongViewModel$preloadTemplateList$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("parse|download res template error, ");
            sb.append(Log.getStackTraceString(e));
            ALogger.e("PracticeSongViewModel", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        Map<Long, GroupData> group_data_map;
        GroupData groupData;
        C297120Bdz c297120Bdz;
        String string;
        TextView textView;
        C12M5 c12m5 = (C12M5) obj;
        InGroupInfoResponse inGroupInfoResponse = (InGroupInfoResponse) c12m5.LIZJ;
        if (inGroupInfoResponse != null && (group_data_map = inGroupInfoResponse.getGroup_data_map()) != null && (groupData = group_data_map.get(Long.valueOf(((KtvGroupListDialogFragment) aLambdaS34S0100100_5.l0).getGroupIds()))) != null) {
            Context context = ((KtvGroupListDialogFragment) aLambdaS34S0100100_5.l0).getContext();
            if (context != null && (string = context.getString(R.string.__res_0x7f119e43, Long.valueOf(groupData.getCount()))) != null && (textView = ((KtvGroupListDialogFragment) aLambdaS34S0100100_5.l0).mTitleView) != null) {
                textView.setText(string);
            }
            List<GroupUser> group_users = groupData.getGroup_users();
            if (group_users != null) {
                RecyclerView recyclerView = ((KtvGroupListDialogFragment) aLambdaS34S0100100_5.l0).mUserList;
                RecyclerView.Adapter adapter = null;
                if (recyclerView != null) {
                    adapter = recyclerView.getAdapter();
                }
                if ((adapter instanceof C297120Bdz) && (c297120Bdz = (C297120Bdz) adapter) != null) {
                    c297120Bdz.a.clear();
                    c297120Bdz.a.addAll(group_users);
                    c297120Bdz.notifyDataSetChanged();
                }
            }
            KtvLoggerHelper.LJJJJLI("livesdk_live_show", MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from_merge", "chat"), TuplesKt.to("enter_method", "ktv_fiend_live_link")));
            C0PRG.LIZIZ.LJIIJ(LinkMonitorData.ApiGetLinkmicGroupUser, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, c12m5.logId, new JSONObject());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyGl1;
        Integer openSource;
        InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ;
        C310440BzT value;
        C12M5 c12m5 = (C12M5) obj;
        ((KtvComponentAudienceLogicWidget) aLambdaS34S0100100_5.l0).e = false;
        C0PRG.LIZIZ.LJIIJ(LinkMonitorData.APIGetKtvComponentSetting, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, c12m5.logId, new JSONObject());
        C0C62 c0c62LJI = C309360Bxj.LJI((KtvComponentAudienceLogicWidget) aLambdaS34S0100100_5.l0);
        if (c0c62LJI != null && (interfaceC1702406epLJIJ = c0c62LJI.LJIJ()) != null && (value = interfaceC1702406epLJIJ.getValue()) != null) {
            value.Zk1(21);
        }
        C650330PWa c650330PWa = ((KtvComponentAudienceLogicWidget) aLambdaS34S0100100_5.l0).g;
        Boolean audienceSingEnable = null;
        if (c650330PWa != null && (interfaceC1162704ZyGl1 = c650330PWa.gl1()) != null) {
            KtvComponentSetting ktvComponentSetting = (KtvComponentSetting) c12m5.LIZJ;
            if (ktvComponentSetting != null) {
                openSource = ktvComponentSetting.getOpenSource();
            } else {
                openSource = null;
            }
            interfaceC1162704ZyGl1.setValue(openSource);
        }
        C650330PWa.n.getClass();
        MutableLiveData mutableLiveDataLIZIZ = C268680AYd.LIZIZ();
        if (mutableLiveDataLIZIZ != null) {
            C307640Bux.LIZIZ(mutableLiveDataLIZIZ, new ALambdaS889S0100000_5(c12m5, (C12M5<KtvComponentSetting>) 165));
        }
        KtvComponentAudienceLogicWidget.Jg((KtvComponentAudienceLogicWidget) aLambdaS34S0100100_5.l0, ((KtvComponentSetting) c12m5.LIZJ).getAudienceSingEnable());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvComponentAudienceLogicWidget: fetchKtvComponentSetting, success, audienceSingEnable=");
        KtvComponentSetting ktvComponentSetting2 = (KtvComponentSetting) c12m5.LIZJ;
        if (ktvComponentSetting2 != null) {
            audienceSingEnable = ktvComponentSetting2.getAudienceSingEnable();
        }
        sb.append(audienceSingEnable);
        sb.append(", logId=");
        sb.append(c12m5.logId);
        ALogger.w("KtvComponent_MergeMode", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$86(kotlin.jvm.internal.ALambdaS34S0100100_5 r14, java.lang.Object r15) {
        /*
            X.12M5 r15 = (X.C12M5) r15
            DATA r5 = r15.LIZJ
            com.bytedance.android.live.ktv.common.model.api.KtvSingingChallengeOptionParamsResponse r5 = (com.bytedance.android.live.ktv.common.model.api.KtvSingingChallengeOptionParamsResponse) r5
            java.lang.Object r6 = r14.l0
            com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.vm.KtvChallengeSettingViewModel r6 = (com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.vm.KtvChallengeSettingViewModel) r6
            r6.d = r5
            r10 = 0
            if (r5 == 0) goto L54
            com.bytedance.android.livesdk.message.model.KtvChallengeTypeConfig r0 = r5.getDefaultChallengeTypeConfig()
            if (r0 == 0) goto L54
            java.lang.Integer r13 = r0.getKtvChallengeType()
        L19:
            com.bytedance.android.livesdk.message.model.KtvChallengeTypeConfig r0 = r5.getDefaultChallengeTypeConfig()
            if (r0 == 0) goto L2b
            java.util.List r0 = r0.getChallengeScoreList()
            if (r0 == 0) goto L2b
            java.lang.Object r10 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            java.lang.Long r10 = (java.lang.Long) r10
        L2b:
            java.util.ArrayList<X.0AYf> r0 = r6.b
            java.util.Iterator r4 = r0.iterator()
            r12 = 0
            r3 = 0
            r11 = 0
        L34:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L58
            java.lang.Object r0 = r4.next()
            int r2 = r3 + 1
            if (r3 >= 0) goto L45
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L45:
            X.0AYf r0 = (X.C268700AYf) r0
            if (r13 == 0) goto L52
            int r1 = r0.LIZ
            int r0 = r13.intValue()
            if (r1 != r0) goto L52
            r11 = r3
        L52:
            r3 = r2
            goto L34
        L54:
            r13 = r10
            if (r5 == 0) goto L2b
            goto L19
        L58:
            r9 = -1
            if (r5 == 0) goto L94
            com.bytedance.android.livesdk.message.model.KtvChallengeTypeConfig r0 = r5.getDefaultChallengeTypeConfig()
            if (r0 == 0) goto L94
            java.util.List r0 = r0.getChallengeScoreList()
            if (r0 == 0) goto L94
            java.util.Iterator r8 = r0.iterator()
            r7 = -1
        L6c:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L92
            java.lang.Object r0 = r8.next()
            int r5 = r12 + 1
            if (r12 >= 0) goto L7d
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L7d:
            java.lang.Number r0 = (java.lang.Number) r0
            long r3 = r0.longValue()
            if (r13 == 0) goto L90
            if (r10 == 0) goto L90
            long r1 = r10.longValue()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L90
            r7 = r12
        L90:
            r12 = r5
            goto L6c
        L92:
            if (r7 != r9) goto Laf
        L94:
            if (r13 == 0) goto Lae
            if (r10 == 0) goto Lae
            long r2 = r10.longValue()
            int r0 = r13.intValue()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r6.c = r0
        Lae:
            r7 = 3
        Laf:
            androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.Integer, java.lang.Integer>> r2 = r6.a
            java.lang.Integer r1 = java.lang.Integer.valueOf(r11)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r2.setValue(r0)
            X.0PRG r2 = X.C0PRG.LIZIZ
            com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData r3 = com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData.ApiGetSingingChallengeOption
            long r4 = java.lang.System.currentTimeMillis()
            long r0 = r14.j1
            long r4 = r4 - r0
            java.lang.String r6 = r15.logId
            org.json.JSONObject r7 = new org.json.JSONObject
            r7.<init>()
            r2.LJIIJ(r3, r4, r6, r7)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS34S0100100_5.invoke$86(kotlin.jvm.internal.ALambdaS34S0100100_5, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS34S0100100_5 aLambdaS34S0100100_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        C0PRG.LIZIZ.LJIIJ(LinkMonitorData.ApiGetSingingHotResult, System.currentTimeMillis() - aLambdaS34S0100100_5.j1, c12m5.logId, new JSONObject());
        GetKtvSingingHotResultResponse getKtvSingingHotResultResponse = (GetKtvSingingHotResultResponse) c12m5.LIZJ;
        C297100Bdx c297100Bdx = new C297100Bdx(getKtvSingingHotResultResponse.getHot(), getKtvSingingHotResultResponse.getRank(), getKtvSingingHotResultResponse.getRankType(), getKtvSingingHotResultResponse.getUser(), getKtvSingingHotResultResponse.getSongId(), getKtvSingingHotResultResponse.getSongTitle(), getKtvSingingHotResultResponse.getContributorCount(), ((KtvRoomAnchorController) aLambdaS34S0100100_5.l0).LJIIL / 1000);
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null) {
            ktvContextLJI.Ol1(c297100Bdx);
        }
        Observable observableSubscribeOn = Observable.create(new AOSubscribeS359S0200000_6(getKtvSingingHotResultResponse, (KtvRoomAnchorController) aLambdaS34S0100100_5.l0, 0)).subscribeOn(Schedulers.computation());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        RxUtilKt.LJ(observableSubscribeOn).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS899S0100000_15((KtvRoomAnchorController) aLambdaS34S0100100_5.l0, 598), 42), new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5((KtvRoomAnchorController) aLambdaS34S0100100_5.l0, 191), 42));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0000: IPUT (r6 I:int), (r2 I:kotlin.jvm.internal.ALambdaS34S0100100_5) (LINE:50462720) kotlin.jvm.internal.ALambdaS34S0100100_5.$t int, block:B:2:0x0000 */
    public ALambdaS34S0100100_5(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l0 = objectRef;
        this.j1 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S0100100_5(TalkRoomBaseDynamicEmoji talkRoomBaseDynamicEmoji, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = talkRoomBaseDynamicEmoji;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S0100100_5(BackupSeiProducer2 backupSeiProducer2, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = backupSeiProducer2;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S0100100_5(KtvComponentSingleBroadcastStrategy ktvComponentSingleBroadcastStrategy, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = ktvComponentSingleBroadcastStrategy;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S0100100_5(KtvGroupViewModel ktvGroupViewModel, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = ktvGroupViewModel;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S0100100_5(KtvRoomAnchorController ktvRoomAnchorController, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = ktvRoomAnchorController;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S0100100_5(KtvRoomViewModel ktvRoomViewModel, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = ktvRoomViewModel;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S0100100_5(LinkmicSubtitleBusinessWidget linkmicSubtitleBusinessWidget, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = linkmicSubtitleBusinessWidget;
        this.j1 = j;
    }
}
