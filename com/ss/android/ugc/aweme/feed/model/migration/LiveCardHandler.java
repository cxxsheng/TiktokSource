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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class LiveCardHandler implements AbsAdMigrationHandler {
    @Override // com.ss.android.ugc.aweme.feed.model.migration.AbsAdMigrationHandler
    public final void LIZ(AwemeRawAd awemeRawAd, Map<String, ComponentData> componentDataMap) {
        Object objCreateFailure;
        Object obj;
        String cardUrl;
        int cardType;
        int showSeconds;
        int showDuration;
        int componentType;
        int cardStyle;
        String trackUrlList;
        Object objCreateFailure2;
        Object imageUrlV2;
        String webTitle;
        String webUrl;
        String lynxUrl;
        String openUrl;
        String mpUrl;
        String source;
        String title;
        String roomId;
        Long lValueOf;
        Integer numValueOf;
        String imageUrl;
        String buttonText;
        Object label;
        String complianceData;
        String clickTrackUrlList;
        Object objCreateFailure3;
        List<String> listEmptyList;
        Intrinsics.checkNotNullParameter(awemeRawAd, "awemeRawAd");
        Intrinsics.checkNotNullParameter(componentDataMap, "componentDataMap");
        ComponentData componentData = componentDataMap.get("1281");
        if (componentData != null) {
            String uri = null;
            if (componentData.getDataModel() != null) {
                Object dataModel = componentData.getDataModel();
                if (!(dataModel instanceof TemplateData)) {
                    dataModel = null;
                }
                obj = (TemplateData) dataModel;
            } else {
                try {
                    objCreateFailure = (InterfaceC891803Tt) new Gson().fromJson(componentData.getData(), new TypeToken<TemplateData>() { // from class: com.ss.android.ugc.aweme.feed.model.migration.LiveCardHandler$doMigration$lambda$2$$inlined$getDecodedDataModel$1
                    }.getType());
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mo.mig.liv186", "domig", "java/lang/Throwable", ProfileManager.VERSION);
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
            int liveAdType = 0;
            if (cardInfos != null) {
                CardStruct cardStruct = new CardStruct();
                if (templateData != null) {
                    cardUrl = templateData.getCardUrl();
                } else {
                    cardUrl = null;
                }
                cardStruct.setCardUrl(cardUrl);
                if (templateData != null) {
                    cardType = templateData.getCardType();
                } else {
                    cardType = 0;
                }
                cardStruct.setCardType(cardType);
                if (templateData != null) {
                    showSeconds = templateData.getShowSeconds();
                } else {
                    showSeconds = 0;
                }
                cardStruct.setShowSeconds(showSeconds);
                if (templateData != null) {
                    showDuration = templateData.getShowDuration();
                } else {
                    showDuration = 0;
                }
                cardStruct.setShowDuration(showDuration);
                if (templateData != null) {
                    componentType = templateData.getComponentType();
                } else {
                    componentType = 0;
                }
                cardStruct.setComponentType(componentType);
                if (templateData != null) {
                    cardStyle = templateData.getCardStyle();
                } else {
                    cardStyle = 0;
                }
                cardStruct.setCardStyle(cardStyle);
                if (templateData != null) {
                    trackUrlList = templateData.getTrackUrlList();
                } else {
                    trackUrlList = null;
                }
                try {
                    AwemeRawAdMigrationUtils.INSTANCE.getClass();
                    Gson gsonLIZIZ = AwemeRawAdMigrationUtils.LIZIZ();
                    if (gsonLIZIZ != null) {
                        objCreateFailure2 = gsonLIZIZ.fromJson(trackUrlList, new TypeToken<UrlModel>() { // from class: com.ss.android.ugc.aweme.feed.model.migration.LiveCardHandler$doMigration$lambda$2$lambda$1$$inlined$stringToBean$1
                        }.getType());
                    } else {
                        objCreateFailure2 = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.mo.mig.liv186", "domig", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                if (Result.m1872isFailureimpl(objCreateFailure2)) {
                    objCreateFailure2 = null;
                }
                cardStruct.setTrackUrlList((UrlModel) objCreateFailure2);
                LinkedTreeMap linkedTreeMap = new LinkedTreeMap();
                if (templateData != null) {
                    imageUrlV2 = templateData.getImageUrlV2();
                } else {
                    imageUrlV2 = null;
                }
                linkedTreeMap.put("image_url_v2", imageUrlV2);
                if (templateData != null) {
                    webTitle = templateData.getWebTitle();
                } else {
                    webTitle = null;
                }
                linkedTreeMap.put("web_title", webTitle);
                if (templateData != null) {
                    webUrl = templateData.getWebUrl();
                } else {
                    webUrl = null;
                }
                linkedTreeMap.put("web_url", webUrl);
                if (templateData != null) {
                    lynxUrl = templateData.getLynxUrl();
                } else {
                    lynxUrl = null;
                }
                linkedTreeMap.put("lynx_url", lynxUrl);
                if (templateData != null) {
                    openUrl = templateData.getOpenUrl();
                } else {
                    openUrl = null;
                }
                linkedTreeMap.put("open_url", openUrl);
                if (templateData != null) {
                    mpUrl = templateData.getMpUrl();
                } else {
                    mpUrl = null;
                }
                linkedTreeMap.put("mp_url", mpUrl);
                if (templateData != null) {
                    source = templateData.getSource();
                } else {
                    source = null;
                }
                linkedTreeMap.put("source", source);
                if (templateData != null) {
                    title = templateData.getTitle();
                } else {
                    title = null;
                }
                linkedTreeMap.put(MiPushMessage.KEY_TITLE, title);
                if (templateData != null) {
                    roomId = templateData.getRoomId();
                } else {
                    roomId = null;
                }
                linkedTreeMap.put("room_id", roomId);
                if (templateData != null) {
                    lValueOf = Long.valueOf(templateData.getAnchorId());
                } else {
                    lValueOf = null;
                }
                linkedTreeMap.put("anchor_id", lValueOf);
                if (templateData != null) {
                    numValueOf = Integer.valueOf(templateData.getStyleType());
                } else {
                    numValueOf = null;
                }
                linkedTreeMap.put("style_type", numValueOf);
                if (templateData != null) {
                    imageUrl = templateData.getImageUrl();
                } else {
                    imageUrl = null;
                }
                linkedTreeMap.put("image_url", imageUrl);
                if (templateData != null) {
                    buttonText = templateData.getButtonText();
                } else {
                    buttonText = null;
                }
                linkedTreeMap.put("button_text", buttonText);
                if (templateData != null) {
                    label = templateData.getLabel();
                } else {
                    label = null;
                }
                linkedTreeMap.put("label", label);
                if (templateData != null) {
                    complianceData = templateData.getComplianceData();
                } else {
                    complianceData = null;
                }
                linkedTreeMap.put("compliance_data", complianceData);
                if (templateData != null) {
                    clickTrackUrlList = templateData.getClickTrackUrlList();
                } else {
                    clickTrackUrlList = null;
                }
                try {
                    AwemeRawAdMigrationUtils.INSTANCE.getClass();
                    Gson gsonLIZIZ2 = AwemeRawAdMigrationUtils.LIZIZ();
                    if (gsonLIZIZ2 != null) {
                        objCreateFailure3 = gsonLIZIZ2.fromJson(clickTrackUrlList, new TypeToken<UrlModel>() { // from class: com.ss.android.ugc.aweme.feed.model.migration.LiveCardHandler$doMigration$lambda$2$lambda$1$lambda$0$$inlined$stringToBean$1
                        }.getType());
                    } else {
                        objCreateFailure3 = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure3);
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.f.mo.mig.liv186", "domig", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure3 = ResultKt.createFailure(th3);
                    Result.m1866constructorimpl(objCreateFailure3);
                }
                if (Result.m1872isFailureimpl(objCreateFailure3)) {
                    objCreateFailure3 = null;
                }
                UrlModel urlModel = (UrlModel) objCreateFailure3;
                AwemeRawAdMigrationUtils awemeRawAdMigrationUtils = AwemeRawAdMigrationUtils.INSTANCE;
                LinkedTreeMap linkedTreeMap2 = new LinkedTreeMap();
                ArrayList arrayList = new ArrayList();
                if (urlModel == null || (listEmptyList = urlModel.getUrlList()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                Iterator<String> it = listEmptyList.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
                linkedTreeMap2.put("url_list", arrayList);
                if (urlModel != null) {
                    uri = urlModel.getUri();
                }
                linkedTreeMap2.put("uri", uri);
                linkedTreeMap.put("click_track_url_list", linkedTreeMap2);
                cardStruct.setCardData(linkedTreeMap);
                cardInfos.put("3", cardStruct);
            }
            if (templateData != null) {
                liveAdType = templateData.getLiveAdType();
            }
            awemeRawAd.setLiveAdType(liveAdType);
        }
    }
}
