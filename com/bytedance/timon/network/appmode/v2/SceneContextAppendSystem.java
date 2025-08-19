package com.bytedance.timon.network.appmode.v2;

import X.C1242520iKV;
import X.C1242550iKY;
import X.InterfaceC1242780iKv;
import com.bytedance.timon.network.api.v2.service.IWebViewModuleFilterServiceV2;
import com.bytedance.timon.scenecontext.SceneContextServiceImpl;
import com.bytedance.timonbase.v2.kit.Domain;
import com.bytedance.timonbase.v2.kit.HookType;
import com.bytedance.timonbase.v2.kit.ITimonSystem;
import com.bytedance.timonbase.v2.kit.Stage;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS103S1000000_4;

/* loaded from: classes21.dex */
public final class SceneContextAppendSystem implements ITimonSystem {
    public static volatile SceneContextAppendSystem LIZ;

    public static SceneContextAppendSystem LJFF() {
        if (LIZ == null) {
            synchronized (SceneContextAppendSystem.class) {
                if (LIZ == null) {
                    LIZ = new SceneContextAppendSystem();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final void LIZJ() {
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final boolean LIZLLL() {
        return false;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final String name() {
        return "SceneContextAppendSystem";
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
    public final ITimonSystem.ExecuteResult LIZIZ(C1242550iKY<InterfaceC1242780iKv<?>> c1242550iKY) {
        InterfaceC1242780iKv<?> interfaceC1242780iKv = c1242550iKY.LIZ;
        Object objLIZ = c1242550iKY.LIZ("scene_context_page_code");
        if (!(objLIZ instanceof String)) {
            objLIZ = null;
        }
        String str = (String) objLIZ;
        if (str != null && str.length() != 0) {
            interfaceC1242780iKv.LIZIZ().LJI("x-tm-pd", str);
            return new C1242520iKV(new ALambdaS103S1000000_4(str, 1), 2);
        }
        return new ITimonSystem.ExecuteResult(100, (Function0) null, 6);
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final boolean LJ(C1242550iKY<InterfaceC1242780iKv<?>> c1242550iKY) {
        if (SceneContextServiceImpl.LJI().enable()) {
            Lazy lazy = WebViewFilterServiceHolder.LIZ;
            if (!((IWebViewModuleFilterServiceV2) WebViewFilterServiceHolder.LIZ.getValue()).LIZ(c1242550iKY.LIZ, "SceneContextAppendSystem")) {
                return true;
            }
            return false;
        }
        return false;
    }
}
