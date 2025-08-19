package com.bytedance.ies.bullet.prefetchv2;

import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class SchemaModel {
    public final boolean LIZ;
    public final String LIZIZ;
    public final ISchemaData LIZJ;

    public final void setDevMode(boolean z) {
    }

    public final String LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZJ.getQueryItems().get(key);
    }

    public final String LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) key, new String[]{"."}, false, 0, 6, (Object) null);
        if (listSplit$default.size() == 2) {
            String strLIZ = LIZ((String) listSplit$default.get(0));
            if (strLIZ == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(strLIZ);
            String str = (String) listSplit$default.get(1);
            if (IConditionCallKt.fixPrefetchQueryObject()) {
                String it = jSONObject.optString(str);
                Intrinsics.checkNotNullExpressionValue(it, "it");
                if (it.length() <= 0) {
                    return null;
                }
                return it;
            }
            return jSONObject.optString(str);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("配置错误，格式应该为a.b: ");
        sb.append(key);
        throw new PrefetchException(StringBuilderCache.release(sb));
    }

    public SchemaModel(boolean z, String str, ISchemaData rawData) {
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = rawData;
    }
}
