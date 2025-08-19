package com.ss.android.ugc.aweme.feed.model.migration;

import X.InterfaceC891803Tt;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.styletemplatemodel.TemplateData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdMigrationUtils;
import com.ss.android.ugc.aweme.feed.model.FeedAdPreloadData;
import com.ss.android.ugc.aweme.feed.model.LuckBoxForOnePage;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class LokiLuckBoxHandler implements AbsAdMigrationHandler {
    @Override // com.ss.android.ugc.aweme.feed.model.migration.AbsAdMigrationHandler
    public final void LIZ(AwemeRawAd awemeRawAd, Map<String, ComponentData> componentDataMap) throws JSONException {
        Object objCreateFailure;
        Object obj;
        String extraConfig;
        Object objCreateFailure2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObjectAnyToJSONObject;
        FeedAdPreloadData feedAdPreloadData;
        String componentId;
        String hostData;
        String mixedAreaInfo;
        Intrinsics.checkNotNullParameter(awemeRawAd, "awemeRawAd");
        Intrinsics.checkNotNullParameter(componentDataMap, "componentDataMap");
        ComponentData componentData = componentDataMap.get("2849");
        if (componentData != null) {
            String lokiScene = null;
            if (componentData.getDataModel() != null) {
                Object dataModel = componentData.getDataModel();
                if (!(dataModel instanceof TemplateData)) {
                    dataModel = null;
                }
                obj = (TemplateData) dataModel;
            } else {
                try {
                    objCreateFailure = (InterfaceC891803Tt) new Gson().fromJson(componentData.getData(), new TypeToken<TemplateData>() { // from class: com.ss.android.ugc.aweme.feed.model.migration.LokiLuckBoxHandler$doMigration$lambda$3$$inlined$getDecodedDataModel$1
                    }.getType());
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mo.mig.lok4", "domig", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                obj = (InterfaceC891803Tt) objCreateFailure;
                componentData.setDataModel(obj);
            }
            TemplateData templateData = (TemplateData) obj;
            if (templateData != null) {
                extraConfig = templateData.getExtraConfig();
            } else {
                extraConfig = null;
            }
            try {
                AwemeRawAdMigrationUtils.INSTANCE.getClass();
                Gson gsonLIZIZ = AwemeRawAdMigrationUtils.LIZIZ();
                if (gsonLIZIZ != null) {
                    objCreateFailure2 = gsonLIZIZ.fromJson(extraConfig, new TypeToken<LuckBoxForOnePage>() { // from class: com.ss.android.ugc.aweme.feed.model.migration.LokiLuckBoxHandler$doMigration$lambda$3$$inlined$stringToBean$1
                    }.getType());
                } else {
                    objCreateFailure2 = null;
                }
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.mo.mig.lok4", "domig", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            if (Result.m1872isFailureimpl(objCreateFailure2)) {
                objCreateFailure2 = null;
            }
            LuckBoxForOnePage luckBoxForOnePage = (LuckBoxForOnePage) objCreateFailure2;
            if (templateData != null && (mixedAreaInfo = templateData.getMixedAreaInfo()) != null) {
                jSONObject = new JSONObject(mixedAreaInfo);
            } else {
                jSONObject = null;
            }
            if (luckBoxForOnePage != null && (hostData = luckBoxForOnePage.getHostData()) != null) {
                jSONObject2 = new JSONObject(hostData);
            } else {
                jSONObject2 = null;
            }
            ComponentData.LayoutInformation layoutInformation = componentData.getLayoutInformation();
            if (layoutInformation != null) {
                jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(layoutInformation);
            } else {
                jSONObjectAnyToJSONObject = null;
            }
            if (luckBoxForOnePage != null) {
                feedAdPreloadData = luckBoxForOnePage.getFeedAdPreloadData();
            } else {
                feedAdPreloadData = null;
            }
            awemeRawAd.setFeedAdPreloadData(feedAdPreloadData);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("url", componentData.getUri());
            jSONObject3.put("data", jSONObject);
            jSONObject3.put("layout", jSONObjectAnyToJSONObject);
            ComponentData.LayoutInformation layoutInformation2 = componentData.getLayoutInformation();
            if (layoutInformation2 != null) {
                componentId = layoutInformation2.getComponentId();
            } else {
                componentId = null;
            }
            jSONObject3.put("component_id", componentId);
            if (luckBoxForOnePage != null) {
                lokiScene = luckBoxForOnePage.getLokiScene();
            }
            jSONObject3.put("loki_scene", lokiScene);
            jSONObject3.put("host_data", jSONObject2);
            List<String> lokiComponents = awemeRawAd.getLokiComponents();
            if (lokiComponents != null) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                lokiComponents.add(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
        }
    }
}
