package com.ss.android.ugc.aweme.services.effect;

import X.C0RF0;
import X.C1345690l0u;
import X.C2268221DjV;
import X.C696850REy;
import android.app.Application;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class PoiEffectCheckHelper {
    public final String CITY_CODE_LAST_SP_KEY;
    public final C696850REy guideSP;

    public final C696850REy getGuideSP() {
        return this.guideSP;
    }

    public PoiEffectCheckHelper() {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        C2268221DjV.LIZ().getSpService().getClass();
        this.guideSP = C0RF0.LIZ(applicationLIZIZ, "guide");
        this.CITY_CODE_LAST_SP_KEY = "poi_effect_last_city_code";
    }

    public final Map<String, String> getPoiLastMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C696850REy c696850REy = this.guideSP;
        String string = c696850REy.LIZ.getString(this.CITY_CODE_LAST_SP_KEY, "");
        Intrinsics.checkNotNullExpressionValue(string, "get(...)");
        linkedHashMap.put("cy_code_last", string);
        return linkedHashMap;
    }

    public final void setPoiLastSP() {
        String str = C1345690l0u.LIZ;
        if (str != null) {
            C696850REy c696850REy = this.guideSP;
            String str2 = this.CITY_CODE_LAST_SP_KEY;
            if (c696850REy.LIZIZ == null) {
                c696850REy.LIZIZ = c696850REy.LIZ.edit();
            }
            c696850REy.LIZIZ.putString(str2, str).apply();
        }
    }
}
