package kotlin.jvm.internal;

import X.AbstractC1441070nUk;
import X.AbstractC2371361HlT;
import X.AbstractC2383831IDi;
import X.C0R93;
import X.C0T42;
import X.C0T5O;
import X.C1441000nUd;
import X.C1441020nUf;
import X.C1441030nUg;
import X.C1441040nUh;
import X.C1441060nUj;
import X.C1441120nUp;
import X.C1608560rqt;
import X.C1608580rqv;
import X.C1608590rqw;
import X.C1651540syD;
import X.C1I89;
import X.C1I8A;
import X.C1I8B;
import X.C1I8E;
import X.C1I8G;
import X.C1I8H;
import X.C1I8I;
import X.C1IDX;
import X.C1IDZ;
import X.C1IT3;
import X.C1IT4;
import X.C1IT5;
import X.C1IT6;
import X.C1IT8;
import X.C1IT9;
import X.C2371251HlI;
import X.C2371271HlK;
import X.C2371281HlL;
import X.C2371291HlM;
import X.C2371301HlN;
import X.C2371311HlO;
import X.C2371321HlP;
import X.C2371331HlQ;
import X.C2371341HlR;
import X.C2371371HlU;
import X.C2371381HlV;
import X.C2371391HlW;
import X.C2371401HlX;
import X.C2371411HlY;
import X.C2383751IDa;
import X.C2383761IDb;
import X.C2383771IDc;
import X.C2383791IDe;
import X.C2383811IDg;
import X.C2383821IDh;
import X.C2383841IDj;
import X.C2383851IDk;
import X.C2383871IDm;
import X.C2383881IDn;
import X.C2383891IDo;
import X.C2383911IDq;
import X.C2383921IDr;
import X.C2383931IDs;
import X.C2383941IDt;
import X.C943830aYk;
import X.InterfaceC2386241IMp;
import Y.AObserverS278S0100000_52;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.wave.core.WaveNet;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes49.dex */
public class ALambdaS988S0100000_52 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS988S0100000_52(C943830aYk c943830aYk, int i) {
        super(2);
        this.$t = i;
        this.l0 = c943830aYk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS988S0100000_52(WaveNet waveNet, int i) {
        super(2);
        this.$t = i;
        this.l0 = waveNet;
    }

    /* renamed from: lambda$semisugar$invoke$lambda-0$0$0, reason: not valid java name */
    public static void m3216lambda$semisugar$invoke$lambda0$0$0(C943830aYk this$0, Boolean bool) {
        InterfaceC2386241IMp interfaceC2386241IMp;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (Intrinsics.areEqual(bool, Boolean.TRUE) && (interfaceC2386241IMp = this$0.LJIIL) != null) {
            interfaceC2386241IMp.onPlay();
        }
    }

    /* renamed from: lambda$semisugar$invoke$lambda-1$0$1, reason: not valid java name */
    public static void m3217lambda$semisugar$invoke$lambda1$0$1(C943830aYk this$0, Boolean bool) {
        InterfaceC2386241IMp interfaceC2386241IMp;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (Intrinsics.areEqual(bool, Boolean.TRUE) && (interfaceC2386241IMp = this$0.LJIIL) != null) {
            interfaceC2386241IMp.onStop();
        }
    }

