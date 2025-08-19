package com.bytedance.bdp.service.plug.map.model;

import com.bytedance.bdp.service.plug.map.model.BdpInfoWindowOptions;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class BdpCustomInfoWindowOptions {
    public final double anchorX;
    public final double anchorY;
    public final BdpInfoWindowOptions.Display display;
    public boolean isDisplaying;

    public BdpCustomInfoWindowOptions(JSONObject jSONObject) {
        double dOptDouble;
        String strOptString;
        BdpInfoWindowOptions.Display display;
        if (jSONObject != null) {
            dOptDouble = jSONObject.optDouble("anchorX", 0.0d);
        } else {
            dOptDouble = 0.0d;
        }
        this.anchorX = dOptDouble;
        this.anchorY = jSONObject != null ? jSONObject.optDouble("anchorY", 0.0d) : 0.0d;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("display");
        } else {
            strOptString = null;
        }
        if (Intrinsics.areEqual(strOptString, "ALWAYS")) {
            display = BdpInfoWindowOptions.Display.ALWAYS;
        } else {
            display = BdpInfoWindowOptions.Display.BYCLICK;
        }
        this.display = display;
    }
}
