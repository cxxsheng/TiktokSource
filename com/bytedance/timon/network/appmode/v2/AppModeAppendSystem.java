package com.bytedance.timon.network.appmode.v2;

import X.C1242520iKV;
import X.C1242550iKY;
import X.C1244600iNr;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class AppModeAppendSystem implements ITimonSystem {
    public static volatile AppModeAppendSystem LIZ;

    public static AppModeAppendSystem LJFF() {
        if (LIZ == null) {
            synchronized (AppModeAppendSystem.class) {
                if (LIZ == null) {
                    LIZ = new AppModeAppendSystem();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final boolean LIZLLL() {
        return false;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final String name() {
        return "AppModeAppendSystem";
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
        return Stage.NETWORK_BL_REQUEST;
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
    public final boolean LJ(C1242550iKY<InterfaceC1242780iKv<?>> c1242550iKY) {
        if (C972820bJV.LIZIZ()) {
            Lazy lazy = WebViewFilterServiceHolder.LIZ;
            if (!((IWebViewModuleFilterServiceV2) WebViewFilterServiceHolder.LIZ.getValue()).LIZ(c1242550iKY.LIZ, "AppModeAppendSystem")) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final ITimonSystem.ExecuteResult LIZIZ(C1242550iKY<InterfaceC1242780iKv<?>> c1242550iKY) {
        InterfaceC1242780iKv<?> interfaceC1242780iKv = c1242550iKY.LIZ;
        String path = interfaceC1242780iKv.getPath();
        String host = interfaceC1242780iKv.getHost();
        if (!C972820bJV.LIZLLL(path, host) && !((Boolean) C972820bJV.LIZJ(path, host).getFirst()).booleanValue()) {
            interfaceC1242780iKv.LIZIZ().LJI("x-tm-md", C1244600iNr.LIZ());
            return new C1242520iKV(AFLambdaS325S0000000_27.get$arr$(297), 2);
        }
        return new ITimonSystem.ExecuteResult(100, (Function0) null, 6);
    }
}
