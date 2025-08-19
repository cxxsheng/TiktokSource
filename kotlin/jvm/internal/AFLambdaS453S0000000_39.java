package kotlin.jvm.internal;

import X.AbstractC19625311jc;
import X.AbstractC19628711kA;
import X.AbstractC19648011nH;
import X.AbstractC19665611q7;
import X.AbstractC19670211qr;
import X.C0QPY;
import X.C1758950vlS;
import X.C1758960vlT;
import X.C1758980vlV;
import X.C19619111ic;
import X.C19622111j6;
import X.C19624511jU;
import X.C19624711jW;
import X.C19625211jb;
import X.C19625811jh;
import X.C19626811jr;
import X.C19626911js;
import X.C19628411k7;
import X.C19628611k9;
import X.C19628911kC;
import X.C19630311kQ;
import X.C19630611kT;
import X.C19630711kU;
import X.C19630811kV;
import X.C19630911kW;
import X.C19632011kh;
import X.C19636311lO;
import X.C19636411lP;
import X.C19638311li;
import X.C19638411lj;
import X.C19642611mP;
import X.C19642811mR;
import X.C19647411nB;
import X.C19647911nG;
import X.C19648111nI;
import X.C19648211nJ;
import X.C19648311nK;
import X.C19649311nU;
import X.C19657411on;
import X.C19658011ot;
import X.C19658811p1;
import X.C19659311p6;
import X.C19660511pI;
import X.C19660711pK;
import X.C19661311pQ;
import X.C19661411pR;
import X.C19663511pm;
import X.C19664211pt;
import X.C19665711q8;
import X.C19665811q9;
import X.C19666211qD;
import X.C19666411qF;
import X.C19668911qe;
import X.C19669511qk;
import X.C19669711qm;
import X.C19670011qp;
import X.C19670111qq;
import X.C19670311qs;
import X.C19676311rq;
import X.C19678111s8;
import X.C19679711sO;
import X.C19680911sa;
import X.C19681011sb;
import X.C19682511sq;
import X.C19684211t7;
import X.C19684411t9;
import X.C19684511tA;
import X.C19684611tB;
import X.C19684711tC;
import X.C19684911tE;
import X.C19687111ta;
import X.C19691611uJ;
import X.C19691811uL;
import X.C2511709m4;
import X.C968390bCM;
import X.C969550bEE;
import X.C969620bEL;
import X.InterfaceC19618211iT;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.IUniversalBtnConfig;
import com.bytedance.android.gamecp.business.dynamiccommon.page.CommonPageStateKt;
import com.bytedance.android.gamecp.business.gamedetail.base.model.AcquireBetaTestQualificationResponse;
import com.bytedance.android.gamecp.business.gamedetail.base.model.GroupJoinStatus;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.GameImageBundler;
import com.bytedance.android.gamecp.host_api.model.ImageModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecenter.base.GameCenterBase;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class AFLambdaS453S0000000_39 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(50);
    public final int $t;

    public static AFLambdaS453S0000000_39 get$arr$(int i) {
        AFLambdaS453S0000000_39 aFLambdaS453S0000000_39 = (AFLambdaS453S0000000_39) arr$.get(i);
        if (aFLambdaS453S0000000_39 != null) {
            return aFLambdaS453S0000000_39;
        }
        arr$.compareAndSet(i, null, new AFLambdaS453S0000000_39(i));
        return (AFLambdaS453S0000000_39) arr$.get(i);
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS453S0000000_39(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        return Boolean.valueOf(Intrinsics.areEqual(obj, obj2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        return Boolean.valueOf(Intrinsics.areEqual(obj, obj2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        C19664211pt state = (C19664211pt) obj;
        C19684411t9 c19684411t9 = (C19684411t9) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        C19663511pm c19663511pm = state.LIZ;
        int i = 1;
        if (c19663511pm.LIZJ == 1) {
            i = 2;
        }
        Float f = c19663511pm.LIZLLL;
        if (c19684411t9 != null) {
            return C19684411t9.LIZJ(c19684411t9, i, f, 8185);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        C19664211pt state = (C19664211pt) obj;
        C19684411t9 c19684411t9 = (C19684411t9) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        int i = state.LIZ.LIZJ;
        int i2 = 1;
        if (i == 1) {
            i2 = 2;
        }
        if (c19684411t9 == null) {
            return null;
        }
        return C19684411t9.LIZJ(c19684411t9, i2, null, 8189);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        Pair orderGame = (Pair) obj;
        AcquireBetaTestQualificationResponse acquireQualification = (AcquireBetaTestQualificationResponse) obj2;
        Intrinsics.checkNotNullParameter(orderGame, "orderGame");
        Intrinsics.checkNotNullParameter(acquireQualification, "acquireQualification");
        return new Pair(orderGame, acquireQualification);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        Pair orderGame = (Pair) obj;
        AcquireBetaTestQualificationResponse acquireQualification = (AcquireBetaTestQualificationResponse) obj2;
        Intrinsics.checkNotNullParameter(orderGame, "orderGame");
        Intrinsics.checkNotNullParameter(acquireQualification, "acquireQualification");
        return new Pair(orderGame, acquireQualification);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        C1758980vlV state = (C1758980vlV) obj;
        C19668911qe c19668911qe = (C19668911qe) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        if (c19668911qe != null) {
            boolean z = state.LIZ;
            String ID = c19668911qe.LIZ;
            C19687111ta c19687111ta = c19668911qe.LIZIZ;
            C19626811jr c19626811jr = c19668911qe.LIZLLL;
            Intrinsics.checkNotNullParameter(ID, "ID");
            return new C19668911qe(ID, c19687111ta, z, c19626811jr);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        C19636311lO state = (C19636311lO) obj;
        C19636411lP c19636411lP = (C19636411lP) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        if (c19636411lP != null) {
            return new C19636411lP(state.LIZ, state.LIZIZ, c19636411lP.LIZJ, c19636411lP.LIZLLL, c19636411lP.LJ);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        C19664211pt state = (C19664211pt) obj;
        C19684711tC c19684711tC = (C19684711tC) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        C19663511pm c19663511pm = state.LIZ;
        int i = 1;
        if (c19663511pm.LIZJ == 1) {
            i = 2;
        }
        Float f = c19663511pm.LIZLLL;
        if (c19684711tC != null) {
            return C19684711tC.LIZJ(c19684711tC, i, f, 249);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        C19664211pt state = (C19664211pt) obj;
        C19684711tC c19684711tC = (C19684711tC) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        int i = state.LIZ.LIZJ;
        int i2 = 1;
        if (i == 1) {
            i2 = 2;
        }
        if (c19684711tC == null) {
            return null;
        }
        return C19684711tC.LIZJ(c19684711tC, i2, null, 253);
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        C19647911nG state = (C19647911nG) obj;
        C19647411nB c19647411nB = (C19647411nB) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        if (c19647411nB == null) {
            return null;
        }
        return C19647411nB.LIZJ(c19647411nB, state.LIZIZ, state.LIZ.LIZ, null, 505);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        C19664211pt state = (C19664211pt) obj;
        C19647411nB c19647411nB = (C19647411nB) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        Float f = state.LIZ.LIZLLL;
        if (c19647411nB != null) {
            return C19647411nB.LIZJ(c19647411nB, false, false, f, 255);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        C19664211pt state = (C19664211pt) obj;
        C969550bEE c969550bEE = (C969550bEE) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        Float f = state.LIZ.LIZLLL;
        if (c969550bEE != null) {
            String ID = c969550bEE.LIZ;
            DetailPageViewItemProps detailPageViewItemProps = c969550bEE.LIZIZ;
            Intrinsics.checkNotNullParameter(ID, "ID");
            return new C969550bEE(ID, detailPageViewItemProps, f);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        C19622111j6 state = (C19622111j6) obj;
        C19638311li c19638311li = (C19638311li) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        if (c19638311li == null) {
            return null;
        }
        return C19638311li.LIZJ(c19638311li, state.LIZ, null, 253);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        C19664211pt state = (C19664211pt) obj;
        C19638311li c19638311li = (C19638311li) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        Float f = state.LIZ.LIZLLL;
        if (c19638311li != null) {
            return C19638311li.LIZJ(c19638311li, false, f, NitaOptAB.OPEN_ALL);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        C19669511qk it = (C19669511qk) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C19669711qm(it.LIZIZ, it.LIZJ, it.LIZ, it.LIZLLL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        C19628411k7 state = (C19628411k7) obj;
        AbstractC19628711kA action = (AbstractC19628711kA) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof C19628611k9) {
            C19628611k9 c19628611k9 = (C19628611k9) action;
            String str = c19628611k9.LIZ;
            int i = c19628611k9.LIZIZ;
            boolean z = c19628611k9.LIZJ;
            state.getClass();
            return new C19628411k7(false, str, i, z);
        }
        if (action instanceof C19628911kC) {
            return C19628411k7.LIZJ(state, null, 0, false, 14);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        C19624711jW state = (C19624711jW) obj;
        AbstractC19625311jc action = (AbstractC19625311jc) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof C19625211jb) {
            C19625211jb c19625211jb = (C19625211jb) action;
            String str = c19625211jb.LIZ;
            int i = c19625211jb.LIZIZ;
            boolean z = c19625211jb.LIZJ;
            int i2 = c19625211jb.LIZLLL;
            String str2 = c19625211jb.LJ;
            boolean z2 = c19625211jb.LJFF;
            state.getClass();
            return new C19624711jW(str, false, str2, z, z2, i, i2);
        }
        if (action instanceof C19625811jh) {
            return C19624711jW.LIZJ(state, 0, 126);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        String str;
        C19624711jW state = (C19624711jW) obj;
        C19624511jU c19624511jU = (C19624511jU) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        String str2 = state.LIZIZ;
        if (c19624511jU != null) {
            str = c19624511jU.LIZLLL;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str2, str)) {
            if (c19624511jU == null) {
                return null;
            }
            return C19624511jU.LIZJ(c19624511jU, state.LIZLLL, state.LIZJ, state.LJFF, state.LIZ, state.LJI, 76797);
        }
        return c19624511jU;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        C19664211pt state = (C19664211pt) obj;
        C19630311kQ c19630311kQ = (C19630311kQ) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        Float f = state.LIZ.LIZLLL;
        if (c19630311kQ != null) {
            String buttonID = c19630311kQ.LJII;
            C19619111ic c19619111ic = c19630311kQ.LJIIIIZZ;
            C19630611kT c19630611kT = c19630311kQ.LJIIIZ;
            C19626811jr c19626811jr = c19630311kQ.LJIIJ;
            Intrinsics.checkNotNullParameter(buttonID, "buttonID");
            return new C19630311kQ(buttonID, c19619111ic, c19630611kT, c19626811jr, f);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        C19691611uJ state = (C19691611uJ) obj;
        C19691811uL c19691811uL = (C19691811uL) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        if (c19691811uL != null) {
            GroupJoinStatus groupJoinStatus = state.LIZ;
            String ID = c19691811uL.LIZ;
            String str = c19691811uL.LIZIZ;
            String str2 = c19691811uL.LIZJ;
            String str3 = c19691811uL.LIZLLL;
            Long l = c19691811uL.LJ;
            String str4 = c19691811uL.LJFF;
            ImageModel imageModel = c19691811uL.LJI;
            List<C2511709m4> list = c19691811uL.LJIIIIZZ;
            Intrinsics.checkNotNullParameter(ID, "ID");
            Intrinsics.checkNotNullParameter(groupJoinStatus, "groupJoinStatus");
            return new C19691811uL(ID, str, str2, str3, l, str4, imageModel, groupJoinStatus, list);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        float fFloatValue;
        C19664211pt state = (C19664211pt) obj;
        C19676311rq c19676311rq = (C19676311rq) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        Float f = state.LIZ.LIZLLL;
        if (c19676311rq != null) {
            if (f != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            return C19676311rq.LIZJ(c19676311rq, false, fFloatValue, NitaOptAB.OPEN_ALL);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        C19664211pt state = (C19664211pt) obj;
        C19684511tA c19684511tA = (C19684511tA) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        C19663511pm c19663511pm = state.LIZ;
        int i = 1;
        if (c19663511pm.LIZJ == 1) {
            i = 2;
        }
        Float f = c19663511pm.LIZLLL;
        if (c19684511tA != null) {
            String ID = c19684511tA.LIZ;
            String str = c19684511tA.LIZLLL;
            String str2 = c19684511tA.LJ;
            GameImageBundler gameImageBundler = c19684511tA.LJFF;
            List<String> list = c19684511tA.LJI;
            Boolean bool = c19684511tA.LJII;
            Boolean bool2 = c19684511tA.LJIIIIZZ;
            C19684211t7 c19684211t7 = c19684511tA.LJIIIZ;
            Boolean bool3 = c19684511tA.LJIIJ;
            String str3 = c19684511tA.LJIIJJI;
            List<C19684911tE> list2 = c19684511tA.LJIIL;
            C19681011sb c19681011sb = c19684511tA.LJIILIIL;
            Intrinsics.checkNotNullParameter(ID, "ID");
            return new C19684511tA(ID, i, f, str, str2, gameImageBundler, list, bool, bool2, c19684211t7, bool3, str3, list2, c19681011sb);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        float fFloatValue;
        C19664211pt state = (C19664211pt) obj;
        C19679711sO c19679711sO = (C19679711sO) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        Float f = state.LIZ.LIZLLL;
        if (c19679711sO != null) {
            if (f != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            String ID = c19679711sO.LIZ;
            String str = c19679711sO.LIZIZ;
            String str2 = c19679711sO.LIZJ;
            String str3 = c19679711sO.LIZLLL;
            String str4 = c19679711sO.LJ;
            String str5 = c19679711sO.LJFF;
            String str6 = c19679711sO.LJI;
            Intrinsics.checkNotNullParameter(ID, "ID");
            return new C19679711sO(ID, str, str2, str3, str4, str5, str6, fFloatValue);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        C19664211pt state = (C19664211pt) obj;
        C969620bEL c969620bEL = (C969620bEL) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        Float f = state.LIZ.LIZLLL;
        if (c969620bEL != null) {
            String ID = c969620bEL.LIZ;
            C968390bCM c968390bCM = c969620bEL.LIZIZ;
            C19626911js c19626911js = c969620bEL.LIZJ;
            Intrinsics.checkNotNullParameter(ID, "ID");
            return new C969620bEL(ID, c968390bCM, c19626911js, f);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        int i;
        C19664211pt state = (C19664211pt) obj;
        C19657411on c19657411on = (C19657411on) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        C19663511pm c19663511pm = state.LIZ;
        if (c19663511pm.LIZJ == 3) {
            i = 2;
        } else {
            i = 1;
        }
        if (c19657411on != null) {
            String currentNav = c19663511pm.LIZ;
            Float f = c19663511pm.LIZLLL;
            String ID = c19657411on.LIZ;
            List<C19658011ot> navInfo = c19657411on.LIZIZ;
            Boolean bool = c19657411on.LIZJ;
            DetailPageViewItemProps detailPageViewItemProps = c19657411on.LJFF;
            Intrinsics.checkNotNullParameter(ID, "ID");
            Intrinsics.checkNotNullParameter(navInfo, "navInfo");
            Intrinsics.checkNotNullParameter(currentNav, "currentNav");
            return new C19657411on(ID, navInfo, bool, i, currentNav, detailPageViewItemProps, f);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        C1758960vlT state = (C1758960vlT) obj;
        C19680911sa c19680911sa = (C19680911sa) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        if (c19680911sa != null) {
            Boolean boolValueOf = Boolean.valueOf(state.LIZ);
            String ID = c19680911sa.LIZ;
            String str = c19680911sa.LIZIZ;
            String str2 = c19680911sa.LIZJ;
            String str3 = c19680911sa.LIZLLL;
            Boolean bool = c19680911sa.LJ;
            String str4 = c19680911sa.LJFF;
            Intrinsics.checkNotNullParameter(ID, "ID");
            return new C19680911sa(bool, boolValueOf, ID, str, str2, str3, str4);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        C19664211pt state = (C19664211pt) obj;
        C19684611tB c19684611tB = (C19684611tB) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        C19663511pm c19663511pm = state.LIZ;
        int i = 1;
        if (c19663511pm.LIZJ == 1) {
            i = 2;
        }
        Float f = c19663511pm.LIZLLL;
        if (c19684611tB != null) {
            String ID = c19684611tB.LIZ;
            String str = c19684611tB.LIZLLL;
            String str2 = c19684611tB.LJ;
            GameImageBundler gameImageBundler = c19684611tB.LJFF;
            List<String> list = c19684611tB.LJI;
            String str3 = c19684611tB.LJII;
            List<C19684911tE> list2 = c19684611tB.LJIIIIZZ;
            C19681011sb c19681011sb = c19684611tB.LJIIIZ;
            Intrinsics.checkNotNullParameter(ID, "ID");
            return new C19684611tB(ID, i, f, str, str2, gameImageBundler, list, str3, list2, c19681011sb);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        int i;
        C19664211pt state = (C19664211pt) obj;
        C19660511pI c19660511pI = (C19660511pI) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        C19663511pm c19663511pm = state.LIZ;
        if (c19663511pm.LIZJ == 3) {
            i = 2;
        } else {
            i = 1;
        }
        if (c19660511pI != null) {
            String currentTab = c19663511pm.LIZ;
            String ID = c19660511pI.LIZ;
            List<C19660711pK> tabInfo = c19660511pI.LIZIZ;
            Boolean bool = c19660511pI.LIZLLL;
            Intrinsics.checkNotNullParameter(ID, "ID");
            Intrinsics.checkNotNullParameter(tabInfo, "tabInfo");
            Intrinsics.checkNotNullParameter(currentTab, "currentTab");
            return new C19660511pI(ID, currentTab, i, tabInfo, bool);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        float fFloatValue;
        C19664211pt state = (C19664211pt) obj;
        C19642811mR c19642811mR = (C19642811mR) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        Float f = state.LIZ.LIZLLL;
        if (c19642811mR != null) {
            if (f != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            return C19642811mR.LIZJ(c19642811mR, null, null, null, null, null, null, false, fFloatValue, null, null, null, false, 7935);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001f A[PHI: r4
      0x001f: PHI (r4v4 java.lang.String) = (r4v0 java.lang.String), (r4v5 java.lang.String) binds: [B:12:0x001d, B:10:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002a A[PHI: r4
      0x002a: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v4 java.lang.String) binds: [B:12:0x001d, B:14:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$33(kotlin.jvm.internal.AFLambdaS453S0000000_39 r5, java.lang.Object r6, java.lang.Object r7) {
        /*
            X.11j6 r6 = (X.C19622111j6) r6
            X.11ls r7 = (X.C19639311ls) r7
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.11ls r1 = new X.11ls
            java.lang.String r5 = ""
            if (r7 == 0) goto L13
            java.lang.String r3 = r7.LIZ
            if (r3 != 0) goto L14
        L13:
            r3 = r5
        L14:
            boolean r2 = r6.LIZ
            if (r7 == 0) goto L1c
            java.lang.String r4 = r7.LIZJ
            if (r4 != 0) goto L1f
        L1c:
            r4 = r5
            if (r7 == 0) goto L2a
        L1f:
            java.lang.String r0 = r7.LIZLLL
            if (r0 == 0) goto L2a
            r5 = r0
        L24:
            boolean r6 = r7.LJ
        L26:
            r1.<init>(r2, r3, r4, r5, r6)
            return r1
        L2a:
            if (r7 != 0) goto L24
            r6 = 0
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS453S0000000_39.invoke$33(kotlin.jvm.internal.AFLambdaS453S0000000_39, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        C19647911nG state = (C19647911nG) obj;
        C19649311nU c19649311nU = (C19649311nU) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        if (c19649311nU != null) {
            C0QPY c0qpy = new C0QPY(state.LIZIZ, false);
            String ID = c19649311nU.LIZ;
            C19642611mP c19642611mP = c19649311nU.LIZIZ;
            C19626811jr c19626811jr = c19649311nU.LIZJ;
            Intrinsics.checkNotNullParameter(ID, "ID");
            return new C19649311nU(ID, c19642611mP, c19626811jr, c0qpy);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        C19661311pQ state = (C19661311pQ) obj;
        InterfaceC19618211iT action = (InterfaceC19618211iT) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        C19661411pR commonData = (C19661411pR) CommonPageStateKt.LIZ().invoke(state.LIZ, action);
        Intrinsics.checkNotNullParameter(commonData, "commonData");
        return new C19661311pQ((C19661411pR<JSONObject>) commonData);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        C19664211pt state = (C19664211pt) obj;
        C19632011kh c19632011kh = (C19632011kh) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        Float f = state.LIZ.LIZLLL;
        if (c19632011kh != null) {
            String ID = c19632011kh.LIZ;
            boolean z = c19632011kh.LIZIZ;
            String openScheme = c19632011kh.LIZJ;
            String planId = c19632011kh.LIZLLL;
            boolean z2 = c19632011kh.LJ;
            int i = c19632011kh.LJFF;
            boolean z3 = c19632011kh.LJI;
            boolean z4 = c19632011kh.LJII;
            Intrinsics.checkNotNullParameter(ID, "ID");
            Intrinsics.checkNotNullParameter(openScheme, "openScheme");
            Intrinsics.checkNotNullParameter(planId, "planId");
            return new C19632011kh(ID, z, openScheme, planId, z2, i, z3, z4, f);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        Object objCreateFailure;
        String str = (String) obj;
        String jumpReason = (String) obj2;
        Intrinsics.checkNotNullParameter(jumpReason, "jumpReason");
        try {
            objCreateFailure = HostProxy.getHostService().getHostRouteOutCertDataService().LJIILIIL(str, jumpReason);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.com.do.GameCenterDownloader$Companion$downloadRouteOutCertDataCallback$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = new LinkedHashMap();
        }
        return (Map) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        C19664211pt state = (C19664211pt) obj;
        C19630811kV c19630811kV = (C19630811kV) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        Float f = state.LIZ.LIZLLL;
        if (c19630811kV != null) {
            String ID = c19630811kV.LIZ;
            C19630911kW c19630911kW = c19630811kV.LIZIZ;
            C19630711kU c19630711kU = c19630811kV.LIZJ;
            C19626811jr c19626811jr = c19630811kV.LIZLLL;
            Intrinsics.checkNotNullParameter(ID, "ID");
            return new C19630811kV(ID, c19630911kW, c19630711kU, c19626811jr, f);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        C19622111j6 state = (C19622111j6) obj;
        C19638411lj c19638411lj = (C19638411lj) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        if (c19638411lj != null) {
            boolean z = state.LIZ;
            String ID = c19638411lj.LIZ;
            String applyUrl = c19638411lj.LIZJ;
            String planId = c19638411lj.LIZLLL;
            long j = c19638411lj.LJ;
            boolean z2 = c19638411lj.LJFF;
            boolean z3 = c19638411lj.LJI;
            IUniversalBtnConfig applyStyle = c19638411lj.LJII;
            IUniversalBtnConfig notApplyStyle = c19638411lj.LJIIIIZZ;
            IUniversalBtnConfig unSupportStyle = c19638411lj.LJIIIZ;
            String str = c19638411lj.LJIIJ;
            String str2 = c19638411lj.LJIIJJI;
            int i = c19638411lj.LJIIL;
            String str3 = c19638411lj.LJIILIIL;
            String str4 = c19638411lj.LJIILJJIL;
            int i2 = c19638411lj.LJIILL;
            Intrinsics.checkNotNullParameter(ID, "ID");
            Intrinsics.checkNotNullParameter(applyUrl, "applyUrl");
            Intrinsics.checkNotNullParameter(planId, "planId");
            Intrinsics.checkNotNullParameter(applyStyle, "applyStyle");
            Intrinsics.checkNotNullParameter(notApplyStyle, "notApplyStyle");
            Intrinsics.checkNotNullParameter(unSupportStyle, "unSupportStyle");
            return new C19638411lj(ID, z, applyUrl, planId, j, z2, z3, applyStyle, notApplyStyle, unSupportStyle, str, str2, i, str3, str4, i2);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        int i;
        C19664211pt state = (C19664211pt) obj;
        C19659311p6 c19659311p6 = (C19659311p6) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        C19663511pm c19663511pm = state.LIZ;
        if (c19663511pm.LJ.LJ) {
            i = 2;
        } else {
            i = 1;
        }
        if (c19659311p6 != null) {
            String currentTab = c19663511pm.LIZ;
            Float f = c19663511pm.LIZLLL;
            Integer numValueOf = Integer.valueOf(c19663511pm.LIZJ);
            String componentId = c19659311p6.LIZ;
            String componentClass = c19659311p6.LIZIZ;
            List<C19658811p1> tabList = c19659311p6.LIZJ;
            Boolean bool = c19659311p6.LJ;
            Intrinsics.checkNotNullParameter(componentId, "componentId");
            Intrinsics.checkNotNullParameter(componentClass, "componentClass");
            Intrinsics.checkNotNullParameter(tabList, "tabList");
            Intrinsics.checkNotNullParameter(currentTab, "currentTab");
            return new C19659311p6(componentId, componentClass, tabList, i, bool, currentTab, f, numValueOf);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        C19664211pt state = (C19664211pt) obj;
        C19682511sq c19682511sq = (C19682511sq) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        C19663511pm c19663511pm = state.LIZ;
        int i = 1;
        if (c19663511pm.LIZJ == 1) {
            i = 2;
        }
        Float f = c19663511pm.LIZLLL;
        if (c19682511sq != null) {
            String ID = c19682511sq.LIZ;
            String str = c19682511sq.LIZLLL;
            String str2 = c19682511sq.LJ;
            GameImageBundler gameImageBundler = c19682511sq.LJFF;
            List<String> list = c19682511sq.LJI;
            Boolean bool = c19682511sq.LJII;
            Boolean bool2 = c19682511sq.LJIIIIZZ;
            C19684211t7 c19684211t7 = c19682511sq.LJIIIZ;
            Boolean bool3 = c19682511sq.LJIIJ;
            String str3 = c19682511sq.LJIIJJI;
            List<String> list2 = c19682511sq.LJIIL;
            List<C19684911tE> list3 = c19682511sq.LJIILIIL;
            C19681011sb c19681011sb = c19682511sq.LJIILJJIL;
            C19678111s8 c19678111s8 = c19682511sq.LJIILL;
            Intrinsics.checkNotNullParameter(ID, "ID");
            return new C19682511sq(ID, i, f, str, str2, gameImageBundler, list, bool, bool2, c19684211t7, bool3, str3, list2, list3, c19681011sb, c19678111s8);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        C19647911nG state = (C19647911nG) obj;
        AbstractC19648011nH action = (AbstractC19648011nH) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof C19648211nJ) {
            return C19647911nG.LIZJ(state, new C1758950vlS(true, false, 6), false, ((C19648211nJ) action).LIZ, 2);
        }
        if (action instanceof C19648311nK) {
            C1758950vlS c1758950vlS = new C1758950vlS(false, true, 5);
            boolean z = ((C19648311nK) action).LIZ;
            state.getClass();
            return new C19647911nG(c1758950vlS, !z, z);
        }
        if (action instanceof C19648111nI) {
            C1758950vlS c1758950vlS2 = new C1758950vlS(false, true, 5);
            boolean z2 = ((C19648111nI) action).LIZ;
            state.getClass();
            return new C19647911nG(c1758950vlS2, z2, z2);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        String extra = (String) obj2;
        Intrinsics.checkNotNullParameter(extra, "extra");
        try {
            if (!GameCenterBase.LJIIIIZZ().LIZIZ && obj != null && (obj instanceof AdDownloadController)) {
                Pair<String, String> pairLIZLLL = GameCenterBase.LJIIIIZZ().LIZLLL(extra, null);
                AdDownloadController adDownloadController = (AdDownloadController) obj;
                String first = pairLIZLLL.getFirst();
                String second = pairLIZLLL.getSecond();
                adDownloadController.setCertId(first);
                adDownloadController.setBizParamsJson(second);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.com.do.GameCenterDownloader$Companion$adDownloadRouteOutCertDataCallback$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001e A[PHI: r5
      0x001e: PHI (r5v4 java.lang.String) = (r5v0 java.lang.String), (r5v5 java.lang.String) binds: [B:7:0x0018, B:9:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0021 A[PHI: r5 r6
      0x0021: PHI (r5v1 java.lang.String) = (r5v4 java.lang.String), (r5v5 java.lang.String) binds: [B:11:0x001f, B:9:0x001c] A[DONT_GENERATE, DONT_INLINE]
      0x0021: PHI (r6v0 java.lang.String) = (r6v3 java.lang.String), (r6v4 java.lang.String) binds: [B:11:0x001f, B:9:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0025 A[PHI: r5 r6
      0x0025: PHI (r5v3 java.lang.String) = (r5v1 java.lang.String), (r5v4 java.lang.String) binds: [B:13:0x0023, B:11:0x001f] A[DONT_GENERATE, DONT_INLINE]
      0x0025: PHI (r6v2 java.lang.String) = (r6v0 java.lang.String), (r6v3 java.lang.String) binds: [B:13:0x0023, B:11:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003c A[PHI: r10 r11 r12
      0x003c: PHI (r10v1 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem>) = 
      (r10v7 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem>)
      (r10v8 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem>)
     binds: [B:23:0x003a, B:21:0x0036] A[DONT_GENERATE, DONT_INLINE]
      0x003c: PHI (r11v1 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo>) = 
      (r11v7 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo>)
      (r11v8 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo>)
     binds: [B:23:0x003a, B:21:0x0036] A[DONT_GENERATE, DONT_INLINE]
      0x003c: PHI (r12v0 com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle) = 
      (r12v6 com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle)
      (r12v7 com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle)
     binds: [B:23:0x003a, B:21:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0040 A[PHI: r10 r11 r12
      0x0040: PHI (r10v6 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem>) = 
      (r10v1 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem>)
      (r10v7 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem>)
     binds: [B:25:0x003e, B:23:0x003a] A[DONT_GENERATE, DONT_INLINE]
      0x0040: PHI (r11v6 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo>) = 
      (r11v1 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo>)
      (r11v7 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo>)
     binds: [B:25:0x003e, B:23:0x003a] A[DONT_GENERATE, DONT_INLINE]
      0x0040: PHI (r12v5 com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle) = 
      (r12v0 com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle)
      (r12v6 com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle)
     binds: [B:25:0x003e, B:23:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0044 A[PHI: r10 r11 r12 r14
      0x0044: PHI (r10v5 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem>) = 
      (r10v1 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem>)
      (r10v6 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem>)
     binds: [B:25:0x003e, B:27:0x0042] A[DONT_GENERATE, DONT_INLINE]
      0x0044: PHI (r11v5 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo>) = 
      (r11v1 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo>)
      (r11v6 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo>)
     binds: [B:25:0x003e, B:27:0x0042] A[DONT_GENERATE, DONT_INLINE]
      0x0044: PHI (r12v4 com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle) = 
      (r12v0 com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle)
      (r12v5 com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle)
     binds: [B:25:0x003e, B:27:0x0042] A[DONT_GENERATE, DONT_INLINE]
      0x0044: PHI (r14v4 java.lang.String) = (r14v0 java.lang.String), (r14v5 java.lang.String) binds: [B:25:0x003e, B:27:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0048 A[PHI: r10 r11 r12 r14
      0x0048: PHI (r10v2 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem>) = 
      (r10v5 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem>)
      (r10v6 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem>)
     binds: [B:29:0x0046, B:27:0x0042] A[DONT_GENERATE, DONT_INLINE]
      0x0048: PHI (r11v2 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo>) = 
      (r11v5 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo>)
      (r11v6 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo>)
     binds: [B:29:0x0046, B:27:0x0042] A[DONT_GENERATE, DONT_INLINE]
      0x0048: PHI (r12v1 com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle) = 
      (r12v4 com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle)
      (r12v5 com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle)
     binds: [B:29:0x0046, B:27:0x0042] A[DONT_GENERATE, DONT_INLINE]
      0x0048: PHI (r14v1 java.lang.String) = (r14v4 java.lang.String), (r14v5 java.lang.String) binds: [B:29:0x0046, B:27:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x004b A[PHI: r10 r11 r12 r14 r15
      0x004b: PHI (r10v4 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem>) = 
      (r10v2 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem>)
      (r10v5 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem>)
     binds: [B:31:0x0049, B:29:0x0046] A[DONT_GENERATE, DONT_INLINE]
      0x004b: PHI (r11v4 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo>) = 
      (r11v2 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo>)
      (r11v5 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo>)
     binds: [B:31:0x0049, B:29:0x0046] A[DONT_GENERATE, DONT_INLINE]
      0x004b: PHI (r12v3 com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle) = 
      (r12v1 com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle)
      (r12v4 com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle)
     binds: [B:31:0x0049, B:29:0x0046] A[DONT_GENERATE, DONT_INLINE]
      0x004b: PHI (r14v3 java.lang.String) = (r14v1 java.lang.String), (r14v4 java.lang.String) binds: [B:31:0x0049, B:29:0x0046] A[DONT_GENERATE, DONT_INLINE]
      0x004b: PHI (r15v2 java.lang.String) = (r15v0 java.lang.String), (r15v3 java.lang.String) binds: [B:31:0x0049, B:29:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a A[PHI: r5
      0x001a: PHI (r5v5 java.lang.String) = (r5v0 java.lang.String), (r5v6 java.lang.String) binds: [B:7:0x0018, B:5:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$43(kotlin.jvm.internal.AFLambdaS453S0000000_39 r16, java.lang.Object r17, java.lang.Object r18) {
        /*
            r2 = r18
            r13 = r17
            X.11wl r13 = (X.C19706811wl) r13
            X.11wW r2 = (X.C19705311wW) r2
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            X.11wW r4 = new X.11wW
            java.lang.String r0 = ""
            if (r2 == 0) goto L17
            java.lang.String r5 = r2.LIZ
            if (r5 != 0) goto L1a
        L17:
            r5 = r0
            if (r2 == 0) goto L1e
        L1a:
            java.lang.String r6 = r2.LIZIZ
            if (r6 != 0) goto L21
        L1e:
            r6 = r0
            if (r2 == 0) goto L25
        L21:
            java.lang.String r7 = r2.LIZJ
            if (r7 != 0) goto L26
        L25:
            r7 = r0
        L26:
            r3 = 0
            if (r2 == 0) goto L6d
            boolean r8 = r2.LIZLLL
            boolean r9 = r2.LJ
        L2d:
            r1 = 0
            if (r2 == 0) goto L6a
            java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem> r10 = r2.LJFF
            java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo> r11 = r2.LJI
            com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle r12 = r2.LJII
            if (r12 != 0) goto L3c
        L38:
            com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle r12 = com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle.NORMAL
            if (r2 == 0) goto L40
        L3c:
            java.lang.String r14 = r2.LJIIIZ
            if (r14 != 0) goto L44
        L40:
            java.lang.String r14 = "game_detail"
            if (r2 == 0) goto L48
        L44:
            java.lang.String r15 = r2.LJIIJ
            if (r15 != 0) goto L4b
        L48:
            r15 = r0
            if (r2 == 0) goto L53
        L4b:
            java.lang.Integer r0 = r2.LJIIJJI
            if (r0 == 0) goto L53
            int r3 = r0.intValue()
        L53:
            java.lang.Integer r16 = java.lang.Integer.valueOf(r3)
            if (r2 == 0) goto L67
            int r0 = r2.LJIIL
        L5b:
            if (r2 == 0) goto L5f
            java.lang.String r1 = r2.LJIILIIL
        L5f:
            r18 = r1
            r17 = r0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return r4
        L67:
            r0 = 15
            goto L5b
        L6a:
            r10 = r1
            r11 = r1
            goto L38
        L6d:
            r8 = 0
            r9 = 1
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS453S0000000_39.invoke$43(kotlin.jvm.internal.AFLambdaS453S0000000_39, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c A[PHI: r5
      0x001c: PHI (r5v4 java.lang.String) = (r5v0 java.lang.String), (r5v5 java.lang.String) binds: [B:7:0x0016, B:9:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001f A[PHI: r5 r6
      0x001f: PHI (r5v1 java.lang.String) = (r5v4 java.lang.String), (r5v5 java.lang.String) binds: [B:11:0x001d, B:9:0x001a] A[DONT_GENERATE, DONT_INLINE]
      0x001f: PHI (r6v0 java.lang.String) = (r6v3 java.lang.String), (r6v4 java.lang.String) binds: [B:11:0x001d, B:9:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0023 A[PHI: r5 r6
      0x0023: PHI (r5v3 java.lang.String) = (r5v1 java.lang.String), (r5v4 java.lang.String) binds: [B:13:0x0021, B:11:0x001d] A[DONT_GENERATE, DONT_INLINE]
      0x0023: PHI (r6v2 java.lang.String) = (r6v0 java.lang.String), (r6v3 java.lang.String) binds: [B:13:0x0021, B:11:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018 A[PHI: r5
      0x0018: PHI (r5v5 java.lang.String) = (r5v0 java.lang.String), (r5v6 java.lang.String) binds: [B:7:0x0016, B:5:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$44(kotlin.jvm.internal.AFLambdaS453S0000000_39 r16, java.lang.Object r17, java.lang.Object r18) {
        /*
            r1 = r17
            r2 = r18
            X.11wY r1 = (X.C19705511wY) r1
            X.11wW r2 = (X.C19705311wW) r2
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r15 = ""
            if (r2 == 0) goto L15
            java.lang.String r5 = r2.LIZ
            if (r5 != 0) goto L18
        L15:
            r5 = r15
            if (r2 == 0) goto L1c
        L18:
            java.lang.String r6 = r2.LIZIZ
            if (r6 != 0) goto L1f
        L1c:
            r6 = r15
            if (r2 == 0) goto L23
        L1f:
            java.lang.String r7 = r2.LIZJ
            if (r7 != 0) goto L24
        L23:
            r7 = r15
        L24:
            r3 = 0
            if (r2 == 0) goto L6a
            boolean r8 = r2.LIZLLL
            boolean r9 = r2.LJ
        L2b:
            java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem> r10 = r1.LIZ
            java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo> r11 = r1.LIZIZ
            com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle r12 = r1.LIZJ
            if (r12 != 0) goto L35
            com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle r12 = com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle.NORMAL
        L35:
            if (r2 == 0) goto L3b
            java.lang.String r14 = r2.LJIIIZ
            if (r14 != 0) goto L3d
        L3b:
            java.lang.String r14 = "game_detail"
        L3d:
            java.lang.String r0 = r1.LIZLLL
            if (r0 == 0) goto L42
            r15 = r0
        L42:
            r0 = 0
            if (r2 == 0) goto L68
            X.11wl r13 = r2.LJIIIIZZ
        L47:
            java.lang.Integer r1 = r1.LJ
            if (r1 == 0) goto L4f
            int r3 = r1.intValue()
        L4f:
            if (r2 == 0) goto L65
            int r1 = r2.LJIIL
        L53:
            if (r2 == 0) goto L57
            java.lang.String r0 = r2.LJIILIIL
        L57:
            X.11wW r4 = new X.11wW
            java.lang.Integer r16 = java.lang.Integer.valueOf(r3)
            r18 = r0
            r17 = r1
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return r4
        L65:
            r1 = 15
            goto L53
        L68:
            r13 = r0
            goto L47
        L6a:
            r8 = 0
            r9 = 1
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS453S0000000_39.invoke$44(kotlin.jvm.internal.AFLambdaS453S0000000_39, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        C19669511qk state = (C19669511qk) obj;
        AbstractC19670211qr action = (AbstractC19670211qr) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof C19670011qp) {
            C19670011qp c19670011qp = (C19670011qp) action;
            return C19669511qk.LIZJ(state, c19670011qp.LIZ, c19670011qp.LIZIZ, c19670011qp.LIZJ, c19670011qp.LIZLLL, null, 48);
        }
        if (action instanceof C19670111qq) {
            String str = state.LIZIZ;
            if (str != null) {
                C19670111qq c19670111qq = (C19670111qq) action;
                if (Intrinsics.areEqual(str, c19670111qq.LIZ)) {
                    return C19669511qk.LIZJ(state, false, null, null, c19670111qq.LIZIZ, null, 55);
                }
            }
            return C19669511qk.LIZJ(state, false, null, null, false, null, 63);
        }
        if (action instanceof C19670311qs) {
            return C19669511qk.LIZJ(state, false, null, null, false, Integer.valueOf(((C19670311qs) action).LIZ), 47);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS453S0000000_39 aFLambdaS453S0000000_39, Object obj, Object obj2) {
        int i;
        C19664211pt state = (C19664211pt) obj;
        AbstractC19665611q7 action = (AbstractC19665611q7) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof C19666211qD) {
            C19666211qD c19666211qD = (C19666211qD) action;
            if (Intrinsics.areEqual(c19666211qD.LIZ, "tab_comment")) {
                return C19664211pt.LIZJ(C19663511pm.LIZJ(state.LIZ, c19666211qD.LIZ, 0, null, null, 2, false, BuildConfig.VERSION_CODE));
            }
            C19663511pm c19663511pm = state.LIZ;
            if (c19663511pm.LIZIZ == C19663511pm.LJIIIZ) {
                return C19664211pt.LIZJ(C19663511pm.LIZJ(c19663511pm, c19666211qD.LIZ, 0, null, null, 1, false, BuildConfig.VERSION_CODE));
            }
            return C19664211pt.LIZJ(C19663511pm.LIZJ(c19663511pm, c19666211qD.LIZ, 0, null, null, 3, false, BuildConfig.VERSION_CODE));
        }
        if (action instanceof C19666411qF) {
            C19663511pm c19663511pm2 = state.LIZ;
            if (c19663511pm2.LJFF == 2 && !Intrinsics.areEqual(c19663511pm2.LIZ, "tab_comment") && ((i = ((C19666411qF) action).LIZ) == 5 || i == 3)) {
                return C19664211pt.LIZJ(C19663511pm.LIZJ(state.LIZ, null, i, null, null, 0, false, 123));
            }
            return C19664211pt.LIZJ(C19663511pm.LIZJ(state.LIZ, null, ((C19666411qF) action).LIZ, null, null, 0, true, 123));
        }
        if (action instanceof C19665711q8) {
            return C19664211pt.LIZJ(C19663511pm.LIZJ(state.LIZ, null, 0, Float.valueOf(((C19665711q8) action).LIZ), null, 0, false, 247));
        }
        if (action instanceof C19665811q9) {
            return C19664211pt.LIZJ(C19663511pm.LIZJ(state.LIZ, null, 0, null, ((C19665811q9) action).LIZ, 0, false, 239));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001e A[PHI: r12
      0x001e: PHI (r12v4 java.lang.String) = (r12v0 java.lang.String), (r12v5 java.lang.String) binds: [B:7:0x0018, B:9:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0021 A[PHI: r11 r12
      0x0021: PHI (r11v0 java.lang.String) = (r11v3 java.lang.String), (r11v4 java.lang.String) binds: [B:11:0x001f, B:9:0x001c] A[DONT_GENERATE, DONT_INLINE]
      0x0021: PHI (r12v1 java.lang.String) = (r12v4 java.lang.String), (r12v5 java.lang.String) binds: [B:11:0x001f, B:9:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0025 A[PHI: r11 r12
      0x0025: PHI (r11v2 java.lang.String) = (r11v0 java.lang.String), (r11v3 java.lang.String) binds: [B:13:0x0023, B:11:0x001f] A[DONT_GENERATE, DONT_INLINE]
      0x0025: PHI (r12v3 java.lang.String) = (r12v1 java.lang.String), (r12v4 java.lang.String) binds: [B:13:0x0023, B:11:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x004a A[PHI: r1
      0x004a: PHI (r1v4 java.lang.String) = (r1v2 java.lang.String), (r1v5 java.lang.String) binds: [B:30:0x0048, B:28:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007f A[PHI: r4 r5 r6
      0x007f: PHI (r4v0 com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle) = 
      (r4v2 com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle)
      (r4v3 com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle)
     binds: [B:23:0x003a, B:21:0x0036] A[DONT_GENERATE, DONT_INLINE]
      0x007f: PHI (r5v1 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo>) = 
      (r5v3 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo>)
      (r5v4 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo>)
     binds: [B:23:0x003a, B:21:0x0036] A[DONT_GENERATE, DONT_INLINE]
      0x007f: PHI (r6v1 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem>) = 
      (r6v3 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem>)
      (r6v4 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem>)
     binds: [B:23:0x003a, B:21:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a A[PHI: r12
      0x001a: PHI (r12v5 java.lang.String) = (r12v0 java.lang.String), (r12v6 java.lang.String) binds: [B:7:0x0018, B:5:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$42(kotlin.jvm.internal.AFLambdaS453S0000000_39 r28, java.lang.Object r29, java.lang.Object r30) {
        /*
            r13 = r30
            r1 = r29
            X.11pt r1 = (X.C19664211pt) r1
            X.11wW r13 = (X.C19705311wW) r13
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            X.11wW r16 = new X.11wW
            java.lang.String r15 = ""
            if (r13 == 0) goto L17
            java.lang.String r12 = r13.LIZ
            if (r12 != 0) goto L1a
        L17:
            r12 = r15
            if (r13 == 0) goto L1e
        L1a:
            java.lang.String r11 = r13.LIZIZ
            if (r11 != 0) goto L21
        L1e:
            r11 = r15
            if (r13 == 0) goto L25
        L21:
            java.lang.String r10 = r13.LIZJ
            if (r10 != 0) goto L26
        L25:
            r10 = r15
        L26:
            r14 = 0
            if (r13 == 0) goto L85
            boolean r9 = r13.LIZLLL
            boolean r8 = r13.LJ
        L2d:
            r7 = 0
            if (r13 == 0) goto L82
            java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem> r6 = r13.LJFF
            java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo> r5 = r13.LJI
            com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle r4 = r13.LJII
            if (r4 != 0) goto L7f
        L38:
            com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle r4 = com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle.NORMAL
            if (r13 != 0) goto L7f
            r3 = r7
        L3d:
            X.11pm r0 = r1.LIZ
            java.lang.String r2 = r0.LIZ
            if (r13 == 0) goto L47
            java.lang.String r1 = r13.LJIIJ
            if (r1 != 0) goto L4a
        L47:
            r1 = r15
            if (r13 == 0) goto L52
        L4a:
            java.lang.Integer r0 = r13.LJIIJJI
            if (r0 == 0) goto L52
            int r14 = r0.intValue()
        L52:
            java.lang.Integer r28 = java.lang.Integer.valueOf(r14)
            if (r13 == 0) goto L7c
            int r0 = r13.LJIIL
        L5a:
            if (r13 == 0) goto L5e
            java.lang.String r7 = r13.LJIILIIL
        L5e:
            r29 = r0
            r30 = r7
            r26 = r2
            r27 = r1
            r25 = r3
            r24 = r4
            r23 = r5
            r22 = r6
            r21 = r8
            r20 = r9
            r19 = r10
            r18 = r11
            r17 = r12
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            return r16
        L7c:
            r0 = 15
            goto L5a
        L7f:
            X.11wl r3 = r13.LJIIIIZZ
            goto L3d
        L82:
            r6 = r7
            r5 = r7
            goto L38
        L85:
            r9 = 0
            r8 = 1
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS453S0000000_39.invoke$42(kotlin.jvm.internal.AFLambdaS453S0000000_39, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0084 A[PHI: r11 r12 r13 r14 r15 r16 r17
      0x0084: PHI (r11v0 com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle) = 
      (r11v2 com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle)
      (r11v3 com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle)
     binds: [B:7:0x0027, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x0084: PHI (r12v1 java.lang.Boolean) = (r12v3 java.lang.Boolean), (r12v4 java.lang.Boolean) binds: [B:7:0x0027, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x0084: PHI (r13v1 java.lang.Boolean) = (r13v3 java.lang.Boolean), (r13v4 java.lang.Boolean) binds: [B:7:0x0027, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x0084: PHI (r14v1 java.lang.Boolean) = (r14v3 java.lang.Boolean), (r14v4 java.lang.Boolean) binds: [B:7:0x0027, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x0084: PHI (r15v1 java.lang.Boolean) = (r15v3 java.lang.Boolean), (r15v4 java.lang.Boolean) binds: [B:7:0x0027, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x0084: PHI (r16v1 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo>) = 
      (r16v3 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo>)
      (r16v4 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo>)
     binds: [B:7:0x0027, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x0084: PHI (r17v1 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem>) = 
      (r17v3 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem>)
      (r17v4 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem>)
     binds: [B:7:0x0027, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$45(kotlin.jvm.internal.AFLambdaS453S0000000_39 r36, java.lang.Object r37, java.lang.Object r38) {
        /*
            r0 = r38
            r2 = r37
            X.11pt r2 = (X.C19664211pt) r2
            X.11wx r0 = (X.C19708011wx) r0
            java.lang.String r1 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r1)
            X.11wx r18 = new X.11wx
            if (r0 == 0) goto L87
            java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem> r1 = r0.LIZ
            r17 = r1
            java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo> r1 = r0.LIZIZ
            r16 = r1
            java.lang.Boolean r15 = r0.LIZJ
            java.lang.Boolean r14 = r0.LIZLLL
            java.lang.Boolean r13 = r0.LJ
            java.lang.Boolean r12 = r0.LJFF
            com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle r11 = r0.LJI
            if (r11 != 0) goto L84
        L25:
            com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle r11 = com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle.NORMAL
            if (r0 != 0) goto L84
            r10 = 0
        L2a:
            X.11pm r1 = r2.LIZ
            java.lang.String r2 = r1.LIZ
            r19 = r2
            if (r0 == 0) goto L7b
            X.11wy r9 = r0.LJIIIZ
            com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo r8 = r0.LJIIJ
            java.lang.String r7 = r0.LJIIJJI
            java.lang.Integer r6 = r0.LJIIL
            java.lang.Integer r5 = r0.LJIILIIL
            java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo> r4 = r0.LJIILJJIL
            java.lang.Boolean r3 = r0.LJIILL
            java.lang.String r2 = r0.LJIILLIIL
        L42:
            int r1 = r1.LIZJ
            java.lang.Integer r36 = java.lang.Integer.valueOf(r1)
            if (r0 == 0) goto L78
            java.lang.String r1 = r0.LJIJ
            java.lang.String r0 = r0.LJIJI
        L4e:
            r33 = r4
            r34 = r3
            r35 = r2
            r37 = r1
            r38 = r0
            r29 = r8
            r30 = r7
            r31 = r6
            r32 = r5
            r25 = r11
            r26 = r10
            r27 = r19
            r28 = r9
            r21 = r15
            r22 = r14
            r23 = r13
            r24 = r12
            r19 = r17
            r20 = r16
            r18.<init>(r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38)
            return r18
        L78:
            r1 = 0
            r0 = 0
            goto L4e
        L7b:
            r9 = 0
            r8 = 0
            r7 = 0
            r6 = 0
            r5 = 0
            r4 = 0
            r3 = 0
            r2 = 0
            goto L42
        L84:
            X.11wl r10 = r0.LJII
            goto L2a
        L87:
            r17 = 0
            r16 = 0
            r15 = 0
            r14 = 0
            r13 = 0
            r12 = 0
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS453S0000000_39.invoke$45(kotlin.jvm.internal.AFLambdaS453S0000000_39, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0031 A[PHI: r12 r13 r15 r16 r17 r18 r19
      0x0031: PHI (r12v3 com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle) = 
      (r12v0 com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle)
      (r12v4 com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle)
     binds: [B:9:0x002f, B:7:0x002b] A[DONT_GENERATE, DONT_INLINE]
      0x0031: PHI (r13v4 java.lang.Boolean) = (r13v1 java.lang.Boolean), (r13v5 java.lang.Boolean) binds: [B:9:0x002f, B:7:0x002b] A[DONT_GENERATE, DONT_INLINE]
      0x0031: PHI (r15v4 java.lang.Boolean) = (r15v1 java.lang.Boolean), (r15v5 java.lang.Boolean) binds: [B:9:0x002f, B:7:0x002b] A[DONT_GENERATE, DONT_INLINE]
      0x0031: PHI (r16v4 java.lang.Boolean) = (r16v1 java.lang.Boolean), (r16v5 java.lang.Boolean) binds: [B:9:0x002f, B:7:0x002b] A[DONT_GENERATE, DONT_INLINE]
      0x0031: PHI (r17v4 java.lang.Boolean) = (r17v1 java.lang.Boolean), (r17v5 java.lang.Boolean) binds: [B:9:0x002f, B:7:0x002b] A[DONT_GENERATE, DONT_INLINE]
      0x0031: PHI (r18v4 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo>) = 
      (r18v1 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo>)
      (r18v5 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo>)
     binds: [B:9:0x002f, B:7:0x002b] A[DONT_GENERATE, DONT_INLINE]
      0x0031: PHI (r19v4 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem>) = 
      (r19v1 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem>)
      (r19v5 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem>)
     binds: [B:9:0x002f, B:7:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006c A[PHI: r11 r12 r13 r15 r16 r17 r18 r19
      0x006c: PHI (r11v1 java.lang.String) = (r11v0 java.lang.String), (r11v3 java.lang.String) binds: [B:9:0x002f, B:11:0x0033] A[DONT_GENERATE, DONT_INLINE]
      0x006c: PHI (r12v1 com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle) = 
      (r12v0 com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle)
      (r12v3 com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle)
     binds: [B:9:0x002f, B:11:0x0033] A[DONT_GENERATE, DONT_INLINE]
      0x006c: PHI (r13v2 java.lang.Boolean) = (r13v1 java.lang.Boolean), (r13v4 java.lang.Boolean) binds: [B:9:0x002f, B:11:0x0033] A[DONT_GENERATE, DONT_INLINE]
      0x006c: PHI (r15v2 java.lang.Boolean) = (r15v1 java.lang.Boolean), (r15v4 java.lang.Boolean) binds: [B:9:0x002f, B:11:0x0033] A[DONT_GENERATE, DONT_INLINE]
      0x006c: PHI (r16v2 java.lang.Boolean) = (r16v1 java.lang.Boolean), (r16v4 java.lang.Boolean) binds: [B:9:0x002f, B:11:0x0033] A[DONT_GENERATE, DONT_INLINE]
      0x006c: PHI (r17v2 java.lang.Boolean) = (r17v1 java.lang.Boolean), (r17v4 java.lang.Boolean) binds: [B:9:0x002f, B:11:0x0033] A[DONT_GENERATE, DONT_INLINE]
      0x006c: PHI (r18v2 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo>) = 
      (r18v1 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo>)
      (r18v4 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo>)
     binds: [B:9:0x002f, B:11:0x0033] A[DONT_GENERATE, DONT_INLINE]
      0x006c: PHI (r19v2 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem>) = 
      (r19v1 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem>)
      (r19v4 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem>)
     binds: [B:9:0x002f, B:11:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d A[PHI: r12 r13 r15 r16 r17 r18 r19
      0x002d: PHI (r12v0 com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle) = 
      (r12v4 com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle)
      (r12v5 com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle)
     binds: [B:7:0x002b, B:5:0x0027] A[DONT_GENERATE, DONT_INLINE]
      0x002d: PHI (r13v1 java.lang.Boolean) = (r13v5 java.lang.Boolean), (r13v6 java.lang.Boolean) binds: [B:7:0x002b, B:5:0x0027] A[DONT_GENERATE, DONT_INLINE]
      0x002d: PHI (r15v1 java.lang.Boolean) = (r15v5 java.lang.Boolean), (r15v6 java.lang.Boolean) binds: [B:7:0x002b, B:5:0x0027] A[DONT_GENERATE, DONT_INLINE]
      0x002d: PHI (r16v1 java.lang.Boolean) = (r16v5 java.lang.Boolean), (r16v6 java.lang.Boolean) binds: [B:7:0x002b, B:5:0x0027] A[DONT_GENERATE, DONT_INLINE]
      0x002d: PHI (r17v1 java.lang.Boolean) = (r17v5 java.lang.Boolean), (r17v6 java.lang.Boolean) binds: [B:7:0x002b, B:5:0x0027] A[DONT_GENERATE, DONT_INLINE]
      0x002d: PHI (r18v1 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo>) = 
      (r18v5 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo>)
      (r18v6 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo>)
     binds: [B:7:0x002b, B:5:0x0027] A[DONT_GENERATE, DONT_INLINE]
      0x002d: PHI (r19v1 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem>) = 
      (r19v5 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem>)
      (r19v6 java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem>)
     binds: [B:7:0x002b, B:5:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$46(kotlin.jvm.internal.AFLambdaS453S0000000_39 r38, java.lang.Object r39, java.lang.Object r40) {
        /*
            r0 = r40
            r14 = r39
            X.11wl r14 = (X.C19706811wl) r14
            X.11wx r0 = (X.C19708011wx) r0
            java.lang.String r1 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r1)
            X.11wx r20 = new X.11wx
            if (r0 == 0) goto L83
            java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem> r1 = r0.LIZ
            r19 = r1
            java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo> r1 = r0.LIZIZ
            r18 = r1
            java.lang.Boolean r1 = r0.LIZJ
            r17 = r1
            java.lang.Boolean r1 = r0.LIZLLL
            r16 = r1
            java.lang.Boolean r15 = r0.LJ
            java.lang.Boolean r13 = r0.LJFF
            com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle r12 = r0.LJI
            if (r12 != 0) goto L2d
        L29:
            com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle r12 = com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle.NORMAL
            if (r0 == 0) goto L31
        L2d:
            java.lang.String r11 = r0.LJIIIIZZ
            if (r11 != 0) goto L6c
        L31:
            java.lang.String r11 = "game_detail"
            if (r0 != 0) goto L6c
            r10 = 0
            r9 = 0
            r8 = 0
            r7 = 0
            r6 = 0
            r5 = 0
            r4 = 0
            r3 = 0
            r2 = 0
            r1 = 0
            r0 = 0
        L40:
            r36 = r4
            r37 = r3
            r38 = r2
            r39 = r1
            r40 = r0
            r31 = r9
            r32 = r8
            r33 = r7
            r34 = r6
            r35 = r5
            r26 = r13
            r27 = r12
            r28 = r14
            r29 = r11
            r30 = r10
            r21 = r19
            r22 = r18
            r23 = r17
            r24 = r16
            r25 = r15
            r20.<init>(r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40)
            return r20
        L6c:
            X.11wy r10 = r0.LJIIIZ
            com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo r9 = r0.LJIIJ
            java.lang.String r8 = r0.LJIIJJI
            java.lang.Integer r7 = r0.LJIIL
            java.lang.Integer r6 = r0.LJIILIIL
            java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo> r5 = r0.LJIILJJIL
            java.lang.Boolean r4 = r0.LJIILL
            java.lang.String r3 = r0.LJIILLIIL
            java.lang.Integer r2 = r0.LJIIZILJ
            java.lang.String r1 = r0.LJIJ
            java.lang.String r0 = r0.LJIJI
            goto L40
        L83:
            r19 = 0
            r18 = 0
            r17 = 0
            r16 = 0
            r15 = 0
            r13 = 0
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS453S0000000_39.invoke$46(kotlin.jvm.internal.AFLambdaS453S0000000_39, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$47(kotlin.jvm.internal.AFLambdaS453S0000000_39 r34, java.lang.Object r35, java.lang.Object r36) {
        /*
            r0 = r36
            r2 = r35
            X.11ww r2 = (X.C19707911ww) r2
            X.11wx r0 = (X.C19708011wx) r0
            java.lang.String r1 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r1)
            java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem> r1 = r2.LJI
            r17 = r1
            java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo> r1 = r2.LJII
            r18 = r1
            java.lang.Boolean r1 = r2.LIZJ
            r19 = r1
            java.lang.Boolean r1 = r2.LIZLLL
            r20 = r1
            java.lang.Boolean r15 = r2.LJ
            java.lang.Boolean r14 = r2.LJFF
            com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle r13 = r2.LJIIJ
            if (r13 != 0) goto L27
            com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle r13 = com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle.NORMAL
        L27:
            r1 = 0
            if (r0 == 0) goto L99
            X.11wl r12 = r0.LJII
            java.lang.String r11 = r0.LJIIIIZZ
            if (r11 != 0) goto L32
        L30:
            java.lang.String r11 = "game_detail"
        L32:
            X.11wy r10 = new X.11wy
            r10.<init>(r1)
            java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem> r1 = r2.LJI
            r10.LIZ = r1
            java.lang.Integer r1 = r2.LIZ
            r10.LIZJ = r1
            java.lang.Integer r1 = r2.LIZIZ
            r10.LIZLLL = r1
            java.lang.Boolean r1 = r2.LIZJ
            r10.LJ = r1
            com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo r9 = r2.LJIIIIZZ
            if (r9 == 0) goto L4f
            java.lang.String r1 = r9.a
            if (r1 != 0) goto L51
        L4f:
            java.lang.String r1 = ""
        L51:
            r10.LJFF = r1
            java.lang.String r8 = r2.LJIIIZ
            java.lang.Integer r7 = r2.LJIIJJI
            java.lang.Integer r6 = r2.LJIIL
            java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo> r5 = r2.LJIILIIL
            java.lang.Boolean r4 = r2.LJIILJJIL
            java.lang.String r3 = r2.LJIILL
            if (r0 == 0) goto L95
            java.lang.Integer r2 = r0.LJIIZILJ
            java.lang.String r1 = r0.LJIJ
            java.lang.String r0 = r0.LJIJI
        L67:
            X.11wx r16 = new X.11wx
            r32 = r4
            r33 = r3
            r34 = r2
            r35 = r1
            r36 = r0
            r26 = r10
            r27 = r9
            r28 = r8
            r29 = r7
            r30 = r6
            r31 = r5
            r21 = r15
            r22 = r14
            r23 = r13
            r24 = r12
            r25 = r11
            r17 = r17
            r18 = r18
            r19 = r19
            r20 = r20
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36)
            return r16
        L95:
            r2 = 0
            r1 = 0
            r0 = 0
            goto L67
        L99:
            r12 = r1
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS453S0000000_39.invoke$47(kotlin.jvm.internal.AFLambdaS453S0000000_39, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
