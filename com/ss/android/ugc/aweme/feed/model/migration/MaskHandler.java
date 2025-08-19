package com.ss.android.ugc.aweme.feed.model.migration;

import X.InterfaceC891803Tt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.reflect.TypeToken;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.styletemplatemodel.TemplateData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class MaskHandler implements AbsAdMigrationHandler {
    @Override // com.ss.android.ugc.aweme.feed.model.migration.AbsAdMigrationHandler
    public final void LIZ(AwemeRawAd awemeRawAd, Map<String, ComponentData> componentDataMap) {
        Object objCreateFailure;
        Object obj;
        int showMaskTimes;
        int nativeCardType;
        Object objCreateFailure2;
        Object obj2;
        Integer numValueOf;
        int nativeCardType2;
        String cardUrl;
        int cardType;
        Integer numValueOf2;
        String promptText;
        String iconUrl;
        String webUrl;
        String webTitle;
        String customerName;
        String disclaimer;
        String protocol;
        String version;
        String agreementUrl;
        int showSeconds;
        int showDuration;
        int nativeCardType3;
        Intrinsics.checkNotNullParameter(awemeRawAd, "awemeRawAd");
        Intrinsics.checkNotNullParameter(componentDataMap, "componentDataMap");
        ComponentData componentData = componentDataMap.get("1256");
        if (componentData != null) {
            Integer numValueOf3 = null;
            if (componentData.getDataModel() != null) {
                Object dataModel = componentData.getDataModel();
                if (!(dataModel instanceof TemplateData)) {
                    dataModel = null;
                }
                obj = (TemplateData) dataModel;
            } else {
                try {
                    objCreateFailure = (InterfaceC891803Tt) new Gson().fromJson(componentData.getData(), new TypeToken<TemplateData>() { // from class: com.ss.android.ugc.aweme.feed.model.migration.MaskHandler$doMigration$lambda$4$lambda$3$$inlined$getDecodedDataModel$1
                    }.getType());
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mo.mig.mas3", "domig", "java/lang/Throwable", ProfileManager.VERSION);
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
            int showMaskTimes2 = 0;
            if (templateData != null) {
                showMaskTimes = templateData.getShowMaskTimes();
            } else {
                showMaskTimes = 0;
            }
            awemeRawAd.setShowMaskTimes(showMaskTimes);
            if (templateData != null) {
                nativeCardType = templateData.getNativeCardType();
            } else {
                nativeCardType = 0;
            }
            awemeRawAd.setNativeCardType(nativeCardType);
            if (!componentData.getMannorEnable()) {
                if (componentData.getDataModel() != null) {
                    Object dataModel2 = componentData.getDataModel();
                    if (!(dataModel2 instanceof TemplateData)) {
                        dataModel2 = null;
                    }
                    obj2 = (TemplateData) dataModel2;
                } else {
                    try {
                        objCreateFailure2 = (InterfaceC891803Tt) new Gson().fromJson(componentData.getData(), new TypeToken<TemplateData>() { // from class: com.ss.android.ugc.aweme.feed.model.migration.MaskHandler$doMigration$lambda$4$lambda$3$$inlined$getDecodedDataModel$2
                        }.getType());
                        Result.m1866constructorimpl(objCreateFailure2);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.mo.mig.mas3", "domig", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure2 = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure2);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure2)) {
                        objCreateFailure2 = null;
                    }
                    obj2 = (InterfaceC891803Tt) objCreateFailure2;
                    componentData.setDataModel(obj2);
                }
                TemplateData templateData2 = (TemplateData) obj2;
                if (templateData2 != null && (numValueOf = Integer.valueOf(templateData2.getMaskType())) != null) {
                    if (numValueOf.intValue() == 1) {
                        if (templateData2 != null) {
                            nativeCardType3 = templateData2.getNativeCardType();
                        } else {
                            nativeCardType3 = 0;
                        }
                        awemeRawAd.setNativeCardType(nativeCardType3);
                        if (templateData2 != null) {
                            showMaskTimes2 = templateData2.getShowMaskTimes();
                        }
                        awemeRawAd.setShowMaskTimes(showMaskTimes2);
                        return;
                    }
                    if (numValueOf.intValue() != 2) {
                        return;
                    }
                    Map<String, CardStruct> cardInfos = awemeRawAd.getCardInfos();
                    if (cardInfos != null) {
                        CardStruct cardStruct = new CardStruct();
                        if (templateData2 != null) {
                            cardUrl = templateData2.getCardUrl();
                        } else {
                            cardUrl = null;
                        }
                        cardStruct.setCardUrl(cardUrl);
                        if (templateData2 != null) {
                            cardType = templateData2.getCardType();
                        } else {
                            cardType = 0;
                        }
                        cardStruct.setCardType(cardType);
                        LinkedTreeMap linkedTreeMap = new LinkedTreeMap();
                        if (templateData2 != null) {
                            numValueOf2 = Integer.valueOf(templateData2.getStyleType());
                        } else {
                            numValueOf2 = null;
                        }
                        linkedTreeMap.put("style_type", numValueOf2);
                        if (templateData2 != null) {
                            promptText = templateData2.getPromptText();
                        } else {
                            promptText = null;
                        }
                        linkedTreeMap.put("prompt_text", promptText);
                        if (templateData2 != null) {
                            iconUrl = templateData2.getIconUrl();
                        } else {
                            iconUrl = null;
                        }
                        linkedTreeMap.put("icon_url", iconUrl);
                        if (templateData2 != null) {
                            webUrl = templateData2.getWebUrl();
                        } else {
                            webUrl = null;
                        }
                        linkedTreeMap.put("web_url", webUrl);
                        if (templateData2 != null) {
                            webTitle = templateData2.getWebTitle();
                        } else {
                            webTitle = null;
                        }
                        linkedTreeMap.put("web_title", webTitle);
                        LinkedTreeMap linkedTreeMap2 = new LinkedTreeMap();
                        if (templateData2 != null) {
                            customerName = templateData2.getCustomerName();
                        } else {
                            customerName = null;
                        }
                        linkedTreeMap2.put("customer_name", customerName);
                        if (templateData2 != null) {
                            disclaimer = templateData2.getDisclaimer();
                        } else {
                            disclaimer = null;
                        }
                        linkedTreeMap2.put("disclaimer", disclaimer);
                        if (templateData2 != null) {
                            protocol = templateData2.getProtocol();
                        } else {
                            protocol = null;
                        }
                        linkedTreeMap2.put("protocol", protocol);
                        if (templateData2 != null) {
                            version = templateData2.getVersion();
                        } else {
                            version = null;
                        }
                        linkedTreeMap2.put("version", version);
                        linkedTreeMap.put("compliance", linkedTreeMap2);
                        if (templateData2 != null) {
                            agreementUrl = templateData2.getAgreementUrl();
                        } else {
                            agreementUrl = null;
                        }
                        linkedTreeMap.put("agreement_url", agreementUrl);
                        if (templateData2 != null) {
                            numValueOf3 = Integer.valueOf(templateData2.getCloudGameDirection());
                        }
                        linkedTreeMap.put("cloud_game_direction", numValueOf3);
                        cardStruct.setCardData(linkedTreeMap);
                        if (templateData2 != null) {
                            showSeconds = templateData2.getShowSeconds();
                        } else {
                            showSeconds = 0;
                        }
                        cardStruct.setShowSeconds(showSeconds);
                        if (templateData2 != null) {
                            showDuration = templateData2.getShowDuration();
                        } else {
                            showDuration = 0;
                        }
                        cardStruct.setShowDuration(showDuration);
                        cardInfos.put("5", cardStruct);
                    }
                    if (templateData2 != null) {
                        nativeCardType2 = templateData2.getNativeCardType();
                    } else {
                        nativeCardType2 = 0;
                    }
                    awemeRawAd.setNativeCardType(nativeCardType2);
                    if (templateData2 != null) {
                        showMaskTimes2 = templateData2.getShowMaskTimes();
                    }
                    awemeRawAd.setShowMaskTimes(showMaskTimes2);
                }
            }
        }
    }
}
