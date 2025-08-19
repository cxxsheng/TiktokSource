package com.ss.android.ugc.aweme.commercialize.feed.mannor;

import X.C1505450pAa;
import X.C190A;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.mannor.IMannorAdService;
import com.ss.android.ugc.aweme.crossplatform.SkinHelper;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class IMannorAdServiceImpl implements IMannorAdService {
    public static volatile IMannorAdServiceImpl LIZ;

    public static IMannorAdServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (IMannorAdServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new IMannorAdServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.mannor.IMannorAdService
    public final void LIZIZ() {
        C190A.LIZ();
    }

    public static IMannorAdService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMannorAdService.class, false);
        if (serviceFromMap != null) {
            return (IMannorAdService) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.mannor.IMannorAdService
    public final JSONObject LIZ(JSONObject params) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : ((HashMap) C1505450pAa.LIZ(params.optString("permissionGroup"))).entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
        jSONObject.put("app_skin", SkinHelper.getSkinType());
        jSONObject.put("appTheme", TiktokSkinHelper.currentSkinName());
        jSONObject.put("code", 1);
        return jSONObject;
    }
}
