package kotlin.jvm.internal;

import X.C183Q;
import X.C19699211vX;
import android.os.SystemClock;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.hybrid.GameDetailHybridCardPool;
import com.bytedance.android.gamecp.common.monitor_v1.FMPMonitorTracker;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.live_impl.RoomContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.minigame_api.merge.services.MiniGameServiceProxy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes35.dex */
public class ALambdaS132S1000000_39 extends Lambda implements Function0 {
    public final int $t;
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
                return this.s0;
            case 13:
                return this.s0;
            case 14:
                return this.s0;
            case 15:
                return invoke$15(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS132S1000000_39 aLambdaS132S1000000_39) {
        RoomContext roomContext = new RoomContext();
        C183Q.LIZ(aLambdaS132S1000000_39.s0, roomContext);
        return roomContext;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS132S1000000_39 aLambdaS132S1000000_39) {
        MiniGameServiceProxy.inst().getService().preloadMiniApp(aLambdaS132S1000000_39.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS132S1000000_39 aLambdaS132S1000000_39) {
        RoomContext roomContext = new RoomContext();
        C183Q.LIZ(aLambdaS132S1000000_39.s0, roomContext);
        return roomContext;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS132S1000000_39 aLambdaS132S1000000_39) {
        C19699211vX c19699211vX = new C19699211vX();
        C183Q.LIZ(aLambdaS132S1000000_39.s0, c19699211vX);
        return c19699211vX;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS132S1000000_39 aLambdaS132S1000000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind view, key:");
        sb.append(aLambdaS132S1000000_39.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS132S1000000_39 aLambdaS132S1000000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind view, key:");
        sb.append(aLambdaS132S1000000_39.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS132S1000000_39 aLambdaS132S1000000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS132S1000000_39.s0);
        sb.append(" show failed because showPopView() returns null.");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS132S1000000_39 aLambdaS132S1000000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("failed, instance of ");
        sb.append(aLambdaS132S1000000_39.s0);
        sb.append(" not find");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS132S1000000_39 aLambdaS132S1000000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS132S1000000_39.s0);
        sb.append(", nativeState is not resumed, result is true");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS132S1000000_39 aLambdaS132S1000000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS132S1000000_39.s0);
        sb.append(", result is false");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS132S1000000_39 aLambdaS132S1000000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS132S1000000_39.s0);
        sb.append(", result is false");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS132S1000000_39 aLambdaS132S1000000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("page : ");
        sb.append(aLambdaS132S1000000_39.s0);
        sb.append(" -> back and stack size is 1, do nothing");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS132S1000000_39 aLambdaS132S1000000_39) {
        String str = aLambdaS132S1000000_39.s0;
        try {
            GameCPLogger.LIZJ("GameDetailHybridCardPool", "initAnnieAsync start");
            GameDetailHybridCardPool.LJFF.getClass();
            if (str != null) {
                FMPMonitorTracker.LJIIIZ(SystemClock.elapsedRealtime(), str, "custom_lynx_init_begin", "custom_lynx_init_duration", true);
            }
            HostProxy.getHostService().getBrowserService().initAnnie();
            if (str != null) {
                FMPMonitorTracker.LJII(SystemClock.elapsedRealtime(), str, "custom_lynx_init_begin");
            }
            GameCPLogger.LIZJ("GameDetailHybridCardPool", "initAnnieAsync end");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.hy.GameDetailHybridCardPool$initAnnieAsync$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S1000000_39(String str, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
    }
}
