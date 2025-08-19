package kotlin.jvm.internal;

import com.bytedance.bdp.appbase.chain.Flow;
import com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService;
import com.tt.miniapp.monitor.thread.ThreadMonitor;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes48.dex */
public class ALambdaS78S0001000_51 extends Lambda implements Function2 {
    public final int $t;
    public int i0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS78S0001000_51(int i, int i2) {
        super(2);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS78S0001000_51 aLambdaS78S0001000_51, Object obj, Object obj2) {
        IMergeMiniGameService service = (IMergeMiniGameService) obj;
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        service.preloadAppProcess(aLambdaS78S0001000_51.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS78S0001000_51 aLambdaS78S0001000_51, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Unit it = (Unit) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(it, "it");
        return ThreadMonitor.collectInfoTask(aLambdaS78S0001000_51.i0);
    }
}
