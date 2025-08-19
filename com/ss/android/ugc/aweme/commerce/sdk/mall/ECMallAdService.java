package com.ss.android.ugc.aweme.commerce.sdk.mall;

import X.C12YV;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.api.mall.IECMallAdService;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECMallAdService implements IECMallAdService {
    public static volatile ECMallAdService LIZ;

    public static ECMallAdService LIZ() {
        if (LIZ == null) {
            synchronized (ECMallAdService.class) {
                if (LIZ == null) {
                    LIZ = new ECMallAdService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.shopping.api.mall.IECMallAdService
    public final void LJJLIIIIJ(String trackLabel, List<String> list, Long l, String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
        C12YV.LJ(trackLabel, list, l, str, jSONObject);
    }

    @Override // com.bytedance.android.shopping.api.mall.IECMallAdService
    public final void LJJJJZ(String tag, String label, String str, String creativeId, String str2, String str3, String str4, Map map) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(creativeId, "creativeId");
        IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
        if (iEShoppingHostService != null) {
            iEShoppingHostService.postAdEvent(tag, label, str, creativeId, str2, map, str3, str4);
        }
    }
}
