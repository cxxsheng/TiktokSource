package com.ss.android.ugc.aweme.metrics;

import X.AbstractC20793016Ib;
import X.InterfaceC1992507kW;
import java.io.Serializable;
import java.util.HashMap;

/* loaded from: classes15.dex */
public abstract class ExtraMetricsParam implements Serializable {
    public final HashMap<String, String> params = new HashMap<>();

    public abstract HashMap<String, String> buildParams();

    public void installToMetrics(AbstractC20793016Ib abstractC20793016Ib) {
        HashMap<String, String> mapBuildParams = buildParams();
        if (abstractC20793016Ib != null) {
            abstractC20793016Ib.appendExtraParams(mapBuildParams);
        }
    }

    public final void appendParam(String str, String str2, InterfaceC1992507kW interfaceC1992507kW) {
        this.params.put(str, interfaceC1992507kW.LIZ(str2));
    }
}
