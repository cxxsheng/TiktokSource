package kotlin.jvm.internal;

import X.C1HMZ;
import X.C2347831Goc;
import com.bytedance.android.ec.host.api.core.api.IECMonitorService;
import com.bytedance.classroom.hostapi.dependency.router.ClassroomRouterException;
import com.bytedance.ies.ugc.classroom_host_impl.foundation.router.ClassroomOpenResultCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.alog.middleware.ALogService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes48.dex */
public class ALambdaS60S2100000_51 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS60S2100000_51 aLambdaS60S2100000_51, Object obj) {
        IECMonitorService monitor = (IECMonitorService) obj;
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        C2347831Goc c2347831Goc = (C2347831Goc) aLambdaS60S2100000_51.l2;
        monitor.lynxErrorMonitor(c2347831Goc.LIZIZ, aLambdaS60S2100000_51.s1, c2347831Goc.LIZ, aLambdaS60S2100000_51.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS60S2100000_51 aLambdaS60S2100000_51, Object obj) {
        C1HMZ checkInvokeStatus = (C1HMZ) obj;
        Intrinsics.checkNotNullParameter(checkInvokeStatus, "$this$checkInvokeStatus");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("failed, router url: ");
        sb.append(aLambdaS60S2100000_51.s1);
        sb.append(", error: ");
        sb.append(aLambdaS60S2100000_51.s0);
        sb.append('!');
        ALogService.LIZJ("ClassroomRouterManager", new ClassroomRouterException(StringBuilderCache.release(sb)));
        ((ClassroomOpenResultCallback) aLambdaS60S2100000_51.l2).LIZ.onFailed();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS60S2100000_51(String str, String str2, ClassroomOpenResultCallback classroomOpenResultCallback, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = classroomOpenResultCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS60S2100000_51(C2347831Goc c2347831Goc, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = c2347831Goc;
        this.s1 = str;
        this.s0 = str2;
    }
}
