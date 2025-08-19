package com.bytedance.squirtle.security.network.v2.system;

import X.C1242330iKC;
import X.C1242550iKY;
import X.C2044407st;
import X.InterfaceC1242780iKv;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.squirtle.security.logbook.BoolConfigQuery;
import com.bytedance.squirtle.security.logbook.ILogbookService;
import com.bytedance.squirtle.security.network.v2.NetTrafficWorkUnitV2;
import com.bytedance.squirtle.security.network.workflow.InspectorHolder;
import com.bytedance.timon.network.api.v2.service.IWebViewModuleFilterServiceV2;
import com.bytedance.timonbase.v2.kit.Domain;
import com.bytedance.timonbase.v2.kit.HookType;
import com.bytedance.timonbase.v2.kit.ITimonSystem;
import com.bytedance.timonbase.v2.kit.Stage;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes21.dex */
public final class SecNetTrafficDetectSystem implements ITimonSystem {
    public static volatile SecNetTrafficDetectSystem LIZJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(270));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(271));

    public static SecNetTrafficDetectSystem LJFF() {
        if (LIZJ == null) {
            synchronized (SecNetTrafficDetectSystem.class) {
                if (LIZJ == null) {
                    LIZJ = new SecNetTrafficDetectSystem();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final boolean LIZLLL() {
        return true;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final String name() {
        return "sec_net_traffic_detect";
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final HookType LIZ() {
        return HookType.NETWORK;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final void LIZJ() {
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final Domain domain() {
        return Domain.Security;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final Stage stage() {
        return Stage.NETWORK_BL_RESPONSE;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final boolean LJ(C1242550iKY<InterfaceC1242780iKv<?>> c1242550iKY) {
        if (InspectorHolder.LIZJ && !((IWebViewModuleFilterServiceV2) this.LIZIZ.getValue()).LIZ(c1242550iKY.LIZ, "sec_net_traffic_detect")) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final ITimonSystem.ExecuteResult LIZIZ(C1242550iKY<InterfaceC1242780iKv<?>> c1242550iKY) throws JSONException {
        InterfaceC1242780iKv<?> interfaceC1242780iKv = c1242550iKY.LIZ;
        C1242330iKC c1242330iKC = InspectorHolder.LIZ;
        if (c1242330iKC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detector");
        }
        NetTrafficWorkUnitV2 netTrafficWorkUnitV2 = new NetTrafficWorkUnitV2(c1242330iKC, interfaceC1242780iKv, "detection", c1242550iKY);
        Iterator<C1242330iKC> it = c1242330iKC.LIZ.iterator();
        while (it.hasNext() && !netTrafficWorkUnitV2.LIZJ(it.next())) {
        }
        C2044407st c2044407stLIZ = netTrafficWorkUnitV2.LIZ();
        if (!c2044407stLIZ.LIZIZ.isEmpty()) {
            c1242550iKY.LIZJ(1, "sec_net_traffic_detect");
        }
        if (((ILogbookService) this.LIZ.getValue()).LIZLLL(BoolConfigQuery.Tessa)) {
            String schema = interfaceC1242780iKv.getSchema();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(schema);
            sb.append("://");
            sb.append(interfaceC1242780iKv.getHost());
            sb.append(interfaceC1242780iKv.getPath());
            ((ILogbookService) this.LIZ.getValue()).LJ(StringBuilderCache.release(sb));
        }
        return new ITimonSystem.ExecuteResult(0, new ALambdaS835S0100000_4(c2044407stLIZ, 102), 4);
    }
}
