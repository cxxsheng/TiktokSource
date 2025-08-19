package kotlin.jvm.internal;

import X.AbstractC1443570nYm;
import X.AbstractC21084817Wh;
import X.AbstractC21117617dj;
import X.C12M5;
import X.C1484260ocP;
import X.C1485840oex;
import X.C1579780r6T;
import X.C1579790r6U;
import X.C1640920sh5;
import X.C1649330sue;
import X.C1684106bs;
import X.C17C4;
import X.C17HW;
import X.C17JB;
import X.C17JK;
import X.C17OO;
import X.C17OQ;
import X.C17RM;
import X.C17S9;
import X.C17SR;
import X.C17SY;
import X.C17UP;
import X.C17UQ;
import X.C17UR;
import X.C17US;
import X.C17UT;
import X.C17UU;
import X.C17UV;
import X.C17X2;
import X.C17XG;
import X.C17XP;
import X.C18AN;
import X.C21043517Gk;
import X.C21068617Qb;
import X.C21071617Rf;
import X.C21072517Ro;
import X.C21073217Rv;
import X.C21073517Ry;
import X.C21074217Sf;
import X.C21075417Sr;
import X.C21079017Ub;
import X.C21079117Uc;
import X.C21079517Ug;
import X.C21079717Ui;
import X.C21080817Ut;
import X.C21080917Uu;
import X.C21085317Wm;
import X.C21085917Ws;
import X.C21090317Yk;
import X.C21090517Ym;
import X.C21108717cI;
import X.C21117517di;
import X.C21119217dz;
import X.C21198317qk;
import X.C21207217sB;
import X.C21207517sE;
import X.C21248617yr;
import X.C212811189u;
import X.C2480609h3;
import X.C2498909k0;
import X.C2499109k2;
import X.C2563109uM;
import X.C307790BvC;
import X.C659610PnI;
import X.C941030aUE;
import X.C967580bB3;
import X.InterfaceC1616790s4A;
import X.InterfaceC1641530si4;
import X.InterfaceC1641620siD;
import X.InterfaceC21092517Zg;
import X.InterfaceC21101017b3;
import X.InterfaceC21101517b8;
import X.InterfaceC21107017c1;
import X.InterfaceC289520BGh;
import X.InterfaceC792240Uvj;
import X.InterfaceC908870ZeM;
import android.animation.Animator;
import android.os.SystemClock;
import android.view.View;
import android.widget.Switch;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.anya.BaseMVIViewModel;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IGradeBuffInfo;
import com.bytedance.android.live.broadcast.AnnouncementDataSource;
import com.bytedance.android.live.broadcast.viewmodel.AnnounceGlobalSettingViewModel;
import com.bytedance.android.live.broadcast.viewmodel.AnnounceSettingViewModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.profit.fansclub.backend.IGetFansclubHomepageResult;
import com.bytedance.android.live.profit.fansclub.widget.entrance.data.EntranceDataSource;
import com.bytedance.android.live.profit.fansclub.widget.entrance.facade.EntranceMVIFacade;
import com.bytedance.android.live.profit.format.voicechat.model.IVoiceChatBootConfig;
import com.bytedance.android.live.profit.format.voicechat.model.IVoiceChatCloseData;
import com.bytedance.android.live.profit.format.voicechat.model.IVoiceChatStartInfo;
import com.bytedance.android.live.profit.lottery.ICheckUserRightResult;
import com.bytedance.android.live.profit.lottery.ILotteryInfo;
import com.bytedance.android.live.profit.lottery.LotteryAction;
import com.bytedance.android.live.profit.lottery.LotteryState;
import com.bytedance.android.live.profit.lottery.ParticipateStatus;
import com.bytedance.android.live.profit.privilege.model.paygrade.PayGrade;
import com.bytedance.android.live.profit.redpacket.RedPacket;
import com.bytedance.android.live.profit.redpacket.RedPacketAction;
import com.bytedance.android.live.profit.redpacket.RedPacketApiDataSource;
import com.bytedance.android.live.profit.redpacket.RedPacketState;
import com.bytedance.android.live.profit.redpacket.RedPacketUtilsKt;
import com.bytedance.android.live.profit.redpacket.RedpacketClientIconModel;
import com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData;
import com.bytedance.android.live.profit.scoreboard.dto.CounterInfo;
import com.bytedance.android.live.profit.scoreboard.dto.GameRoundStartResponse;
import com.bytedance.android.live.profit.scoreboard.dto.GetCounterInfoResponse;
import com.bytedance.android.live.profit.taskcenter.panel.model.PanelInfo;
import com.bytedance.android.live.profit.vote.VoteState;
import com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult;
import com.bytedance.android.livesdk.gecko.offline.OfflineResourceClient;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftListViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftReceiverViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState;
import com.bytedance.android.livesdk.interactivity.medialink.intercomment.MediaInteractCommentDataContext;
import com.bytedance.android.livesdk.interactivity.medialink.ui.window.UILayout;
import com.bytedance.android.livesdk.interactivity.medialink.ui.window.WindowLayoutType;
import com.bytedance.android.livesdkapi.calendar.ICalendarManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public class AFLambdaS402S0000000_43 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(182);
    public final int $t;

    public static AFLambdaS402S0000000_43 get$arr$(int i) {
        AFLambdaS402S0000000_43 aFLambdaS402S0000000_43 = (AFLambdaS402S0000000_43) arr$.get(i);
        if (aFLambdaS402S0000000_43 != null) {
            return aFLambdaS402S0000000_43;
        }
        arr$.compareAndSet(i, null, new AFLambdaS402S0000000_43(i));
        return (AFLambdaS402S0000000_43) arr$.get(i);
    }

    public static final Object invoke$178(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        return obj;
    }

    public static final Object invoke$179(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        return obj;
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
            case 95:
                return invoke$95(this, obj);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this, obj);
            case 97:
                return invoke$97(this, obj);
            case 98:
                return invoke$98(this, obj);
            case 99:
                return invoke$99(this, obj);
            case 100:
                return invoke$100(this, obj);
            case 101:
                return invoke$101(this, obj);
            case 102:
                return invoke$102(this, obj);
            case 103:
                return invoke$103(this, obj);
            case 104:
                return invoke$104(this, obj);
            case 105:
                return invoke$105(this, obj);
            case 106:
                return invoke$106(this, obj);
            case 107:
                return invoke$107(this, obj);
            case 108:
                return invoke$108(this, obj);
            case 109:
                return invoke$109(this, obj);
            case 110:
                return invoke$110(this, obj);
            case 111:
                return invoke$111(this, obj);
            case 112:
                return invoke$112(this, obj);
            case 113:
                return invoke$113(this, obj);
            case 114:
                return invoke$114(this, obj);
            case 115:
                return invoke$115(this, obj);
            case 116:
                return invoke$116(this, obj);
            case 117:
                return invoke$117(this, obj);
            case 118:
                return invoke$118(this, obj);
            case 119:
                return invoke$119(this, obj);
            case 120:
                return invoke$120(this, obj);
            case BuildConfig.VERSION_CODE /* 121 */:
                return invoke$121(this, obj);
            case 122:
                return invoke$122(this, obj);
            case 123:
                return invoke$123(this, obj);
            case 124:
                return invoke$124(this, obj);
            case 125:
                return invoke$125(this, obj);
            case 126:
                return invoke$126(this, obj);
            case NitaOptAB.OPEN_ALL /* 127 */:
                return invoke$127(this, obj);
            case 128:
                return invoke$128(this, obj);
            case 129:
                return invoke$129(this, obj);
            case 130:
                return invoke$130(this, obj);
            case 131:
                return invoke$131(this, obj);
            case 132:
                return invoke$132(this, obj);
            case 133:
                return invoke$133(this, obj);
            case 134:
                return invoke$134(this, obj);
            case 135:
                return invoke$135(this, obj);
            case 136:
                return invoke$136(this, obj);
            case 137:
                return invoke$137(this, obj);
            case 138:
                return invoke$138(this, obj);
            case 139:
                return invoke$139(this, obj);
            case 140:
                return invoke$140(this, obj);
            case 141:
                return invoke$141(this, obj);
            case 142:
                return invoke$142(this, obj);
            case 143:
                return invoke$143(this, obj);
            case 144:
                return invoke$144(this, obj);
            case 145:
                return invoke$145(this, obj);
            case 146:
                return invoke$146(this, obj);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                return invoke$147(this, obj);
            case 148:
                return invoke$148(this, obj);
            case 149:
                return invoke$149(this, obj);
            case 150:
                return invoke$150(this, obj);
            case 151:
                return invoke$151(this, obj);
            case 152:
                return invoke$152(this, obj);
            case 153:
                return invoke$153(this, obj);
            case 154:
                return invoke$154(this, obj);
            case 155:
                return invoke$155(this, obj);
            case 156:
                return invoke$156(this, obj);
            case 157:
                return invoke$157(this, obj);
            case 158:
                return invoke$158(this, obj);
            case 159:
                return invoke$159(this, obj);
            case BalanceExecutionNormalLow.ID /* 160 */:
                return invoke$160(this, obj);
            case 161:
                return invoke$161(this, obj);
            case 162:
                return invoke$162(this, obj);
            case 163:
                return invoke$163(this, obj);
            case 164:
                return invoke$164(this, obj);
            case 165:
                return invoke$165(this, obj);
            case 166:
                return invoke$166(this, obj);
            case 167:
                return invoke$167(this, obj);
            case 168:
                return invoke$168(this, obj);
            case 169:
                return invoke$169(this, obj);
            case 170:
                return invoke$170(this, obj);
            case 171:
                return invoke$171(this, obj);
            case 172:
                return invoke$172(this, obj);
            case 173:
                return invoke$173(this, obj);
            case 174:
                return invoke$174(this, obj);
            case 175:
                return invoke$175(this, obj);
            case 176:
                return invoke$176(this, obj);
            case 177:
                return invoke$177(this, obj);
            case 178:
                return invoke$178(this, obj);
            case 179:
                return invoke$179(this, obj);
            case 180:
                return invoke$180(this, obj);
            case 181:
                return invoke$181(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS402S0000000_43(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        return ((InterfaceC21107017c1) obj).toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        return Boolean.valueOf(obj instanceof InterfaceC21101017b3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        return Boolean.valueOf(obj instanceof InterfaceC21101517b8);
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        String line = (String) obj;
        Intrinsics.checkNotNullParameter(line, "line");
        return line;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        return Boolean.valueOf(obj instanceof C21117517di);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        C17XG it = (C17XG) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        return ((AbstractC21117617dj) obj).toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        return ((AbstractC21117617dj) obj).a;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        Class it = (Class) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new AnnouncementDataSource();
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftTopViewState giftTopViewState = (GiftTopViewState) obj;
        Intrinsics.checkNotNullParameter(giftTopViewState, "<this>");
        return giftTopViewState.getBuffCardViewState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftPanelState giftPanelState = (GiftPanelState) obj;
        Intrinsics.checkNotNullParameter(giftPanelState, "<this>");
        return giftPanelState.getTopState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftTopViewState giftTopViewState = (GiftTopViewState) obj;
        Intrinsics.checkNotNullParameter(giftTopViewState, "<this>");
        return giftTopViewState.getDiyCardViewState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        Class it = (Class) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new AnnouncementDataSource();
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C21207517sE c21207517sE = new C21207517sE();
        c21207517sE.LIZJ(it);
        return c21207517sE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftPanelState giftPanelState = (GiftPanelState) obj;
        Intrinsics.checkNotNullParameter(giftPanelState, "<this>");
        return giftPanelState.getListState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftListViewState giftListViewState = (GiftListViewState) obj;
        Intrinsics.checkNotNullParameter(giftListViewState, "<this>");
        return giftListViewState.getVerticalStyleState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftPanelState giftPanelState = (GiftPanelState) obj;
        Intrinsics.checkNotNullParameter(giftPanelState, "<this>");
        return giftPanelState.getReceiverState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftReceiverViewState giftReceiverViewState = (GiftReceiverViewState) obj;
        Intrinsics.checkNotNullParameter(giftReceiverViewState, "<this>");
        return giftReceiverViewState.getMode();
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftPanelState select = (GiftPanelState) obj;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        return select.getGroupViewState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        Class it = (Class) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new AnnouncementDataSource();
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftPanelState giftPanelState = (GiftPanelState) obj;
        Intrinsics.checkNotNullParameter(giftPanelState, "<this>");
        return giftPanelState.getListState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftListViewState giftListViewState = (GiftListViewState) obj;
        Intrinsics.checkNotNullParameter(giftListViewState, "<this>");
        return giftListViewState.getVerticalStyleState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftPanelState select = (GiftPanelState) obj;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        return select.getSearchViewState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftPanelState giftPanelState = (GiftPanelState) obj;
        Intrinsics.checkNotNullParameter(giftPanelState, "<this>");
        return giftPanelState.getReceiverState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftReceiverViewState giftReceiverViewState = (GiftReceiverViewState) obj;
        Intrinsics.checkNotNullParameter(giftReceiverViewState, "<this>");
        return giftReceiverViewState.getMode();
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftPanelState select = (GiftPanelState) obj;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        return select.getTabState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftPanelState giftPanelState = (GiftPanelState) obj;
        Intrinsics.checkNotNullParameter(giftPanelState, "<this>");
        return giftPanelState.getListState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftListViewState giftListViewState = (GiftListViewState) obj;
        Intrinsics.checkNotNullParameter(giftListViewState, "<this>");
        return giftListViewState.getVerticalStyleState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftPanelState giftPanelState = (GiftPanelState) obj;
        Intrinsics.checkNotNullParameter(giftPanelState, "<this>");
        return giftPanelState.getListState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftListViewState giftListViewState = (GiftListViewState) obj;
        Intrinsics.checkNotNullParameter(giftListViewState, "<this>");
        return giftListViewState.getVerticalStyleState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        Class it = (Class) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new AnnouncementDataSource();
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftPanelState select = (GiftPanelState) obj;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        return select.getListState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftListViewState select = (GiftListViewState) obj;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        return select.getVerticalStyleState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftPanelState select = (GiftPanelState) obj;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        return select.getTabState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftPanelState giftPanelState = (GiftPanelState) obj;
        Intrinsics.checkNotNullParameter(giftPanelState, "<this>");
        return giftPanelState.getListState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftListViewState giftListViewState = (GiftListViewState) obj;
        Intrinsics.checkNotNullParameter(giftListViewState, "<this>");
        return giftListViewState.getVerticalStyleState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftPanelState select = (GiftPanelState) obj;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        return select.getSearchViewState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftPanelState select = (GiftPanelState) obj;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        return select.getTabState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftPanelState giftPanelState = (GiftPanelState) obj;
        Intrinsics.checkNotNullParameter(giftPanelState, "<this>");
        return giftPanelState.getListState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftListViewState giftListViewState = (GiftListViewState) obj;
        Intrinsics.checkNotNullParameter(giftListViewState, "<this>");
        return giftListViewState.getVerticalStyleState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftPanelState select = (GiftPanelState) obj;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        return select.getTabState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftPanelState select = (GiftPanelState) obj;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        return select.getTopState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftPanelState select = (GiftPanelState) obj;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        return select.getTabState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftPanelState giftPanelState = (GiftPanelState) obj;
        Intrinsics.checkNotNullParameter(giftPanelState, "<this>");
        return giftPanelState.getListState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftListViewState giftListViewState = (GiftListViewState) obj;
        Intrinsics.checkNotNullParameter(giftListViewState, "<this>");
        return giftListViewState.getVerticalStyleState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftPanelState select = (GiftPanelState) obj;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        return select.getSearchViewState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftPanelState giftPanelState = (GiftPanelState) obj;
        Intrinsics.checkNotNullParameter(giftPanelState, "<this>");
        return giftPanelState.getListState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftListViewState giftListViewState = (GiftListViewState) obj;
        Intrinsics.checkNotNullParameter(giftListViewState, "<this>");
        return giftListViewState.getVerticalStyleState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftPanelState giftPanelState = (GiftPanelState) obj;
        Intrinsics.checkNotNullParameter(giftPanelState, "<this>");
        return giftPanelState.getListState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftListViewState giftListViewState = (GiftListViewState) obj;
        Intrinsics.checkNotNullParameter(giftListViewState, "<this>");
        return giftListViewState.getVerticalStyleState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftPanelState giftPanelState = (GiftPanelState) obj;
        Intrinsics.checkNotNullParameter(giftPanelState, "<this>");
        return giftPanelState.getListState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftListViewState giftListViewState = (GiftListViewState) obj;
        Intrinsics.checkNotNullParameter(giftListViewState, "<this>");
        return giftListViewState.getVerticalStyleState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftPanelState giftPanelState = (GiftPanelState) obj;
        Intrinsics.checkNotNullParameter(giftPanelState, "<this>");
        return giftPanelState.getListState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftListViewState giftListViewState = (GiftListViewState) obj;
        Intrinsics.checkNotNullParameter(giftListViewState, "<this>");
        return giftListViewState.getVerticalStyleState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftPanelState giftPanelState = (GiftPanelState) obj;
        Intrinsics.checkNotNullParameter(giftPanelState, "<this>");
        return giftPanelState.getListState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftListViewState giftListViewState = (GiftListViewState) obj;
        Intrinsics.checkNotNullParameter(giftListViewState, "<this>");
        return giftListViewState.getVerticalStyleState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftPanelState select = (GiftPanelState) obj;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        return select.getSearchViewState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftPanelState giftPanelState = (GiftPanelState) obj;
        Intrinsics.checkNotNullParameter(giftPanelState, "<this>");
        return giftPanelState.getListState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftListViewState giftListViewState = (GiftListViewState) obj;
        Intrinsics.checkNotNullParameter(giftListViewState, "<this>");
        return giftListViewState.getVerticalStyleState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftPanelState select = (GiftPanelState) obj;
        Intrinsics.checkNotNullParameter(select, "$this$select");
        return select.getTabState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftPanelState giftPanelState = (GiftPanelState) obj;
        Intrinsics.checkNotNullParameter(giftPanelState, "<this>");
        return giftPanelState.getListState();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        C941030aUE it = (C941030aUE) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (C967580bB3) it.data;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftListViewState giftListViewState = (GiftListViewState) obj;
        Intrinsics.checkNotNullParameter(giftListViewState, "<this>");
        return giftListViewState.getVerticalStyleState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        ALogger.e("zsben", "link so success");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        ExtraResponse it = (ExtraResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (C2498909k0) it.LIZJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        ExtraResponse it = (ExtraResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (C2480609h3) it.LIZJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        ExtraResponse it = (ExtraResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (C2499109k2) it.LIZJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        ExtraResponse it = (ExtraResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (C2563109uM) it.LIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        UILayout it = (UILayout) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        WindowLayoutType it = (WindowLayoutType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        C307790BvC it = (C307790BvC) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZLLL = C1684106bs.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        C307790BvC it = (C307790BvC) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZLLL = C1684106bs.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        ExtraResponse it = (ExtraResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (IGetFansclubHomepageResult) it.LIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        IndexedValue it = (IndexedValue) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        ExtraResponse it = (ExtraResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (C17XP) it.LIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        ExtraResponse it = (ExtraResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (IVoiceChatCloseData) it.LIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        ExtraResponse it = (ExtraResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (IVoiceChatBootConfig) it.LIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        ExtraResponse it = (ExtraResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (IVoiceChatStartInfo) it.LIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        RedpacketClientIconModel iconModel = (RedpacketClientIconModel) obj;
        Intrinsics.checkNotNullParameter(iconModel, "iconModel");
        iconModel.LJIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        RedpacketClientIconModel iconModel = (RedpacketClientIconModel) obj;
        Intrinsics.checkNotNullParameter(iconModel, "iconModel");
        iconModel.LJFF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        RedpacketClientIconModel iconModel = (RedpacketClientIconModel) obj;
        Intrinsics.checkNotNullParameter(iconModel, "iconModel");
        iconModel.showNormalState();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        ExtraResponse resp = (ExtraResponse) obj;
        Intrinsics.checkNotNullParameter(resp, "resp");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        ExtraResponse it = (ExtraResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ((ILuckyBoxReceiveResult) it.LIZJ).getReceiveInfo();
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        C21074217Sf it = (C21074217Sf) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        return Boolean.valueOf(((C21119217dz) obj).LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        C17S9 it = (C17S9) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return RedPacketUtilsKt.LIZJ(it.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        List userPackets = (List) obj;
        Intrinsics.checkNotNullParameter(userPackets, "userPackets");
        return new C17S9(userPackets);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        RedPacket it = (RedPacket) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getState().getInfo();
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        RedPacketState it = (RedPacketState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(C21075417Sr.LIZ(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        C21074217Sf it = (C21074217Sf) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        C21074217Sf it = (C21074217Sf) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        ALogger.d("RedpacketClientIconModel", "entryView onLoadSuccess");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        ALogger.d("RedpacketClientIconModel", "short touch onLoadSuccess");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (GetCounterInfoResponse) it.LIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (GameRoundStartResponse) it.LIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        C21198317qk.LIZ(R.string.__res_0x7f11ae8a, 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        final C17C4 it = (C17C4) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new InterfaceC908870ZeM(it) { // from class: X.17Cp
            public final C17C4 LIZ;

            @Override // X.InterfaceC908870ZeM
            public final int Ab() {
                return this.LIZ.LIZ;
            }

            @Override // X.InterfaceC908870ZeM
            public final int getIconId() {
                return this.LIZ.LIZLLL;
            }

            @Override // X.InterfaceC908870ZeM
            public final int zb() {
                return this.LIZ.LJ;
            }

            @Override // X.InterfaceC908870ZeM
            public final int LJFF() {
                Integer num = this.LIZ.LIZIZ;
                if (num != null) {
                    return num.intValue();
                }
                return 0;
            }

            @Override // X.InterfaceC908870ZeM
            public final int getPlayMode() {
                Integer num = this.LIZ.LIZJ;
                if (num != null) {
                    return num.intValue();
                }
                return 0;
            }

            {
                Intrinsics.checkNotNullParameter(it, "real");
                this.LIZ = it;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        C1484260ocP.LIZIZ("announcement", "webcast/anchor/announcement/video_list fail", false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        C1484260ocP.LIZIZ("announcement", "webcast/anchor/announcement/video_list fail", false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        C1484260ocP.LIZJ("anchor_highlight", (Throwable) obj, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        C1484260ocP.LIZJ("anchor_highlight", (Throwable) obj, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        ToastUtil.centerToast("当前网络不佳，请稍后重试");
        C1484260ocP.LIZJ("anchor_highlight", (Throwable) obj, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        ToastUtil.centerToast("当前网络不佳，请稍后重试");
        C1484260ocP.LIZJ("anchor_highlight", (Throwable) obj, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        Class it = (Class) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new AnnouncementDataSource();
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        ToastUtil.centerToast("当前网络不佳，请稍后重试");
        C1484260ocP.LIZJ("anchor_highlight", (Throwable) obj, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        C1484260ocP.LIZJ("anchor_highlight", (Throwable) obj, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        ToastUtil.centerToast("当前网络不佳，请稍后重试");
        C1484260ocP.LIZJ("anchor_highlight", (Throwable) obj, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        ToastUtil.centerToast("当前网络不佳，请稍后重试");
        C1484260ocP.LIZJ("anchor_highlight", (Throwable) obj, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        ToastUtil.centerToast("当前网络不佳，请稍后重试");
        C1484260ocP.LIZJ("anchor_highlight", (Throwable) obj, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        ToastUtil.centerToast("当前网络不佳，请稍后重试");
        C1484260ocP.LIZJ("anchor_highlight", (Throwable) obj, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        GiftPanelState giftPanelState = (GiftPanelState) obj;
        Intrinsics.checkNotNullParameter(giftPanelState, "<this>");
        return giftPanelState.getTopState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        Object obj2 = ((C21108717cI) obj).LIZ;
        if (obj2 != null) {
            return ((BaseMVIViewModel) obj2).LJJIJIIJIL();
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.anya.BaseMVIViewModel<*, *>");
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        InterfaceC1641620siD componentLifecycle = (InterfaceC1641620siD) obj;
        Intrinsics.checkNotNullParameter(componentLifecycle, "$this$componentLifecycle");
        componentLifecycle.LIZIZ(get$arr$(103));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        InterfaceC1641530si4 createCardOrNull = (InterfaceC1641530si4) obj;
        Intrinsics.checkNotNullParameter(createCardOrNull, "$this$createCardOrNull");
        createCardOrNull.LJ(get$arr$(104));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        InterfaceC1641620siD componentLifecycle = (InterfaceC1641620siD) obj;
        Intrinsics.checkNotNullParameter(componentLifecycle, "$this$componentLifecycle");
        componentLifecycle.LIZIZ(get$arr$(107));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        InterfaceC1641530si4 createCardOrNull = (InterfaceC1641530si4) obj;
        Intrinsics.checkNotNullParameter(createCardOrNull, "$this$createCardOrNull");
        createCardOrNull.LJ(get$arr$(108));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        boolean z;
        C1640920sh5 it = (C1640920sh5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZIZ != null && it.LIZ) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        boolean z;
        C1640920sh5 it = (C1640920sh5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZIZ != null && it.LIZ) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        C212811189u c212811189u = AnnounceGlobalSettingViewModel.f5660m;
        c212811189u.getClass();
        String str = AnnounceGlobalSettingViewModel.o;
        ALogger.e(str, "submitAnnouncementOpt error is: ");
        c212811189u.getClass();
        ALogger.e(str, (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        Switch r1 = (Switch) obj;
        Intrinsics.checkNotNullParameter(r1, "switch");
        r1.setChecked(C1649330sue.LJIJJ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        boolean z;
        UILayout it = (UILayout) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it == UILayout.Enlarge) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        boolean z;
        WindowLayoutType it = (WindowLayoutType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it == WindowLayoutType.EnlargeSmall) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        C21043517Gk initContext = (C21043517Gk) obj;
        Intrinsics.checkNotNullParameter(initContext, "$this$initContext");
        initContext.LIZ = new InterfaceC792240Uvj() { // from class: X.0quQ
            @Override // X.InterfaceC792240Uvj
            public final <T> void LIZ(String fileName, final KClass<T> clazz, final Function1<? super T, Unit> onSuccess, final Function1<? super Throwable, Unit> onFail) {
                Intrinsics.checkNotNullParameter(fileName, "fileName");
                Intrinsics.checkNotNullParameter(clazz, "clazz");
                Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
                Intrinsics.checkNotNullParameter(onFail, "onFail");
                OfflineResourceClient.INSTANCE.loadAsyncGeckoAndCDN(fileName, new OfflineResourceClient.LiveOfflineResourceCallback() { // from class: X.0jbl
                    @Override // com.bytedance.android.livesdk.gecko.offline.OfflineResourceClient.LiveOfflineResourceCallback
                    public final void onError(Throwable th) {
                        Function1<Throwable, Unit> function1 = onFail;
                        if (th == null) {
                            th = new Error("Gecko res error");
                        }
                        function1.invoke(th);
                    }

                    @Override // com.bytedance.android.livesdk.gecko.offline.OfflineResourceClient.LiveOfflineResourceCallback
                    public final void onSuccess(String str) {
                        Object objCreateFailure;
                        KClass<T> kClass = clazz;
                        try {
                            objCreateFailure = GsonHelper.get().fromJson(GsonHelper.get().newJsonReader(new FileReader(str)), JvmClassMappingKt.getJavaClass((KClass) kClass));
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.liv4.mo.c.b.a.li.lin.GeckoProvider$getResAsync$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (!Result.m1872isFailureimpl(objCreateFailure) && objCreateFailure != null) {
                            onSuccess.invoke(objCreateFailure);
                        } else {
                            onFail.invoke(new Error("Gecko res error"));
                        }
                    }
                });
            }
        };
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        EntranceMVIFacade entranceMVIFacadeLIZIZ = C21068617Qb.LIZIZ();
        if (entranceMVIFacadeLIZIZ != null) {
            entranceMVIFacadeLIZIZ.LIZ(new AbstractC21084817Wh() { // from class: X.17Wq
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        EntranceMVIFacade entranceMVIFacadeLIZIZ = C21068617Qb.LIZIZ();
        if (entranceMVIFacadeLIZIZ != null) {
            entranceMVIFacadeLIZIZ.LIZ(new AbstractC21084817Wh() { // from class: X.17Wn
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        InterfaceC289520BGh c21085317Wm;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        EntranceMVIFacade entranceMVIFacadeLIZIZ = C21068617Qb.LIZIZ();
        if (entranceMVIFacadeLIZIZ != null) {
            if (zBooleanValue) {
                c21085317Wm = new C21085917Ws();
            } else {
                c21085317Wm = new C21085317Wm();
            }
            entranceMVIFacadeLIZIZ.LIZ(c21085317Wm);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        boolean z;
        List<C21090517Ym> list;
        ExtraResponse it = (ExtraResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C21090317Yk c21090317Yk = (C21090317Yk) it.LIZJ;
        if (c21090317Yk != null && (list = c21090317Yk.LIZ) != null) {
            z = !list.isEmpty();
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        ILotteryInfo lotteryInfo = ((C21079117Uc) obj).LIZIZ.getLotteryInfo();
        if (lotteryInfo != null && lotteryInfo.getStatus() == 2) {
            return Unit.INSTANCE;
        }
        "lottery is not finished".toString();
        throw new IllegalStateException("lottery is not finished");
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        AbstractC1443570nYm it = (AbstractC1443570nYm) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C21072517Ro c21072517Ro = (C21072517Ro) C1579790r6U.LIZIZ(it);
        boolean z = false;
        if (c21072517Ro != null && c21072517Ro.LIZIZ == 4) {
            z = true;
        }
        return Boolean.valueOf(!z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        boolean z;
        LotteryState it = (LotteryState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!C21071617Rf.LIZIZ(it) && !(it instanceof C21073217Rv)) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        RedpacketClientIconModel iconModel = (RedpacketClientIconModel) obj;
        Intrinsics.checkNotNullParameter(iconModel, "iconModel");
        iconModel.LJII(C17RM.LIZ);
        iconModel.onDestroy();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        C21074217Sf it = (C21074217Sf) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!(it.LIZJ instanceof RedPacketState.Waiting));
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        C21074217Sf it = (C21074217Sf) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!(it.LIZJ instanceof RedPacketState.Waiting));
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        InterfaceC1641620siD componentLifecycle = (InterfaceC1641620siD) obj;
        Intrinsics.checkNotNullParameter(componentLifecycle, "$this$componentLifecycle");
        componentLifecycle.LIZIZ(get$arr$(68));
        componentLifecycle.LIZJ(AFLambdaS496S0000000_43.get$arr$(1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        InterfaceC21092517Zg createAnnieXCardOrNull = (InterfaceC21092517Zg) obj;
        Intrinsics.checkNotNullParameter(createAnnieXCardOrNull, "$this$createAnnieXCardOrNull");
        createAnnieXCardOrNull.LJ(get$arr$(69));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        InterfaceC1641620siD componentLifecycle = (InterfaceC1641620siD) obj;
        Intrinsics.checkNotNullParameter(componentLifecycle, "$this$componentLifecycle");
        componentLifecycle.LIZIZ(get$arr$(71));
        componentLifecycle.LIZJ(AFLambdaS496S0000000_43.get$arr$(2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        InterfaceC21092517Zg createAnnieXCardOrNull = (InterfaceC21092517Zg) obj;
        Intrinsics.checkNotNullParameter(createAnnieXCardOrNull, "$this$createAnnieXCardOrNull");
        createAnnieXCardOrNull.LJ(get$arr$(72));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        PanelInfo.State it = (PanelInfo.State) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.isAtLeast(PanelInfo.State.SHOWING));
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        boolean z;
        C1640920sh5 it = (C1640920sh5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZIZ != null && it.LIZ) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        boolean z;
        C1640920sh5 it = (C1640920sh5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZIZ != null && it.LIZ) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.17Nt, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ?? r1 = new Object() { // from class: X.17Nt

            @SerializedName("has_search_result")
            public boolean LIZ;

            public final void LIZ(boolean z) {
                this.LIZ = z;
            }
        };
        r1.LIZ(it.booleanValue());
        return r1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AnnounceSettingViewModel.L.getClass();
        String str = AnnounceSettingViewModel.N;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchAnnouncementInfo error ");
        sb.append(it.getMessage());
        ALogger.e(str, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        UILayout uiLayout = (UILayout) obj;
        Intrinsics.checkNotNullParameter(uiLayout, "uiLayout");
        int i = C17JK.LIZ[uiLayout.ordinal()];
        boolean z = true;
        if (i != 1) {
            if (i == 2) {
                z = false;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        InterfaceC1616790s4A interfaceC1616790s4A;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MediaInteractCommentDataContext.p.getClass();
        MediaInteractCommentDataContext mediaInteractCommentDataContextLIZ = C17JB.LIZ();
        if (mediaInteractCommentDataContextLIZ != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) mediaInteractCommentDataContextLIZ.i.LIZ(mediaInteractCommentDataContextLIZ, MediaInteractCommentDataContext.q[1])) != null) {
            interfaceC1616790s4A.LIZ(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        EntranceMVIFacade entranceMVIFacadeLIZIZ;
        C17X2 c17x2 = (C17X2) obj;
        EntranceMVIFacade entranceMVIFacadeLIZIZ2 = C21068617Qb.LIZIZ();
        if (entranceMVIFacadeLIZIZ2 != null) {
            entranceMVIFacadeLIZIZ2.LIZ(new AbstractC21084817Wh() { // from class: X.17Wt
            });
        }
        if (c17x2.LIZLLL && (entranceMVIFacadeLIZIZ = C21068617Qb.LIZIZ()) != null) {
            entranceMVIFacadeLIZIZ.LIZ(new AbstractC21084817Wh() { // from class: X.17Wr
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C17US.class), new ALambdaS980S0100000_43(state, (StateMachine.GraphBuilder<LotteryState, LotteryAction, Unit>.StateDefinitionBuilder<C1485840oex>) 14));
        state.LIZIZ(C659610PnI.LIZ(C17UR.class), new ALambdaS980S0100000_43(state, (StateMachine.GraphBuilder<LotteryState, LotteryAction, Unit>.StateDefinitionBuilder<C1485840oex>) 15));
        state.LIZIZ(C659610PnI.LIZ(C17UV.class), new ALambdaS980S0100000_43(state, (StateMachine.GraphBuilder<LotteryState, LotteryAction, Unit>.StateDefinitionBuilder<C1485840oex>) 16));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C17UP.class), new ALambdaS980S0100000_43(state, (StateMachine.GraphBuilder<LotteryState, LotteryAction, Unit>.StateDefinitionBuilder<C1485840oex>) 17));
        state.LIZIZ(C659610PnI.LIZ(C17UT.class), new ALambdaS980S0100000_43(state, (StateMachine.GraphBuilder<LotteryState, LotteryAction, Unit>.StateDefinitionBuilder<C1485840oex>) 18));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C17UU.class), new ALambdaS980S0100000_43(state, (StateMachine.GraphBuilder<LotteryState, LotteryAction, Unit>.StateDefinitionBuilder<C1485840oex>) 19));
        state.LIZIZ(C659610PnI.LIZ(C17UV.class), new ALambdaS980S0100000_43(state, (StateMachine.GraphBuilder<LotteryState, LotteryAction, Unit>.StateDefinitionBuilder<C1485840oex>) 20));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(C17UQ.class), new ALambdaS980S0100000_43(state, (StateMachine.GraphBuilder<LotteryState, LotteryAction, Unit>.StateDefinitionBuilder<C1485840oex>) 21));
        state.LIZIZ(C659610PnI.LIZ(C17UV.class), new ALambdaS980S0100000_43(state, (StateMachine.GraphBuilder<LotteryState, LotteryAction, Unit>.StateDefinitionBuilder<C1485840oex>) 22));
        state.LIZIZ(C659610PnI.LIZ(C17UP.class), new ALambdaS980S0100000_43(state, (StateMachine.GraphBuilder<LotteryState, LotteryAction, Unit>.StateDefinitionBuilder<C1485840oex>) 23));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) throws Throwable {
        ParticipateStatus participateStatus;
        ExtraResponse res = (ExtraResponse) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        C21080817Ut c21080817Ut = (C21080817Ut) res.LIZJ;
        int i = c21080817Ut.LIZ;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    participateStatus = ParticipateStatus.UNKNOWN;
                } else {
                    participateStatus = ParticipateStatus.ISLUCKY;
                }
            } else {
                participateStatus = ParticipateStatus.PARTICIPATEINSUCCESS;
            }
        } else {
            participateStatus = ParticipateStatus.NOTPARTICIPATED;
        }
        String extra = c21080817Ut.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(extra, "extra");
        C21079717Ui c21079717Ui = new C21079717Ui(participateStatus, extra);
        if (c21079717Ui.LIZ != ParticipateStatus.UNKNOWN) {
            return c21079717Ui;
        }
        throw new Throwable("unknown");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        ExtraResponse rawResp = (ExtraResponse) obj;
        Intrinsics.checkNotNullParameter(rawResp, "rawResp");
        ICheckUserRightResult iCheckUserRightResult = (ICheckUserRightResult) GsonProtectorUtils.fromJson(GsonHelper.get(), (JsonElement) rawResp.LIZJ, ICheckUserRightResult.class);
        JsonObject jsonObject = (JsonObject) rawResp.LIZJ;
        Intrinsics.checkNotNull(iCheckUserRightResult);
        return new C21079117Uc(jsonObject, iCheckUserRightResult);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        AbstractC1443570nYm it = (AbstractC1443570nYm) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof C1579780r6T) {
            C1579780r6T c1579780r6T = (C1579780r6T) it;
            T t2 = c1579780r6T.LIZ;
            int i = ((C21072517Ro) t2).LIZIZ;
            if (i != 1 && i != 2) {
                if (i != 5) {
                    return C21080917Uu.LIZ;
                }
                return new C21079017Ub((C21072517Ro) c1579780r6T.LIZ, new C21073517Ry("", ""));
            }
            return new C21079517Ug((C21072517Ro) t2);
        }
        return C21080917Uu.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        C17SY c17sy = (C17SY) obj;
        if (c17sy != null) {
            String strLIZIZ = C17SR.LIZIZ(c17sy.LJII, c17sy.LJIILIIL);
            C17SR.LIZLLL(CollectionsKt__CollectionsJVMKt.listOf(c17sy.LIZ).toString(), CollectionsKt__CollectionsJVMKt.listOf(strLIZIZ).toString(), ProfileManager.VERSION, CollectionsKt__CollectionsJVMKt.listOf(C17SR.LJFF(c17sy.LJIIIIZZ, c17sy.LJIILL)).toString());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        CounterInfo counterInfo;
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = false;
        if (((GetCounterInfoResponse) it.LIZJ).getCounterInfo() != null && ((counterInfo = ((GetCounterInfoResponse) it.LIZJ).getCounterInfo()) == null || counterInfo.getCounterId() != 0)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        boolean z;
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        CounterInfo counterInfo = ((GetCounterInfoResponse) it.LIZJ).getCounterInfo();
        if (counterInfo != null && counterInfo.getActualFinishTime() > 0) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        C17OO it = (C17OO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZJ.c == VoteState.RESUMED) {
            C17OQ c17oq = it.LJ;
            if (c17oq.LIZIZ() && c17oq.LIZIZ == -1) {
                c17oq.LIZIZ = SystemClock.uptimeMillis();
            }
            it.LIZJ.LIZJ(VoteState.PAUSED);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        ICalendarManager.ErrorCode errorCode = (ICalendarManager.ErrorCode) obj;
        ALogger.d("announcement", errorCode.name());
        int i = C18AN.LIZ[errorCode.ordinal()];
        if (i != 1) {
            if (i == 2) {
                ToastUtil.centerToast(R.string.__res_0x7f118fab);
            }
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f118fa6);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        String string;
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        EntranceDataSource entranceDataSourceLIZ = C21068617Qb.LIZ();
        if (entranceDataSourceLIZ != null && (string = Long.valueOf(entranceDataSourceLIZ.LJIIIIZZ()).toString()) != null) {
            HashMap map = new HashMap(MapsKt__MapsKt.mapOf(TuplesKt.to("livesdk_fans_club_icon_show", string), TuplesKt.to("livesdk_fans_club_entrance_click", string), TuplesKt.to("livesdk_fansclubinterface_show", string)));
            KProperty<Object>[] kPropertyArr = C17HW.LIZ;
            C17HW.LIZIZ.setValue(null, C17HW.LIZ[0], map);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(RedPacketAction.Ready.class), new ALambdaS980S0100000_43(state, (StateMachine.GraphBuilder<LotteryState, LotteryAction, Unit>.StateDefinitionBuilder<C1485840oex>) 27));
        state.LIZIZ(C659610PnI.LIZ(RedPacketAction.MarkEmpty.class), new ALambdaS980S0100000_43(state, (StateMachine.GraphBuilder<LotteryState, LotteryAction, Unit>.StateDefinitionBuilder<C1485840oex>) 28));
        state.LIZIZ(C659610PnI.LIZ(RedPacketAction.MarkExpired.class), new ALambdaS980S0100000_43(state, (StateMachine.GraphBuilder<LotteryState, LotteryAction, Unit>.StateDefinitionBuilder<C1485840oex>) 29));
        state.LIZIZ(C659610PnI.LIZ(RedPacketAction.Dispose.class), new ALambdaS980S0100000_43(state, (StateMachine.GraphBuilder<LotteryState, LotteryAction, Unit>.StateDefinitionBuilder<C1485840oex>) 30));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(RedPacketAction.Rush.class), new ALambdaS980S0100000_43(state, (StateMachine.GraphBuilder<LotteryState, LotteryAction, Unit>.StateDefinitionBuilder<C1485840oex>) 31));
        state.LIZIZ(C659610PnI.LIZ(RedPacketAction.MarkRushed.class), new ALambdaS980S0100000_43(state, (StateMachine.GraphBuilder<LotteryState, LotteryAction, Unit>.StateDefinitionBuilder<C1485840oex>) 32));
        state.LIZIZ(C659610PnI.LIZ(RedPacketAction.MarkEmpty.class), new ALambdaS980S0100000_43(state, (StateMachine.GraphBuilder<LotteryState, LotteryAction, Unit>.StateDefinitionBuilder<C1485840oex>) 33));
        state.LIZIZ(C659610PnI.LIZ(RedPacketAction.MarkExpired.class), new ALambdaS980S0100000_43(state, (StateMachine.GraphBuilder<LotteryState, LotteryAction, Unit>.StateDefinitionBuilder<C1485840oex>) 34));
        state.LIZIZ(C659610PnI.LIZ(RedPacketAction.Dispose.class), new ALambdaS980S0100000_43(state, (StateMachine.GraphBuilder<LotteryState, LotteryAction, Unit>.StateDefinitionBuilder<C1485840oex>) 35));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        StateMachine.GraphBuilder.StateDefinitionBuilder state = (StateMachine.GraphBuilder.StateDefinitionBuilder) obj;
        Intrinsics.checkNotNullParameter(state, "$this$state");
        state.LIZIZ(C659610PnI.LIZ(RedPacketAction.Ready.class), new ALambdaS980S0100000_43(state, (StateMachine.GraphBuilder<LotteryState, LotteryAction, Unit>.StateDefinitionBuilder<C1485840oex>) 36));
        state.LIZIZ(C659610PnI.LIZ(RedPacketAction.MarkRushed.class), new ALambdaS980S0100000_43(state, (StateMachine.GraphBuilder<LotteryState, LotteryAction, Unit>.StateDefinitionBuilder<C1485840oex>) 37));
        state.LIZIZ(C659610PnI.LIZ(RedPacketAction.MarkEmpty.class), new ALambdaS980S0100000_43(state, (StateMachine.GraphBuilder<LotteryState, LotteryAction, Unit>.StateDefinitionBuilder<C1485840oex>) 38));
        state.LIZIZ(C659610PnI.LIZ(RedPacketAction.MarkExpired.class), new ALambdaS980S0100000_43(state, (StateMachine.GraphBuilder<LotteryState, LotteryAction, Unit>.StateDefinitionBuilder<C1485840oex>) 39));
        state.LIZIZ(C659610PnI.LIZ(RedPacketAction.Dispose.class), new ALambdaS980S0100000_43(state, (StateMachine.GraphBuilder<LotteryState, LotteryAction, Unit>.StateDefinitionBuilder<C1485840oex>) 40));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        ExtraResponse listResp = (ExtraResponse) obj;
        Intrinsics.checkNotNullParameter(listResp, "listResp");
        Iterable iterable = (Iterable) listResp.LIZJ;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : iterable) {
            if (((ILuckyBoxResponseData) obj2).getBoxStatus() != 1) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(RedPacketApiDataSource.LIZJ((ILuckyBoxResponseData) it.next()));
        }
        return arrayList2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS402S0000000_43 aFLambdaS402S0000000_43, Object obj) {
        int buffLevel;
        IImageModel buffBadge;
        int endTime;
        PayGrade it = (PayGrade) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C21207217sB c21207217sB = new C21207217sB();
        c21207217sB.LJIIIZ(it.getScore());
        c21207217sB.LJI(it.getLevel());
        c21207217sB.LJIIJ(it.getThis_grade_max_diamond());
        c21207217sB.LJIIJJI(it.getThis_grade_min_diamond());
        c21207217sB.LJ(it.getGrade_describe());
        c21207217sB.LJII(it.getNew_im_icon_with_level());
        IGradeBuffInfo iGradeBuffInfo = (IGradeBuffInfo) ((FlexModel) C21248617yr.LIZLLL(IGradeBuffInfo.class));
        IGradeBuffInfo iGradeBuffInfoLIZ = c21207217sB.LIZ();
        int status = 0;
        if (iGradeBuffInfoLIZ != null) {
            buffLevel = iGradeBuffInfoLIZ.getBuffLevel();
        } else {
            buffLevel = 0;
        }
        iGradeBuffInfo.setBuffLevel(buffLevel);
        IGradeBuffInfo iGradeBuffInfoLIZ2 = c21207217sB.LIZ();
        if (iGradeBuffInfoLIZ2 != null) {
            buffBadge = iGradeBuffInfoLIZ2.getBuffBadge();
        } else {
            buffBadge = null;
        }
        iGradeBuffInfo.setBuffBadge(buffBadge);
        IGradeBuffInfo iGradeBuffInfoLIZ3 = c21207217sB.LIZ();
        if (iGradeBuffInfoLIZ3 != null) {
            endTime = iGradeBuffInfoLIZ3.getEndTime();
        } else {
            endTime = 0;
        }
        iGradeBuffInfo.setEndTime(endTime);
        IGradeBuffInfo iGradeBuffInfoLIZ4 = c21207217sB.LIZ();
        if (iGradeBuffInfoLIZ4 != null) {
            status = iGradeBuffInfoLIZ4.getStatus();
        }
        iGradeBuffInfo.setStatus(status);
        c21207217sB.LIZIZ(iGradeBuffInfo);
        c21207217sB.LJIIIIZZ(it.getNew_live_icon());
        c21207217sB.LJFF(it.getGrade_describe_shining());
        c21207217sB.LIZJ(it.getDescribe_type());
        c21207217sB.LIZLLL(it.getExtra());
        return c21207217sB;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0128  */
    /* JADX WARN: Type inference failed for: r0v25, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v28, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$57(kotlin.jvm.internal.AFLambdaS402S0000000_43 r15, java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS402S0000000_43.invoke$57(kotlin.jvm.internal.AFLambdaS402S0000000_43, java.lang.Object):java.lang.Object");
    }
}
