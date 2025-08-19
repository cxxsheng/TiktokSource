package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component;

import X.C1B8J;
import X.C2271061Do5;
import X.InterfaceC2271051Do4;
import bytekn.foundation.logger.Log;
import com.ss.android.ugc.aweme.spi.IFpsMonitorExtraPropertyInjectService;
import com.xiaomi.mipush.sdk.MiPushClient;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class PerformanceMonitorInjectComponent extends C1B8J {
    public final String b = "C2_PRF_MONITOR";
    public final String c = "c2_rec_exist";
    public final C2271061Do5 d = new InterfaceC2271051Do4() { // from class: X.1Do5
        @Override // X.InterfaceC2271051Do4
        public final Map LIZ(C2271041Do3 chain) {
            Intrinsics.checkNotNullParameter(chain, "chain");
            Map<String, Object> map = chain.LIZJ;
            map.put(this.LIZ.c, 1);
            return chain.LIZ(map);
        }
    };
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(479));

    public final IFpsMonitorExtraPropertyInjectService LJJIIJZLJL() {
        return (IFpsMonitorExtraPropertyInjectService) this.e.getValue();
    }

    @Override // X.C1B8J
    public final void LJIJ() {
        Log.INSTANCE.d(this.b, "inject");
        LJJIIJZLJL().LIZJ(this.d);
        LJJIIJZLJL().LJI(this.d);
        LJJIIJZLJL().LJIIIIZZ(this.d);
    }

    @Override // X.C1B8J
    public final void onDestroy() {
        Log.INSTANCE.d(this.b, MiPushClient.COMMAND_UNREGISTER);
        LJJIIJZLJL().LJII(this.d);
        LJJIIJZLJL().LJFF(this.d);
        LJJIIJZLJL().LIZ(this.d);
    }
}
