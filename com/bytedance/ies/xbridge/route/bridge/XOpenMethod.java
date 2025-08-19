package com.bytedance.ies.xbridge.route.bridge;

import X.C1498540ozR;
import X.InterfaceC1498530ozQ;
import android.content.Context;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostRouterDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.ies.xbridge.model.results.XDefaultResultModel;
import com.bytedance.ies.xbridge.route.base.AbsXOpenMethod;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class XOpenMethod extends AbsXOpenMethod {
    private final IHostRouterDepend getRouterDependInstance() {
        IHostRouterDepend iHostRouterDepend;
        XBaseRuntime xBaseRuntime = (XBaseRuntime) provideContext(XBaseRuntime.class);
        if (xBaseRuntime == null || (iHostRouterDepend = xBaseRuntime.LJI) == null) {
            XBaseRuntime instance = XBaseRuntime.Companion.getINSTANCE();
            if (instance != null) {
                return instance.LJI;
            }
            return null;
        }
        return iHostRouterDepend;
    }

    @Override // com.bytedance.ies.xbridge.route.base.AbsXOpenMethod
    public void handle(C1498540ozR params, InterfaceC1498530ozQ callback, XBridgePlatformType type) {
        Map<String, Object> mapEmptyMap;
        IHostRouterDepend routerDependInstance;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        String str = params.LIZ;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schema");
            str = null;
        }
        boolean z = params.LIZIZ;
        boolean z2 = params.LIZJ;
        Context context = (Context) provideContext(Context.class);
        if (context == null) {
            callback.onFailure();
        }
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("useSysBrowser", Boolean.valueOf(z2));
        XReadableMap xReadableMap = params.LIZLLL;
        if (xReadableMap == null || (mapEmptyMap = xReadableMap.toMap()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        pairArr[1] = TuplesKt.to(MiPushMessage.KEY_EXTRA, mapEmptyMap);
        pairArr[2] = TuplesKt.to("open_schema_with_replace", Boolean.valueOf(z));
        Map<String, ? extends Object> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        IHostRouterDepend routerDependInstance2 = getRouterDependInstance();
        if (routerDependInstance2 != null) {
            routerDependInstance2.openSchema(getContextProviderFactory(), str, mapMapOf, type, context);
        }
        if (z && (routerDependInstance = getRouterDependInstance()) != null) {
            routerDependInstance.closeView(getContextProviderFactory(), type, null, false);
        }
        callback.onSuccess(new XDefaultResultModel(), "");
    }
}
