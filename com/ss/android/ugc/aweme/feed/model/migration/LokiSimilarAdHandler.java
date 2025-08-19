package com.ss.android.ugc.aweme.feed.model.migration;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.ugc.aweme.feed.model.AwemeAdData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class LokiSimilarAdHandler implements AbsAdMigrationHandler {
    @Override // com.ss.android.ugc.aweme.feed.model.migration.AbsAdMigrationHandler
    public final void LIZ(AwemeRawAd awemeRawAd, Map<String, ComponentData> componentDataMap) throws JSONException {
        ComponentData componentData;
        JSONObject jSONObjectAnyToJSONObject;
        String componentId;
        Object objCreateFailure;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(awemeRawAd, "awemeRawAd");
        Intrinsics.checkNotNullParameter(componentDataMap, "componentDataMap");
        AwemeAdData awemeAdData = awemeRawAd.adData;
        if (((awemeAdData != null && awemeAdData.getEnableSimilarAd()) || awemeRawAd.getEnableSimilarAd()) && (componentData = componentDataMap.get("2821")) != null) {
            ComponentData.LayoutInformation layoutInformation = componentData.getLayoutInformation();
            Object obj = null;
            if (layoutInformation != null) {
                jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(new Gson(), layoutInformation);
            } else {
                jSONObjectAnyToJSONObject = null;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("url", componentData.getUri());
            jSONObject2.put("mannor_enable", false);
            ComponentData.LayoutInformation layoutInformation2 = componentData.getLayoutInformation();
            if (layoutInformation2 != null) {
                componentId = layoutInformation2.getComponentId();
            } else {
                componentId = null;
            }
            jSONObject2.put("component_id", componentId);
            jSONObject2.put("layout", jSONObjectAnyToJSONObject);
            try {
                String data = componentData.getData();
                if (data == null) {
                    data = "";
                }
                objCreateFailure = new JSONObject(data);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mo.mig.lok17", "domig", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            JSONObject jSONObject3 = (JSONObject) obj;
            if (jSONObject3 == null) {
                jSONObject3 = new JSONObject();
            }
            JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject("extra_config");
            if (jSONObjectOptJSONObject == null || (jSONObject = jSONObjectOptJSONObject.optJSONObject("host_data")) == null) {
                jSONObject = new JSONObject();
            }
            jSONObject2.put("host_data", jSONObject);
            jSONObject2.put("data", jSONObject3);
            if (awemeRawAd.getLokiComponents() == null) {
                awemeRawAd.setLokiComponents(new ArrayList());
            }
            List<String> lokiComponents = awemeRawAd.getLokiComponents();
            if (lokiComponents != null) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                lokiComponents.add(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
        }
    }
}
