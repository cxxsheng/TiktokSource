package com.ss.android.ugc.aweme.ad.container.business;

import X.C1550180qKj;
import com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod;
import com.ss.android.ugc.aweme.ad.container.api.business.Business;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class PreRenderRifleBusiness extends Business {
    public static final /* synthetic */ int LIZLLL = 0;
    public int LIZIZ;
    public String LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreRenderRifleBusiness(C1550180qKj rifleBusiness) {
        super(rifleBusiness);
        Intrinsics.checkNotNullParameter(rifleBusiness, "rifleBusiness");
    }

    public final void LIZ(BaseBridgeMethod.IReturn iReturn) throws JSONException {
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("appearanceState", this.LIZIZ);
        jSONObject.put("code", 1);
        jSONObject.put("preloadType", 1);
        jSONObject.put("clickFrom", this.LIZJ);
        iReturn.onRawSuccess(jSONObject);
    }
}
