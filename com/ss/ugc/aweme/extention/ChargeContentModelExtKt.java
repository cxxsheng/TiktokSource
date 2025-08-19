package com.ss.ugc.aweme.extention;

import com.ss.ugc.aweme.creative.ChargeContentModel;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public final class ChargeContentModelExtKt {
    public static final boolean isPaidToWatchEnabled(ChargeContentModel chargeContentModel) {
        if (chargeContentModel == null || chargeContentModel.getProductTitle().length() <= 0) {
            return false;
        }
        return true;
    }

    public static final Map<String, String> getChargeMobParam(ChargeContentModel chargeContentModel) {
        if (chargeContentModel != null && chargeContentModel.getExtra() != null) {
            return chargeContentModel.getExtra();
        }
        HashMap map = new HashMap();
        map.put("is_paidvideo", "0");
        return map;
    }
}
