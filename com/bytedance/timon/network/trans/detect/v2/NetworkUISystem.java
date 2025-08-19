package com.bytedance.timon.network.trans.detect.v2;

import X.C1242550iKY;
import X.C722402l9;
import X.InterfaceC1242780iKv;
import com.bytedance.timon.network.api.v2.service.INetworkCoreService;
import com.bytedance.timon.network.impl.v2.NetworkCoreService;
import com.bytedance.timon.ruler.adapter.impl.IRulerBusinessService;
import com.bytedance.timon.scenecontext.api.SceneInfoNode;
import com.bytedance.timon_monitor_api.pipeline.JSBInfoData;
import com.bytedance.timonbase.v2.kit.Domain;
import com.bytedance.timonbase.v2.kit.HookType;
import com.bytedance.timonbase.v2.kit.ITimonSystem;
import com.bytedance.timonbase.v2.kit.Stage;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Ref;

/* loaded from: classes21.dex */
public final class NetworkUISystem implements ITimonSystem {
    public static volatile NetworkUISystem LIZJ;
    public boolean LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(322));

    public static NetworkUISystem LJFF() {
        if (LIZJ == null) {
            synchronized (NetworkUISystem.class) {
                if (LIZJ == null) {
                    LIZJ = new NetworkUISystem();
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
        return "NetworkUISystem";
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final HookType LIZ() {
        return HookType.NETWORK;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final Domain domain() {
        return Domain.Security;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final Stage stage() {
        return Stage.NETWORK_NK_RESPONSE;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final void LIZJ() {
        JsonObject jsonObjectLIZIZ;
        JsonElement jsonElement;
        INetworkCoreService iNetworkCoreServiceLIZLLL = NetworkCoreService.LIZLLL();
        if (iNetworkCoreServiceLIZLLL != null && (jsonObjectLIZIZ = iNetworkCoreServiceLIZLLL.LIZIZ("timon_network_ui_action")) != null && (jsonElement = jsonObjectLIZIZ.get("enable")) != null && jsonElement.getAsBoolean()) {
            this.LIZ = true;
        }
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final boolean LJ(C1242550iKY<InterfaceC1242780iKv<?>> c1242550iKY) {
        return this.LIZ;
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [T, java.lang.String] */
    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final ITimonSystem.ExecuteResult LIZIZ(C1242550iKY<InterfaceC1242780iKv<?>> c1242550iKY) {
        String path = c1242550iKY.LIZ.getPath();
        String host = c1242550iKY.LIZ.getHost();
        Object objLIZ = c1242550iKY.LIZ("scene_info");
        if (!(objLIZ instanceof SceneInfoNode)) {
            objLIZ = null;
        }
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("host", host);
        boolean z = true;
        pairArr[1] = TuplesKt.to(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path);
        if (objLIZ == null) {
            z = false;
        }
        pairArr[2] = TuplesKt.to("has_scene_info", Boolean.valueOf(z));
        Iterator<C722402l9> it = ((IRulerBusinessService) this.LIZIZ.getValue()).LJIIJ("network_ui", MapsKt__MapsKt.mapOf(pairArr)).LJIIIZ.iterator();
        int asInt = 0;
        int asInt2 = 0;
        while (it.hasNext()) {
            JsonElement jsonElement = it.next().LJ;
            if (!(jsonElement instanceof JsonObject)) {
                jsonElement = null;
            }
            JsonObject jsonObject = (JsonObject) jsonElement;
            if (jsonObject != null) {
                JsonElement jsonElement2 = jsonObject.get("sample_rate");
                if (jsonElement2 != null) {
                    asInt = jsonElement2.getAsInt();
                } else {
                    asInt = 0;
                }
                JsonElement jsonElement3 = jsonObject.get("stack_sample_rate");
                if (jsonElement3 != null) {
                    asInt2 = jsonElement3.getAsInt();
                } else {
                    asInt2 = 0;
                }
            }
        }
        if (asInt > 0) {
            c1242550iKY.LIZJ(asInt, "NetworkUISystem");
            if (asInt2 > 0) {
                c1242550iKY.LIZ("full_stack");
            }
            Object objLIZ2 = c1242550iKY.LIZ("jsb_info");
            if (!(objLIZ2 instanceof JSBInfoData)) {
                objLIZ2 = null;
            }
            JSBInfoData jSBInfoData = (JSBInfoData) objLIZ2;
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = null;
            if (jSBInfoData != null) {
                objectRef.element = jSBInfoData.getApiName();
            }
            return new ITimonSystem.ExecuteResult(0, new Function0<Map<String, String>>() { // from class: com.bytedance.timon.network.trans.detect.v2.NetworkUISystem$execute$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Map<String, String> invoke() {
                    Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("version", "4"));
                    T t2 = objectRef.element;
                    if (t2 != 0) {
                        TuplesKt.to("jsb_name", t2);
                    }
                    return mapMutableMapOf;
                }
            }, 4);
        }
        return new ITimonSystem.ExecuteResult(100, (Function0) null, 6);
    }
}
