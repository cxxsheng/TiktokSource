package com.bytedance.bdp.live.livecontainer.miniapp;

import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class MiniAppUtils {
    public static final MiniAppUtils INSTANCE = new MiniAppUtils();

    public final String addInspectParams(String str, JSONObject jSONObject) {
        SchemaInfo.Builder builder = new SchemaInfo.Builder(str);
        builder.inspect(jSONObject);
        SchemaInfo schemaInfoBuild = builder.build();
        if (schemaInfoBuild != null) {
            return schemaInfoBuild.toSchema();
        }
        return null;
    }

    public final String addParamsIntoSchema(String str, Map<String, String> map) {
        SchemaInfo.Builder builder = new SchemaInfo.Builder(str);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            builder.customField(entry.getKey(), entry.getValue());
        }
        SchemaInfo schemaInfoBuild = builder.build();
        if (schemaInfoBuild != null) {
            return schemaInfoBuild.toSchema();
        }
        return null;
    }
}
