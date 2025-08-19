package com.bytedance.squirtle.security.network.v2.system;

import X.C1241990iJe;
import X.C1242330iKC;
import X.C1242550iKY;
import X.C2044407st;
import X.InterfaceC1242780iKv;
import X.InterfaceC1242790iKw;
import com.bytedance.squirtle.security.logbook.ILogbookService;
import com.bytedance.squirtle.security.logbook.StringConfigQuery;
import com.bytedance.squirtle.security.network.v2.NetTrafficWorkUnitV2;
import com.bytedance.squirtle.security.network.workflow.InspectorHolder;
import com.bytedance.timon.network.api.v2.service.IWebViewModuleFilterServiceV2;
import com.bytedance.timonbase.v2.kit.Domain;
import com.bytedance.timonbase.v2.kit.HookType;
import com.bytedance.timonbase.v2.kit.ITimonSystem;
import com.bytedance.timonbase.v2.kit.Stage;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes21.dex */
public final class SecNetTrafficProtectSystem implements ITimonSystem {
    public static volatile SecNetTrafficProtectSystem LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(272));

    public static SecNetTrafficProtectSystem LJFF() {
        if (LIZIZ == null) {
            synchronized (SecNetTrafficProtectSystem.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SecNetTrafficProtectSystem();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final boolean LIZLLL() {
        return false;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final String name() {
        return "sec_net_traffic_protect";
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
        return Stage.NETWORK_BL_REQUEST;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final boolean LJ(C1242550iKY<InterfaceC1242780iKv<?>> c1242550iKY) {
        if (InspectorHolder.LIZLLL && !((IWebViewModuleFilterServiceV2) this.LIZ.getValue()).LIZ(c1242550iKY.LIZ, "sec_net_traffic_protect")) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final ITimonSystem.ExecuteResult LIZIZ(C1242550iKY<InterfaceC1242780iKv<?>> c1242550iKY) throws JSONException {
        String strLIZIZ;
        InterfaceC1242780iKv<?> interfaceC1242780iKv = c1242550iKY.LIZ;
        C1242330iKC c1242330iKC = InspectorHolder.LIZIZ;
        if (c1242330iKC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("protector");
        }
        NetTrafficWorkUnitV2 netTrafficWorkUnitV2 = new NetTrafficWorkUnitV2(c1242330iKC, interfaceC1242780iKv, "protection", c1242550iKY);
        Iterator<C1242330iKC> it = c1242330iKC.LIZ.iterator();
        while (it.hasNext() && !netTrafficWorkUnitV2.LIZJ(it.next())) {
        }
        C2044407st c2044407stLIZ = netTrafficWorkUnitV2.LIZ();
        Map<String, String> map = c2044407stLIZ.LIZ;
        if (map.containsKey("drop")) {
            interfaceC1242780iKv.LIZIZ().LIZ();
        } else {
            if (map.containsKey("no_cookie")) {
                interfaceC1242780iKv.LIZIZ().LIZLLL();
            }
            if (map.containsKey("dye")) {
                InterfaceC1242790iKw interfaceC1242790iKwLIZIZ = interfaceC1242780iKv.LIZIZ();
                Lazy lazy = NetTrafficWorkUnitV2.LJJ;
                ILogbookService iLogbookServiceLIZ = C1241990iJe.LIZ();
                if (iLogbookServiceLIZ == null || (strLIZIZ = iLogbookServiceLIZ.LIZIZ(StringConfigQuery.PNSReferKey)) == null) {
                    strLIZIZ = "x-pns-refer";
                }
                String str = map.get("dye");
                if (str == null) {
                    Intrinsics.throwNpe();
                }
                interfaceC1242790iKwLIZIZ.LJI(strLIZIZ, str);
            }
        }
        if (!c2044407stLIZ.LIZIZ.isEmpty()) {
            c1242550iKY.LIZJ(1, "sec_net_traffic_protect");
        }
        return new ITimonSystem.ExecuteResult(0, new ALambdaS835S0100000_4(c2044407stLIZ, 103), 4);
    }
}
