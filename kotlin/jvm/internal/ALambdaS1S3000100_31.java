package kotlin.jvm.internal;

import X.C1546750qFC;
import X.C1546810qFI;
import X.C1546850qFM;
import com.bytedance.android.anniex.monitor.MonitorManager;
import com.bytedance.android.anniex.monitor.salamander.SLMonitorCompat;
import com.bytedance.ies.bullet.base.core.common.Components;
import com.bytedance.ies.bullet.service.monitor.ContainerStandardMonitorWrapper;
import com.bytedance.salamander.anniex.SLContainerTiming;
import com.lynx.tasm.base.TraceEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* loaded from: classes26.dex */
public class ALambdaS1S3000100_31 extends Lambda implements Function0 {
    public final int $t;
    public long j3;
    public String s0;
    public String s1;
    public String s2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S3000100_31 aLambdaS1S3000100_31) throws JSONException {
        MonitorManager monitorManager = MonitorManager.LIZ;
        String str = aLambdaS1S3000100_31.s1;
        monitorManager.getClass();
        C1546750qFC c1546750qFCLJFF = MonitorManager.LJFF(str);
        if (!c1546750qFCLJFF.LIZJ) {
            String str2 = aLambdaS1S3000100_31.s1;
            long j = aLambdaS1S3000100_31.j3;
            String str3 = aLambdaS1S3000100_31.s0;
            c1546750qFCLJFF.LIZ(Long.valueOf(j), str2, "AnnieXCard");
            Intrinsics.checkNotNullParameter(str3, "<set-?>");
            c1546750qFCLJFF.LJIIJ = str3;
        }
        C1546810qFI c1546810qFILJJL = MonitorManager.LJJL(aLambdaS1S3000100_31.s1, MonitorManager.LIZIZ);
        long j2 = aLambdaS1S3000100_31.j3;
        String str4 = aLambdaS1S3000100_31.s1;
        c1546810qFILJJL.LIZJ(Long.valueOf(j2), "prepare_init_data_start");
        ContainerStandardMonitorWrapper containerStandardMonitorWrapper = ContainerStandardMonitorWrapper.INSTANCE;
        containerStandardMonitorWrapper.collect(str4, "prepare_init_data_start", Long.valueOf(j2));
        TraceEvent.enableTrace();
        MonitorManager.LJIIJ.put(aLambdaS1S3000100_31.s1, new C1546850qFM());
        String str5 = aLambdaS1S3000100_31.s2;
        if (str5 != null) {
            ContainerStandardMonitorWrapper.LIZ(aLambdaS1S3000100_31.s1, "annie_view_type", str5);
        }
        containerStandardMonitorWrapper.collect(aLambdaS1S3000100_31.s1, "container_name", "AnnieX");
        containerStandardMonitorWrapper.collect(aLambdaS1S3000100_31.s1, "biz", aLambdaS1S3000100_31.s0);
        containerStandardMonitorWrapper.collect(aLambdaS1S3000100_31.s1, "core_view_type", "AnnieXCard");
        SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
        String str6 = aLambdaS1S3000100_31.s1;
        ALambdaS82S1000000_31 aLambdaS82S1000000_31 = new ALambdaS82S1000000_31(aLambdaS1S3000100_31.s0, 0);
        sLMonitorCompat.getClass();
        SLMonitorCompat.LIZ(str6, aLambdaS82S1000000_31);
        SLMonitorCompat.LIZLLL(aLambdaS1S3000100_31.s1, SLContainerTiming.PrepareGlobalPropsStart, aLambdaS1S3000100_31.j3);
        if (Intrinsics.areEqual(aLambdaS1S3000100_31.s2, "AnnieXCard")) {
            containerStandardMonitorWrapper.collect(aLambdaS1S3000100_31.s1, "view_type", "card");
            containerStandardMonitorWrapper.collect(aLambdaS1S3000100_31.s1, "client_component", Components.View.getTag());
            SLMonitorCompat.LIZ(aLambdaS1S3000100_31.s1, AFLambdaS389S0000000_31.get$arr$(6));
            SLMonitorCompat.LIZLLL(aLambdaS1S3000100_31.s1, SLContainerTiming.ContainerInitStart, aLambdaS1S3000100_31.j3);
            SLMonitorCompat.LIZLLL(aLambdaS1S3000100_31.s1, SLContainerTiming.ContainerInitEnd, aLambdaS1S3000100_31.j3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S3000100_31 aLambdaS1S3000100_31) throws JSONException {
        MonitorManager monitorManager = MonitorManager.LIZ;
        String str = aLambdaS1S3000100_31.s1;
        monitorManager.getClass();
        C1546750qFC c1546750qFCLJFF = MonitorManager.LJFF(str);
        if (!c1546750qFCLJFF.LIZJ) {
            String str2 = aLambdaS1S3000100_31.s1;
            long j = aLambdaS1S3000100_31.j3;
            String str3 = aLambdaS1S3000100_31.s0;
            c1546750qFCLJFF.LIZ(Long.valueOf(j), str2, "AnnieXCard");
            Intrinsics.checkNotNullParameter(str3, "<set-?>");
            c1546750qFCLJFF.LJIIJ = str3;
        }
        C1546810qFI c1546810qFILJJL = MonitorManager.LJJL(aLambdaS1S3000100_31.s1, MonitorManager.LIZIZ);
        long j2 = aLambdaS1S3000100_31.j3;
        String str4 = aLambdaS1S3000100_31.s1;
        c1546810qFILJJL.LIZJ(Long.valueOf(j2), "prepare_init_data_start");
        ContainerStandardMonitorWrapper containerStandardMonitorWrapper = ContainerStandardMonitorWrapper.INSTANCE;
        containerStandardMonitorWrapper.collect(str4, "prepare_init_data_start", Long.valueOf(j2));
        TraceEvent.enableTrace();
        MonitorManager.LJIIJ.put(aLambdaS1S3000100_31.s1, new C1546850qFM());
        String str5 = aLambdaS1S3000100_31.s2;
        if (str5 != null) {
            ContainerStandardMonitorWrapper.LIZ(aLambdaS1S3000100_31.s1, "annie_view_type", str5);
        }
        containerStandardMonitorWrapper.collect(aLambdaS1S3000100_31.s1, "container_name", "AnnieX");
        containerStandardMonitorWrapper.collect(aLambdaS1S3000100_31.s1, "biz", aLambdaS1S3000100_31.s0);
        containerStandardMonitorWrapper.collect(aLambdaS1S3000100_31.s1, "core_view_type", "AnnieXCard");
        SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
        String str6 = aLambdaS1S3000100_31.s1;
        ALambdaS82S1000000_31 aLambdaS82S1000000_31 = new ALambdaS82S1000000_31(aLambdaS1S3000100_31.s0, 1);
        sLMonitorCompat.getClass();
        SLMonitorCompat.LIZ(str6, aLambdaS82S1000000_31);
        SLMonitorCompat.LIZLLL(aLambdaS1S3000100_31.s1, SLContainerTiming.PrepareGlobalPropsStart, aLambdaS1S3000100_31.j3);
        if (Intrinsics.areEqual(aLambdaS1S3000100_31.s2, "AnnieXCard")) {
            containerStandardMonitorWrapper.collect(aLambdaS1S3000100_31.s1, "view_type", "card");
            containerStandardMonitorWrapper.collect(aLambdaS1S3000100_31.s1, "client_component", Components.View.getTag());
            SLMonitorCompat.LIZ(aLambdaS1S3000100_31.s1, AFLambdaS389S0000000_31.get$arr$(7));
            SLMonitorCompat.LIZLLL(aLambdaS1S3000100_31.s1, SLContainerTiming.ContainerInitStart, aLambdaS1S3000100_31.j3);
            SLMonitorCompat.LIZLLL(aLambdaS1S3000100_31.s1, SLContainerTiming.ContainerInitEnd, aLambdaS1S3000100_31.j3);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S3000100_31(String str, String str2, String str3, long j, int i) {
        super(0);
        this.$t = i;
        this.s1 = str;
        this.s2 = str2;
        this.s0 = str3;
        this.j3 = j;
    }
}
