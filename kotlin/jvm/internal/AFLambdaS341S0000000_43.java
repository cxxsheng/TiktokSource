package kotlin.jvm.internal;

import X.C1486650ogG;
import X.C1486800ogV;
import X.C1621630sBy;
import X.C1636850saW;
import X.C1646760sqV;
import X.C1649330sue;
import X.C1651860syj;
import X.C17QZ;
import X.C17V7;
import X.C17WI;
import X.C17XA;
import X.C17XQ;
import X.C17XR;
import X.C17XS;
import X.C17XU;
import X.C17XZ;
import X.C1891780zDh;
import X.C20876316fu;
import X.C21070117Qq;
import X.C21081217Ux;
import X.C21081317Uy;
import X.C21086717Xa;
import X.C21086917Xc;
import X.C21087117Xe;
import X.C21087217Xf;
import X.C21087317Xg;
import X.C21087717Xk;
import X.C21201217rD;
import X.C21238717xG;
import X.C21247217yd;
import X.C21254917zs;
import X.C21255217zv;
import X.C21255517zy;
import X.C212598181p;
import X.InterfaceC1428520nAV;
import X.InterfaceC1610406Cd;
import X.InterfaceC21223717uq;
import X.InterfaceC21255017zt;
import X.InterfaceC21255317zw;
import X.InterfaceC21255417zx;
import X.InterfaceC921420Zyb;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.DiffContext;
import com.bytedance.android.gamecp.common.network.preload.PreloadManager;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.profit.fansclub.backend.IActivityCard;
import com.bytedance.android.live.profit.fansclub.backend.IFansclubBadge;
import com.bytedance.android.live.profit.fansclub.backend.IFansclubInfoHomePage;
import com.bytedance.android.live.profit.fansclub.backend.IFansclubParticipateIncentive;
import com.bytedance.android.live.profit.fansclub.backend.IGroupLiveInfo;
import com.bytedance.android.live.profit.fansclub.backend.IGuardInfo;
import com.bytedance.android.live.profit.fansclub.backend.IUserFansclubInfoHomePage;
import com.bytedance.android.live.profit.fansclub.transfer.FansClubInfo__ProtoDecoder;
import com.bytedance.android.live.profit.fansclub.transfer.IParticipateIncentive;
import com.bytedance.android.live.profit.fansclub.transfer.UserFansClubInfo__ProtoDecoder;
import com.bytedance.android.live.profit.format.voicechat.model.IVoiceChatStartButton;
import com.bytedance.android.live.profit.lottery.ICandidateUser;
import com.bytedance.android.live.profit.lottery.ILotteryGiftGuide;
import com.bytedance.android.live.profit.lottery.ILotteryInfo;
import com.bytedance.android.live.profit.lottery.ILotteryLuckyUser;
import com.bytedance.android.live.profit.lottery.ILotteryUserCondition;
import com.bytedance.android.live.profit.redpacket.api.LuckyBoxRushListResult_Result__ProtoDecoder;
import com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData;
import com.bytedance.android.live.profit.redpacket.model.IMetaDescription;
import com.bytedance.android.live.profit.scoreboard.dto.CounterConfig;
import com.bytedance.android.live.profit.scoreboard.dto.CounterContributor;
import com.bytedance.android.live.profit.scoreboard.dto.CounterGiftChoice;
import com.bytedance.android.live.profit.scoreboard.dto.CounterInfo;
import com.bytedance.android.live.profit.scoreboard.dto.CounterPlayer;
import com.bytedance.android.live.profit.scoreboard.dto.CounterRule;
import com.bytedance.android.live.profit.scoreboard.dto.LinkmicInfo;
import com.bytedance.android.live.profit.scoreboard.dto.LinkmicUser;
import com.bytedance.android.live.revenue.RevenueInitializer;
import com.bytedance.android.livesdk.chatroom.end.vip.models.RestartLiveStatus;
import com.bytedance.android.livesdk.chatroom.end.vip.repos.RestartLiveStateRepository;
import com.bytedance.android.livesdk.gift.framework.base.TraceExclude;
import com.bytedance.android.livesdk.gift.framework.base.tracejsonhelper.DialogIconModelSerializer;
import com.bytedance.android.livesdk.gift.framework.base.tracejsonhelper.GiftSerializer;
import com.bytedance.android.livesdk.gift.framework.base.tracejsonhelper.ImageModelSerializer;
import com.bytedance.android.livesdk.gift.framework.base.tracejsonhelper.UserSerializer;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.core.preview.InteractGiftRepository;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService;
import com.bytedance.android.livesdk.interactivity.medialink.contract.MediaMultiAnchorLinkContext;
import com.bytedance.android.livesdk.message.model.MemberMessage_EffectConfigBean__ProtoDecoder;
import com.bytedance.live.livelink.kmp.impl.base.params.model.LiveRtcVideoParam;
import com.bytedance.live.livelink.kmp.impl.base.params.model.PushBase;
import com.bytedance.live.livelink.kmp.impl.base.params.model.RtcMixParam;
import com.bytedance.live.livelink.kmp.impl.base.params.model.RtcPerformanceProfiles;
import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.view.dtxt.utils.DouSystemEmojiUtils;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* loaded from: classes39.dex */
public class AFLambdaS341S0000000_43 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(103);
    public final int $t;

    public static AFLambdaS341S0000000_43 get$arr$(int i) {
        AFLambdaS341S0000000_43 aFLambdaS341S0000000_43 = (AFLambdaS341S0000000_43) arr$.get(i);
        if (aFLambdaS341S0000000_43 != null) {
            return aFLambdaS341S0000000_43;
        }
        arr$.compareAndSet(i, null, new AFLambdaS341S0000000_43(i));
        return (AFLambdaS341S0000000_43) arr$.get(i);
    }

    public static final Object invoke$10(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Object invoke$18(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return C21247217yd.LIZJ(IBaseUser.class);
    }

    public static final Object invoke$35(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Object invoke$36(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Object invoke$37(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return C21247217yd.LIZJ(IBaseUser.class);
    }

    public static final Object invoke$38(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Object invoke$40(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Object invoke$41(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Object invoke$44(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Object invoke$45(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return C21247217yd.LIZJ(IBaseUser.class);
    }

    public static final Object invoke$47(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return C21247217yd.LIZJ(IImageModel.class);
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
            case 53:
                return invoke$53(this);
            case 54:
                return invoke$54(this);
            case 55:
                return invoke$55(this);
            case 56:
                return invoke$56(this);
            case 57:
                return invoke$57(this);
            case 58:
                return invoke$58(this);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this);
            case 60:
                return invoke$60(this);
            case 61:
                return invoke$61(this);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this);
            case 64:
                return invoke$64(this);
            case 65:
                return invoke$65(this);
            case 66:
                return invoke$66(this);
            case 67:
                return invoke$67(this);
            case 68:
                return invoke$68(this);
            case 69:
                return invoke$69(this);
            case 70:
                return invoke$70(this);
            case 71:
                return invoke$71(this);
            case 72:
                return invoke$72(this);
            case 73:
                return invoke$73(this);
            case 74:
                return invoke$74(this);
            case 75:
                return invoke$75(this);
            case 76:
                return invoke$76(this);
            case 77:
                return invoke$77(this);
            case 78:
                return invoke$78(this);
            case 79:
                return invoke$79(this);
            case 80:
                return invoke$80(this);
            case 81:
                return invoke$81(this);
            case 82:
                return invoke$82(this);
            case 83:
                return invoke$83(this);
            case 84:
                return invoke$84(this);
            case 85:
                return invoke$85(this);
            case 86:
                return invoke$86(this);
            case 87:
                return invoke$87(this);
            case 88:
                return invoke$88(this);
            case 89:
                return invoke$89(this);
            case 90:
                return invoke$90(this);
            case 91:
                return invoke$91(this);
            case 92:
                return invoke$92(this);
            case 93:
                return invoke$93(this);
            case 94:
                return invoke$94(this);
            case 95:
                return invoke$95(this);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this);
            case 97:
                return invoke$97(this);
            case 98:
                return invoke$98(this);
            case 99:
                return invoke$99(this);
            case 100:
                return invoke$100(this);
            case 101:
                return invoke$101(this);
            case 102:
                return invoke$102(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS341S0000000_43(int i) {
        super(0);
        this.$t = i;
    }

    public static final Object invoke$100(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        PushBase.LLLLZIL.getClass();
        return PushBase.Companion.LJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return new MutableLiveData();
    }

    public static final Object invoke$11(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        IActivityCard.Companion.getClass();
        return C21086717Xa.LJII;
    }

    public static final Object invoke$12(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        IFansclubInfoHomePage.Companion.getClass();
        return IFansclubInfoHomePage.Companion.LJIIJJI;
    }

    public static final Object invoke$13(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        IGroupLiveInfo.Companion.getClass();
        return C17XR.LIZLLL;
    }

    public static final Object invoke$14(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        IGuardInfo.Companion.getClass();
        return C17XU.LJFF;
    }

    public static final Object invoke$15(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        IFansclubParticipateIncentive.Companion.getClass();
        return C17XS.LIZLLL;
    }

    public static final Object invoke$16(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        IUserFansclubInfoHomePage.Companion.getClass();
        return IUserFansclubInfoHomePage.Companion.LJIIIZ;
    }

    public static final Object invoke$17(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        IFansclubBadge.Companion.getClass();
        return IFansclubBadge.Companion.LIZJ;
    }

    public static final Object invoke$19(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        FansClubInfo__ProtoDecoder.Companion.getClass();
        return FansClubInfo__ProtoDecoder.META;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return new DiffContext() { // from class: X.17dT
        };
    }

    public static final Object invoke$20(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        IParticipateIncentive.Companion.getClass();
        return C17XQ.LIZLLL;
    }

    public static final Object invoke$21(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        UserFansClubInfo__ProtoDecoder.Companion.getClass();
        return UserFansClubInfo__ProtoDecoder.META;
    }

    public static final Object invoke$23(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        IVoiceChatStartButton.Companion.getClass();
        return C21087717Xk.LJ;
    }

    public static final Object invoke$24(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        IVoiceChatStartButton.Companion.getClass();
        return C21087717Xk.LJ;
    }

    public static final Object invoke$25(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        ICandidateUser.Companion.getClass();
        return C21081317Uy.LJI;
    }

    public static final Object invoke$26(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        ILotteryGiftGuide.Companion.getClass();
        return C21081217Ux.LJ;
    }

    public static final Object invoke$27(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        ILotteryInfo.Companion.getClass();
        return C21238717xG.LJJIJIIJI;
    }

    public static final Object invoke$28(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        ILotteryUserCondition.Companion.getClass();
        return C17V7.LJIIL;
    }

    public static final Object invoke$29(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        ILotteryLuckyUser.Companion.getClass();
        return C17WI.LJIILLIIL;
    }

    public static final Object invoke$30(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        ILotteryInfo.Companion.getClass();
        return C21238717xG.LJJIJIIJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return new C21070117Qq();
    }

    public static final Object invoke$39(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        LuckyBoxRushListResult_Result__ProtoDecoder.Companion.getClass();
        return LuckyBoxRushListResult_Result__ProtoDecoder.META;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return new PreloadManager();
    }

    public static final Object invoke$42(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        IMetaDescription.Companion.getClass();
        return IMetaDescription.Companion.LJFF;
    }

    public static final Object invoke$43(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        ILuckyBoxResponseData.IDressInfo.Companion.getClass();
        return ILuckyBoxResponseData.IDressInfo.Companion.LJ;
    }

    public static final Object invoke$46(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        ILuckyBoxResponseData.IJumpSchema.Companion.getClass();
        return C17XZ.LIZLLL;
    }

    public static final Object invoke$48(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        LinkmicInfo.Companion.getClass();
        return LinkmicInfo.Companion.LIZJ;
    }

    public static final Object invoke$49(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        CounterRule.Companion.getClass();
        return CounterRule.Companion.LJFF;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return new C1636850saW();
    }

    public static final Object invoke$50(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        CounterPlayer.Companion.getClass();
        return C21087217Xf.LJFF;
    }

    public static final Object invoke$51(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        CounterRule.Companion.getClass();
        return CounterRule.Companion.LJFF;
    }

    public static final Object invoke$52(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        CounterContributor.Companion.getClass();
        return C21087117Xe.LJ;
    }

    public static final Object invoke$53(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        CounterGiftChoice.Companion.getClass();
        return C21087317Xg.LJFF;
    }

    public static final Object invoke$54(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        CounterConfig.Companion.getClass();
        return CounterConfig.Companion.LJ;
    }

    public static final Object invoke$55(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        CounterInfo.Companion.getClass();
        return CounterInfo.Companion.LJIIIZ;
    }

    public static final Object invoke$56(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        LinkmicUser.Companion.getClass();
        return C21086917Xc.LIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return new C1636850saW();
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return C1621630sBy.LJI();
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return new RestartLiveStateRepository();
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return new InteractGiftRepository();
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return new InteractGiftRepository();
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return new MediaMultiAnchorLinkContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return new MediaMultiAnchorLinkContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return new C20876316fu();
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return new Regex("cart_insert_delay\\[(\\d+)\\]");
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return new Regex("recv_msg\\[(.+)\\]");
    }

    public static final Object invoke$83(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        MemberMessage_EffectConfigBean__ProtoDecoder.Companion.getClass();
        return MemberMessage_EffectConfigBean__ProtoDecoder.META;
    }

    public static final Object invoke$84(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        MemberMessage_EffectConfigBean__ProtoDecoder.Companion.getClass();
        return MemberMessage_EffectConfigBean__ProtoDecoder.META;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return new CompositeDisposable();
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return new C17XA();
    }

    public static final Object invoke$90(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        RtcMixParam.LLLLZLLIL.getClass();
        return RtcMixParam.Companion.LJ;
    }

    public static final Object invoke$91(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        RtcPerformanceProfiles.LLLLZLLLI.getClass();
        return RtcPerformanceProfiles.Companion.LIZJ;
    }

    public static final Object invoke$92(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        InterfaceC21255417zx.LLLZI.getClass();
        return C21255517zy.LJFF;
    }

    public static final Object invoke$93(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        InterfaceC21255417zx.LLLZI.getClass();
        return C21255517zy.LJFF;
    }

    public static final Object invoke$94(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        InterfaceC21255417zx.LLLZI.getClass();
        return C21255517zy.LJFF;
    }

    public static final Object invoke$95(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        InterfaceC21255017zt.LLLLZI.getClass();
        return C21254917zs.LIZLLL;
    }

    public static final Object invoke$96(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        InterfaceC21255317zw.LLLLLZL.getClass();
        return C21255217zv.LIZJ;
    }

    public static final Object invoke$97(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        LiveRtcVideoParam.LLLLZ.getClass();
        return LiveRtcVideoParam.Companion.LJII;
    }

    public static final Object invoke$98(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        InterfaceC21255417zx.LLLZI.getClass();
        return C21255517zy.LJFF;
    }

    public static final Object invoke$99(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        InterfaceC21255417zx.LLLZI.getClass();
        return C21255517zy.LJFF;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        Lazy lazy = DouSystemEmojiUtils.LIZ;
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\x{1F3F4}\\x{E0067}\\x{E0062}(?:\\x{E0077}\\x{E006C}\\x{E0073}|\\x{E0073}\\x{E0063}\\x{E0074}|\\x{E0065}\\x{E006E}\\x{E0067})\\x{E007F}|(?:\\x{1F9D1}\\x{1F3FF}\\u200D\\u2764\\uFE0F\\u200D(?:\\x{1F48B}\\u200D)?\\x{1F9D1}|\\x{1F469}\\x{1F3FF}\\u200D\\x{1F91D}\\u200D[\\x{1F468}\\x{1F469}])[\\x{1F3FB}-\\x{1F3FE}]|(?:\\x{1F9D1}\\x{1F3FE}\\u200D\\u2764\\uFE0F\\u200D(?:\\x{1F48B}\\u200D)?\\x{1F9D1}|\\x{1F469}\\x{1F3FE}\\u200D\\x{1F91D}\\u200D[\\x{1F468}\\x{1F469}])[\\x{1F3FB}-\\x{1F3FD}\\x{1F3FF}]|(?:\\x{1F9D1}\\x{1F3FD}\\u200D\\u2764\\uFE0F\\u200D(?:\\x{1F48B}\\u200D)?\\x{1F9D1}|\\x{1F469}\\x{1F3FD}\\u200D\\x{1F91D}\\u200D[\\x{1F468}\\x{1F469}])[\\x{1F3FB}\\x{1F3FC}\\x{1F3FE}\\x{1F3FF}]|(?:\\x{1F9D1}\\x{1F3FC}\\u200D\\u2764\\uFE0F\\u200D(?:\\x{1F48B}\\u200D)?\\x{1F9D1}|\\x{1F469}\\x{1F3FC}\\u200D\\x{1F91D}\\u200D[\\x{1F468}\\x{1F469}])[\\x{1F3FB}\\x{1F3FD}-\\x{1F3FF}]|(?:\\x{1F9D1}\\x{1F3FB}\\u200D\\u2764\\uFE0F\\u200D(?:\\x{1F48B}\\u200D)?\\x{1F9D1}|\\x{1F469}\\x{1F3FB}\\u200D\\x{1F91D}\\u200D[\\x{1F468}\\x{1F469}])[\\x{1F3FC}-\\x{1F3FF}]|\\x{1F468}(?:\\x{1F3FB}(?:\\u200D(?:\\u2764\\uFE0F\\u200D(?:\\x{1F48B}\\u200D\\x{1F468}[\\x{1F3FB}-\\x{1F3FF}]|\\x{1F468}[\\x{1F3FB}-\\x{1F3FF}])|\\x{1F91D}\\u200D\\x{1F468}[\\x{1F3FC}-\\x{1F3FF}]|[\\u2695\\u2696\\u2708]\\uFE0F|[\\x{1F33E}\\x{1F373}\\x{1F37C}\\x{1F393}\\x{1F3A4}\\x{1F3A8}\\x{1F3EB}\\x{1F3ED}\\x{1F4BB}\\x{1F4BC}\\x{1F527}\\x{1F52C}\\x{1F680}\\x{1F692}\\x{1F9AF}-\\x{1F9B3}\\x{1F9BC}\\x{1F9BD}]))?|[\\x{1F3FC}-\\x{1F3FF}]\\u200D\\u2764\\uFE0F\\u200D(?:\\x{1F48B}\\u200D\\x{1F468}[\\x{1F3FB}-\\x{1F3FF}]|\\x{1F468}[\\x{1F3FB}-\\x{1F3FF}])|\\u200D(?:\\u2764\\uFE0F\\u200D(?:\\x{1F48B}\\u200D)?\\x{1F468}|[\\x{1F468}\\x{1F469}]\\u200D(?:\\x{1F466}\\u200D\\x{1F466}|\\x{1F467}\\u200D[\\x{1F466}\\x{1F467}])|\\x{1F466}\\u200D\\x{1F466}|\\x{1F467}\\u200D[\\x{1F466}\\x{1F467}]|[\\x{1F33E}\\x{1F373}\\x{1F37C}\\x{1F393}\\x{1F3A4}\\x{1F3A8}\\x{1F3EB}\\x{1F3ED}\\x{1F4BB}\\x{1F4BC}\\x{1F527}\\x{1F52C}\\x{1F680}\\x{1F692}\\x{1F9AF}-\\x{1F9B3}\\x{1F9BC}\\x{1F9BD}])|\\x{1F3FF}\\u200D(?:\\x{1F91D}\\u200D\\x{1F468}[\\x{1F3FB}-\\x{1F3FE}]|[\\x{1F33E}\\x{1F373}\\x{1F37C}\\x{1F393}\\x{1F3A4}\\x{1F3A8}\\x{1F3EB}\\x{1F3ED}\\x{1F4BB}\\x{1F4BC}\\x{1F527}\\x{1F52C}\\x{1F680}\\x{1F692}\\x{1F9AF}-\\x{1F9B3}\\x{1F9BC}\\x{1F9BD}])|\\x{1F3FE}\\u200D(?:\\x{1F91D}\\u200D\\x{1F468}[\\x{1F3FB}-\\x{1F3FD}\\x{1F3FF}]|[\\x{1F33E}\\x{1F373}\\x{1F37C}\\x{1F393}\\x{1F3A4}\\x{1F3A8}\\x{1F3EB}\\x{1F3ED}\\x{1F4BB}\\x{1F4BC}\\x{1F527}\\x{1F52C}\\x{1F680}\\x{1F692}\\x{1F9AF}-\\x{1F9B3}\\x{1F9BC}\\x{1F9BD}])|\\x{1F3FD}\\u200D(?:\\x{1F91D}\\u200D\\x{1F468}[\\x{1F3FB}\\x{1F3FC}\\x{1F3FE}\\x{1F3FF}]|[\\x{1F33E}\\x{1F373}\\x{1F37C}\\x{1F393}\\x{1F3A4}\\x{1F3A8}\\x{1F3EB}\\x{1F3ED}\\x{1F4BB}\\x{1F4BC}\\x{1F527}\\x{1F52C}\\x{1F680}\\x{1F692}\\x{1F9AF}-\\x{1F9B3}\\x{1F9BC}\\x{1F9BD}])|\\x{1F3FC}\\u200D(?:\\x{1F91D}\\u200D\\x{1F468}[\\x{1F3FB}\\x{1F3FD}-\\x{1F3FF}]|[\\x{1F33E}\\x{1F373}\\x{1F37C}\\x{1F393}\\x{1F3A4}\\x{1F3A8}\\x{1F3EB}\\x{1F3ED}\\x{1F4BB}\\x{1F4BC}\\x{1F527}\\x{1F52C}\\x{1F680}\\x{1F692}\\x{1F9AF}-\\x{1F9B3}\\x{1F9BC}\\x{1F9BD}])|(?:\\x{1F3FF}\\u200D[\\u2695\\u2696\\u2708]|\\x{1F3FE}\\u200D[\\u2695\\u2696\\u2708]|\\x{1F3FD}\\u200D[\\u2695\\u2696\\u2708]|\\x{1F3FC}\\u200D[\\u2695\\u2696\\u2708]|\\u200D[\\u2695\\u2696\\u2708])\\uFE0F|\\u200D(?:[\\x{1F468}\\x{1F469}]\\u200D[\\x{1F466}\\x{1F467}]|[\\x{1F466}\\x{1F467}])|\\x{1F3FF}|\\x{1F3FE}|\\x{1F3FD}|\\x{1F3FC})?|(?:\\x{1F469}(?:\\x{1F3FB}\\u200D\\u2764\\uFE0F\\u200D(?:\\x{1F48B}\\u200D[\\x{1F468}\\x{1F469}]|[\\x{1F468}\\x{1F469}])|[\\x{1F3FC}-\\x{1F3FF}]\\u200D\\u2764\\uFE0F\\u200D(?:\\x{1F48B}\\u200D[\\x{1F468}\\x{1F469}]|[\\x{1F468}\\x{1F469}]))|\\x{1F9D1}[\\x{1F3FB}-\\x{1F3FF}]\\u200D\\x{1F91D}\\u200D\\x{1F9D1})[\\x{1F3FB}-\\x{1F3FF}]|\\x{1F469}\\u200D\\x{1F469}\\u200D(?:\\x{1F466}\\u200D\\x{1F466}|\\x{1F467}\\u200D[\\x{1F466}\\x{1F467}])|\\x{1F469}(?:\\u200D(?:\\u2764\\uFE0F\\u200D(?:\\x{1F48B}\\u200D[\\x{1F468}\\x{1F469}]|[\\x{1F468}\\x{1F469}])|[\\x{1F33E}\\x{1F373}\\x{1F37C}\\x{1F393}\\x{1F3A4}\\x{1F3A8}\\x{1F3EB}\\x{1F3ED}\\x{1F4BB}\\x{1F4BC}\\x{1F527}\\x{1F52C}\\x{1F680}\\x{1F692}\\x{1F9AF}-\\x{1F9B3}\\x{1F9BC}\\x{1F9BD}])|\\x{1F3FF}\\u200D[\\x{1F33E}\\x{1F373}\\x{1F37C}\\x{1F393}\\x{1F3A4}\\x{1F3A8}\\x{1F3EB}\\x{1F3ED}\\x{1F4BB}\\x{1F4BC}\\x{1F527}\\x{1F52C}\\x{1F680}\\x{1F692}\\x{1F9AF}-\\x{1F9B3}\\x{1F9BC}\\x{1F9BD}]|\\x{1F3FE}\\u200D[\\x{1F33E}\\x{1F373}\\x{1F37C}\\x{1F393}\\x{1F3A4}\\x{1F3A8}\\x{1F3EB}\\x{1F3ED}\\x{1F4BB}\\x{1F4BC}\\x{1F527}\\x{1F52C}\\x{1F680}\\x{1F692}\\x{1F9AF}-\\x{1F9B3}\\x{1F9BC}\\x{1F9BD}]|\\x{1F3FD}\\u200D[\\x{1F33E}\\x{1F373}\\x{1F37C}\\x{1F393}\\x{1F3A4}\\x{1F3A8}\\x{1F3EB}\\x{1F3ED}\\x{1F4BB}\\x{1F4BC}\\x{1F527}\\x{1F52C}\\x{1F680}\\x{1F692}\\x{1F9AF}-\\x{1F9B3}\\x{1F9BC}\\x{1F9BD}]|\\x{1F3FC}\\u200D[\\x{1F33E}\\x{1F373}\\x{1F37C}\\x{1F393}\\x{1F3A4}\\x{1F3A8}\\x{1F3EB}\\x{1F3ED}\\x{1F4BB}\\x{1F4BC}\\x{1F527}\\x{1F52C}\\x{1F680}\\x{1F692}\\x{1F9AF}-\\x{1F9B3}\\x{1F9BC}\\x{1F9BD}]|\\x{1F3FB}\\u200D[\\x{1F33E}\\x{1F373}\\x{1F37C}\\x{1F393}\\x{1F3A4}\\x{1F3A8}\\x{1F3EB}\\x{1F3ED}\\x{1F4BB}\\x{1F4BC}\\x{1F527}\\x{1F52C}\\x{1F680}\\x{1F692}\\x{1F9AF}-\\x{1F9B3}\\x{1F9BC}\\x{1F9BD}])|\\x{1F9D1}(?:\\u200D(?:\\x{1F91D}\\u200D\\x{1F9D1}|[\\x{1F33E}\\x{1F373}\\x{1F37C}\\x{1F384}\\x{1F393}\\x{1F3A4}\\x{1F3A8}\\x{1F3EB}\\x{1F3ED}\\x{1F4BB}\\x{1F4BC}\\x{1F527}\\x{1F52C}\\x{1F680}\\x{1F692}\\x{1F9AF}-\\x{1F9B3}\\x{1F9BC}\\x{1F9BD}])|\\x{1F3FF}\\u200D[\\x{1F33E}\\x{1F373}\\x{1F37C}\\x{1F384}\\x{1F393}\\x{1F3A4}\\x{1F3A8}\\x{1F3EB}\\x{1F3ED}\\x{1F4BB}\\x{1F4BC}\\x{1F527}\\x{1F52C}\\x{1F680}\\x{1F692}\\x{1F9AF}-\\x{1F9B3}\\x{1F9BC}\\x{1F9BD}]|\\x{1F3FE}\\u200D[\\x{1F33E}\\x{1F373}\\x{1F37C}\\x{1F384}\\x{1F393}\\x{1F3A4}\\x{1F3A8}\\x{1F3EB}\\x{1F3ED}\\x{1F4BB}\\x{1F4BC}\\x{1F527}\\x{1F52C}\\x{1F680}\\x{1F692}\\x{1F9AF}-\\x{1F9B3}\\x{1F9BC}\\x{1F9BD}]|\\x{1F3FD}\\u200D[\\x{1F33E}\\x{1F373}\\x{1F37C}\\x{1F384}\\x{1F393}\\x{1F3A4}\\x{1F3A8}\\x{1F3EB}\\x{1F3ED}\\x{1F4BB}\\x{1F4BC}\\x{1F527}\\x{1F52C}\\x{1F680}\\x{1F692}\\x{1F9AF}-\\x{1F9B3}\\x{1F9BC}\\x{1F9BD}]|\\x{1F3FC}\\u200D[\\x{1F33E}\\x{1F373}\\x{1F37C}\\x{1F384}\\x{1F393}\\x{1F3A4}\\x{1F3A8}\\x{1F3EB}\\x{1F3ED}\\x{1F4BB}\\x{1F4BC}\\x{1F527}\\x{1F52C}\\x{1F680}\\x{1F692}\\x{1F9AF}-\\x{1F9B3}\\x{1F9BC}\\x{1F9BD}]|\\x{1F3FB}\\u200D[\\x{1F33E}\\x{1F373}\\x{1F37C}\\x{1F384}\\x{1F393}\\x{1F3A4}\\x{1F3A8}\\x{1F3EB}\\x{1F3ED}\\x{1F4BB}\\x{1F4BC}\\x{1F527}\\x{1F52C}\\x{1F680}\\x{1F692}\\x{1F9AF}-\\x{1F9B3}\\x{1F9BC}\\x{1F9BD}])|\\x{1F469}\\u200D\\x{1F466}\\u200D\\x{1F466}|\\x{1F469}\\u200D\\x{1F469}\\u200D[\\x{1F466}\\x{1F467}]|\\x{1F469}\\u200D\\x{1F467}\\u200D[\\x{1F466}\\x{1F467}]|(?:\\x{1F441}\\uFE0F\\u200D\\x{1F5E8}|\\x{1F9D1}(?:\\x{1F3FF}\\u200D[\\u2695\\u2696\\u2708]|\\x{1F3FE}\\u200D[\\u2695\\u2696\\u2708]|\\x{1F3FD}\\u200D[\\u2695\\u2696\\u2708]|\\x{1F3FC}\\u200D[\\u2695\\u2696\\u2708]|\\x{1F3FB}\\u200D[\\u2695\\u2696\\u2708]|\\u200D[\\u2695\\u2696\\u2708])|\\x{1F469}(?:\\x{1F3FF}\\u200D[\\u2695\\u2696\\u2708]|\\x{1F3FE}\\u200D[\\u2695\\u2696\\u2708]|\\x{1F3FD}\\u200D[\\u2695\\u2696\\u2708]|\\x{1F3FC}\\u200D[\\u2695\\u2696\\u2708]|\\x{1F3FB}\\u200D[\\u2695\\u2696\\u2708]|\\u200D[\\u2695\\u2696\\u2708])|\\x{1F636}\\u200D\\x{1F32B}|\\x{1F3F3}\\uFE0F\\u200D\\u26A7|\\x{1F43B}\\u200D\\u2744|(?:[\\x{1F3C3}\\x{1F3C4}\\x{1F3CA}\\x{1F46E}\\x{1F470}\\x{1F471}\\x{1F473}\\x{1F477}\\x{1F481}\\x{1F482}\\x{1F486}\\x{1F487}\\x{1F645}-\\x{1F647}\\x{1F64B}\\x{1F64D}\\x{1F64E}\\x{1F6A3}\\x{1F6B4}-\\x{1F6B6}\\x{1F926}\\x{1F935}\\x{1F937}-\\x{1F939}\\x{1F93D}\\x{1F93E}\\x{1F9B8}\\x{1F9B9}\\x{1F9CD}-\\x{1F9CF}\\x{1F9D4}\\x{1F9D6}-\\x{1F9DD}][\\x{1F3FB}-\\x{1F3FF}]|[\\x{1F46F}\\x{1F93C}\\x{1F9DE}\\x{1F9DF}])\\u200D[\\u2640\\u2642]|[\\u26F9\\x{1F3CB}\\x{1F3CC}\\x{1F575}][\\uFE0F\\x{1F3FB}-\\x{1F3FF}]\\u200D[\\u2640\\u2642]|\\x{1F3F4}\\u200D\\u2620|[\\x{1F3C3}\\x{1F3C4}\\x{1F3CA}\\x{1F46E}\\x{1F470}\\x{1F471}\\x{1F473}\\x{1F477}\\x{1F481}\\x{1F482}\\x{1F486}\\x{1F487}\\x{1F645}-\\x{1F647}\\x{1F64B}\\x{1F64D}\\x{1F64E}\\x{1F6A3}\\x{1F6B4}-\\x{1F6B6}\\x{1F926}\\x{1F935}\\x{1F937}-\\x{1F939}\\x{1F93D}\\x{1F93E}\\x{1F9B8}\\x{1F9B9}\\x{1F9CD}-\\x{1F9CF}\\x{1F9D4}\\x{1F9D6}-\\x{1F9DD}]\\u200D[\\u2640\\u2642]|[\\xA9\\xAE\\u203C\\u2049\\u2122\\u2139\\u2194-\\u2199\\u21A9\\u21AA\\u2328\\u23CF\\u23ED-\\u23EF\\u23F1\\u23F2\\u23F8-\\u23FA\\u24C2\\u25AA\\u25AB\\u25B6\\u25C0\\u25FB\\u25FC\\u2600-\\u2604\\u260E\\u2611\\u2618\\u2620\\u2622\\u2623\\u2626\\u262A\\u262E\\u262F\\u2638-\\u263A\\u2640\\u2642\\u265F\\u2660\\u2663\\u2665\\u2666\\u2668\\u267B\\u267E\\u2692\\u2694-\\u2697\\u2699\\u269B\\u269C\\u26A0\\u26A7\\u26B0\\u26B1\\u26C8\\u26CF\\u26D1\\u26D3\\u26E9\\u26F0\\u26F1\\u26F4\\u26F7\\u26F8\\u2702\\u2708\\u2709\\u270F\\u2712\\u2714\\u2716\\u271D\\u2721\\u2733\\u2734\\u2744\\u2747\\u2763\\u27A1\\u2934\\u2935\\u2B05-\\u2B07\\u3030\\u303D\\u3297\\u3299\\x{1F170}\\x{1F171}\\x{1F17E}\\x{1F17F}\\x{1F202}\\x{1F237}\\x{1F321}\\x{1F324}-\\x{1F32C}\\x{1F336}\\x{1F37D}\\x{1F396}\\x{1F397}\\x{1F399}-\\x{1F39B}\\x{1F39E}\\x{1F39F}\\x{1F3CD}\\x{1F3CE}\\x{1F3D4}-\\x{1F3DF}\\x{1F3F5}\\x{1F3F7}\\x{1F43F}\\x{1F4FD}\\x{1F549}\\x{1F54A}\\x{1F56F}\\x{1F570}\\x{1F573}\\x{1F576}-\\x{1F579}\\x{1F587}\\x{1F58A}-\\x{1F58D}\\x{1F5A5}\\x{1F5A8}\\x{1F5B1}\\x{1F5B2}\\x{1F5BC}\\x{1F5C2}-\\x{1F5C4}\\x{1F5D1}-\\x{1F5D3}\\x{1F5DC}-\\x{1F5DE}\\x{1F5E1}\\x{1F5E3}\\x{1F5E8}\\x{1F5EF}\\x{1F5F3}\\x{1F5FA}\\x{1F6CB}\\x{1F6CD}-\\x{1F6CF}\\x{1F6E0}-\\x{1F6E5}\\x{1F6E9}\\x{1F6F0}\\x{1F6F3}])\\uFE0F|\\x{1F3F3}\\uFE0F\\u200D\\x{1F308}|\\x{1F469}\\u200D\\x{1F467}|\\x{1F469}\\u200D\\x{1F466}|\\x{1F635}\\u200D\\x{1F4AB}|\\x{1F62E}\\u200D\\x{1F4A8}|\\x{1F415}\\u200D\\x{1F9BA}|\\x{1F9D1}(?:\\x{1F3FF}|\\x{1F3FE}|\\x{1F3FD}|\\x{1F3FC}|\\x{1F3FB})?|\\x{1F469}(?:\\x{1F3FF}|\\x{1F3FE}|\\x{1F3FD}|\\x{1F3FC}|\\x{1F3FB})?|\\x{1F1FD}\\x{1F1F0}|\\x{1F1F6}\\x{1F1E6}|\\x{1F1F4}\\x{1F1F2}|\\x{1F408}\\u200D\\u2B1B|\\u2764\\uFE0F\\u200D[\\x{1F525}\\x{1FA79}]|\\x{1F441}\\uFE0F|\\x{1F3F3}\\uFE0F|\\x{1F1FF}[\\x{1F1E6}\\x{1F1F2}\\x{1F1FC}]|\\x{1F1FE}[\\x{1F1EA}\\x{1F1F9}]|\\x{1F1FC}[\\x{1F1EB}\\x{1F1F8}]|\\x{1F1FB}[\\x{1F1E6}\\x{1F1E8}\\x{1F1EA}\\x{1F1EC}\\x{1F1EE}\\x{1F1F3}\\x{1F1FA}]|\\x{1F1FA}[\\x{1F1E6}\\x{1F1EC}\\x{1F1F2}\\x{1F1F3}\\x{1F1F8}\\x{1F1FE}\\x{1F1FF}]|\\x{1F1F9}[\\x{1F1E6}\\x{1F1E8}\\x{1F1E9}\\x{1F1EB}-\\x{1F1ED}\\x{1F1EF}-\\x{1F1F4}\\x{1F1F7}\\x{1F1F9}\\x{1F1FB}\\x{1F1FC}\\x{1F1FF}]|\\x{1F1F8}[\\x{1F1E6}-\\x{1F1EA}\\x{1F1EC}-\\x{1F1F4}\\x{1F1F7}-\\x{1F1F9}\\x{1F1FB}\\x{1F1FD}-\\x{1F1FF}]|\\x{1F1F7}[\\x{1F1EA}\\x{1F1F4}\\x{1F1F8}\\x{1F1FA}\\x{1F1FC}]|\\x{1F1F5}[\\x{1F1E6}\\x{1F1EA}-\\x{1F1ED}\\x{1F1F0}-\\x{1F1F3}\\x{1F1F7}-\\x{1F1F9}\\x{1F1FC}\\x{1F1FE}]|\\x{1F1F3}[\\x{1F1E6}\\x{1F1E8}\\x{1F1EA}-\\x{1F1EC}\\x{1F1EE}\\x{1F1F1}\\x{1F1F4}\\x{1F1F5}\\x{1F1F7}\\x{1F1FA}\\x{1F1FF}]|\\x{1F1F2}[\\x{1F1E6}\\x{1F1E8}-\\x{1F1ED}\\x{1F1F0}-\\x{1F1FF}]|\\x{1F1F1}[\\x{1F1E6}-\\x{1F1E8}\\x{1F1EE}\\x{1F1F0}\\x{1F1F7}-\\x{1F1FB}\\x{1F1FE}]|\\x{1F1F0}[\\x{1F1EA}\\x{1F1EC}-\\x{1F1EE}\\x{1F1F2}\\x{1F1F3}\\x{1F1F5}\\x{1F1F7}\\x{1F1FC}\\x{1F1FE}\\x{1F1FF}]|\\x{1F1EF}[\\x{1F1EA}\\x{1F1F2}\\x{1F1F4}\\x{1F1F5}]|\\x{1F1EE}[\\x{1F1E8}-\\x{1F1EA}\\x{1F1F1}-\\x{1F1F4}\\x{1F1F6}-\\x{1F1F9}]|\\x{1F1ED}[\\x{1F1F0}\\x{1F1F2}\\x{1F1F3}\\x{1F1F7}\\x{1F1F9}\\x{1F1FA}]|\\x{1F1EC}[\\x{1F1E6}\\x{1F1E7}\\x{1F1E9}-\\x{1F1EE}\\x{1F1F1}-\\x{1F1F3}\\x{1F1F5}-\\x{1F1FA}\\x{1F1FC}\\x{1F1FE}]|\\x{1F1EB}[\\x{1F1EE}-\\x{1F1F0}\\x{1F1F2}\\x{1F1F4}\\x{1F1F7}]|\\x{1F1EA}[\\x{1F1E6}\\x{1F1E8}\\x{1F1EA}\\x{1F1EC}\\x{1F1ED}\\x{1F1F7}-\\x{1F1FA}]|\\x{1F1E9}[\\x{1F1EA}\\x{1F1EC}\\x{1F1EF}\\x{1F1F0}\\x{1F1F2}\\x{1F1F4}\\x{1F1FF}]|\\x{1F1E8}[\\x{1F1E6}\\x{1F1E8}\\x{1F1E9}\\x{1F1EB}-\\x{1F1EE}\\x{1F1F0}-\\x{1F1F5}\\x{1F1F7}\\x{1F1FA}-\\x{1F1FF}]|\\x{1F1E7}[\\x{1F1E6}\\x{1F1E7}\\x{1F1E9}-\\x{1F1EF}\\x{1F1F1}-\\x{1F1F4}\\x{1F1F6}-\\x{1F1F9}\\x{1F1FB}\\x{1F1FC}\\x{1F1FE}\\x{1F1FF}]|\\x{1F1E6}[\\x{1F1E8}-\\x{1F1EC}\\x{1F1EE}\\x{1F1F1}\\x{1F1F2}\\x{1F1F4}\\x{1F1F6}-\\x{1F1FA}\\x{1F1FC}\\x{1F1FD}\\x{1F1FF}]|[#\\*0-9]\\uFE0F\\u20E3|\\u2764\\uFE0F|[\\x{1F3C3}\\x{1F3C4}\\x{1F3CA}\\x{1F46E}\\x{1F470}\\x{1F471}\\x{1F473}\\x{1F477}\\x{1F481}\\x{1F482}\\x{1F486}\\x{1F487}\\x{1F645}-\\x{1F647}\\x{1F64B}\\x{1F64D}\\x{1F64E}\\x{1F6A3}\\x{1F6B4}-\\x{1F6B6}\\x{1F926}\\x{1F935}\\x{1F937}-\\x{1F939}\\x{1F93D}\\x{1F93E}\\x{1F9B8}\\x{1F9B9}\\x{1F9CD}-\\x{1F9CF}\\x{1F9D4}\\x{1F9D6}-\\x{1F9DD}][\\x{1F3FB}-\\x{1F3FF}]|[\\u26F9\\x{1F3CB}\\x{1F3CC}\\x{1F575}][\\uFE0F\\x{1F3FB}-\\x{1F3FF}]|\\x{1F3F4}|[\\u270A\\u270B\\x{1F385}\\x{1F3C2}\\x{1F3C7}\\x{1F442}\\x{1F443}\\x{1F446}-\\x{1F450}\\x{1F466}\\x{1F467}\\x{1F46B}-\\x{1F46D}\\x{1F472}\\x{1F474}-\\x{1F476}\\x{1F478}\\x{1F47C}\\x{1F483}\\x{1F485}\\x{1F48F}\\x{1F491}\\x{1F4AA}\\x{1F57A}\\x{1F595}\\x{1F596}\\x{1F64C}\\x{1F64F}\\x{1F6C0}\\x{1F6CC}\\x{1F90C}\\x{1F90F}\\x{1F918}-\\x{1F91C}\\x{1F91E}\\x{1F91F}\\x{1F930}-\\x{1F934}\\x{1F936}\\x{1F977}\\x{1F9B5}\\x{1F9B6}\\x{1F9BB}\\x{1F9D2}\\x{1F9D3}\\x{1F9D5}][\\x{1F3FB}-\\x{1F3FF}]|[\\u261D\\u270C\\u270D\\x{1F574}\\x{1F590}][\\uFE0F\\x{1F3FB}-\\x{1F3FF}]|[\\u270A\\u270B\\x{1F385}\\x{1F3C2}\\x{1F3C7}\\x{1F408}\\x{1F415}\\x{1F43B}\\x{1F442}\\x{1F443}\\x{1F446}-\\x{1F450}\\x{1F466}\\x{1F467}\\x{1F46B}-\\x{1F46D}\\x{1F472}\\x{1F474}-\\x{1F476}\\x{1F478}\\x{1F47C}\\x{1F483}\\x{1F485}\\x{1F48F}\\x{1F491}\\x{1F4AA}\\x{1F57A}\\x{1F595}\\x{1F596}\\x{1F62E}\\x{1F635}\\x{1F636}\\x{1F64C}\\x{1F64F}\\x{1F6C0}\\x{1F6CC}\\x{1F90C}\\x{1F90F}\\x{1F918}-\\x{1F91C}\\x{1F91E}\\x{1F91F}\\x{1F930}-\\x{1F934}\\x{1F936}\\x{1F977}\\x{1F9B5}\\x{1F9B6}\\x{1F9BB}\\x{1F9D2}\\x{1F9D3}\\x{1F9D5}]|[\\x{1F3C3}\\x{1F3C4}\\x{1F3CA}\\x{1F46E}\\x{1F470}\\x{1F471}\\x{1F473}\\x{1F477}\\x{1F481}\\x{1F482}\\x{1F486}\\x{1F487}\\x{1F645}-\\x{1F647}\\x{1F64B}\\x{1F64D}\\x{1F64E}\\x{1F6A3}\\x{1F6B4}-\\x{1F6B6}\\x{1F926}\\x{1F935}\\x{1F937}-\\x{1F939}\\x{1F93D}\\x{1F93E}\\x{1F9B8}\\x{1F9B9}\\x{1F9CD}-\\x{1F9CF}\\x{1F9D4}\\x{1F9D6}-\\x{1F9DD}]|[\\x{1F46F}\\x{1F93C}\\x{1F9DE}\\x{1F9DF}]|[\\u231A\\u231B\\u23E9-\\u23EC\\u23F0\\u23F3\\u25FD\\u25FE\\u2614\\u2615\\u2648-\\u2653\\u267F\\u2693\\u26A1\\u26AA\\u26AB\\u26BD\\u26BE\\u26C4\\u26C5\\u26CE\\u26D4\\u26EA\\u26F2\\u26F3\\u26F5\\u26FA\\u26FD\\u2705\\u2728\\u274C\\u274E\\u2753-\\u2755\\u2757\\u2795-\\u2797\\u27B0\\u27BF\\u2B1B\\u2B1C\\u2B50\\u2B55\\x{1F004}\\x{1F0CF}\\x{1F18E}\\x{1F191}-\\x{1F19A}\\x{1F201}\\x{1F21A}\\x{1F22F}\\x{1F232}-\\x{1F236}\\x{1F238}-\\x{1F23A}\\x{1F250}\\x{1F251}\\x{1F300}-\\x{1F320}\\x{1F32D}-\\x{1F335}\\x{1F337}-\\x{1F37C}\\x{1F37E}-\\x{1F384}\\x{1F386}-\\x{1F393}\\x{1F3A0}-\\x{1F3C1}\\x{1F3C5}\\x{1F3C6}\\x{1F3C8}\\x{1F3C9}\\x{1F3CF}-\\x{1F3D3}\\x{1F3E0}-\\x{1F3F0}\\x{1F3F8}-\\x{1F407}\\x{1F409}-\\x{1F414}\\x{1F416}-\\x{1F43A}\\x{1F43C}-\\x{1F43E}\\x{1F440}\\x{1F444}\\x{1F445}\\x{1F451}-\\x{1F465}\\x{1F46A}\\x{1F479}-\\x{1F47B}\\x{1F47D}-\\x{1F480}\\x{1F484}\\x{1F488}-\\x{1F48E}\\x{1F490}\\x{1F492}-\\x{1F4A9}\\x{1F4AB}-\\x{1F4FC}\\x{1F4FF}-\\x{1F53D}\\x{1F54B}-\\x{1F54E}\\x{1F550}-\\x{1F567}\\x{1F5A4}\\x{1F5FB}-\\x{1F62D}\\x{1F62F}-\\x{1F634}\\x{1F637}-\\x{1F644}\\x{1F648}-\\x{1F64A}\\x{1F680}-\\x{1F6A2}\\x{1F6A4}-\\x{1F6B3}\\x{1F6B7}-\\x{1F6BF}\\x{1F6C1}-\\x{1F6C5}\\x{1F6D0}-\\x{1F6D2}\\x{1F6D5}-\\x{1F6D7}\\x{1F6EB}\\x{1F6EC}\\x{1F6F4}-\\x{1F6FC}\\x{1F7E0}-\\x{1F7EB}\\x{1F90D}\\x{1F90E}\\x{1F910}-\\x{1F917}\\x{1F91D}\\x{1F920}-\\x{1F925}\\x{1F927}-\\x{1F92F}\\x{1F93A}\\x{1F93F}-\\x{1F945}\\x{1F947}-\\x{1F976}\\x{1F978}\\x{1F97A}-\\x{1F9B4}\\x{1F9B7}\\x{1F9BA}\\x{1F9BC}-\\x{1F9CB}\\x{1F9D0}\\x{1F9E0}-\\x{1F9FF}\\x{1FA70}-\\x{1FA74}\\x{1FA78}-\\x{1FA7A}\\x{1FA80}-\\x{1FA86}\\x{1FA90}-\\x{1FAA8}\\x{1FAB0}-\\x{1FAB6}\\x{1FAC0}-\\x{1FAC2}\\x{1FAD0}-\\x{1FAD6}]", 66);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return (C17QZ) C1486650ogG.LIZJ(C17QZ.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        RevenueInitializer.INSTANCE.ensureInitialized();
        return (InterfaceC1428520nAV) C1486800ogV.LIZ(InterfaceC1428520nAV.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        RevenueInitializer.INSTANCE.ensureInitialized();
        return (InterfaceC921420Zyb) C1486800ogV.LIZ(InterfaceC921420Zyb.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        RevenueInitializer.INSTANCE.ensureInitialized();
        return (InterfaceC1610406Cd) C1486800ogV.LIZ(InterfaceC1610406Cd.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return BehaviorSubject.createDefault(new C212598181p(RestartLiveStatus.WAITING));
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return (AssetsService) C1486800ogV.LIZ(AssetsService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return (InterfaceC21223717uq) C1486800ogV.LIZ(InterfaceC21223717uq.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return Boolean.valueOf(C1646760sqV.LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return Boolean.valueOf(C1646760sqV.LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return Boolean.valueOf(C1646760sqV.LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return Boolean.valueOf(C21201217rD.LJII());
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return KevaSpAopHook.getSharedPreferences(C1891780zDh.LIZ(), "open_game", 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return Boolean.valueOf(((Boolean) C1649330sue.LJJLIIIJILLIZJL.getValue(null, C1649330sue.LIZ[60])).booleanValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        return Boolean.valueOf(((Boolean) C1649330sue.LJJLIIIJJIZ.getValue(null, C1649330sue.LIZ[62])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS341S0000000_43 aFLambdaS341S0000000_43) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.disableHtmlEscaping();
        gsonBuilder.addSerializationExclusionStrategy(new ExclusionStrategy() { // from class: X.17wj
            @Override // com.google.gson.ExclusionStrategy
            public final boolean shouldSkipClass(Class<?> cls) {
                return false;
            }

            @Override // com.google.gson.ExclusionStrategy
            public final boolean shouldSkipField(FieldAttributes field) {
                Intrinsics.checkNotNullParameter(field, "field");
                if (field.getAnnotation(TraceExclude.class) == null && !(FieldAttributes.class instanceof IImageModel)) {
                    return false;
                }
                return true;
            }
        });
        gsonBuilder.registerTypeAdapter(IBaseUser.class, new UserSerializer());
        gsonBuilder.registerTypeAdapter(IGift.class, new GiftSerializer());
        gsonBuilder.registerTypeAdapter(C1651860syj.class, new DialogIconModelSerializer());
        gsonBuilder.registerTypeAdapter(IImageModel.class, new ImageModelSerializer());
        return gsonBuilder.create();
    }
}
