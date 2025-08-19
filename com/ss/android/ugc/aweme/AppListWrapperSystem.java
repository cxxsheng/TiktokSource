package com.ss.android.ugc.aweme;

import X.C833860Wgf;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import java.util.ArrayList;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class AppListWrapperSystem implements TimonSystem {
    public static final AppListWrapperSystem LIZ = new AppListWrapperSystem();
    public static volatile List<? extends TimonSystem> LIZIZ = CollectionsKt__CollectionsKt.emptyList();

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final String name() {
        return "AppListWrapperSystem";
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean postInvoke(TimonEntity timonEntity) {
        return true;
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean preInvoke(TimonEntity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        while (true) {
            boolean z = true;
            for (TimonSystem timonSystem : LIZIZ) {
                if (!z || !timonSystem.preInvoke(entity)) {
                    z = false;
                }
            }
            return z;
        }
    }

    public final void LIZ(C833860Wgf setting) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        ArrayList arrayList = new ArrayList();
        if (setting.LIZIZ() == 1 || setting.LIZIZ() == 2) {
            arrayList.add(new TimonSystem() { // from class: X.0Wge
                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final String name() {
                    return "UniTokenSystem";
                }

                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final boolean postInvoke(TimonEntity timonEntity) {
                    return true;
                }

                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final boolean preInvoke(TimonEntity timonEntity) {
                    CertContext certContext;
                    Cert cert;
                    String strCertToken;
                    C0ITF c0itfLIZLLL = timonEntity.LIZLLL(C1246130iQK.class);
                    if (c0itfLIZLLL != null) {
                        C1237550iCU c1237550iCULIZ = C1237540iCT.LIZ(Integer.valueOf(((C1246130iQK) c0itfLIZLLL).LIZ()));
                        if (c1237550iCULIZ != null && (certContext = c1237550iCULIZ.LIZIZ) != null && (cert = certContext.getCert()) != null && (strCertToken = cert.certToken()) != null) {
                            timonEntity.LIZ(C833270Wfi.class, new C833270Wfi(strCertToken));
                            return true;
                        }
                        return true;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.pipeline.ApiCallInfo");
                }
            });
            final AFLambdaS318S0000000_20 aFLambdaS318S0000000_20 = AFLambdaS318S0000000_20.get$arr$(165);
            final ALambdaS851S0100000_20 aLambdaS851S0100000_20 = new ALambdaS851S0100000_20(setting, 253);
            final List<String> listLIZLLL = setting.LIZLLL();
            if (listLIZLLL == null) {
                listLIZLLL = CollectionsKt__CollectionsKt.emptyList();
            }
            final List<String> listLJIIIIZZ = setting.LJIIIIZZ();
            if (listLJIIIIZZ == null) {
                listLJIIIIZZ = CollectionsKt__CollectionsKt.emptyList();
            }
            final List<String> listLIZJ = setting.LIZJ();
            if (listLIZJ == null) {
                listLIZJ = CollectionsKt__CollectionsKt.emptyList();
            }
            arrayList.add(new TimonSystem(listLIZLLL, listLJIIIIZZ, listLIZJ, aFLambdaS318S0000000_20, aLambdaS851S0100000_20) { // from class: X.0Wfo
                public static final int[] LJFF = {101308, 101309};
                public static final int[] LJI = {101304, 101305};
                public static final List<String> LJII = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"pm list package", "pm list packages"});
                public final List<String> LIZ;
                public final List<String> LIZIZ;
                public final List<String> LIZJ;
                public final Function0<Boolean> LIZLLL;
                public final Function0<Boolean> LJ;

                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final String name() {
                    return "AppListFuseSystem";
                }

                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final boolean postInvoke(TimonEntity timonEntity) {
                    return true;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:157:0x0317  */
                /* JADX WARN: Removed duplicated region for block: B:49:0x00d5  */
                /* JADX WARN: Type inference failed for: r13v3 */
                /* JADX WARN: Type inference failed for: r13v6 */
                @Override // com.bytedance.timon.pipeline.TimonSystem
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean preInvoke(com.bytedance.timon.pipeline.TimonEntity r25) throws java.io.IOException {
                    /*
                        Method dump skipped, instructions count: 890
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C833330Wfo.preInvoke(com.bytedance.timon.pipeline.TimonEntity):boolean");
                }

                {
                    this.LIZ = listLIZLLL;
                    this.LIZIZ = listLJIIIIZZ;
                    this.LIZJ = listLIZJ;
                    this.LIZLLL = aFLambdaS318S0000000_20;
                    this.LJ = aLambdaS851S0100000_20;
                }
            });
        }
        LIZIZ = arrayList;
    }
}
