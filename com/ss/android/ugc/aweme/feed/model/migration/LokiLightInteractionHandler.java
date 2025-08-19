package com.ss.android.ugc.aweme.feed.model.migration;

import com.GlobalProxyLancet;
import com.bytedance.fastgjson.FastJSONObject;
import com.google.gson.Gson;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class LokiLightInteractionHandler implements AbsAdMigrationHandler {
    @Override // com.ss.android.ugc.aweme.feed.model.migration.AbsAdMigrationHandler
    public final void LIZ(AwemeRawAd awemeRawAd, Map<String, ComponentData> componentDataMap) throws JSONException {
        String data;
        Intrinsics.checkNotNullParameter(awemeRawAd, "awemeRawAd");
        Intrinsics.checkNotNullParameter(componentDataMap, "componentDataMap");
        ComponentData componentData = componentDataMap.get("3223");
        if (componentData != null && (data = componentData.getData()) != null) {
            JSONObject jSONObject = new JSONObject(data);
            List<String> lokiComponents = awemeRawAd.getLokiComponents();
            if (lokiComponents != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("url", componentData.getUri());
                jSONObject2.putOpt("mannor_enable", Boolean.FALSE);
                jSONObject2.putOpt("component_id", Long.valueOf(componentData.getId()));
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("loki_layout");
                if (jSONObjectOptJSONObject == null) {
                    ComponentData.LayoutInformation layoutInformation = componentData.getLayoutInformation();
                    if (layoutInformation != null) {
                        jSONObjectOptJSONObject = FastJSONObject.anyToJSONObject(new Gson(), layoutInformation);
                    } else {
                        jSONObjectOptJSONObject = null;
                    }
                }
                jSONObject2.putOpt("layout", jSONObjectOptJSONObject);
                jSONObject2.putOpt("loki_scene", jSONObject.optString("loki_scene"));
                jSONObject2.putOpt("host_data", jSONObject.optJSONObject("loki_host_data"));
                jSONObject2.putOpt("data", jSONObject);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                lokiComponents.add(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
        }
    }
}
