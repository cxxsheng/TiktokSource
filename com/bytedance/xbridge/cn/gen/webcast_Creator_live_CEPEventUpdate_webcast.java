package com.bytedance.xbridge.cn.gen;

import X.AbstractC1429360nBr;
import X.C0Q03;
import X.C646220PGf;
import android.text.TextUtils;
import com.bytedance.android.annie.xbridge.mix.JSB2ConvertUtilsKt;
import com.bytedance.android.live.browser.UtilsKt;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyService;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class webcast_Creator_live_CEPEventUpdate_webcast {
    public static AbstractC1429360nBr create(ContextProviderFactory contextProviderFactory) {
        return JSB2ConvertUtilsKt.getStatefulMethodV2(new C0Q03<C646220PGf, Object>() { // from class: X.0PGe
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
            public final void invoke(Object obj, CallContext context) {
                String string;
                Map mapEmptyMap;
                C646220PGf params = (C646220PGf) obj;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(context, "context");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LiveCEPEventUpdateMethod params ");
                JsonObject jsonObjectLIZIZ = params.LIZIZ();
                if (jsonObjectLIZIZ == null || (string = jsonObjectLIZIZ.toString()) == null) {
                    string = "";
                }
                sb.append(string);
                ALogger.i("HOT_PACKAGE_TERM", StringBuilderCache.release(sb));
                String strLIZ = params.LIZ();
                JsonObject jsonObjectLIZIZ2 = params.LIZIZ();
                if (jsonObjectLIZIZ2 != null) {
                    mapEmptyMap = UtilsKt.LIZLLL(jsonObjectLIZIZ2);
                } else {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (!TextUtils.isEmpty(strLIZ) && mapEmptyMap != null && mapEmptyMap.size() > 0) {
                    if (strLIZ != null) {
                        for (Map.Entry entry : mapEmptyMap.entrySet()) {
                            if (!TextUtils.isEmpty((CharSequence) entry.getKey()) && entry.getValue() != null) {
                                linkedHashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
                            }
                        }
                    } else {
                        return;
                    }
                } else if (strLIZ == null) {
                    return;
                }
                IDynamicStrategyService iDynamicStrategyService = (IDynamicStrategyService) ServiceManager.getService(IDynamicStrategyService.class);
                if (iDynamicStrategyService != null) {
                    iDynamicStrategyService.sendNfaEvent(strLIZ, linkedHashMap);
                }
            }
        }, "live.CEPEventUpdate", contextProviderFactory);
    }
}
