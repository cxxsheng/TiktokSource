package com.ss.android.ugc.aweme.feed.model.migration;

import X.InterfaceC891803Tt;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.styletemplatemodel.TemplateData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class NewConvertAreaHandler implements AbsAdMigrationHandler {
    @Override // com.ss.android.ugc.aweme.feed.model.migration.AbsAdMigrationHandler
    public final void LIZ(AwemeRawAd awemeRawAd, Map<String, ComponentData> componentDataMap) {
        Object objCreateFailure;
        Object obj;
        int animationType;
        int showButtonSeconds;
        String webUrl;
        String webTitle;
        String buttonText;
        String buttonBackgroundColor;
        String title;
        String source;
        String imageUrl;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Object appData;
        JSONObject jSONObject;
        Integer numValueOf4;
        Map map;
        Intrinsics.checkNotNullParameter(awemeRawAd, "awemeRawAd");
        Intrinsics.checkNotNullParameter(componentDataMap, "componentDataMap");
        ComponentData componentData = componentDataMap.get("1282");
        if (componentData != null) {
            String openUrl = null;
            if (componentData.getDataModel() != null) {
                Object dataModel = componentData.getDataModel();
                if (!(dataModel instanceof TemplateData)) {
                    dataModel = null;
                }
                obj = (TemplateData) dataModel;
            } else {
                try {
                    objCreateFailure = (InterfaceC891803Tt) new Gson().fromJson(componentData.getData(), new TypeToken<TemplateData>() { // from class: com.ss.android.ugc.aweme.feed.model.migration.NewConvertAreaHandler$doMigration$lambda$5$lambda$4$$inlined$getDecodedDataModel$1
                    }.getType());
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mo.mig.new56", "domig", "java/lang/Throwable", ProfileManager.VERSION);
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
            if (!componentData.getMannorEnable()) {
                awemeRawAd.setLynxButtonUrl(componentData.getUri());
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    if (templateData != null) {
                        webUrl = templateData.getWebUrl();
                    } else {
                        webUrl = null;
                    }
                    jSONObject2.put("web_url", webUrl);
                    if (templateData != null) {
                        webTitle = templateData.getWebTitle();
                    } else {
                        webTitle = null;
                    }
                    jSONObject2.put("web_title", webTitle);
                    JSONObject jSONObject3 = new JSONObject();
                    if (templateData != null) {
                        buttonText = templateData.getButtonText();
                    } else {
                        buttonText = null;
                    }
                    jSONObject3.put("button_text", buttonText);
                    if (templateData != null) {
                        buttonBackgroundColor = templateData.getButtonBackgroundColor();
                    } else {
                        buttonBackgroundColor = null;
                    }
                    jSONObject3.put("button_background_color", buttonBackgroundColor);
                    if (templateData != null) {
                        title = templateData.getTitle();
                    } else {
                        title = null;
                    }
                    jSONObject3.put(MiPushMessage.KEY_TITLE, title);
                    if (templateData != null) {
                        source = templateData.getSource();
                    } else {
                        source = null;
                    }
                    jSONObject3.put("source", source);
                    if (templateData != null) {
                        imageUrl = templateData.getImageUrl();
                    } else {
                        imageUrl = null;
                    }
                    jSONObject3.put("image_url", imageUrl);
                    if (templateData != null) {
                        numValueOf = Integer.valueOf(templateData.getStyleType());
                    } else {
                        numValueOf = null;
                    }
                    jSONObject3.put("style_type", numValueOf);
                    if (templateData != null) {
                        numValueOf2 = Integer.valueOf(templateData.getShowButtonSeconds());
                    } else {
                        numValueOf2 = null;
                    }
                    jSONObject3.put("show_button_seconds", numValueOf2);
                    if (templateData != null) {
                        numValueOf3 = Integer.valueOf(templateData.getShowButtonColorSeconds());
                    } else {
                        numValueOf3 = null;
                    }
                    jSONObject3.put("show_button_color_seconds", numValueOf3);
                    if (templateData != null) {
                        appData = templateData.getAppData();
                    } else {
                        appData = null;
                    }
                    if (!(appData instanceof Map) || (map = (Map) appData) == null) {
                        jSONObject = null;
                    } else {
                        jSONObject = new JSONObject(map);
                    }
                    jSONObject3.put("app_data", jSONObject);
                    jSONObject2.put("button_info", jSONObject3);
                    if (templateData != null) {
                        numValueOf4 = Integer.valueOf(templateData.getTemplateType());
                    } else {
                        numValueOf4 = null;
                    }
                    jSONObject2.put("template_type", numValueOf4);
                    if (templateData != null) {
                        openUrl = templateData.getOpenUrl();
                    }
                    jSONObject2.put("open_url", openUrl);
                    awemeRawAd.setLynxRawData(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.mo.mig.new56", "domig", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
                int showButtonColorSeconds = 0;
                if (templateData != null) {
                    animationType = templateData.getAnimationType();
                } else {
                    animationType = 0;
                }
                awemeRawAd.setAnimationType(animationType);
                if (templateData != null) {
                    showButtonSeconds = templateData.getShowButtonSeconds();
                } else {
                    showButtonSeconds = 0;
                }
                awemeRawAd.setShowButtonSeconds(showButtonSeconds);
                if (templateData != null) {
                    showButtonColorSeconds = templateData.getShowButtonColorSeconds();
                }
                awemeRawAd.setShowButtonColorSeconds(showButtonColorSeconds);
            }
        }
    }
}
