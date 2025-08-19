package com.ss.android.ugc.aweme.search.cachalot;

import X.C0ZER;
import X.C1185030gpm;
import Y.ACallableS116S0200000_21;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import com.ss.ugc.android.cachalot.core.monitor.ICachalotDowngrade;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class CachalotDowngradeImpl implements ICachalotDowngrade {
    public static volatile CachalotDowngradeImpl LIZJ;
    public final String LIZ = "unknown";
    public final int LIZIZ = -1;

    public static CachalotDowngradeImpl LIZLLL() {
        if (LIZJ == null) {
            synchronized (CachalotDowngradeImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new CachalotDowngradeImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.ugc.android.cachalot.core.monitor.ICachalotDowngrade
    public final int LIZJ() {
        return ((Number) CachalotDowngradeSetting.LIZ.getValue()).intValue();
    }

    @Override // com.ss.ugc.android.cachalot.core.monitor.ICachalotDowngrade
    public final void LIZIZ(C0ZER cardInfo) {
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
        SearchDynamicTools.LIZIZ(new ACallableS116S0200000_21(this, cardInfo, 13));
    }

    @Override // com.ss.ugc.android.cachalot.core.monitor.ICachalotDowngrade
    public final void LIZ(C0ZER cardInfo, int i, int i2, Throwable exception) {
        int iIntValue;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        Intrinsics.checkNotNullParameter(exception, "exception");
        Integer num = cardInfo.LIZ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        String str = cardInfo.LIZIZ;
        if (str == null) {
            str = this.LIZ;
        }
        String str2 = cardInfo.LIZJ;
        if (str2 == null) {
            str2 = this.LIZ;
        }
        String str3 = cardInfo.LIZLLL;
        if (str3 == null) {
            str3 = this.LIZ;
        }
        String str4 = cardInfo.LJ;
        if (str4 == null) {
            str4 = this.LIZ;
        }
        String str5 = cardInfo.LJFF;
        if (str5 == null) {
            str5 = this.LIZ;
        }
        Integer num2 = cardInfo.LJI;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = this.LIZIZ;
        }
        String message = exception.getMessage();
        if (message == null) {
            message = this.LIZ;
        }
        LJ(1, i2, i, iIntValue, iIntValue2, str, str2, str3, str4, str5, message);
    }

    public static void LJ(int i, int i2, int i3, int i4, int i5, String str, String str2, String str3, String str4, String str5, String str6) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("downgraded", i);
        jSONObject.put("downgrade_type", i2);
        jSONObject.put("error_code", i3);
        jSONObject.put("card_data_type", i4);
        jSONObject.put("card_render_type", str);
        jSONObject.put("card_data_id", str2);
        jSONObject.put("card_render_id", str3);
        jSONObject.put("business_id", str4);
        jSONObject.put("container_id", str5);
        jSONObject.put("card_position", i5);
        jSONObject.put("error_info", str6);
        C1185030gpm.LIZJ("cachalot_card_error_monitor", jSONObject, null, null);
    }
}
