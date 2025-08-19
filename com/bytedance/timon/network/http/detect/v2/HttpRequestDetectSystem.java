package com.bytedance.timon.network.http.detect.v2;

import X.C1242550iKY;
import X.C1242630iKg;
import X.C722402l9;
import X.InterfaceC1242780iKv;
import android.text.TextUtils;
import com.bytedance.timon.network.api.v2.service.INetworkCoreService;
import com.bytedance.timon.network.api.v2.service.IWebViewModuleFilterServiceV2;
import com.bytedance.timon.network.impl.v2.NetworkCoreService;
import com.bytedance.timon.ruler.adapter.RulerBusinessServiceImpl;
import com.bytedance.timonbase.v2.kit.Domain;
import com.bytedance.timonbase.v2.kit.HookType;
import com.bytedance.timonbase.v2.kit.ITimonSystem;
import com.bytedance.timonbase.v2.kit.Stage;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class HttpRequestDetectSystem implements ITimonSystem {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(314));
    public static volatile HttpRequestDetectSystem LIZIZ;

    public static HttpRequestDetectSystem LJFF() {
        if (LIZIZ == null) {
            synchronized (HttpRequestDetectSystem.class) {
                if (LIZIZ == null) {
                    LIZIZ = new HttpRequestDetectSystem();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final boolean LIZLLL() {
        return true;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final String name() {
        return "HttpRequestDetectSystem";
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
        INetworkCoreService iNetworkCoreServiceLIZLLL;
        JsonObject jsonObjectLIZIZ;
        JsonElement jsonElement;
        if (!C1242630iKg.LIZIZ && (iNetworkCoreServiceLIZLLL = NetworkCoreService.LIZLLL()) != null && (jsonObjectLIZIZ = iNetworkCoreServiceLIZLLL.LIZIZ("timon_http_detection")) != null && (jsonElement = jsonObjectLIZIZ.get("enable")) != null && jsonElement.getAsBoolean()) {
            C1242630iKg.LIZ(jsonObjectLIZIZ);
        }
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final boolean LJ(C1242550iKY<InterfaceC1242780iKv<?>> c1242550iKY) {
        if (C1242630iKg.LIZIZ() && !((IWebViewModuleFilterServiceV2) LIZ.getValue()).LIZ(c1242550iKY.LIZ, "HttpRequestDetectSystem")) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final ITimonSystem.ExecuteResult LIZIZ(C1242550iKY<InterfaceC1242780iKv<?>> c1242550iKY) {
        String asString;
        JsonElement jsonElement;
        InterfaceC1242780iKv<?> interfaceC1242780iKv = c1242550iKY.LIZ;
        if (TextUtils.equals("https", interfaceC1242780iKv.getSchema())) {
            return new ITimonSystem.ExecuteResult(100, (Function0) null, 6);
        }
        Iterator<C722402l9> it = RulerBusinessServiceImpl.LIZ().LJIIJ("http_detection_rules", MapsKt__MapsKt.mapOf(TuplesKt.to(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, interfaceC1242780iKv.getPath()), TuplesKt.to("host", interfaceC1242780iKv.getHost()))).LJIIIZ.iterator();
        boolean z = false;
        while (it.hasNext()) {
            JsonElement jsonElement2 = it.next().LJ;
            if (!(jsonElement2 instanceof JsonObject)) {
                jsonElement2 = null;
            }
            JsonObject jsonObject = (JsonObject) jsonElement2;
            if (jsonObject != null && (jsonElement = jsonObject.get("action")) != null) {
                asString = jsonElement.getAsString();
            } else {
                asString = null;
            }
            if (Intrinsics.areEqual("filter", asString)) {
                z = true;
            }
        }
        if (z) {
            return new ITimonSystem.ExecuteResult(100, (Function0) null, 6);
        }
        c1242550iKY.LIZJ(1, "HttpRequestDetectSystem");
        return new ITimonSystem.ExecuteResult(0, new ALambdaS858S0100000_27((InterfaceC1242780iKv) interfaceC1242780iKv, 111), 4);
    }
}
