package kotlin.jvm.internal;

import X.C0D43;
import X.C16ET;
import X.C1726060uuP;
import android.os.Handler;
import com.bytedance.android.ec.base.log.ECBaseExceptionMonitor;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.hybrid.ECHybridExtensionsKt;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.pitaya.api.PTYMessageHandler;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public class ALambdaS136S1000000_48 extends Lambda implements Function0 {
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
                return this.s0;
            case 5:
                return this.s0;
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS136S1000000_48 aLambdaS136S1000000_48) {
        C16ET c16etLIZ = C1726060uuP.LIZ(aLambdaS136S1000000_48.s0, "anti_addiction_notice");
        c16etLIZ.LJFF = "smart_router";
        c16etLIZ.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS136S1000000_48 aLambdaS136S1000000_48) {
        AVPerformance aVPerformance = AVPerformance.a;
        Handler handler = (Handler) AVPerformance.b.getValue();
        final String str = aLambdaS136S1000000_48.s0;
        handler.post(new Runnable() { // from class: X.1DSW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AVPerformance aVPerformance2 = AVPerformance.a;
                String str2 = str;
                Intrinsics.checkNotNull(str2);
                AVPerformance.LJIIIZ(str2);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS136S1000000_48 aLambdaS136S1000000_48) {
        AVPerformance aVPerformance = AVPerformance.a;
        Handler handler = (Handler) AVPerformance.b.getValue();
        final String str = aLambdaS136S1000000_48.s0;
        handler.post(new Runnable() { // from class: X.1DSX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AVPerformance aVPerformance2 = AVPerformance.a;
                String str2 = str;
                Intrinsics.checkNotNull(str2);
                AVPerformance.LJIIIZ(str2);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS136S1000000_48 aLambdaS136S1000000_48) {
        PitayaCoreFactory.getCore(aLambdaS136S1000000_48.s0).registerMessageHandler("pdp_submit_order_preloading", new PTYMessageHandler() { // from class: com.bytedance.android.ec.core.buynow.BuyNowPrefetchPitayaJudger$registerPitayaPrefetchMessageAsync$1$1$1
            @Override // com.bytedance.pitaya.api.PTYMessageHandler
            public JSONObject onMessage(JSONObject message) {
                Intrinsics.checkNotNullParameter(message, "message");
                ECHybridExtensionsKt.LIZIZ(new ALambdaS882S0100000_51(message, 1));
                return null;
            }
        });
        PitayaCoreFactory.getCore(aLambdaS136S1000000_48.s0).registerMessageHandler("pitaya_analyze_interest_on_good.is_ready", new PTYMessageHandler() { // from class: com.bytedance.android.ec.core.buynow.BuyNowPrefetchPitayaJudger$registerPitayaPrefetchMessageAsync$1$1$2
            @Override // com.bytedance.pitaya.api.PTYMessageHandler
            public JSONObject onMessage(JSONObject message) {
                Intrinsics.checkNotNullParameter(message, "message");
                ECHybridExtensionsKt.LIZIZ(AFLambdaS303S0000000_7.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
                return null;
            }
        });
        PitayaCoreFactory.getCore(aLambdaS136S1000000_48.s0).registerMessageHandler("live_preload_use_pitaya", new PTYMessageHandler() { // from class: com.bytedance.android.ec.core.buynow.BuyNowPrefetchPitayaJudger$registerPitayaPrefetchMessageAsync$1$1$3
            @Override // com.bytedance.pitaya.api.PTYMessageHandler
            public JSONObject onMessage(JSONObject message) {
                Intrinsics.checkNotNullParameter(message, "message");
                ECHybridExtensionsKt.LIZIZ(new ALambdaS882S0100000_51(message, 2));
                return null;
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS136S1000000_48 aLambdaS136S1000000_48) {
        ECBaseExceptionMonitor.INSTANCE.ensureNotReachHere(aLambdaS136S1000000_48.s0);
        ECExceptionMonitor.INSTANCE.getClass();
        if (C0D43.LIZ() == 1) {
            ILogger.DefaultImpls.e$default(ECLogService.INSTANCE.tag("ECExceptionMonitor"), aLambdaS136S1000000_48.s0, null, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS136S1000000_48 aLambdaS136S1000000_48) {
        ECBaseExceptionMonitor.INSTANCE.ensureNotReachHere(aLambdaS136S1000000_48.s0);
        ECExceptionMonitor.INSTANCE.getClass();
        if (C0D43.LIZ() == 1) {
            ILogger.DefaultImpls.e$default(ECLogService.INSTANCE.tag("ECExceptionMonitor"), aLambdaS136S1000000_48.s0, null, 2, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS136S1000000_48(String str, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
    }
}
