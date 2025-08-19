package com.ss.android.ugc.aweme.search.common.impl;

import X.C0YNF;
import X.C1211470hWQ;
import android.content.Context;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.search.api.business.commodity.IECSearchBusinessService;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class ECSearchBusinessServiceImpl implements IECSearchBusinessService {
    public static volatile ECSearchBusinessServiceImpl LIZIZ;

    public static ECSearchBusinessServiceImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (ECSearchBusinessServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ECSearchBusinessServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.IECSearchBusinessService
    public final void LIZ(Context context, JSONObject jSONObject) throws JSONException {
        if (context != null) {
            Map mapLIZ = C1211470hWQ.LIZ(new View(context), C0YNF.LIZLLL(context));
            if (mapLIZ != null) {
                for (Map.Entry entry : mapLIZ.entrySet()) {
                    try {
                        jSONObject.putOpt((String) entry.getKey(), entry.getValue());
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.im.ecs105", "pubcd", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e, "search_product_card_bcm");
                    }
                }
            }
        }
    }
}
