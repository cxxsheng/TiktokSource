package com.bytedance.ies.bullet.prefetchv2;

import X.C1530300pof;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class PrefetchConfig {
    public final JSONObject LIZ;
    public String LIZIZ;
    public final List<PrefetchRequestConfig> LIZJ;
    public String LIZLLL;

    public final List<PrefetchRequestConfig> getApis() {
        return this.LIZJ;
    }

    public final JSONObject getJson() {
        return this.LIZ;
    }

    public final boolean checkValid() {
        List<PrefetchRequestConfig> list = this.LIZJ;
        if (list != null && !((ArrayList) list).isEmpty()) {
            Iterator it = ((ArrayList) this.LIZJ).iterator();
            while (it.hasNext()) {
                PrefetchRequestConfig prefetchRequestConfig = (PrefetchRequestConfig) it.next();
                String str = prefetchRequestConfig.LIZ;
                if (str != null && str.length() != 0) {
                    if (!PrefetchConfigKt.LIZ(prefetchRequestConfig.LIZIZ)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("不支持的请求类型: ");
                        sb.append(prefetchRequestConfig.LIZIZ);
                        C1530300pof.LIZIZ(StringBuilderCache.release(sb));
                        return false;
                    }
                } else {
                    C1530300pof.LIZIZ("url为空");
                    return false;
                }
            }
            return true;
        }
        C1530300pof.LIZIZ("apis为空");
        return false;
    }

    public PrefetchConfig(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.LIZ = json;
        this.LIZIZ = "unknown";
        this.LIZJ = new ArrayList();
        JSONArray jSONArrayOptJSONArray = json.optJSONArray("apis");
        if (jSONArrayOptJSONArray != null) {
            this.LIZJ = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                Intrinsics.checkNotNullExpressionValue(jSONObject, "this.getJSONObject(i)");
                ((ArrayList) this.LIZJ).add(new PrefetchRequestConfig(jSONObject));
            }
        }
        this.LIZLLL = "default_bid";
    }
}
