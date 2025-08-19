package kotlin.jvm.internal;

import X.C0J9U;
import X.C473820IbJ;
import X.C473860IbN;
import X.C477680IhX;
import X.C477710Iha;
import X.C482310Ip0;
import X.RunnableC473810IbI;
import android.os.SystemClock;
import com.bytedance.bdp.app.miniapp.business.regulus.RegulusManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.minigame.webglgame.UnityWebGlGameAbility;
import com.minigame.merge.miniapp.debug.PerformanceService;
import com.minigame.merge.miniapp.monitor.timeline.GamePerfCollector;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.minigame.merge.miniapp.report.usability.UsabilityReportService;
import com.minigame.merge.miniapp.util.BlankScreenUtil;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes4.dex */
public class ALambdaS80S0200100_11 extends Lambda implements Function3 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS80S0200100_11(UnityWebGlGameAbility unityWebGlGameAbility, C473820IbJ c473820IbJ, long j, int i) {
        super(3);
        this.$t = i;
        this.l1 = unityWebGlGameAbility;
        this.l0 = c473820IbJ;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS80S0200100_11(C473820IbJ c473820IbJ, long j, BdpAppContext bdpAppContext, int i) {
        super(3);
        this.$t = i;
        this.l1 = c473820IbJ;
        this.j2 = j;
        this.l0 = bdpAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS80S0200100_11(RegulusManager.Timing timing, C477710Iha c477710Iha, long j, int i) {
        super(3);
        this.$t = i;
        this.l1 = timing;
        this.l0 = c477710Iha;
        this.j2 = j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS80S0200100_11 aLambdaS80S0200100_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        GameTimeline gameTimeline = (GameTimeline) ((BdpAppContext) aLambdaS80S0200100_11.l0).getService(GameTimeline.class);
        C473820IbJ c473820IbJ = (C473820IbJ) aLambdaS80S0200100_11.l1;
        if (c473820IbJ.LIZJ || c473820IbJ.LIZLLL) {
            gameTimeline.blankDetection(aLambdaS80S0200100_11.j2, c473820IbJ);
        }
        gameTimeline.runtimePerfEvent(gameTimeline.getCurRouteId(), "close");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS80S0200100_11(BdpAppContext bdpAppContext, C473820IbJ c473820IbJ, long j, int i) {
        super(3);
        this.$t = i;
        this.l0 = bdpAppContext;
        this.l1 = c473820IbJ;
        this.j2 = j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS80S0200100_11 aLambdaS80S0200100_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Unit unit = (Unit) obj2;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th != null) {
            C477680IhX c477680IhX = RegulusManager.LIZ;
            RegulusManager.LJFF((RegulusManager.Timing) aLambdaS80S0200100_11.l1, (C477710Iha) aLambdaS80S0200100_11.l0, false, ExceptionsKt__ExceptionsKt.stackTraceToString(th), aLambdaS80S0200100_11.j2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ensureRuleReady final: ");
            sb.append(unit);
            sb.append(", ");
            sb.append(th);
            BdpLogger.e("RegulusManager", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS80S0200100_11 aLambdaS80S0200100_11, Object obj, Object obj2, Object obj3) {
        String str;
        Flow certain = (Flow) obj;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        GameTimeline gameTimeline = (GameTimeline) ((UnityWebGlGameAbility) aLambdaS80S0200100_11.l1).getAppContext().getService(GameTimeline.class);
        C473820IbJ c473820IbJ = (C473820IbJ) aLambdaS80S0200100_11.l0;
        if (c473820IbJ.LIZJ || c473820IbJ.LIZLLL) {
            if (c473820IbJ.LIZLLL) {
                str = "partial_blank";
            } else {
                str = "blank";
            }
            ((GameTimeline) ((UnityWebGlGameAbility) aLambdaS80S0200100_11.l1).getAppContext().getService(GameTimeline.class)).reportLastedDrawCall();
            ((UsabilityReportService) ((UnityWebGlGameAbility) aLambdaS80S0200100_11.l1).getAppContext().getService(UsabilityReportService.class)).collectAndReportMessages(str);
            gameTimeline.blankDetection(aLambdaS80S0200100_11.j2, (C473820IbJ) aLambdaS80S0200100_11.l0);
        }
        gameTimeline.runtimePerfEvent(gameTimeline.getCurRouteId(), "close");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS80S0200100_11 aLambdaS80S0200100_11, Object obj, Object obj2, Object obj3) {
        C473820IbJ detectResult;
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th != null) {
            if (th instanceof BlankScreenUtil.StopEvent) {
                detectResult = ((BlankScreenUtil.StopEvent) th).getDetectResult();
            } else {
                C473820IbJ c473820IbJ = (C473820IbJ) aLambdaS80S0200100_11.l1;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c473820IbJ.LJFF);
                sb.append(th.getMessage());
                c473820IbJ.LIZ(StringBuilderCache.release(sb));
                detectResult = (C473820IbJ) aLambdaS80S0200100_11.l1;
            }
            detectResult.LJIIJ = SystemClock.elapsedRealtime() - aLambdaS80S0200100_11.j2;
            BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS80S0200100_11.l0;
            int i = C482310Ip0.LIZIZ;
            C0J9U.LJFF(new RunnableC473810IbI(bdpAppContext, detectResult), ThreadPools.backGround(), true);
            BdpLogger.i("BlankScreenUtil", "Set finish detect");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS80S0200100_11 aLambdaS80S0200100_11, Object obj, Object obj2, Object obj3) {
        C473820IbJ detectResult;
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th != null) {
            if (th instanceof BlankScreenUtil.StopEvent) {
                detectResult = ((BlankScreenUtil.StopEvent) th).getDetectResult();
            } else {
                C473820IbJ c473820IbJ = (C473820IbJ) aLambdaS80S0200100_11.l1;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c473820IbJ.LJFF);
                sb.append(th.getMessage());
                c473820IbJ.LIZ(StringBuilderCache.release(sb));
                detectResult = (C473820IbJ) aLambdaS80S0200100_11.l1;
            }
            detectResult.LJIIJ = SystemClock.elapsedRealtime() - aLambdaS80S0200100_11.j2;
            BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS80S0200100_11.l0;
            int i = C482310Ip0.LIZIZ;
            C0J9U.LJFF(new RunnableC473810IbI(bdpAppContext, detectResult), ThreadPools.backGround(), true);
            ((GamePerfCollector) ((BdpAppContext) aLambdaS80S0200100_11.l0).getService(GamePerfCollector.class)).recordRenderInfo(new C473860IbN(detectResult.LIZLLL, detectResult.LIZJ, System.currentTimeMillis() - ((PerformanceService) ((BdpAppContext) aLambdaS80S0200100_11.l0).getService(PerformanceService.class)).getStartTime(), detectResult.LJIIJJI));
            ((GamePerfCollector) ((BdpAppContext) aLambdaS80S0200100_11.l0).getService(GamePerfCollector.class)).setUseCloseAppStatus(false);
            BdpLogger.i("BlankScreenUtil", "Set finish detect");
        }
        return Unit.INSTANCE;
    }
}
