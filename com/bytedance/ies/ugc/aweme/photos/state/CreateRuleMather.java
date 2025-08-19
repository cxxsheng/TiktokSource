package com.bytedance.ies.ugc.aweme.photos.state;

import X.C0WNY;
import X.C826370WNc;
import X.C826380WNd;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS69S2100000_20;

/* loaded from: classes14.dex */
public final class CreateRuleMather extends C0WNY<Map<String, ? extends Object>> {
    public final HashMap<String, HashMap<String, Object>> LIZIZ;

    public CreateRuleMather() {
        HashMap<String, HashMap<String, Object>> map = new HashMap<>();
        Map<String, Map<String, Object>> mapLIZIZ = C826380WNd.LIZIZ.LIZIZ();
        if (mapLIZIZ != null) {
            for (Map.Entry<String, Map<String, Object>> entry : mapLIZIZ.entrySet()) {
                map.put(entry.getKey(), new HashMap<>(entry.getValue()));
            }
        }
        this.LIZIZ = map;
    }

    public final Map<String, Object> LIZIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C826370WNc.LIZ(str));
        sb.append(':');
        sb.append(C826370WNc.LIZ(str2));
        return LIZ(StringBuilderCache.release(sb), new ALambdaS69S2100000_20(this, str, str2, 1));
    }
}
