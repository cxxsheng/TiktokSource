package com.bytedance.timon.permission_keeper.timon_system;

import X.InterfaceC833580WgD;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import com.bytedance.timonbase.scene.ScenesDetector;
import com.bytedance.timonbase.utils.TMThreadUtils;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;

/* loaded from: classes14.dex */
public final class PermissionVerifySystem implements TimonSystem {
    public static final ConcurrentHashMap<String, Integer> LIZ = new ConcurrentHashMap<>();

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final String name() {
        return "PermissionVerifySystem";
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean postInvoke(TimonEntity timonEntity) {
        return true;
    }

    public static final class Companion {
        public static void LIZ() {
            Lazy lazy = TMThreadUtils.LIZ;
            TMThreadUtils.LIZ(AFLambdaS318S0000000_20.get$arr$(148));
        }
    }

    public PermissionVerifySystem() {
        boolean z = ScenesDetector.LIZ;
        InterfaceC833580WgD interfaceC833580WgD = ScenesDetector.LJI;
        if (interfaceC833580WgD != null) {
            interfaceC833580WgD.LIZ(AFLambdaS378S0000000_20.get$arr$(61));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x0178, code lost:
    
        r8.add(java.lang.Integer.valueOf(((X.C824490WFw) r13).LIZLLL));
        r9 = r9 + 1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    @Override // com.bytedance.timon.pipeline.TimonSystem
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean preInvoke(com.bytedance.timon.pipeline.TimonEntity r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 661
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.permission_keeper.timon_system.PermissionVerifySystem.preInvoke(com.bytedance.timon.pipeline.TimonEntity):boolean");
    }
}
