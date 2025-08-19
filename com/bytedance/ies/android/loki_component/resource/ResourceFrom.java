package com.bytedance.ies.android.loki_component.resource;

import X.C1575960r0J;
import com.bytedance.ies.android.loki_api.component.ComponentSource;

/* loaded from: classes26.dex */
public enum ResourceFrom {
    GECKO,
    BUILTIN,
    CDN,
    UNKNOWN;

    public final ComponentSource transform() {
        int i = C1575960r0J.LIZ[ordinal()];
        if (i != 1) {
            if (i != 2) {
                return ComponentSource.Unknown;
            }
            return ComponentSource.CDN;
        }
        return ComponentSource.Gecko;
    }
}
