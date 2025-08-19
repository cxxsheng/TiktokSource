package kotlin.jvm.internal;

import X.C1546850qFM;
import X.C790190UsQ;
import com.bytedance.android.anniex.monitor.MonitorManager;
import com.bytedance.android.anniex.monitor.salamander.SLMonitorCompat;
import com.bytedance.ies.bullet.base.core.common.Components;
import com.bytedance.ies.bullet.core.common.Scenes;
import com.bytedance.ies.bullet.service.monitor.ContainerStandardMonitorWrapper;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes26.dex */
public class ALambdaS46S2000000_31 extends Lambda implements Function0 {
    public final int $t;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS46S2000000_31 aLambdaS46S2000000_31) {
        C1546850qFM c1546850qFM = (C1546850qFM) ((LinkedHashMap) MonitorManager.LJIIJ).get(aLambdaS46S2000000_31.s1);
        if (c1546850qFM != null) {
            c1546850qFM.LJ = "data_update";
        }
        MonitorManager.LJJJJZI(MonitorManager.LIZ, aLambdaS46S2000000_31.s1, null, 4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS46S2000000_31 aLambdaS46S2000000_31) {
        ContainerStandardMonitorWrapper containerStandardMonitorWrapper = ContainerStandardMonitorWrapper.INSTANCE;
        String str = aLambdaS46S2000000_31.s0;
        String str2 = aLambdaS46S2000000_31.s1;
        containerStandardMonitorWrapper.getClass();
        ContainerStandardMonitorWrapper.LIZ(str, "annie_view_type", str2);
        String str3 = aLambdaS46S2000000_31.s1;
        if (Intrinsics.areEqual(str3, Scenes.AnnieXPage.getTag())) {
            containerStandardMonitorWrapper.collect(aLambdaS46S2000000_31.s0, "view_type", "page");
            String str4 = aLambdaS46S2000000_31.s0;
            Components components = Components.Activity;
            containerStandardMonitorWrapper.collect(str4, "client_component", components.getTag());
            C790190UsQ.LIZ().LJII(aLambdaS46S2000000_31.s0, components.getTag());
            SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
            String str5 = aLambdaS46S2000000_31.s0;
            AFLambdaS389S0000000_31 aFLambdaS389S0000000_31 = AFLambdaS389S0000000_31.get$arr$(4);
            sLMonitorCompat.getClass();
            SLMonitorCompat.LIZ(str5, aFLambdaS389S0000000_31);
        } else if (Intrinsics.areEqual(str3, Scenes.LitePage.getTag())) {
            containerStandardMonitorWrapper.collect(aLambdaS46S2000000_31.s0, "view_type", "page");
            String str6 = aLambdaS46S2000000_31.s0;
            Components components2 = Components.DialogFragment;
            containerStandardMonitorWrapper.collect(str6, "client_component", components2.getTag());
            C790190UsQ.LIZ().LJII(aLambdaS46S2000000_31.s0, components2.getTag());
            SLMonitorCompat sLMonitorCompat2 = SLMonitorCompat.LIZ;
            String str7 = aLambdaS46S2000000_31.s0;
            AFLambdaS389S0000000_31 aFLambdaS389S0000000_312 = AFLambdaS389S0000000_31.get$arr$(5);
            sLMonitorCompat2.getClass();
            SLMonitorCompat.LIZ(str7, aFLambdaS389S0000000_312);
        }
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS46S2000000_31(java.lang.String r3, java.lang.String r4, int r5) {
        /*
            r2 = this;
            r2.$t = r5
            if (r5 == 0) goto Le
            r1 = r2
            r1.s1 = r3
            r1.s0 = r4
            r0 = 0
        La:
            r1.<init>(r0)
            return
        Le:
            r1 = r2
            r1.s0 = r3
            r1.s1 = r4
            r0 = 0
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS46S2000000_31.<init>(java.lang.String, java.lang.String, int):void");
    }
}
