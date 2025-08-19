package com.ss.android.ugc.aweme.trade.goods.biz.common.plugin;

import X.C167H;
import X.C16GN;
import X.C1906430zbK;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class GoodsParamsValidatorPlugin extends AbsDitoLifeCyclePlugin {
    public final Bundle d;
    public Map<String, ? extends Object> e;

    public GoodsParamsValidatorPlugin(Bundle bundle) {
        this.d = bundle;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJII(C1906430zbK lifeData) {
        String string;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        Bundle bundle = this.d;
        if (bundle != null && (string = bundle.getString("router_uri")) != null) {
            Map<String, ? extends Object> mapLIZ = C16GN.LIZ(Uri.parse(string), null);
            this.e = mapLIZ;
            Object obj = ((LinkedHashMap) mapLIZ).get("trace_session_id");
            String str = "";
            if (obj == null) {
                obj = "";
            }
            String string2 = obj.toString();
            if (string2 != null) {
                str = string2;
            }
            C167H.LJ(str);
        }
    }
}
