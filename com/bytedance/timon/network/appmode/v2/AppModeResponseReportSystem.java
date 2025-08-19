package com.bytedance.timon.network.appmode.v2;

import X.C1242520iKV;
import X.C1242550iKY;
import X.C972820bJV;
import X.InterfaceC1242780iKv;
import com.bytedance.timon.network.api.v2.service.IWebViewModuleFilterServiceV2;
import com.bytedance.timon.network.impl.v2.NetworkCoreService;
import com.bytedance.timonbase.v2.kit.Domain;
import com.bytedance.timonbase.v2.kit.HookType;
import com.bytedance.timonbase.v2.kit.ITimonSystem;
import com.bytedance.timonbase.v2.kit.Stage;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS858S0100000_27;

/* loaded from: classes21.dex */
public final class AppModeResponseReportSystem implements ITimonSystem {
    public static volatile AppModeResponseReportSystem LIZ;

    public static AppModeResponseReportSystem LJFF() {
        if (LIZ == null) {
            synchronized (AppModeResponseReportSystem.class) {
                if (LIZ == null) {
                    LIZ = new AppModeResponseReportSystem();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final boolean LIZLLL() {
        return true;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final String name() {
        return "AppModeResponseReportSystem";
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final HookType LIZ() {
        return HookType.NETWORK;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final Domain domain() {
        return Domain.Privacy;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final Stage stage() {
        return Stage.NETWORK_BL_RESPONSE;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final void LIZJ() {
        JsonObject jsonObjectLIZIZ;
        JsonElement jsonElement;
        if (!C972820bJV.LIZIZ && (jsonObjectLIZIZ = NetworkCoreService.LIZLLL().LIZIZ("timon_network_app_mode_mark")) != null && (jsonElement = jsonObjectLIZIZ.get("enable")) != null && jsonElement.getAsBoolean()) {
            C972820bJV.LIZ(jsonObjectLIZIZ);
        }
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final ITimonSystem.ExecuteResult LIZIZ(C1242550iKY<InterfaceC1242780iKv<?>> c1242550iKY) {
        InterfaceC1242780iKv<?> interfaceC1242780iKv = c1242550iKY.LIZ;
        c1242550iKY.LIZJ(1, "AppModeResponseReportSystem");
        return new C1242520iKV(new ALambdaS858S0100000_27((InterfaceC1242780iKv) interfaceC1242780iKv, 97), 2);
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final boolean LJ(C1242550iKY<InterfaceC1242780iKv<?>> c1242550iKY) {
        InterfaceC1242780iKv<?> interfaceC1242780iKv = c1242550iKY.LIZ;
        if (NetworkCoreService.LIZLLL().LIZ() && C972820bJV.LIZIZ() && !C972820bJV.LIZLLL(interfaceC1242780iKv.getPath(), interfaceC1242780iKv.getHost()) && ((Boolean) C972820bJV.LIZJ(interfaceC1242780iKv.getPath(), interfaceC1242780iKv.getHost()).getFirst()).booleanValue()) {
            Lazy lazy = WebViewFilterServiceHolder.LIZ;
            if (!((IWebViewModuleFilterServiceV2) WebViewFilterServiceHolder.LIZ.getValue()).LIZ(c1242550iKY.LIZ, "AppModeResponseReportSystem")) {
                return true;
            }
            return false;
        }
        return false;
    }
}
