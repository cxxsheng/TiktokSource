package kotlin.jvm.internal;

import X.C470640IQx;
import com.bytedance.squirtle.security.network.v2.NetTrafficWorkUnitV2;
import com.bytedance.squirtle.security.network.workflow.NetTrafficWorkUnit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes21.dex */
public class ALambdaS109S1200000_27 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0054 A[PHI: r2
      0x0054: PHI (r2v3 java.lang.String) = (r2v2 java.lang.String), (r2v5 java.lang.String) binds: [B:7:0x0038, B:12:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS109S1200000_27 r5, java.lang.Object r6) {
        /*
            X.0265 r6 = (X.AnonymousClass0265) r6
            kotlin.Lazy r0 = com.bytedance.squirtle.security.network.v2.NetTrafficWorkUnitV2.LJJ
            com.bytedance.squirtle.security.logbook.ILogbookService r2 = X.C1241990iJe.LIZ()
            r4 = 0
            if (r2 == 0) goto L4f
            java.lang.Object r0 = r5.l2
            com.bytedance.squirtle.security.network.v2.NetTrafficWorkUnitV2 r0 = (com.bytedance.squirtle.security.network.v2.NetTrafficWorkUnitV2) r0
            long r0 = r0.LJI
            java.util.Map r2 = r2.LJIIJ(r6, r0)
            if (r2 == 0) goto L4f
            java.lang.Object r0 = r5.l2
            com.bytedance.squirtle.security.network.v2.NetTrafficWorkUnitV2 r0 = (com.bytedance.squirtle.security.network.v2.NetTrafficWorkUnitV2) r0
            java.util.Map r3 = r0.LIZLLL()
            java.lang.Object r0 = r5.l2
            com.bytedance.squirtle.security.network.v2.NetTrafficWorkUnitV2 r0 = (com.bytedance.squirtle.security.network.v2.NetTrafficWorkUnitV2) r0
            X.0iKv<?> r0 = r0.LJIJJ
            java.lang.String r0 = r0.getUrl()
            java.lang.String r1 = X.C026V.LIZJ(r0)
            java.lang.String r0 = "normalized_url"
            r3.put(r0, r1)
            r3.putAll(r2)
            java.lang.String r1 = r5.s0
            r2 = 0
            if (r1 == 0) goto L54
            com.bytedance.squirtle.security.dep.SecRulerAdapter r0 = com.bytedance.squirtle.security.dep.SecRulerAdapter.LIZJ
            java.lang.Object r1 = r0.LIZJ(r1, r3)
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L45
            r2 = r1
        L45:
            java.lang.String r2 = (java.lang.String) r2
            com.bytedance.squirtle.security.network.workflow.CacheCenter r0 = com.bytedance.squirtle.security.network.workflow.CacheCenter.LIZLLL
            boolean r0 = r0.LIZIZ(r2)
            if (r0 == 0) goto L54
        L4f:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            return r0
        L54:
            java.lang.Object r1 = r5.l2
            com.bytedance.squirtle.security.network.v2.NetTrafficWorkUnitV2 r1 = (com.bytedance.squirtle.security.network.v2.NetTrafficWorkUnitV2) r1
            java.lang.Object r0 = r5.l1
            X.0IQx r0 = (X.C470640IQx) r0
            r1.getClass()
            boolean r4 = com.bytedance.squirtle.security.network.v2.NetTrafficWorkUnitV2.LJFF(r0, r3)
            if (r4 == 0) goto L4f
            com.bytedance.squirtle.security.network.workflow.CacheCenter r0 = com.bytedance.squirtle.security.network.workflow.CacheCenter.LIZLLL
            r0.LIZ(r2)
            goto L4f
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS109S1200000_27.invoke$0(kotlin.jvm.internal.ALambdaS109S1200000_27, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005a A[PHI: r2
      0x005a: PHI (r2v3 java.lang.String) = (r2v2 java.lang.String), (r2v5 java.lang.String) binds: [B:7:0x003e, B:12:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS109S1200000_27 r5, java.lang.Object r6) {
        /*
            X.0265 r6 = (X.AnonymousClass0265) r6
            java.lang.Object r0 = r5.l2
            com.bytedance.squirtle.security.network.workflow.NetTrafficWorkUnit r0 = (com.bytedance.squirtle.security.network.workflow.NetTrafficWorkUnit) r0
            com.bytedance.squirtle.security.logbook.ILogbookService r2 = r0.LIZJ()
            r4 = 0
            if (r2 == 0) goto L55
            java.lang.Object r0 = r5.l2
            com.bytedance.squirtle.security.network.workflow.NetTrafficWorkUnit r0 = (com.bytedance.squirtle.security.network.workflow.NetTrafficWorkUnit) r0
            long r0 = r0.LJI
            java.util.Map r2 = r2.LJIIJ(r6, r0)
            if (r2 == 0) goto L55
            java.lang.Object r0 = r5.l2
            com.bytedance.squirtle.security.network.workflow.NetTrafficWorkUnit r0 = (com.bytedance.squirtle.security.network.workflow.NetTrafficWorkUnit) r0
            java.util.Map r3 = r0.LJ()
            java.lang.Object r0 = r5.l2
            com.bytedance.squirtle.security.network.workflow.NetTrafficWorkUnit r0 = (com.bytedance.squirtle.security.network.workflow.NetTrafficWorkUnit) r0
            com.bytedance.squirtle.security.network.workflow.data.NetTrafficEvent r0 = r0.LJIJJ
            kotlin.Lazy r0 = r0.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = X.C026V.LIZJ(r0)
            java.lang.String r0 = "normalized_url"
            r3.put(r0, r1)
            r3.putAll(r2)
            java.lang.String r1 = r5.s0
            r2 = 0
            if (r1 == 0) goto L5a
            com.bytedance.squirtle.security.dep.SecRulerAdapter r0 = com.bytedance.squirtle.security.dep.SecRulerAdapter.LIZJ
            java.lang.Object r1 = r0.LIZJ(r1, r3)
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L4b
            r2 = r1
        L4b:
            java.lang.String r2 = (java.lang.String) r2
            com.bytedance.squirtle.security.network.workflow.CacheCenter r0 = com.bytedance.squirtle.security.network.workflow.CacheCenter.LIZLLL
            boolean r0 = r0.LIZIZ(r2)
            if (r0 == 0) goto L5a
        L55:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            return r0
        L5a:
            java.lang.Object r1 = r5.l2
            com.bytedance.squirtle.security.network.workflow.NetTrafficWorkUnit r1 = (com.bytedance.squirtle.security.network.workflow.NetTrafficWorkUnit) r1
            java.lang.Object r0 = r5.l1
            X.0IQx r0 = (X.C470640IQx) r0
            r1.getClass()
            boolean r4 = com.bytedance.squirtle.security.network.workflow.NetTrafficWorkUnit.LJI(r0, r3)
            if (r4 == 0) goto L55
            com.bytedance.squirtle.security.network.workflow.CacheCenter r0 = com.bytedance.squirtle.security.network.workflow.CacheCenter.LIZLLL
            r0.LIZ(r2)
            goto L55
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS109S1200000_27.invoke$1(kotlin.jvm.internal.ALambdaS109S1200000_27, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS109S1200000_27(NetTrafficWorkUnitV2 netTrafficWorkUnitV2, String str, C470640IQx c470640IQx, int i) {
        super(1);
        this.$t = i;
        this.l2 = netTrafficWorkUnitV2;
        this.s0 = str;
        this.l1 = c470640IQx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS109S1200000_27(NetTrafficWorkUnit netTrafficWorkUnit, String str, C470640IQx c470640IQx, int i) {
        super(1);
        this.$t = i;
        this.l2 = netTrafficWorkUnit;
        this.s0 = str;
        this.l1 = c470640IQx;
    }
}