    /* renamed from: lambda$semisugar$invoke$lambda-2$0$2, reason: not valid java name */
    public static void m3218lambda$semisugar$invoke$lambda2$0$2(C943830aYk this$0, String error) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        InterfaceC2386241IMp interfaceC2386241IMp = this$0.LJIIL;
        if (interfaceC2386241IMp != null) {
            Intrinsics.checkNotNullExpressionValue(error, "error");
            interfaceC2386241IMp.LIZ(error);
        }
    }

    /* renamed from: lambda$semisugar$invoke$lambda-3$0$3, reason: not valid java name */
    public static void m3219lambda$semisugar$invoke$lambda3$0$3(C943830aYk this$0, String sei) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        InterfaceC2386241IMp interfaceC2386241IMp = this$0.LJIIL;
        if (interfaceC2386241IMp != null) {
            Intrinsics.checkNotNullExpressionValue(sei, "sei");
            interfaceC2386241IMp.onSeiUpdate(sei);
        }
    }

    /* renamed from: lambda$semisugar$invoke$lambda-4$0$4, reason: not valid java name */
    public static void m3220lambda$semisugar$invoke$lambda4$0$4(C943830aYk this$0, Boolean bool) {
        InterfaceC2386241IMp interfaceC2386241IMp;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (Intrinsics.areEqual(bool, Boolean.TRUE) && (interfaceC2386241IMp = this$0.LJIIL) != null) {
            interfaceC2386241IMp.onFirstFrame();
        }
    }

    /* renamed from: lambda$semisugar$invoke$lambda-5$0$5, reason: not valid java name */
    public static void m3221lambda$semisugar$invoke$lambda5$0$5(C943830aYk this$0, Boolean bool) {
        InterfaceC2386241IMp interfaceC2386241IMp;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (Intrinsics.areEqual(bool, Boolean.TRUE) && (interfaceC2386241IMp = this$0.LJIIL) != null) {
            interfaceC2386241IMp.onPrepared();
        }
    }

    /* renamed from: lambda$semisugar$invoke$lambda-6$0$6, reason: not valid java name */
    public static void m3222lambda$semisugar$invoke$lambda6$0$6(C943830aYk this$0, Boolean bool) {
        InterfaceC2386241IMp interfaceC2386241IMp;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (Intrinsics.areEqual(bool, Boolean.TRUE) && (interfaceC2386241IMp = this$0.LJIIL) != null) {
            interfaceC2386241IMp.onRelease();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS988S0100000_52(StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder, StateMachine.GraphBuilder<AbstractC2383831IDi, AbstractC1441070nUk, C1IDX>.StateDefinitionBuilder<C2383821IDh> stateDefinitionBuilder2) {
        super(2);
        this.$t = stateDefinitionBuilder2;
        this.l0 = stateDefinitionBuilder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS988S0100000_52(Ref.ObjectRef objectRef, Ref.ObjectRef<RoomAuthStatus> objectRef2) {
        super(2);
        this.$t = objectRef2;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS988S0100000_52(RoomAuthStatus roomAuthStatus, int i) {
        super(2);
        this.$t = i;
        this.l0 = roomAuthStatus;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        C2383821IDh on = (C2383821IDh) obj;
        C1441000nUd it = (C1441000nUd) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS988S0100000_52.l0;
        C2383811IDg c2383811IDg = C2383811IDg.LIZIZ;
        C2383761IDb c2383761IDb = C2383761IDb.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c2383811IDg, c2383761IDb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        C2383821IDh on = (C2383821IDh) obj;
        C1441020nUf it = (C1441020nUf) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS988S0100000_52.l0;
        C2383851IDk c2383851IDk = C2383851IDk.LIZIZ;
        C2383751IDa c2383751IDa = C2383751IDa.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c2383851IDk, c2383751IDa);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        C2383841IDj on = (C2383841IDj) obj;
        C1441000nUd it = (C1441000nUd) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS988S0100000_52.l0;
        C2383811IDg c2383811IDg = C2383811IDg.LIZIZ;
        C2383761IDb c2383761IDb = C2383761IDb.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c2383811IDg, c2383761IDb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        ((RoomAuthStatus) aLambdaS988S0100000_52.l0).mediaRoomLinkmic = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        ((RoomAuthStatus) aLambdaS988S0100000_52.l0).landscape = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        ((RoomAuthStatus) aLambdaS988S0100000_52.l0).recordScreen = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        ((RoomAuthStatus) aLambdaS988S0100000_52.l0).douPlus = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        ((RoomAuthStatus) aLambdaS988S0100000_52.l0).denounce = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        ((RoomAuthStatus) aLambdaS988S0100000_52.l0).dislike = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        ((RoomAuthStatus) aLambdaS988S0100000_52.l0).gamePointsPlaying = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        ((RoomAuthStatus) aLambdaS988S0100000_52.l0).showGamePlugin = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        C2383821IDh on = (C2383821IDh) obj;
        C1441060nUj it = (C1441060nUj) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS988S0100000_52.l0;
        C2383841IDj c2383841IDj = C2383841IDj.LIZIZ;
        C2383751IDa c2383751IDa = C2383751IDa.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c2383841IDj, c2383751IDa);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        ((RoomAuthStatus) aLambdaS988S0100000_52.l0).douPlusPopularityGem = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        ((RoomAuthStatus) aLambdaS988S0100000_52.l0).liveIMIndustryService = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        ((RoomAuthStatus) aLambdaS988S0100000_52.l0).roomChannel = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        ((RoomAuthStatus) aLambdaS988S0100000_52.l0).timedShutdown = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        ((RoomAuthStatus) aLambdaS988S0100000_52.l0).collect = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        ((RoomAuthStatus) aLambdaS988S0100000_52.l0).fansClubAuth = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        ((RoomAuthStatus) aLambdaS988S0100000_52.l0).pcPlay = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        ((RoomAuthStatus) aLambdaS988S0100000_52.l0).padPlay = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        ((RoomAuthStatus) aLambdaS988S0100000_52.l0).showQualification = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        ((RoomAuthStatus) aLambdaS988S0100000_52.l0).missionCenter = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        C2383811IDg on = (C2383811IDg) obj;
        C1441000nUd it = (C1441000nUd) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS988S0100000_52.l0;
        C2383751IDa c2383751IDa = C2383751IDa.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, on, c2383751IDa);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        ((RoomAuthStatus) aLambdaS988S0100000_52.l0).teamChannel = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        ((RoomAuthStatus) aLambdaS988S0100000_52.l0).projectScreenBarrage = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        ((RoomAuthStatus) aLambdaS988S0100000_52.l0).projectionBtn = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        ((RoomAuthStatus) aLambdaS988S0100000_52.l0).toolbarBubble = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        ((RoomAuthStatus) aLambdaS988S0100000_52.l0).longTouch = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        ((RoomAuthStatus) aLambdaS988S0100000_52.l0).landscapeScreenRecording = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        ((RoomAuthStatus) aLambdaS988S0100000_52.l0).castScreenExplicit = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        ((RoomAuthStatus) aLambdaS988S0100000_52.l0).interactiveComponent = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        ((RoomAuthStatus) aLambdaS988S0100000_52.l0).playerRankList = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        ((RoomAuthStatus) aLambdaS988S0100000_52.l0).fansGroup = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        C2383811IDg on = (C2383811IDg) obj;
        C1441020nUf it = (C1441020nUf) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS988S0100000_52.l0;
        C2383751IDa c2383751IDa = C2383751IDa.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, on, c2383751IDa);
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        ((RoomAuthStatus) aLambdaS988S0100000_52.l0).topic = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        ((RoomAuthStatus) aLambdaS988S0100000_52.l0).anchorMission = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        ((RoomAuthStatus) aLambdaS988S0100000_52.l0).chatGuideEmoji = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        ((RoomAuthStatus) aLambdaS988S0100000_52.l0).chatGuideImage = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        ((RoomAuthStatus) aLambdaS988S0100000_52.l0).teleprompter = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        ((RoomAuthStatus) ((Ref.ObjectRef) aLambdaS988S0100000_52.l0).element).castScreen = ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        C2383811IDg on = (C2383811IDg) obj;
        C1441120nUp it = (C1441120nUp) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS988S0100000_52.l0;
        C2383851IDk c2383851IDk = C2383851IDk.LIZIZ;
        C1IDZ c1idz = C1IDZ.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c2383851IDk, c1idz);
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        C1IT8 on = (C1IT8) obj;
        C1608580rqv it = (C1608580rqv) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS988S0100000_52.l0;
        C1651540syD c1651540syD = C1651540syD.LIZIZ;
        C1IT4 c1it4 = C1IT4.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1651540syD, c1it4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        C1651540syD on = (C1651540syD) obj;
        C1608560rqt it = (C1608560rqt) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS988S0100000_52.l0;
        C1IT9 c1it9 = C1IT9.LIZIZ;
        C1IT3 c1it3 = C1IT3.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1it9, c1it3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        C1651540syD on = (C1651540syD) obj;
        C1608580rqv it = (C1608580rqv) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS988S0100000_52.l0;
        C1IT6 c1it6 = C1IT6.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, on, c1it6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        C1IT9 on = (C1IT9) obj;
        C1608580rqv it = (C1608580rqv) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS988S0100000_52.l0;
        C1651540syD c1651540syD = C1651540syD.LIZIZ;
        C1IT4 c1it4 = C1IT4.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1651540syD, c1it4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        C1IT9 on = (C1IT9) obj;
        C1608590rqw it = (C1608590rqw) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS988S0100000_52.l0;
        C1IT8 c1it8 = C1IT8.LIZIZ;
        C1IT5 c1it5 = C1IT5.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1it8, c1it5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        C2383911IDq on = (C2383911IDq) obj;
        C2371281HlL it = (C2371281HlL) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS988S0100000_52.l0;
        C2383921IDr c2383921IDr = C2383921IDr.LIZIZ;
        C2371381HlV c2371381HlV = C2371381HlV.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c2383921IDr, c2371381HlV);
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        C2383911IDq on = (C2383911IDq) obj;
        C2371251HlI it = (C2371251HlI) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS988S0100000_52.l0;
        C2383921IDr c2383921IDr = C2383921IDr.LIZIZ;
        C2371381HlV c2371381HlV = C2371381HlV.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c2383921IDr, c2371381HlV);
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        C2383921IDr on = (C2383921IDr) obj;
        C2371291HlM it = (C2371291HlM) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS988S0100000_52.l0;
        C2383931IDs c2383931IDs = C2383931IDs.LIZIZ;
        C2371401HlX c2371401HlX = C2371401HlX.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c2383931IDs, c2371401HlX);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        C2383921IDr on = (C2383921IDr) obj;
        C2371271HlK it = (C2371271HlK) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS988S0100000_52.l0;
        C2383931IDs c2383931IDs = C2383931IDs.LIZIZ;
        C2371401HlX c2371401HlX = C2371401HlX.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c2383931IDs, c2371401HlX);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        C2383811IDg on = (C2383811IDg) obj;
        C1441030nUg it = (C1441030nUg) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS988S0100000_52.l0;
        C2383841IDj c2383841IDj = C2383841IDj.LIZIZ;
        C2383751IDa c2383751IDa = C2383751IDa.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c2383841IDj, c2383751IDa);
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        C2383921IDr on = (C2383921IDr) obj;
        C2371321HlP it = (C2371321HlP) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS988S0100000_52.l0;
        C2383911IDq c2383911IDq = C2383911IDq.LIZIZ;
        C2371371HlU c2371371HlU = C2371371HlU.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c2383911IDq, c2371371HlU);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        C2383931IDs on = (C2383931IDs) obj;
        C2371271HlK it = (C2371271HlK) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS988S0100000_52.l0;
        C2383931IDs c2383931IDs = C2383931IDs.LIZIZ;
        C2371401HlX c2371401HlX = C2371401HlX.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c2383931IDs, c2371401HlX);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        C2383931IDs on = (C2383931IDs) obj;
        C2371331HlQ it = (C2371331HlQ) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS988S0100000_52.l0;
        C2383941IDt c2383941IDt = C2383941IDt.LIZIZ;
        C2371391HlW c2371391HlW = C2371391HlW.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c2383941IDt, c2371391HlW);
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        C2383931IDs on = (C2383931IDs) obj;
        C2371311HlO it = (C2371311HlO) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS988S0100000_52.l0;
        C2383941IDt c2383941IDt = C2383941IDt.LIZIZ;
        C2371391HlW c2371391HlW = C2371391HlW.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c2383941IDt, c2371391HlW);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        C2383931IDs on = (C2383931IDs) obj;
        C2371301HlN it = (C2371301HlN) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS988S0100000_52.l0;
        C2383941IDt c2383941IDt = C2383941IDt.LIZIZ;
        C2371391HlW c2371391HlW = C2371391HlW.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c2383941IDt, c2371391HlW);
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        C2383931IDs on = (C2383931IDs) obj;
        C2371321HlP it = (C2371321HlP) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS988S0100000_52.l0;
        C2383911IDq c2383911IDq = C2383911IDq.LIZIZ;
        C2371371HlU c2371371HlU = C2371371HlU.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c2383911IDq, c2371371HlU);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        C2383941IDt on = (C2383941IDt) obj;
        C2371271HlK it = (C2371271HlK) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS988S0100000_52.l0;
        C2383931IDs c2383931IDs = C2383931IDs.LIZIZ;
        C2371401HlX c2371401HlX = C2371401HlX.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c2383931IDs, c2371401HlX);
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        C2383941IDt on = (C2383941IDt) obj;
        C2371341HlR it = (C2371341HlR) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS988S0100000_52.l0;
        C2383921IDr c2383921IDr = C2383921IDr.LIZIZ;
        C2371411HlY c2371411HlY = new AbstractC2371361HlT() { // from class: X.1HlY
        };
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c2383921IDr, c2371411HlY);
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        C2383941IDt on = (C2383941IDt) obj;
        C2371321HlP it = (C2371321HlP) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS988S0100000_52.l0;
        C2383911IDq c2383911IDq = C2383911IDq.LIZIZ;
        C2371371HlU c2371371HlU = C2371371HlU.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c2383911IDq, c2371371HlU);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        C2383851IDk on = (C2383851IDk) obj;
        C1441000nUd it = (C1441000nUd) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS988S0100000_52.l0;
        C2383791IDe c2383791IDe = C2383791IDe.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, on, c2383791IDe);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        C0T42 args = (C0T42) obj;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter((C0R93) obj2, "<anonymous parameter 1>");
        ((WaveNet) aLambdaS988S0100000_52.l0).LJI.LJII(args, false, new C0T5O(0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        C2383851IDk on = (C2383851IDk) obj;
        C1441040nUh it = (C1441040nUh) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS988S0100000_52.l0;
        C2383811IDg c2383811IDg = C2383811IDg.LIZIZ;
        C2383771IDc c2383771IDc = C2383771IDc.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c2383811IDg, c2383771IDc);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        C2383851IDk on = (C2383851IDk) obj;
        C1441030nUg it = (C1441030nUg) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS988S0100000_52.l0;
        C2383841IDj c2383841IDj = C2383841IDj.LIZIZ;
        C2383751IDa c2383751IDa = C2383751IDa.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c2383841IDj, c2383751IDa);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        C2383891IDo on = (C2383891IDo) obj;
        C1I8G it = (C1I8G) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS988S0100000_52.l0;
        C2383871IDm c2383871IDm = C2383871IDm.LIZ;
        C1I8A c1i8a = new C1I8A();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c2383871IDm, c1i8a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        C2383871IDm on = (C2383871IDm) obj;
        C1I8H it = (C1I8H) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS988S0100000_52.l0;
        C2383891IDo c2383891IDo = C2383891IDo.LIZ;
        C1I8B c1i8b = new C1I8B();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c2383891IDo, c1i8b);
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        C2383871IDm on = (C2383871IDm) obj;
        C1I8I it = (C1I8I) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS988S0100000_52.l0;
        C2383881IDn c2383881IDn = C2383881IDn.LIZ;
        C1I89 c1i89 = new C1I89() { // from class: X.1I8C
        };
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c2383881IDn, c1i89);
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        C2383881IDn on = (C2383881IDn) obj;
        C1I8E it = (C1I8E) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS988S0100000_52.l0;
        C2383871IDm c2383871IDm = C2383871IDm.LIZ;
        C1I8A c1i8a = new C1I8A();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c2383871IDm, c1i8a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        C2383881IDn on = (C2383881IDn) obj;
        C1I8H it = (C1I8H) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS988S0100000_52.l0;
        C2383891IDo c2383891IDo = C2383891IDo.LIZ;
        C1I8B c1i8b = new C1I8B();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c2383891IDo, c1i8b);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        int i;
        String str;
        int iIntValue = ((Number) obj).intValue();
        RoomAuthStatus.Style style = (RoomAuthStatus.Style) obj2;
        RoomAuthStatus roomAuthStatus = (RoomAuthStatus) aLambdaS988S0100000_52.l0;
        if (roomAuthStatus != null) {
            roomAuthStatus.showShare = iIntValue;
            if (roomAuthStatus.roomAuthSpecialStyle == null) {
                RoomAuthStatus.RoomAuthSpecialStyle roomAuthSpecialStyle = new RoomAuthStatus.RoomAuthSpecialStyle();
                roomAuthSpecialStyle.shareStyle = new RoomAuthStatus.Style();
                roomAuthStatus.roomAuthSpecialStyle = roomAuthSpecialStyle;
            }
            RoomAuthStatus.RoomAuthSpecialStyle roomAuthSpecialStyle2 = roomAuthStatus.roomAuthSpecialStyle;
            if (roomAuthSpecialStyle2.shareStyle == null) {
                roomAuthSpecialStyle2.shareStyle = new RoomAuthStatus.Style();
            }
            RoomAuthStatus.Style style2 = roomAuthStatus.roomAuthSpecialStyle.shareStyle;
            if (style2 != null) {
                if (style != null) {
                    i = style.unableStyle;
                } else {
                    i = 0;
                }
                style2.unableStyle = i;
                if (style == null || (str = style.content) == null) {
                    str = "";
                }
                style2.content = str;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS988S0100000_52 aLambdaS988S0100000_52, Object obj, Object obj2) {
        IRoomEventHub hub = (IRoomEventHub) obj;
        LifecycleOwner it = (LifecycleOwner) obj2;
        Intrinsics.checkNotNullParameter(hub, "hub");
        Intrinsics.checkNotNullParameter(it, "it");
        hub.getPlaying().observe(it, new AObserverS278S0100000_52((C943830aYk) aLambdaS988S0100000_52.l0, 1));
        hub.getStopped().observe(it, new AObserverS278S0100000_52((C943830aYk) aLambdaS988S0100000_52.l0, 2));
        hub.getPlayerMediaError().observe(it, new AObserverS278S0100000_52((C943830aYk) aLambdaS988S0100000_52.l0, 3));
        hub.getSeiUpdate().observe(it, new AObserverS278S0100000_52((C943830aYk) aLambdaS988S0100000_52.l0, 4));
        hub.getFirstFrame().observe(it, new AObserverS278S0100000_52((C943830aYk) aLambdaS988S0100000_52.l0, 5));
        hub.getPlayPrepared().observe(it, new AObserverS278S0100000_52((C943830aYk) aLambdaS988S0100000_52.l0, 6));
        hub.getReleased().observe(it, new AObserverS278S0100000_52((C943830aYk) aLambdaS988S0100000_52.l0, 7));
        return Unit.INSTANCE;
    }
}
