package com.ss.android.ugc.aweme.flowfeed.utils;

import android.view.View;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class e0 {
    @JvmStatic
    public static final void LIZ(View view, JSONObject jSONObject) {
        if (view == null) {
            return;
        }
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("search_params", jSONObject);
        bcmParams.put("enter_from", "search_ecommerce");
        bcmParams.put("ecom_entrance_form", "feed_tag");
        EcomBcmTracker.setUnitParams(PageFinder.via(view), bcmParams);
    }
}
