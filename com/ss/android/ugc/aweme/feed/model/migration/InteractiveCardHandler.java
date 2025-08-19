package com.ss.android.ugc.aweme.feed.model.migration;

import X.InterfaceC891803Tt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.reflect.TypeToken;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.styletemplatemodel.TemplateData;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdMigrationUtils;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class InteractiveCardHandler implements AbsAdMigrationHandler {
    @Override // com.ss.android.ugc.aweme.feed.model.migration.AbsAdMigrationHandler
    public final void LIZ(AwemeRawAd awemeRawAd, Map<String, ComponentData> componentDataMap) {
        Object objCreateFailure;
        Object obj;
        int cardType;
        Object interactiveMaterial;
        Integer numValueOf;
        Integer numValueOf2;
        String title;
        String source;
        String imageUrl;
        String buttonBackgroundColor;
        String buttonText;
        Integer numValueOf3;
        String webUrl;
        String openUrl;
        String webTitle;
        String interactiveMaterialSource;
        Object appData;
        String trackUrlList;
        Object objCreateFailure2;
        int showSeconds;
        Intrinsics.checkNotNullParameter(awemeRawAd, "awemeRawAd");
        Intrinsics.checkNotNullParameter(componentDataMap, "componentDataMap");
        ComponentData componentData = componentDataMap.get("1255");
        if (componentData != null) {
            Object obj2 = null;
            if (componentData.getDataModel() != null) {
                Object dataModel = componentData.getDataModel();
                if (!(dataModel instanceof TemplateData)) {
                    dataModel = null;
                }
                obj = (TemplateData) dataModel;
            } else {
                try {
                    objCreateFailure = (InterfaceC891803Tt) new Gson().fromJson(componentData.getData(), new TypeToken<TemplateData>() { // from class: com.ss.android.ugc.aweme.feed.model.migration.InteractiveCardHandler$doMigration$lambda$2$$inlined$getDecodedDataModel$1
                    }.getType());
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mo.mig.int54", "domig", "java/lang/Throwable", ProfileManager.VERSION);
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
            Map<String, CardStruct> cardInfos = awemeRawAd.getCardInfos();
            if (cardInfos != null) {
                CardStruct cardStruct = new CardStruct();
                cardStruct.setCardUrl(componentData.getUri());
                int showDuration = 0;
                if (templateData != null) {
                    cardType = templateData.getCardType();
                } else {
                    cardType = 0;
                }
                cardStruct.setCardType(cardType);
                LinkedTreeMap linkedTreeMap = new LinkedTreeMap();
                if (templateData != null) {
                    interactiveMaterial = templateData.getInteractiveMaterial();
                } else {
                    interactiveMaterial = null;
                }
                linkedTreeMap.put("interactive_material", interactiveMaterial);
                if (templateData != null) {
                    numValueOf = Integer.valueOf(templateData.getShowButtonSeconds());
                } else {
                    numValueOf = null;
                }
                linkedTreeMap.put("show_button_seconds", numValueOf);
                if (templateData != null) {
                    numValueOf2 = Integer.valueOf(templateData.getStyleType());
                } else {
                    numValueOf2 = null;
                }
                linkedTreeMap.put("style_type", numValueOf2);
                if (templateData != null) {
                    title = templateData.getTitle();
                } else {
                    title = null;
                }
                linkedTreeMap.put(MiPushMessage.KEY_TITLE, title);
                if (templateData != null) {
                    source = templateData.getSource();
                } else {
                    source = null;
                }
                linkedTreeMap.put("source", source);
                if (templateData != null) {
                    imageUrl = templateData.getImageUrl();
                } else {
                    imageUrl = null;
                }
                linkedTreeMap.put("image_url", imageUrl);
                if (templateData != null) {
                    buttonBackgroundColor = templateData.getButtonBackgroundColor();
                } else {
                    buttonBackgroundColor = null;
                }
                linkedTreeMap.put("button_background_color", buttonBackgroundColor);
                if (templateData != null) {
                    buttonText = templateData.getButtonText();
                } else {
                    buttonText = null;
                }
                linkedTreeMap.put("button_text", buttonText);
                if (templateData != null) {
                    numValueOf3 = Integer.valueOf(templateData.getCloudGameDirection());
                } else {
                    numValueOf3 = null;
                }
                linkedTreeMap.put("cloud_game_direction", numValueOf3);
                if (templateData != null) {
                    webUrl = templateData.getWebUrl();
                } else {
                    webUrl = null;
                }
                linkedTreeMap.put("web_url", webUrl);
                if (templateData != null) {
                    openUrl = templateData.getOpenUrl();
                } else {
                    openUrl = null;
                }
                linkedTreeMap.put("open_url", openUrl);
                if (templateData != null) {
                    webTitle = templateData.getWebTitle();
                } else {
                    webTitle = null;
                }
                linkedTreeMap.put("web_title", webTitle);
                if (templateData != null) {
                    interactiveMaterialSource = templateData.getInteractiveMaterialSource();
                } else {
                    interactiveMaterialSource = null;
                }
                linkedTreeMap.put("interactive_material_source", interactiveMaterialSource);
                if (templateData != null) {
                    appData = templateData.getAppData();
                } else {
                    appData = null;
                }
                linkedTreeMap.put("app_data", appData);
                cardStruct.setCardData(linkedTreeMap);
                if (templateData != null) {
                    trackUrlList = templateData.getTrackUrlList();
                } else {
                    trackUrlList = null;
                }
                try {
                    AwemeRawAdMigrationUtils.INSTANCE.getClass();
                    Gson gsonLIZIZ = AwemeRawAdMigrationUtils.LIZIZ();
                    if (gsonLIZIZ != null) {
                        objCreateFailure2 = gsonLIZIZ.fromJson(trackUrlList, new TypeToken<UrlModel>() { // from class: com.ss.android.ugc.aweme.feed.model.migration.InteractiveCardHandler$doMigration$lambda$2$lambda$1$$inlined$stringToBean$1
                        }.getType());
                    } else {
                        objCreateFailure2 = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.mo.mig.int54", "domig", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure2)) {
                    obj2 = objCreateFailure2;
                }
                cardStruct.setTrackUrlList((UrlModel) obj2);
                if (templateData != null) {
                    showSeconds = templateData.getShowSeconds();
                } else {
                    showSeconds = 0;
                }
                cardStruct.setShowSeconds(showSeconds);
                if (templateData != null) {
                    showDuration = templateData.getShowDuration();
                }
                cardStruct.setShowDuration(showDuration);
                cardInfos.put("3", cardStruct);
            }
        }
    }
}
