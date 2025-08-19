package com.bytedance.bdp.live.livecontainer.base;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes25.dex */
public class LiveContainerParams {
    public final Map<String, Object> LIZ = new LinkedHashMap();
    public final Map<String, String> LIZIZ = new LinkedHashMap();
    public Context LIZJ;

    public final Map<String, String> getExtraMap() {
        return this.LIZIZ;
    }

    public final Map<String, Object> getMap() {
        return this.LIZ;
    }

    public final void setContext(Context context) {
        this.LIZJ = context;
    }
}
