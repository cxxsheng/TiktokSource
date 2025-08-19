package kotlin.jvm.internal;

import X.AbstractC21070617Qv;
import X.C1637680sbr;
import X.C1652120sz9;
import X.C17ZD;
import X.C17ZE;
import X.C17ZI;
import X.C21070517Qu;
import X.C21102817bL;
import X.C21105317bk;
import X.InterfaceC21118617dt;
import android.view.ViewGroup;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.core.arch.mvvm.StateBuffer;
import com.bytedance.android.live.profit.redpacket.trace.RedPacketTraceMonitor;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.CounterData;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftBuffCardViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftDIYViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftGroupViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftListViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftReceiverStateMachineState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftReceiverViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftSearchViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTabViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GroupViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.PagerListData;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.TopicPagerListData;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes39.dex */
public class AFLambdaS458S0000000_43 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(112);
    public final int $t;

    public static AFLambdaS458S0000000_43 get$arr$(int i) {
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = (AFLambdaS458S0000000_43) arr$.get(i);
        if (aFLambdaS458S0000000_43 != null) {
            return aFLambdaS458S0000000_43;
        }
        arr$.compareAndSet(i, null, new AFLambdaS458S0000000_43(i));
        return (AFLambdaS458S0000000_43) arr$.get(i);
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
            case 48:
                return invoke$48(this, obj, obj2);
            case 49:
                return invoke$49(this, obj, obj2);
            case 50:
                return invoke$50(this, obj, obj2);
            case 51:
                return invoke$51(this, obj, obj2);
            case 52:
                return invoke$52(this, obj, obj2);
            case 53:
                return invoke$53(this, obj, obj2);
            case 54:
                return invoke$54(this, obj, obj2);
            case 55:
                return invoke$55(this, obj, obj2);
            case 56:
                return invoke$56(this, obj, obj2);
            case 57:
                return invoke$57(this, obj, obj2);
            case 58:
                return invoke$58(this, obj, obj2);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj, obj2);
            case 60:
                return invoke$60(this, obj, obj2);
            case 61:
                return invoke$61(this, obj, obj2);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj, obj2);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj, obj2);
            case 64:
                return invoke$64(this, obj, obj2);
            case 65:
                return invoke$65(this, obj, obj2);
            case 66:
                return invoke$66(this, obj, obj2);
            case 67:
                return invoke$67(this, obj, obj2);
            case 68:
                return invoke$68(this, obj, obj2);
            case 69:
                return invoke$69(this, obj, obj2);
            case 70:
                return invoke$70(this, obj, obj2);
            case 71:
                return invoke$71(this, obj, obj2);
            case 72:
                return invoke$72(this, obj, obj2);
            case 73:
                return invoke$73(this, obj, obj2);
            case 74:
                return invoke$74(this, obj, obj2);
            case 75:
                return invoke$75(this, obj, obj2);
            case 76:
                return invoke$76(this, obj, obj2);
            case 77:
                return invoke$77(this, obj, obj2);
            case 78:
                return invoke$78(this, obj, obj2);
            case 79:
                return invoke$79(this, obj, obj2);
            case 80:
                return invoke$80(this, obj, obj2);
            case 81:
                return invoke$81(this, obj, obj2);
            case 82:
                return invoke$82(this, obj, obj2);
            case 83:
                return invoke$83(this, obj, obj2);
            case 84:
                return invoke$84(this, obj, obj2);
            case 85:
                return invoke$85(this, obj, obj2);
            case 86:
                return invoke$86(this, obj, obj2);
            case 87:
                return invoke$87(this, obj, obj2);
            case 88:
                return invoke$88(this, obj, obj2);
            case 89:
                return invoke$89(this, obj, obj2);
            case 90:
                return invoke$90(this, obj, obj2);
            case 91:
                return invoke$91(this, obj, obj2);
            case 92:
                return invoke$92(this, obj, obj2);
            case 93:
                return invoke$93(this, obj, obj2);
            case 94:
                return invoke$94(this, obj, obj2);
            case 95:
                return invoke$95(this, obj, obj2);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this, obj, obj2);
            case 97:
                return invoke$97(this, obj, obj2);
            case 98:
                return invoke$98(this, obj, obj2);
            case 99:
                return invoke$99(this, obj, obj2);
            case 100:
                return invoke$100(this, obj, obj2);
            case 101:
                return invoke$101(this, obj, obj2);
            case 102:
                return invoke$102(this, obj, obj2);
            case 103:
                return invoke$103(this, obj, obj2);
            case 104:
                return invoke$104(this, obj, obj2);
            case 105:
                return invoke$105(this, obj, obj2);
            case 106:
                return invoke$106(this, obj, obj2);
            case 107:
                return invoke$107(this, obj, obj2);
            case 108:
                return invoke$108(this, obj, obj2);
            case 109:
                return invoke$109(this, obj, obj2);
            case 110:
                return invoke$110(this, obj, obj2);
            case 111:
                return invoke$111(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS458S0000000_43(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(obj, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(obj2, "<anonymous parameter 1>");
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        PagerListData it = (PagerListData) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getTopicPagerListData();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        C17ZI it = (C17ZI) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return (InterfaceC21118617dt) it.LIZJ.getValue(it, C17ZI.LJ[2]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        C17ZE it = (C17ZE) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return (InterfaceC21118617dt) it.LIZJ.getValue(it, C17ZE.LJI[2]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        GiftTopViewState it = (GiftTopViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGiftCollectionViewState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        GiftTopViewState it = (GiftTopViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getCustomBarViewState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        GiftTopViewState it = (GiftTopViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGiftDIYContainerViewState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        GiftTopViewState it = (GiftTopViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDiyCardViewState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        GiftTopViewState it = (GiftTopViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getEmptySate();
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        GiftTopViewState it = (GiftTopViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGiftGroupContainerViewState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        GiftTopViewState it = (GiftTopViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGroupViewState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        GiftTopViewState it = (GiftTopViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getLynxGrowthTouchState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        GiftTopViewState it = (GiftTopViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGiftSeriesViewState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        GiftTopViewState it = (GiftTopViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getTopDetailState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        C17ZE it = (C17ZE) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return (InterfaceC21118617dt) it.LJ.getValue(it, C17ZE.LJI[4]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        GiftTopViewState it = (GiftTopViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGiftTopMarketingViewState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        C17ZI it = (C17ZI) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return (InterfaceC21118617dt) it.LIZLLL.getValue(it, C17ZI.LJ[3]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        C17ZI it = (C17ZI) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return (InterfaceC21118617dt) it.LIZJ.getValue(it, C17ZI.LJ[2]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        C17ZI it = (C17ZI) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return (InterfaceC21118617dt) it.LIZ.getValue(it, C17ZI.LJ[0]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        C17ZD it = (C17ZD) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return (InterfaceC21118617dt) it.LIZLLL.getValue(it, C17ZD.LJI[3]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        C17ZD it = (C17ZD) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return (InterfaceC21118617dt) it.LIZJ.getValue(it, C17ZD.LJI[2]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        C17ZD it = (C17ZD) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return (InterfaceC21118617dt) it.LJFF.getValue(it, C17ZD.LJI[5]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        C17ZD it = (C17ZD) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return (InterfaceC21118617dt) it.LJ.getValue(it, C17ZD.LJI[4]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        C17ZE it = (C17ZE) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return (InterfaceC21118617dt) it.LJFF.getValue(it, C17ZE.LJI[5]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        C17ZI it = (C17ZI) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return (InterfaceC21118617dt) it.LIZ.getValue(it, C17ZI.LJ[0]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        C17ZE it = (C17ZE) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return (InterfaceC21118617dt) it.LIZLLL.getValue(it, C17ZE.LJI[3]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        C17ZI it = (C17ZI) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return (InterfaceC21118617dt) it.LIZIZ.getValue(it, C17ZI.LJ[1]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        C17ZE it = (C17ZE) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return (InterfaceC21118617dt) it.LIZJ.getValue(it, C17ZE.LJI[2]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        C17ZE it = (C17ZE) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return (InterfaceC21118617dt) it.LJ.getValue(it, C17ZE.LJI[4]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        C17ZI it = (C17ZI) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return (InterfaceC21118617dt) it.LIZLLL.getValue(it, C17ZI.LJ[3]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftVerticalState it = (GiftVerticalState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getComboState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftPanelState it = (GiftPanelState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDsNoticeState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftPanelState it = (GiftPanelState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGiftDetailViewState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        C17ZD it = (C17ZD) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return (InterfaceC21118617dt) it.LIZLLL.getValue(it, C17ZD.LJI[3]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftPanelState it = (GiftPanelState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGiftDynamicPanelState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftPanelState it = (GiftPanelState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getListState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftPanelState it = (GiftPanelState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getNoticeState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftPanelState it = (GiftPanelState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getReceiverState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftPanelState it = (GiftPanelState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getRechargeState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftSearchViewState it = (GiftSearchViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getComboState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftPanelState it = (GiftPanelState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getSearchViewState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftSearchViewState it = (GiftSearchViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getSearchItemDataList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        ViewGroup viewGroup = (ViewGroup) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        return new C1652120sz9(viewGroup, -1, 0, true, 4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftPanelState it = (GiftPanelState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getTabState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        C17ZD it = (C17ZD) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return (InterfaceC21118617dt) it.LIZJ.getValue(it, C17ZD.LJI[2]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftTabViewState it = (GiftTabViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGiftTabItemList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftPanelState it = (GiftPanelState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getTopExchangeState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftPanelState it = (GiftPanelState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGiftTopPanelState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftPanelState it = (GiftPanelState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getTopState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftPanelState it = (GiftPanelState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getTopicState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftPanelState it = (GiftPanelState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getUserInfoState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftListViewState it = (GiftListViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getVerticalStyleState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftVerticalState it = (GiftVerticalState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getPanelList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftReceiverViewState it = (GiftReceiverViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getReceiverState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftReceiverStateMachineState it = (GiftReceiverStateMachineState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getReceiverItemList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        C17ZD it = (C17ZD) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return (InterfaceC21118617dt) it.LJFF.getValue(it, C17ZD.LJI[5]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        PagerListData it = (PagerListData) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getCounterDataList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        CounterData it = (CounterData) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getItemDataList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        TopicPagerListData it = (TopicPagerListData) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getItemDataList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        PagerListData it = (PagerListData) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getItemDataList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftTopViewState it = (GiftTopViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getActivityState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftTopViewState it = (GiftTopViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGiftBannerViewState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftTopViewState it = (GiftTopViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getBuffCardViewState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftBuffCardViewState it = (GiftBuffCardViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getBuffCardList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftTopViewState it = (GiftTopViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGiftBuffContainerViewState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftTopViewState it = (GiftTopViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGiftCollectionViewState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        C17ZD it = (C17ZD) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return (InterfaceC21118617dt) it.LJ.getValue(it, C17ZD.LJI[4]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftTopViewState it = (GiftTopViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getCustomBarViewState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftTopViewState it = (GiftTopViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGiftDIYContainerViewState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftTopViewState it = (GiftTopViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDiyCardViewState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftDIYViewState it = (GiftDIYViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDiyCardList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftTopViewState it = (GiftTopViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getEmptySate();
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftTopViewState it = (GiftTopViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getTopDetailState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftTopViewState it = (GiftTopViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getEmptySate();
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftTopViewState it = (GiftTopViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGiftGroupContainerViewState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftTopViewState it = (GiftTopViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGroupViewState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftGroupViewState it = (GiftGroupViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGroupItemList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        C17ZE it = (C17ZE) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return (InterfaceC21118617dt) it.LJFF.getValue(it, C17ZE.LJI[5]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftPanelState it = (GiftPanelState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGroupViewState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GroupViewState it = (GroupViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGroupItemList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftTopViewState it = (GiftTopViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGiftCarnivalViewState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftTopViewState it = (GiftTopViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getLynxGrowthTouchState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftTopViewState it = (GiftTopViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGiftTopMarketingViewState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftTopViewState it = (GiftTopViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGiftCarouselViewState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        GiftTopViewState it = (GiftTopViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGiftSeriesViewState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        GiftPanelState it = (GiftPanelState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDsNoticeState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        GiftPanelState it = (GiftPanelState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGiftDetailViewState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        GiftPanelState it = (GiftPanelState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGiftDynamicPanelState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        C17ZE it = (C17ZE) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return (InterfaceC21118617dt) it.LIZLLL.getValue(it, C17ZE.LJI[3]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        GiftPanelState it = (GiftPanelState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getListState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        GiftPanelState it = (GiftPanelState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getNoticeState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        GiftReceiverViewState it = (GiftReceiverViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getReceiverState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        GiftPanelState it = (GiftPanelState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getReceiverState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        GiftPanelState it = (GiftPanelState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getRechargeState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        GiftPanelState it = (GiftPanelState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getSearchViewState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        GiftPanelState it = (GiftPanelState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getTabState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        GiftPanelState it = (GiftPanelState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getTopExchangeState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        GiftPanelState it = (GiftPanelState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGiftTopPanelState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        GiftPanelState it = (GiftPanelState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getTopState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21105317bk register = (C21105317bk) obj;
        C17ZI it = (C17ZI) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return (InterfaceC21118617dt) it.LIZIZ.getValue(it, C17ZI.LJ[1]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        GiftPanelState it = (GiftPanelState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getTopicState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        GiftPanelState it = (GiftPanelState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getUserInfoState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        GiftListViewState it = (GiftListViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getVerticalStyleState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        GiftTopViewState it = (GiftTopViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getActivityState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        GiftPanelState it = (GiftPanelState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGroupViewState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        GiftTopViewState it = (GiftTopViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGiftBannerViewState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        GiftTopViewState it = (GiftTopViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGiftBuffContainerViewState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        GiftTopViewState it = (GiftTopViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getBuffCardViewState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        GiftTopViewState it = (GiftTopViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGiftCarnivalViewState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        C21102817bL register = (C21102817bL) obj;
        GiftTopViewState it = (GiftTopViewState) obj2;
        Intrinsics.checkNotNullParameter(register, "$this$register");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGiftCarouselViewState();
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        StateBuffer create = (StateBuffer) obj;
        AbstractC21070617Qv s = (AbstractC21070617Qv) obj2;
        Intrinsics.checkNotNullParameter(create, "$this$create");
        Intrinsics.checkNotNullParameter(s, "s");
        if ((s instanceof C21070517Qu) && ((C21070517Qu) s).LIZIZ) {
            create.LIZJ(new C1637680sbr());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS458S0000000_43 aFLambdaS458S0000000_43, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String errorMessage = (String) obj2;
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("error_code", String.valueOf(iIntValue));
        linkedHashMap.put(PushMessageHelper.ERROR_MESSAGE, errorMessage);
        RedPacketTraceMonitor.LIZ(RedPacketTraceMonitor.EventName.TTLIVE_LYNX_CARD_LOAD_ERROR.getEventName(), RedPacketTraceMonitor.Step.ON_INNER_FALLBACK.getStep(), linkedHashMap);
        return Unit.INSTANCE;
    }
}
