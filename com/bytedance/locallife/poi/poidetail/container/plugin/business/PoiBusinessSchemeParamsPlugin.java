package com.bytedance.locallife.poi.poidetail.container.plugin.business;

import X.C1906380zbF;
import android.net.Uri;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class PoiBusinessSchemeParamsPlugin extends PoiDetailBizContainerPlugin {
    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        String str;
        Uri uri;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        LJI().B.clear();
        Object obj = LJI().A.get("schema_url");
        if ((obj instanceof String) && (str = (String) obj) != null && (uri = Uri.parse(str)) != null) {
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "uri.queryParameterNames");
            for (String key : queryParameterNames) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                String strSafeGetQueryParameter = ExtKt.safeGetQueryParameter(uri, key);
                if (strSafeGetQueryParameter != null) {
                    LJI().B.put(key, strSafeGetQueryParameter);
                }
            }
        }
    }
}
