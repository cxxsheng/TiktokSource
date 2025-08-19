package kotlin.jvm.internal;

import X.C07HM;
import X.InterfaceC969610bEK;
import com.bytedance.kmp.live.room.discovery.DiscoveryContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.update.UpdateLogKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes34.dex */
public class ALambdaS20S0001000_3 extends Lambda implements Function1 {
    public final int $t;
    public int i0;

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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S0001000_3(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS20S0001000_3 aLambdaS20S0001000_3, Object obj) {
        C07HM eventReport = (C07HM) obj;
        Intrinsics.checkNotNullParameter(eventReport, "$this$eventReport");
        eventReport.LIZ.put("share_platform", "pad");
        eventReport.LIZ(Integer.valueOf(aLambdaS20S0001000_3.i0), "device_num");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS20S0001000_3 aLambdaS20S0001000_3, Object obj) {
        C07HM eventReport = (C07HM) obj;
        Intrinsics.checkNotNullParameter(eventReport, "$this$eventReport");
        eventReport.LIZ.put("share_platform", "pc");
        eventReport.LIZ(Integer.valueOf(aLambdaS20S0001000_3.i0), "device_num");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS20S0001000_3 aLambdaS20S0001000_3, Object obj) {
        DiscoveryContext it = (DiscoveryContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((InterfaceC969610bEK) it.d.LIZ(it, DiscoveryContext.e[1])).setValue(Integer.valueOf(aLambdaS20S0001000_3.i0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS20S0001000_3 aLambdaS20S0001000_3, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("event");
        sb.append(aLambdaS20S0001000_3.i0);
        sb.append(" report server failed");
        UpdateLogKt.LJFF(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }
}
