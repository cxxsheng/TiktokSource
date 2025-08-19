package kotlin.jvm.internal;

import X.C1235360i8x;
import X.C1235380i8z;
import X.C1236200iAJ;
import X.C1236380iAb;
import X.C1236790iBG;
import X.C1242550iKY;
import X.C1243490iM4;
import X.RunnableC1236190iAI;
import android.app.Application;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.jump.arbiter.ReconfirmArbiter;
import com.bytedance.squirtle.security.jump.engine.TraditionalSubEngine;
import com.bytedance.squirtle.security.route.impl.RulerEngineExecute;
import com.bytedance.squirtle.security.schedule.ThreadUtils;
import com.bytedance.timon.bpea.IBPEADomainModule;
import com.bytedance.timon.bpea.impl.TimonBPEAService;
import com.bytedance.timon.bpea.impl.monitor.PerfReport;
import com.bytedance.timonbase.v2.kit.AbsBusinessFrame;
import com.bytedance.timonbase.v2.kit.TimonPipeline;
import com.google.gson.JsonObject;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes21.dex */
public class ALambdaS301S0300000_27 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS301S0300000_27 aLambdaS301S0300000_27) {
        ((C1242550iKY) aLambdaS301S0300000_27.l1).LIZIZ(((TimonPipeline) aLambdaS301S0300000_27.l0).LIZLLL, ((TimonPipeline) aLambdaS301S0300000_27.l0).LIZIZ((C1242550iKY) aLambdaS301S0300000_27.l1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS301S0300000_27 aLambdaS301S0300000_27) {
        ReconfirmArbiter reconfirmArbiter = (ReconfirmArbiter) aLambdaS301S0300000_27.l2;
        C1236380iAb c1236380iAb = (C1236380iAb) aLambdaS301S0300000_27.l1;
        Context context = (Context) aLambdaS301S0300000_27.l0;
        reconfirmArbiter.getClass();
        String strLIZJ = ReconfirmArbiter.LIZJ(context);
        Intrinsics.checkExpressionValueIsNotNull(strLIZJ, "getPageName(context)");
        ThreadUtils.LIZLLL(new RunnableC1236190iAI(c1236380iAb, strLIZJ, "app_jump_popup_show", null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS301S0300000_27 aLambdaS301S0300000_27) {
        Object objCreateFailure;
        try {
            ((IBPEADomainModule) aLambdaS301S0300000_27.l0).LIZIZ((JsonObject) aLambdaS301S0300000_27.l2);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.tim.bp.im.TimonBPEAService$onConfigUpdate$$inlined$run$lambda$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1243490iM4.LIZLLL().e("Timon-BPEA Service", "onConfigUpdate failed!", thM1869exceptionOrNullimpl);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS301S0300000_27 aLambdaS301S0300000_27) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((C1242550iKY) aLambdaS301S0300000_27.l1).LIZIZ(((TimonPipeline) aLambdaS301S0300000_27.l0).LIZLLL, ((TimonPipeline) aLambdaS301S0300000_27.l0).LIZIZ((C1242550iKY) aLambdaS301S0300000_27.l1));
        if (jCurrentTimeMillis > 0) {
            ((C1242550iKY) aLambdaS301S0300000_27.l1).LJII.put("total_async", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS301S0300000_27 aLambdaS301S0300000_27) {
        TraditionalSubEngine traditionalSubEngine = (TraditionalSubEngine) aLambdaS301S0300000_27.l2;
        List list = (List) aLambdaS301S0300000_27.l0;
        Map map = (Map) aLambdaS301S0300000_27.l1;
        traditionalSubEngine.getClass();
        if (list != null && !list.isEmpty()) {
            TraditionalSubEngine.ScanTask scanTask = new TraditionalSubEngine.ScanTask(list, map);
            return new C1236200iAJ(scanTask.LIZ(0, 0), scanTask.b, scanTask.a, null, 24);
        }
        return new C1236200iAJ(300, new C1236790iBG("non config checkers", 27), null, null, 28);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS301S0300000_27 aLambdaS301S0300000_27) {
        Object objCreateFailure;
        try {
            IBPEADomainModule iBPEADomainModule = (IBPEADomainModule) aLambdaS301S0300000_27.l0;
            TimonBPEAService timonBPEAService = (TimonBPEAService) ((ALambdaS94S1300000_27) aLambdaS301S0300000_27.l2).l3;
            JsonObject jsonObject = timonBPEAService.LIZIZ;
            Application application = timonBPEAService.LIZ;
            if (application == null) {
                Intrinsics.throwNpe();
            }
            iBPEADomainModule.LIZ(jsonObject, application, (Integer) ((ALambdaS94S1300000_27) aLambdaS301S0300000_27.l2).l1);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.tim.bp.im.TimonBPEAService$init$initBpea$1$$special$$inlined$forEach$lambda$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1243490iM4.LIZLLL().e("Timon-BPEA Service", "init failed!", thM1869exceptionOrNullimpl);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x018f A[PHI: r8
      0x018f: PHI (r8v1 java.util.List<java.lang.String>) = 
      (r8v0 java.util.List<java.lang.String>)
      (r8v8 java.util.List<java.lang.String>)
      (r8v8 java.util.List<java.lang.String>)
     binds: [B:60:0x00f6, B:62:0x00fc, B:64:0x010c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS301S0300000_27 r16) {
        /*
            Method dump skipped, instructions count: 605
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS301S0300000_27.invoke$2(kotlin.jvm.internal.ALambdaS301S0300000_27):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS301S0300000_27(TimonPipeline timonPipeline, AbsBusinessFrame absBusinessFrame, C1242550iKY c1242550iKY, int i) {
        super(0);
        this.$t = i;
        this.l0 = timonPipeline;
        this.l2 = absBusinessFrame;
        this.l1 = c1242550iKY;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS301S0300000_27(ReconfirmArbiter reconfirmArbiter, C1236380iAb c1236380iAb, Context context, int i) {
        super(0);
        this.$t = i;
        this.l2 = reconfirmArbiter;
        this.l1 = c1236380iAb;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS301S0300000_27(IBPEADomainModule iBPEADomainModule, JsonObject jsonObject, PerfReport perfReport, int i) {
        super(0);
        this.$t = i;
        this.l0 = iBPEADomainModule;
        this.l2 = jsonObject;
        this.l1 = perfReport;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS301S0300000_27(RulerEngineExecute rulerEngineExecute, C1235380i8z c1235380i8z, C1235360i8x c1235360i8x, int i) {
        super(0);
        this.$t = i;
        this.l2 = rulerEngineExecute;
        this.l0 = c1235380i8z;
        this.l1 = c1235360i8x;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS301S0300000_27(TraditionalSubEngine traditionalSubEngine, List list, Map map, int i) {
        super(0);
        this.$t = i;
        this.l2 = traditionalSubEngine;
        this.l0 = list;
        this.l1 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS301S0300000_27(IBPEADomainModule iBPEADomainModule, ALambdaS94S1300000_27 aLambdaS94S1300000_27, PerfReport perfReport, int i) {
        super(0);
        this.$t = i;
        this.l0 = iBPEADomainModule;
        this.l2 = aLambdaS94S1300000_27;
        this.l1 = perfReport;
    }
}
