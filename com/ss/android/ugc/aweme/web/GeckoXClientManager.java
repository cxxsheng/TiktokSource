package com.ss.android.ugc.aweme.web;

import com.bytedance.geckox.GeckoClient;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class GeckoXClientManager {
    public final HashMap<String, GeckoClient> LIZ = new HashMap<>();

    public GeckoXClientManager() {
        new LinkedHashMap();
    }

    public final GeckoClient LIZ(String str) {
        GeckoClient geckoClient;
        if (str != null && str.length() != 0) {
            synchronized (this.LIZ) {
                geckoClient = this.LIZ.get(str);
            }
            return geckoClient;
        }
        return null;
    }

    public final void LIZIZ(String accessKey, GeckoClient geckoClient) {
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        synchronized (this.LIZ) {
            this.LIZ.put(accessKey, geckoClient);
        }
    }
}
