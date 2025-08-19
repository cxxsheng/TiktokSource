package kotlin.jvm.internal;

import X.C0KA0;
import X.C1844470xzO;
import X.C1844500xzR;
import X.C1844510xzS;
import X.C1847250y3s;
import X.C1854550yFe;
import X.C1854740yFx;
import X.C1855030yGQ;
import X.C1855040yGR;
import X.C1855070yGU;
import X.C1855400yH1;
import androidx.core.view.MotionEventCompat;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.topbar.IncentiveTopbarLogic;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.IncentiveChatGroupInviteViewHolder;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.IncentiveChatGroupReceiveViewHolder;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.IncentiveChatPrivateInviteViewHolder;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.IncentiveChatGroupInviteCellUI;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.IncentiveChatGroupReceiveCellUI;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.IncentiveChatPrivateInviteCellUI;
import com.ss.android.ugc.aweme.im.sdk.group.FetchGroupListResult;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupListViewModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public class ALambdaS60S0100100_36 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS60S0100100_36) kotlin.jvm.internal.ALambdaS60S0100100_36.j1 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS60S0100100_36) kotlin.jvm.internal.ALambdaS60S0100100_36.l0 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS60S0100100_36, kotlin.jvm.internal.Lambda] */
    public ALambdaS60S0100100_36(long j, long j2, C1844510xzS<C1844470xzO> c1844510xzS) {
        long j3;
        Object obj;
        lambda.$t = c1844510xzS;
        lambda.j1 = j3;
        lambda.l0 = obj;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS60S0100100_36(long j, Long l, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS60S0100100_36(long j, Throwable th, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS60S0100100_36(IncentiveChatGroupInviteViewHolder incentiveChatGroupInviteViewHolder, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = incentiveChatGroupInviteViewHolder;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS60S0100100_36(IncentiveChatPrivateInviteViewHolder incentiveChatPrivateInviteViewHolder, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = incentiveChatPrivateInviteViewHolder;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0000: IPUT (r6 I:int), (r2 I:kotlin.jvm.internal.ALambdaS60S0100100_36) kotlin.jvm.internal.ALambdaS60S0100100_36.$t int, block:B:2:0x0000 */
    public ALambdaS60S0100100_36(Function1 function1, Function1<? super Integer, Unit> function12, long j) {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        Integer num;
        C1855040yGR mobCommon = (C1855040yGR) obj;
        Intrinsics.checkNotNullParameter(mobCommon, "$this$mobCommon");
        C1854740yFx c1854740yFx = (C1854740yFx) aLambdaS60S0100100_36.l0;
        if (c1854740yFx != null) {
            num = c1854740yFx.LIZ;
        } else {
            num = null;
        }
        mobCommon.LIZIZ = num;
        mobCommon.LIZ = Long.valueOf(System.currentTimeMillis() - aLambdaS60S0100100_36.j1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        C1855040yGR mobCommon = (C1855040yGR) obj;
        Intrinsics.checkNotNullParameter(mobCommon, "$this$mobCommon");
        mobCommon.LIZ = Long.valueOf(System.currentTimeMillis() - aLambdaS60S0100100_36.j1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("response illegal-");
        sb.append(((Throwable) aLambdaS60S0100100_36.l0).getMessage());
        mobCommon.LJIIIIZZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        C1855040yGR mobCommon = (C1855040yGR) obj;
        Intrinsics.checkNotNullParameter(mobCommon, "$this$mobCommon");
        mobCommon.LIZ = Long.valueOf(System.currentTimeMillis() - aLambdaS60S0100100_36.j1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("response illegal-");
        sb.append(((Throwable) aLambdaS60S0100100_36.l0).getMessage());
        mobCommon.LJIIIIZZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        C1855040yGR mobCommon = (C1855040yGR) obj;
        Intrinsics.checkNotNullParameter(mobCommon, "$this$mobCommon");
        mobCommon.LIZ = Long.valueOf(System.currentTimeMillis() - aLambdaS60S0100100_36.j1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("response illegal-");
        sb.append(((Throwable) aLambdaS60S0100100_36.l0).getMessage());
        mobCommon.LJIIIIZZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        C1855040yGR mobCommon = (C1855040yGR) obj;
        Intrinsics.checkNotNullParameter(mobCommon, "$this$mobCommon");
        mobCommon.LIZ = Long.valueOf(System.currentTimeMillis() - aLambdaS60S0100100_36.j1);
        mobCommon.LIZIZ = Integer.valueOf(((C1844510xzS) aLambdaS60S0100100_36.l0).LIZIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        C1855040yGR mobCommon = (C1855040yGR) obj;
        Intrinsics.checkNotNullParameter(mobCommon, "$this$mobCommon");
        mobCommon.LIZ = Long.valueOf(System.currentTimeMillis() - aLambdaS60S0100100_36.j1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("response illegal-");
        sb.append(((Throwable) aLambdaS60S0100100_36.l0).getMessage());
        mobCommon.LJIIIIZZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        long jLongValue;
        C1855040yGR mobCommon = (C1855040yGR) obj;
        Intrinsics.checkNotNullParameter(mobCommon, "$this$mobCommon");
        long j = aLambdaS60S0100100_36.j1;
        Long l = (Long) aLambdaS60S0100100_36.l0;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        mobCommon.LIZ = Long.valueOf(j - jLongValue);
        mobCommon.LJIIIIZZ = "userType invalid";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        long jLongValue;
        C1855040yGR mobCommon = (C1855040yGR) obj;
        Intrinsics.checkNotNullParameter(mobCommon, "$this$mobCommon");
        long j = aLambdaS60S0100100_36.j1;
        Long l = (Long) aLambdaS60S0100100_36.l0;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        mobCommon.LIZ = Long.valueOf(j - jLongValue);
        mobCommon.LIZJ = Long.valueOf(System.currentTimeMillis() - aLambdaS60S0100100_36.j1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        Integer numValueOf;
        C1855040yGR mobCommon = (C1855040yGR) obj;
        Intrinsics.checkNotNullParameter(mobCommon, "$this$mobCommon");
        C1844510xzS c1844510xzS = (C1844510xzS) aLambdaS60S0100100_36.l0;
        if (c1844510xzS != null) {
            numValueOf = Integer.valueOf(c1844510xzS.LIZJ());
        } else {
            numValueOf = null;
        }
        mobCommon.LIZIZ = numValueOf;
        mobCommon.LIZ = Long.valueOf(System.currentTimeMillis() - aLambdaS60S0100100_36.j1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        C1855040yGR mobCommon = (C1855040yGR) obj;
        Intrinsics.checkNotNullParameter(mobCommon, "$this$mobCommon");
        mobCommon.LIZ = Long.valueOf(System.currentTimeMillis() - aLambdaS60S0100100_36.j1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("response illegal-");
        sb.append(((Throwable) aLambdaS60S0100100_36.l0).getMessage());
        mobCommon.LJIIIIZZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        Integer numValueOf;
        C1855040yGR mobCommon = (C1855040yGR) obj;
        Intrinsics.checkNotNullParameter(mobCommon, "$this$mobCommon");
        C1844510xzS c1844510xzS = (C1844510xzS) aLambdaS60S0100100_36.l0;
        if (c1844510xzS != null) {
            numValueOf = Integer.valueOf(c1844510xzS.LIZJ());
        } else {
            numValueOf = null;
        }
        mobCommon.LIZIZ = numValueOf;
        mobCommon.LIZ = Long.valueOf(System.currentTimeMillis() - aLambdaS60S0100100_36.j1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        C1855040yGR mobCommon = (C1855040yGR) obj;
        Intrinsics.checkNotNullParameter(mobCommon, "$this$mobCommon");
        mobCommon.LIZ = Long.valueOf(System.currentTimeMillis() - aLambdaS60S0100100_36.j1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("response illegal-");
        sb.append(((Throwable) aLambdaS60S0100100_36.l0).getMessage());
        mobCommon.LJIIIIZZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        Integer numValueOf;
        C1855040yGR mobCommon = (C1855040yGR) obj;
        Intrinsics.checkNotNullParameter(mobCommon, "$this$mobCommon");
        C1844510xzS c1844510xzS = (C1844510xzS) aLambdaS60S0100100_36.l0;
        if (c1844510xzS != null) {
            numValueOf = Integer.valueOf(c1844510xzS.LIZJ());
        } else {
            numValueOf = null;
        }
        mobCommon.LIZIZ = numValueOf;
        mobCommon.LIZ = Long.valueOf(System.currentTimeMillis() - aLambdaS60S0100100_36.j1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        C1855040yGR mobCommon = (C1855040yGR) obj;
        Intrinsics.checkNotNullParameter(mobCommon, "$this$mobCommon");
        mobCommon.LIZ = Long.valueOf(System.currentTimeMillis() - aLambdaS60S0100100_36.j1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("response illegal-");
        sb.append(((Throwable) aLambdaS60S0100100_36.l0).getMessage());
        mobCommon.LJIIIIZZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        Integer numValueOf;
        C1855040yGR mobCommon = (C1855040yGR) obj;
        Intrinsics.checkNotNullParameter(mobCommon, "$this$mobCommon");
        C1844510xzS c1844510xzS = (C1844510xzS) aLambdaS60S0100100_36.l0;
        if (c1844510xzS != null) {
            numValueOf = Integer.valueOf(c1844510xzS.LIZJ());
        } else {
            numValueOf = null;
        }
        mobCommon.LIZIZ = numValueOf;
        mobCommon.LIZ = Long.valueOf(System.currentTimeMillis() - aLambdaS60S0100100_36.j1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        C1855040yGR mobCommon = (C1855040yGR) obj;
        Intrinsics.checkNotNullParameter(mobCommon, "$this$mobCommon");
        mobCommon.LIZ = Long.valueOf(System.currentTimeMillis() - aLambdaS60S0100100_36.j1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("response illegal-");
        sb.append(((Throwable) aLambdaS60S0100100_36.l0).getMessage());
        mobCommon.LJIIIIZZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        Integer numValueOf;
        C1855040yGR mobCommon = (C1855040yGR) obj;
        Intrinsics.checkNotNullParameter(mobCommon, "$this$mobCommon");
        C1844510xzS c1844510xzS = (C1844510xzS) aLambdaS60S0100100_36.l0;
        if (c1844510xzS != null) {
            numValueOf = Integer.valueOf(c1844510xzS.LIZJ());
        } else {
            numValueOf = null;
        }
        mobCommon.LIZIZ = numValueOf;
        mobCommon.LIZ = Long.valueOf(System.currentTimeMillis() - aLambdaS60S0100100_36.j1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        C1855040yGR mobCommon = (C1855040yGR) obj;
        Intrinsics.checkNotNullParameter(mobCommon, "$this$mobCommon");
        mobCommon.LIZ = Long.valueOf(System.currentTimeMillis() - aLambdaS60S0100100_36.j1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("response illegal-");
        sb.append(((Throwable) aLambdaS60S0100100_36.l0).getMessage());
        mobCommon.LJIIIIZZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        C1855040yGR mobCommon = (C1855040yGR) obj;
        Intrinsics.checkNotNullParameter(mobCommon, "$this$mobCommon");
        mobCommon.LIZ = Long.valueOf(System.currentTimeMillis() - aLambdaS60S0100100_36.j1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("response illegal-");
        sb.append(((Throwable) aLambdaS60S0100100_36.l0).getMessage());
        mobCommon.LJIIIIZZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        Integer numValueOf;
        C1855040yGR mobCommon = (C1855040yGR) obj;
        Intrinsics.checkNotNullParameter(mobCommon, "$this$mobCommon");
        C1844510xzS c1844510xzS = (C1844510xzS) aLambdaS60S0100100_36.l0;
        if (c1844510xzS != null) {
            numValueOf = Integer.valueOf(c1844510xzS.LIZJ());
        } else {
            numValueOf = null;
        }
        mobCommon.LIZIZ = numValueOf;
        mobCommon.LIZ = Long.valueOf(System.currentTimeMillis() - aLambdaS60S0100100_36.j1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        C1855040yGR mobCommon = (C1855040yGR) obj;
        Intrinsics.checkNotNullParameter(mobCommon, "$this$mobCommon");
        mobCommon.LIZ = Long.valueOf(System.currentTimeMillis() - aLambdaS60S0100100_36.j1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("response illegal-");
        sb.append(((Throwable) aLambdaS60S0100100_36.l0).getMessage());
        mobCommon.LJIIIIZZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        Integer numValueOf;
        C1855040yGR mobCommon = (C1855040yGR) obj;
        Intrinsics.checkNotNullParameter(mobCommon, "$this$mobCommon");
        C1844510xzS c1844510xzS = (C1844510xzS) aLambdaS60S0100100_36.l0;
        if (c1844510xzS != null) {
            numValueOf = Integer.valueOf(c1844510xzS.LIZJ());
        } else {
            numValueOf = null;
        }
        mobCommon.LIZIZ = numValueOf;
        mobCommon.LIZ = Long.valueOf(System.currentTimeMillis() - aLambdaS60S0100100_36.j1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        C1855040yGR mobCommon = (C1855040yGR) obj;
        Intrinsics.checkNotNullParameter(mobCommon, "$this$mobCommon");
        mobCommon.LIZ = Long.valueOf(System.currentTimeMillis() - aLambdaS60S0100100_36.j1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("response illegal-");
        sb.append(((Throwable) aLambdaS60S0100100_36.l0).getMessage());
        mobCommon.LJIIIIZZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        Integer numValueOf;
        C1855040yGR mobCommon = (C1855040yGR) obj;
        Intrinsics.checkNotNullParameter(mobCommon, "$this$mobCommon");
        C1844510xzS c1844510xzS = (C1844510xzS) aLambdaS60S0100100_36.l0;
        if (c1844510xzS != null) {
            numValueOf = Integer.valueOf(c1844510xzS.LIZJ());
        } else {
            numValueOf = null;
        }
        mobCommon.LIZIZ = numValueOf;
        mobCommon.LIZ = Long.valueOf(System.currentTimeMillis() - aLambdaS60S0100100_36.j1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        C1855040yGR mobCommon = (C1855040yGR) obj;
        Intrinsics.checkNotNullParameter(mobCommon, "$this$mobCommon");
        mobCommon.LIZ = Long.valueOf(System.currentTimeMillis() - aLambdaS60S0100100_36.j1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("response illegal-");
        sb.append(((Throwable) aLambdaS60S0100100_36.l0).getMessage());
        mobCommon.LJIIIIZZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        Integer numValueOf;
        C1855040yGR mobCommon = (C1855040yGR) obj;
        Intrinsics.checkNotNullParameter(mobCommon, "$this$mobCommon");
        C1844510xzS c1844510xzS = (C1844510xzS) aLambdaS60S0100100_36.l0;
        if (c1844510xzS != null) {
            numValueOf = Integer.valueOf(c1844510xzS.LIZJ());
        } else {
            numValueOf = null;
        }
        mobCommon.LIZIZ = numValueOf;
        mobCommon.LIZ = Long.valueOf(System.currentTimeMillis() - aLambdaS60S0100100_36.j1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        Integer numValueOf;
        C1855040yGR mobCommon = (C1855040yGR) obj;
        Intrinsics.checkNotNullParameter(mobCommon, "$this$mobCommon");
        C1844510xzS c1844510xzS = (C1844510xzS) aLambdaS60S0100100_36.l0;
        if (c1844510xzS != null) {
            numValueOf = Integer.valueOf(c1844510xzS.LIZJ());
        } else {
            numValueOf = null;
        }
        mobCommon.LIZIZ = numValueOf;
        mobCommon.LIZ = Long.valueOf(System.currentTimeMillis() - aLambdaS60S0100100_36.j1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        C1855040yGR mobCommon = (C1855040yGR) obj;
        Intrinsics.checkNotNullParameter(mobCommon, "$this$mobCommon");
        mobCommon.LIZ = Long.valueOf(System.currentTimeMillis() - aLambdaS60S0100100_36.j1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("response illegal-");
        sb.append(((Throwable) aLambdaS60S0100100_36.l0).getMessage());
        mobCommon.LJIIIIZZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        C1855040yGR mobCommon = (C1855040yGR) obj;
        Intrinsics.checkNotNullParameter(mobCommon, "$this$mobCommon");
        mobCommon.LIZ = Long.valueOf(System.currentTimeMillis() - aLambdaS60S0100100_36.j1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("response illegal-");
        sb.append(((Throwable) aLambdaS60S0100100_36.l0).getMessage());
        mobCommon.LJIIIIZZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        C1855040yGR mobCommon = (C1855040yGR) obj;
        Intrinsics.checkNotNullParameter(mobCommon, "$this$mobCommon");
        mobCommon.LIZ = Long.valueOf(System.currentTimeMillis() - aLambdaS60S0100100_36.j1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("response illegal-");
        sb.append(((Throwable) aLambdaS60S0100100_36.l0).getMessage());
        mobCommon.LJIIIIZZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        Integer numValueOf;
        C1855040yGR mobCommon = (C1855040yGR) obj;
        Intrinsics.checkNotNullParameter(mobCommon, "$this$mobCommon");
        C1844510xzS c1844510xzS = (C1844510xzS) aLambdaS60S0100100_36.l0;
        if (c1844510xzS != null) {
            numValueOf = Integer.valueOf(c1844510xzS.LIZJ());
        } else {
            numValueOf = null;
        }
        mobCommon.LIZIZ = numValueOf;
        mobCommon.LIZ = Long.valueOf(System.currentTimeMillis() - aLambdaS60S0100100_36.j1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        Integer numValueOf;
        C1855040yGR mobCommon = (C1855040yGR) obj;
        Intrinsics.checkNotNullParameter(mobCommon, "$this$mobCommon");
        C1844510xzS c1844510xzS = (C1844510xzS) aLambdaS60S0100100_36.l0;
        Integer numValueOf2 = null;
        if (c1844510xzS != null) {
            numValueOf = Integer.valueOf(c1844510xzS.LIZJ());
        } else {
            numValueOf = null;
        }
        mobCommon.LIZIZ = numValueOf;
        mobCommon.LIZ = Long.valueOf(System.currentTimeMillis() - aLambdaS60S0100100_36.j1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("response illegal-");
        C1844510xzS c1844510xzS2 = (C1844510xzS) aLambdaS60S0100100_36.l0;
        if (c1844510xzS2 != null) {
            numValueOf2 = Integer.valueOf(c1844510xzS2.LIZJ());
        }
        sb.append(numValueOf2);
        mobCommon.LJIIIIZZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        Integer numValueOf;
        C1855040yGR mobCommon = (C1855040yGR) obj;
        Intrinsics.checkNotNullParameter(mobCommon, "$this$mobCommon");
        C1844510xzS c1844510xzS = (C1844510xzS) aLambdaS60S0100100_36.l0;
        Integer numValueOf2 = null;
        if (c1844510xzS != null) {
            numValueOf = Integer.valueOf(c1844510xzS.LIZJ());
        } else {
            numValueOf = null;
        }
        mobCommon.LIZIZ = numValueOf;
        mobCommon.LIZ = Long.valueOf(System.currentTimeMillis() - aLambdaS60S0100100_36.j1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("response illegal-");
        C1844510xzS c1844510xzS2 = (C1844510xzS) aLambdaS60S0100100_36.l0;
        if (c1844510xzS2 != null) {
            numValueOf2 = Integer.valueOf(c1844510xzS2.LIZJ());
        }
        sb.append(numValueOf2);
        mobCommon.LJIIIIZZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        String strLJI;
        C1844510xzS c1844510xzS = (C1844510xzS) obj;
        C1855030yGQ.LIZ.LIZ("invite_approve", null, new ALambdaS60S0100100_36(c1844510xzS, (C1844510xzS<C1844500xzR>) aLambdaS60S0100100_36.j1, 21), true);
        if (c1844510xzS.LIZLLL()) {
            C0KA0 c0ka0 = (C0KA0) c1844510xzS.LIZ();
            if (c0ka0 != null) {
                C1855070yGU.LIZIZ.LJIIIIZZ().LJJIIZ(((IncentiveTopbarLogic) aLambdaS60S0100100_36.l0).sessionInfo.isGroupChat(), c0ka0.LIZ(), c0ka0.LJFF(), c0ka0.LIZIZ(), c0ka0.LIZJ(), c0ka0.LIZLLL());
            }
            ((IncentiveTopbarLogic) aLambdaS60S0100100_36.l0).tryHide();
        } else {
            C0KA0 c0ka02 = (C0KA0) c1844510xzS.LIZ();
            if (c0ka02 != null && (strLJI = c0ka02.LJI()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("approveIncentive fail, message=");
                sb.append(strLJI);
                IMLog.i("IncentiveChatGroupReceiveViewHolder", StringBuilderCache.release(sb));
                DuxToast.showText(ActivityStack.getTopActivity(), strLJI);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        String strLJ;
        C1844510xzS<C0KA0> c1844510xzS = (C1844510xzS) obj;
        C1855030yGQ.LIZ.LIZ("invite_approve", null, new ALambdaS60S0100100_36(c1844510xzS, (C1844510xzS<C1844500xzR>) aLambdaS60S0100100_36.j1, 24), true);
        if (c1844510xzS.LIZLLL()) {
            C0KA0 c0ka0LIZ = c1844510xzS.LIZ();
            if (c0ka0LIZ != null) {
                C1855070yGU.LIZIZ.LJIIIIZZ().LJJIIZ(true, c0ka0LIZ.LIZ(), c0ka0LIZ.LJFF(), c0ka0LIZ.LIZIZ(), c0ka0LIZ.LIZJ(), c0ka0LIZ.LIZLLL());
            }
        } else {
            C0KA0 c0ka0LIZ2 = c1844510xzS.LIZ();
            if (c0ka0LIZ2 != null && (strLJ = c0ka0LIZ2.LJ()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("approveIncentive fail, message=");
                sb.append(strLJ);
                IMLog.i("IncentiveChatGroupInviteViewHolder", StringBuilderCache.release(sb));
                DuxToast.showText(ActivityStack.getTopActivity(), strLJ);
            }
            ((IncentiveChatGroupInviteViewHolder) aLambdaS60S0100100_36.l0).q4(c1844510xzS);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        String strLJ;
        C1844510xzS<C0KA0> c1844510xzS = (C1844510xzS) obj;
        C1855030yGQ.LIZ.LIZ("invite_approve", null, new ALambdaS60S0100100_36(c1844510xzS, (C1844510xzS<C1844500xzR>) aLambdaS60S0100100_36.j1, 27), true);
        if (c1844510xzS.LIZLLL()) {
            C0KA0 c0ka0LIZ = c1844510xzS.LIZ();
            if (c0ka0LIZ != null) {
                C1855070yGU.LIZIZ.LJIIIIZZ().LJJIIZ(true, c0ka0LIZ.LIZ(), c0ka0LIZ.LJFF(), c0ka0LIZ.LIZIZ(), c0ka0LIZ.LIZJ(), c0ka0LIZ.LIZLLL());
            }
        } else {
            C0KA0 c0ka0LIZ2 = c1844510xzS.LIZ();
            if (c0ka0LIZ2 != null && (strLJ = c0ka0LIZ2.LJ()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("approveIncentive fail, message=");
                sb.append(strLJ);
                IMLog.i("IncentiveChatGroupReceiveViewHolder", StringBuilderCache.release(sb));
                DuxToast.showText(ActivityStack.getTopActivity(), strLJ);
            }
            ((IncentiveChatGroupReceiveViewHolder) aLambdaS60S0100100_36.l0).q4(c1844510xzS);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        String strLJ;
        C1844510xzS<C0KA0> c1844510xzS = (C1844510xzS) obj;
        C1855030yGQ.LIZ.LIZ("invite_approve", null, new ALambdaS60S0100100_36(c1844510xzS, (C1844510xzS<C1844500xzR>) aLambdaS60S0100100_36.j1, 30), true);
        if (c1844510xzS.LIZLLL()) {
            C0KA0 c0ka0LIZ = c1844510xzS.LIZ();
            if (c0ka0LIZ != null) {
                C1855070yGU.LIZIZ.LJIIIIZZ().LJJIIZ(false, c0ka0LIZ.LIZ(), c0ka0LIZ.LJFF(), c0ka0LIZ.LIZIZ(), c0ka0LIZ.LIZJ(), c0ka0LIZ.LIZLLL());
            }
        } else {
            C0KA0 c0ka0LIZ2 = c1844510xzS.LIZ();
            if (c0ka0LIZ2 != null && (strLJ = c0ka0LIZ2.LJ()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("approveIncentive fail, message=");
                sb.append(strLJ);
                IMLog.i("IncentiveChatPrivateInviteViewHolder", StringBuilderCache.release(sb));
                DuxToast.showText(ActivityStack.getTopActivity(), strLJ);
            }
            ((IncentiveChatPrivateInviteViewHolder) aLambdaS60S0100100_36.l0).q4(c1844510xzS);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        String strLJ;
        C1844510xzS<C0KA0> c1844510xzS = (C1844510xzS) obj;
        C1855030yGQ.LIZ.LIZ("invite_approve", null, new ALambdaS60S0100100_36(c1844510xzS, (C1844510xzS<C1844500xzR>) aLambdaS60S0100100_36.j1, 33), true);
        if (c1844510xzS.LIZLLL()) {
            C0KA0 c0ka0LIZ = c1844510xzS.LIZ();
            if (c0ka0LIZ != null) {
                C1855400yH1.LIZ.LJJIIZ(true, c0ka0LIZ.LIZ(), c0ka0LIZ.LJFF(), c0ka0LIZ.LIZIZ(), c0ka0LIZ.LIZJ(), c0ka0LIZ.LIZLLL());
            }
        } else {
            C0KA0 c0ka0LIZ2 = c1844510xzS.LIZ();
            if (c0ka0LIZ2 != null && (strLJ = c0ka0LIZ2.LJ()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("approveIncentive fail, message=");
                sb.append(strLJ);
                IMLog.i("IncentiveChatGroupInviteViewHolder", StringBuilderCache.release(sb));
                DuxToast.showText(ActivityStack.getTopActivity(), strLJ);
            }
            ((IncentiveChatGroupInviteCellUI) aLambdaS60S0100100_36.l0).handleApproveErrorResponse(c1844510xzS);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        String strLJ;
        C1844510xzS<C0KA0> c1844510xzS = (C1844510xzS) obj;
        C1855030yGQ.LIZ.LIZ("invite_approve", null, new ALambdaS60S0100100_36(c1844510xzS, (C1844510xzS<C1844500xzR>) aLambdaS60S0100100_36.j1, 36), true);
        if (c1844510xzS.LIZLLL()) {
            C0KA0 c0ka0LIZ = c1844510xzS.LIZ();
            if (c0ka0LIZ != null) {
                C1855400yH1.LIZ.LJJIIZ(true, c0ka0LIZ.LIZ(), c0ka0LIZ.LJFF(), c0ka0LIZ.LIZIZ(), c0ka0LIZ.LIZJ(), c0ka0LIZ.LIZLLL());
            }
        } else {
            C0KA0 c0ka0LIZ2 = c1844510xzS.LIZ();
            if (c0ka0LIZ2 != null && (strLJ = c0ka0LIZ2.LJ()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("approveIncentive fail, message=");
                sb.append(strLJ);
                IMLog.i("IncentiveChatGroupReceiveViewHolder", StringBuilderCache.release(sb));
                DuxToast.showText(ActivityStack.getTopActivity(), strLJ);
            }
            ((IncentiveChatGroupReceiveCellUI) aLambdaS60S0100100_36.l0).handleApproveErrorResponse(c1844510xzS);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        String strLJ;
        C1844510xzS<C0KA0> c1844510xzS = (C1844510xzS) obj;
        C1855030yGQ.LIZ.LIZ("invite_approve", null, new ALambdaS60S0100100_36(c1844510xzS, (C1844510xzS<C1844500xzR>) aLambdaS60S0100100_36.j1, 39), true);
        if (c1844510xzS.LIZLLL()) {
            C0KA0 c0ka0LIZ = c1844510xzS.LIZ();
            if (c0ka0LIZ != null) {
                C1855400yH1.LIZ.LJJIIZ(false, c0ka0LIZ.LIZ(), c0ka0LIZ.LJFF(), c0ka0LIZ.LIZIZ(), c0ka0LIZ.LIZJ(), c0ka0LIZ.LIZLLL());
            }
        } else {
            C0KA0 c0ka0LIZ2 = c1844510xzS.LIZ();
            if (c0ka0LIZ2 != null && (strLJ = c0ka0LIZ2.LJ()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("approveIncentive fail, message=");
                sb.append(strLJ);
                IMLog.i("IncentiveChatPrivateInviteViewHolder", StringBuilderCache.release(sb));
                DuxToast.showText(ActivityStack.getTopActivity(), strLJ);
            }
            ((IncentiveChatPrivateInviteCellUI) aLambdaS60S0100100_36.l0).handleApproveErrorResponse(c1844510xzS);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        FetchGroupListResult fetchGroupListResult = (FetchGroupListResult) obj;
        if (fetchGroupListResult != null && fetchGroupListResult.getStatus() == 1) {
            C1854550yFe.LJJJZ(Intrinsics.areEqual(((GroupListViewModel) aLambdaS60S0100100_36.l0).F, "full_screen") ? 1 : 0, Long.valueOf(System.currentTimeMillis()));
            GroupListViewModel groupListViewModel = (GroupListViewModel) aLambdaS60S0100100_36.l0;
            List<Conversation> result = fetchGroupListResult.getResult();
            groupListViewModel.Ml1(2, aLambdaS60S0100100_36.j1, fetchGroupListResult.getNextCursor(), fetchGroupListResult.getError(), result, fetchGroupListResult.getHasMore(), true);
        } else {
            ((GroupListViewModel) aLambdaS60S0100100_36.l0).Nl1(aLambdaS60S0100100_36.j1, "refresh");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        Throwable th = (Throwable) obj;
        Function1 function1 = (Function1) aLambdaS60S0100100_36.l0;
        if (function1 != null) {
            function1.invoke(-1);
        }
        C1855070yGU.LIZIZ.LIZIZ().LIZ("private_invite_send", null, new ALambdaS60S0100100_36(aLambdaS60S0100100_36.j1, th, 5), false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send private invite error, error=");
        sb.append(th.getMessage());
        IMLog.e("IncentiveChatService", StringBuilderCache.release(sb));
        C1847250y3s.LJ(-1, null, "reflow", "private", "send_invite", th.getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS60S0100100_36 aLambdaS60S0100100_36, Object obj) {
        Integer numValueOf;
        C1855040yGR mobCommon = (C1855040yGR) obj;
        Intrinsics.checkNotNullParameter(mobCommon, "$this$mobCommon");
        C1844510xzS c1844510xzS = (C1844510xzS) aLambdaS60S0100100_36.l0;
        Integer numValueOf2 = null;
        if (c1844510xzS != null) {
            numValueOf = Integer.valueOf(c1844510xzS.LIZJ());
        } else {
            numValueOf = null;
        }
        mobCommon.LIZIZ = numValueOf;
        mobCommon.LIZ = Long.valueOf(System.currentTimeMillis() - aLambdaS60S0100100_36.j1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("response illegal-");
        C1844510xzS c1844510xzS2 = (C1844510xzS) aLambdaS60S0100100_36.l0;
        if (c1844510xzS2 != null) {
            numValueOf2 = Integer.valueOf(c1844510xzS2.LIZJ());
        }
        sb.append(numValueOf2);
        mobCommon.LJIIIIZZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS60S0100100_36(IncentiveChatGroupReceiveCellUI incentiveChatGroupReceiveCellUI, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = incentiveChatGroupReceiveCellUI;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS60S0100100_36(C1854740yFx c1854740yFx, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1854740yFx;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS60S0100100_36(IncentiveChatGroupReceiveViewHolder incentiveChatGroupReceiveViewHolder, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = incentiveChatGroupReceiveViewHolder;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS60S0100100_36(IncentiveTopbarLogic incentiveTopbarLogic, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = incentiveTopbarLogic;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS60S0100100_36(IncentiveChatGroupInviteCellUI incentiveChatGroupInviteCellUI, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = incentiveChatGroupInviteCellUI;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0000: IPUT (r6 I:int), (r2 I:kotlin.jvm.internal.ALambdaS60S0100100_36) (LINE:50790400) kotlin.jvm.internal.ALambdaS60S0100100_36.$t int, block:B:2:0x0000 */
    public ALambdaS60S0100100_36(C1844510xzS c1844510xzS, C1844510xzS<C1844500xzR> c1844510xzS2, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l0 = c1844510xzS;
        this.j1 = c1844510xzS2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS60S0100100_36(IncentiveChatPrivateInviteCellUI incentiveChatPrivateInviteCellUI, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = incentiveChatPrivateInviteCellUI;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS60S0100100_36(GroupListViewModel groupListViewModel, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = groupListViewModel;
        this.j1 = j;
    }
}
