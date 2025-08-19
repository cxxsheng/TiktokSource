package kotlin.jvm.internal;

import X.C1868370ybw;
import X.C1868830ycg;
import X.C1869230ydK;
import X.InterfaceC1869030yd0;
import X.InterfaceC1869210ydI;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.evil.EvilView;
import com.bytedance.ies.ugc.aweme.evil.EvilViewStatus;
import com.bytedance.ies.ugc.aweme.evil.pipeline.DefaultPipeLineController;
import com.bytedance.ies.ugc.aweme.script.core.log.LogMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes32.dex */
public class ALambdaS102S1300000_37 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS102S1300000_37 aLambdaS102S1300000_37) {
        EvilView evilView = (EvilView) aLambdaS102S1300000_37.l3;
        evilView.b = aLambdaS102S1300000_37.s0;
        evilView.setViewLoadConfig$evil_core_release((C1868370ybw) aLambdaS102S1300000_37.l2);
        ((EvilView) aLambdaS102S1300000_37.l3).setStatus(EvilViewStatus.LOADING);
        DefaultPipeLineController defaultPipeLineController = DefaultPipeLineController.LIZ;
        DefaultPipeLineController.LIZ(aLambdaS102S1300000_37.s0, (EvilView) aLambdaS102S1300000_37.l3, (Map) aLambdaS102S1300000_37.l1, (C1868370ybw) aLambdaS102S1300000_37.l2, new ALambdaS921S0100000_37(aLambdaS102S1300000_37, 206), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS102S1300000_37 aLambdaS102S1300000_37) {
        Iterator<InterfaceC1869030yd0> it = ((LogMonitor) aLambdaS102S1300000_37.l3).iLogs.iterator();
        while (it.hasNext()) {
            try {
                it.next().LIZIZ(aLambdaS102S1300000_37.s0, (String) ((Function0) aLambdaS102S1300000_37.l2).invoke(), (C1868830ycg) aLambdaS102S1300000_37.l1);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.scr8.co.log.LogMonitor$logDebug$block$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS102S1300000_37 aLambdaS102S1300000_37) {
        CopyOnWriteArrayList<InterfaceC1869210ydI> copyOnWriteArrayList = ((com.bytedance.locallife.tempo2.log.LogMonitor) aLambdaS102S1300000_37.l3).iLogs;
        String str = aLambdaS102S1300000_37.s0;
        Function0 function0 = (Function0) aLambdaS102S1300000_37.l1;
        C1869230ydK c1869230ydK = (C1869230ydK) aLambdaS102S1300000_37.l2;
        Iterator<InterfaceC1869210ydI> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            try {
                it.next().LIZ(str, (String) function0.invoke(), c1869230ydK);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.log.LogMonitor$logDebug$block$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S1300000_37(LogMonitor logMonitor, String str, Function0 function0, C1868830ycg c1868830ycg, int i) {
        super(0);
        this.$t = i;
        this.l3 = logMonitor;
        this.s0 = str;
        this.l2 = function0;
        this.l1 = c1868830ycg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS102S1300000_37(EvilView evilView, String str, C1868370ybw c1868370ybw, Map map, int i) {
        super(0);
        this.$t = i;
        this.l3 = evilView;
        this.s0 = str;
        this.l2 = c1868370ybw;
        this.l1 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS102S1300000_37(com.bytedance.locallife.tempo2.log.LogMonitor logMonitor, com.bytedance.locallife.tempo2.log.LogMonitor logMonitor2, String str, Function0<String> function0, C1869230ydK c1869230ydK) {
        super(0);
        this.$t = c1869230ydK;
        this.l3 = logMonitor;
        this.s0 = logMonitor2;
        this.l1 = str;
        this.l2 = function0;
    }
}
