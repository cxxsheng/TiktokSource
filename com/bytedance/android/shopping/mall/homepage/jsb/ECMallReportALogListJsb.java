package com.bytedance.android.shopping.mall.homepage.jsb;

import X.C0N0C;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostALogService;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECMallReportALogListJsb extends C0N0C {
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(420));

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final String getName() {
        return "ec.mallReportAlogList";
    }

    @Override // X.C0N0C
    public final void LIZLLL(IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, IDLXBridgeMethod.Callback callback) {
        ArrayList arrayList;
        int i;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Object obj = params.get("logList");
        if ((obj instanceof ArrayList) && (arrayList = (ArrayList) obj) != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Map map = (Map) it.next();
                if (map == null) {
                    return;
                }
                Object obj2 = map.get("level");
                String str = (String) map.get("tag");
                String str2 = (String) map.get("message");
                if (Intrinsics.areEqual(obj2, "warn")) {
                    i = 5;
                } else if (Intrinsics.areEqual(obj2, "error")) {
                    i = 6;
                } else {
                    i = 4;
                }
                IHybridHostALogService iHybridHostALogService = (IHybridHostALogService) this.c.getValue();
                if (iHybridHostALogService != null) {
                    iHybridHostALogService.log(i, str, str2);
                }
            }
        }
        callback.invoke(MapsKt__MapsKt.mapOf(TuplesKt.to("code", 1), TuplesKt.to("data", new LinkedHashMap())));
    }
}
