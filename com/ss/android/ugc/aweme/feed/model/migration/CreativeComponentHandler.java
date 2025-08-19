package com.ss.android.ugc.aweme.feed.model.migration;

import X.InterfaceC891803Tt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.reflect.TypeToken;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.styletemplatemodel.CreativeComponent;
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
public final class CreativeComponentHandler implements AbsAdMigrationHandler {
    @Override // com.ss.android.ugc.aweme.feed.model.migration.AbsAdMigrationHandler
    public final void LIZ(AwemeRawAd awemeRawAd, Map<String, ComponentData> componentDataMap) {
        Object objCreateFailure;
        Object obj;
        Integer numValueOf;
        Map<String, CardStruct> cardInfos;
        String desc;
        Integer numValueOf2;
        String iconUrl;
        String title;
        Object buttonList;
        Integer numValueOf3;
        String trackUrlList;
        Object objCreateFailure2;
        int cardType;
        int showSeconds;
        CreativeComponent creativeComponent;
        CreativeComponent creativeComponent2;
        CreativeComponent creativeComponent3;
        CreativeComponent creativeComponent4;
        CreativeComponent creativeComponent5;
        CreativeComponent creativeComponent6;
        CreativeComponent creativeComponent7;
        String iconUrl2;
        Integer numValueOf4;
        Integer numValueOf5;
        String promptText;
        String webUrl;
        String webTitle;
        Object compliance;
        Object compliance2;
        LinkedTreeMap linkedTreeMap;
        Object obj2;
        String buttonColor;
        String trackUrlList2;
        Object objCreateFailure3;
        int showSeconds2;
        int showDuration;
        int cardType2;
        String cardUrl;
        CreativeComponent creativeComponent8;
        CreativeComponent creativeComponent9;
        CreativeComponent creativeComponent10;
        CreativeComponent creativeComponent11;
        CreativeComponent creativeComponent12;
        CreativeComponent creativeComponent13;
        String buttonText;
        String consultUrl;
        CreativeComponent creativeComponent14;
        CreativeComponent creativeComponent15;
        String imageUrl;
        Integer numValueOf6;
        Integer numValueOf7;
        String trackUrlList3;
        Object objCreateFailure4;
        int showSeconds3;
        int showDuration2;
        int cardType3;
        CreativeComponent creativeComponent16;
        CreativeComponent creativeComponent17;
        CreativeComponent creativeComponent18;
        CreativeComponent creativeComponent19;
        String buttonText2;
        String title2;
        String source;
        String imageUrl2;
        Integer numValueOf8;
        Integer numValueOf9;
        String trackUrlList4;
        Object objCreateFailure5;
        int showSeconds4;
        int cardType4;
        CreativeComponent creativeComponent20;
        CreativeComponent creativeComponent21;
        CreativeComponent creativeComponent22;
        CreativeComponent creativeComponent23;
        CreativeComponent creativeComponent24;
        CreativeComponent creativeComponent25;
        Intrinsics.checkNotNullParameter(awemeRawAd, "awemeRawAd");
        Intrinsics.checkNotNullParameter(componentDataMap, "componentDataMap");
        ComponentData componentData = componentDataMap.get("1253");
        if (componentData != null && !componentData.getMannorEnable()) {
            if (componentData.getDataModel() != null) {
                Object dataModel = componentData.getDataModel();
                if (!(dataModel instanceof TemplateData)) {
                    dataModel = null;
                }
                obj = (TemplateData) dataModel;
            } else {
                try {
                    objCreateFailure = (InterfaceC891803Tt) new Gson().fromJson(componentData.getData(), new TypeToken<TemplateData>() { // from class: com.ss.android.ugc.aweme.feed.model.migration.CreativeComponentHandler$doMigration$lambda$9$lambda$8$$inlined$getDecodedDataModel$1
                    }.getType());
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mo.mig.cre6", "domig", "java/lang/Throwable", ProfileManager.VERSION);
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
                numValueOf = Integer.valueOf(templateData.getCreativeComponentType());
            } else {
                numValueOf = null;
            }
            if (numValueOf != null) {
                if (numValueOf.intValue() == 18) {
                    Map<String, CardStruct> cardInfos2 = awemeRawAd.getCardInfos();
                    if (cardInfos2 != null) {
                        CardStruct cardStruct = new CardStruct();
                        LinkedTreeMap linkedTreeMap2 = new LinkedTreeMap();
                        if (templateData != null && (creativeComponent25 = templateData.getCreativeComponent()) != null) {
                            buttonText2 = creativeComponent25.getButtonText();
                        } else {
                            buttonText2 = null;
                        }
                        linkedTreeMap2.put("button_text", buttonText2);
                        if (templateData != null && (creativeComponent24 = templateData.getCreativeComponent()) != null) {
                            title2 = creativeComponent24.getTitle();
                        } else {
                            title2 = null;
                        }
                        linkedTreeMap2.put(MiPushMessage.KEY_TITLE, title2);
                        if (templateData != null && (creativeComponent23 = templateData.getCreativeComponent()) != null) {
                            source = creativeComponent23.getSource();
                        } else {
                            source = null;
                        }
                        linkedTreeMap2.put("source", source);
                        if (templateData != null && (creativeComponent22 = templateData.getCreativeComponent()) != null) {
                            imageUrl2 = creativeComponent22.getImageUrl();
                        } else {
                            imageUrl2 = null;
                        }
                        linkedTreeMap2.put("image_url", imageUrl2);
                        if (templateData != null && (creativeComponent21 = templateData.getCreativeComponent()) != null) {
                            numValueOf8 = Integer.valueOf(creativeComponent21.getStyleType());
                        } else {
                            numValueOf8 = null;
                        }
                        linkedTreeMap2.put("style_type", numValueOf8);
                        if (templateData != null && (creativeComponent20 = templateData.getCreativeComponent()) != null) {
                            numValueOf9 = Integer.valueOf(creativeComponent20.getCloudGameDirection());
                        } else {
                            numValueOf9 = null;
                        }
                        linkedTreeMap2.put("cloud_game_direction", numValueOf9);
                        cardStruct.setCardData(linkedTreeMap2);
                        if (templateData != null) {
                            trackUrlList4 = templateData.getTrackUrlList();
                        } else {
                            trackUrlList4 = null;
                        }
                        try {
                            AwemeRawAdMigrationUtils.INSTANCE.getClass();
                            Gson gsonLIZIZ = AwemeRawAdMigrationUtils.LIZIZ();
                            if (gsonLIZIZ != null) {
                                objCreateFailure5 = gsonLIZIZ.fromJson(trackUrlList4, new TypeToken<UrlModel>() { // from class: com.ss.android.ugc.aweme.feed.model.migration.CreativeComponentHandler$doMigration$lambda$9$lambda$8$lambda$1$$inlined$stringToBean$1
                                }.getType());
                            } else {
                                objCreateFailure5 = null;
                            }
                            Result.m1866constructorimpl(objCreateFailure5);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.mo.mig.cre6", "domig", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure5 = ResultKt.createFailure(th2);
                            Result.m1866constructorimpl(objCreateFailure5);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure5)) {
                            objCreateFailure5 = null;
                        }
                        cardStruct.setTrackUrlList((UrlModel) objCreateFailure5);
                        if (templateData != null) {
                            showSeconds4 = templateData.getShowSeconds();
                        } else {
                            showSeconds4 = 0;
                        }
                        cardStruct.setShowSeconds(showSeconds4);
                        cardStruct.setCardUrl(componentData.getUri());
                        if (templateData != null) {
                            cardType4 = templateData.getCardType();
                        } else {
                            cardType4 = 0;
                        }
                        cardStruct.setCardType(cardType4);
                        cardInfos2.put("3", cardStruct);
                        return;
                    }
                    return;
                }
                if (numValueOf.intValue() == 8) {
                    Map<String, CardStruct> cardInfos3 = awemeRawAd.getCardInfos();
                    if (cardInfos3 != null) {
                        CardStruct cardStruct2 = new CardStruct();
                        LinkedTreeMap linkedTreeMap3 = new LinkedTreeMap();
                        if (templateData != null && (creativeComponent19 = templateData.getCreativeComponent()) != null) {
                            imageUrl = creativeComponent19.getImageUrl();
                        } else {
                            imageUrl = null;
                        }
                        linkedTreeMap3.put("image_url", imageUrl);
                        if (templateData != null && (creativeComponent18 = templateData.getCreativeComponent()) != null) {
                            numValueOf6 = Integer.valueOf(creativeComponent18.getStyleType());
                        } else {
                            numValueOf6 = null;
                        }
                        linkedTreeMap3.put("style_type", numValueOf6);
                        if (templateData != null && (creativeComponent17 = templateData.getCreativeComponent()) != null) {
                            numValueOf7 = Integer.valueOf(creativeComponent17.getCloudGameDirection());
                        } else {
                            numValueOf7 = null;
                        }
                        linkedTreeMap3.put("cloud_game_direction", numValueOf7);
                        cardStruct2.setCardData(linkedTreeMap3);
                        if (templateData != null && (creativeComponent16 = templateData.getCreativeComponent()) != null) {
                            trackUrlList3 = creativeComponent16.getTrackUrlList();
                        } else {
                            trackUrlList3 = null;
                        }
                        try {
                            AwemeRawAdMigrationUtils.INSTANCE.getClass();
                            Gson gsonLIZIZ2 = AwemeRawAdMigrationUtils.LIZIZ();
                            if (gsonLIZIZ2 != null) {
                                objCreateFailure4 = gsonLIZIZ2.fromJson(trackUrlList3, new TypeToken<UrlModel>() { // from class: com.ss.android.ugc.aweme.feed.model.migration.CreativeComponentHandler$doMigration$lambda$9$lambda$8$lambda$3$$inlined$stringToBean$1
                                }.getType());
                            } else {
                                objCreateFailure4 = null;
                            }
                            Result.m1866constructorimpl(objCreateFailure4);
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.f.mo.mig.cre6", "domig", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure4 = ResultKt.createFailure(th3);
                            Result.m1866constructorimpl(objCreateFailure4);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure4)) {
                            objCreateFailure4 = null;
                        }
                        cardStruct2.setTrackUrlList((UrlModel) objCreateFailure4);
                        if (templateData != null) {
                            showSeconds3 = templateData.getShowSeconds();
                        } else {
                            showSeconds3 = 0;
                        }
                        cardStruct2.setShowSeconds(showSeconds3);
                        if (templateData != null) {
                            showDuration2 = templateData.getShowDuration();
                        } else {
                            showDuration2 = 0;
                        }
                        cardStruct2.setShowDuration(showDuration2);
                        if (templateData != null) {
                            cardType3 = templateData.getCardType();
                        } else {
                            cardType3 = 0;
                        }
                        cardStruct2.setCardType(cardType3);
                        cardStruct2.setCardUrl(componentData.getUri());
                        cardInfos3.put("3", cardStruct2);
                        return;
                    }
                    return;
                }
                if (numValueOf.intValue() == 4) {
                    if (templateData != null && (creativeComponent15 = templateData.getCreativeComponent()) != null) {
                        buttonText = creativeComponent15.getButtonText();
                    } else {
                        buttonText = null;
                    }
                    awemeRawAd.setButtonText(buttonText);
                    if (templateData != null && (creativeComponent14 = templateData.getCreativeComponent()) != null) {
                        consultUrl = creativeComponent14.getConsultUrl();
                    } else {
                        consultUrl = null;
                    }
                    awemeRawAd.setConsultUrl(consultUrl);
                    return;
                }
            }
            if (numValueOf != null) {
                if (numValueOf.intValue() == 3) {
                    Map<String, CardStruct> cardInfos4 = awemeRawAd.getCardInfos();
                    if (cardInfos4 != null) {
                        CardStruct cardStruct3 = new CardStruct();
                        LinkedTreeMap linkedTreeMap4 = new LinkedTreeMap();
                        if (templateData != null && (creativeComponent13 = templateData.getCreativeComponent()) != null) {
                            iconUrl2 = creativeComponent13.getIconUrl();
                        } else {
                            iconUrl2 = null;
                        }
                        linkedTreeMap4.put("icon_url", iconUrl2);
                        if (templateData != null && (creativeComponent12 = templateData.getCreativeComponent()) != null) {
                            numValueOf4 = Integer.valueOf(creativeComponent12.getStyleType());
                        } else {
                            numValueOf4 = null;
                        }
                        linkedTreeMap4.put("style_type", numValueOf4);
                        if (templateData != null && (creativeComponent11 = templateData.getCreativeComponent()) != null) {
                            numValueOf5 = Integer.valueOf(creativeComponent11.getCloudGameDirection());
                        } else {
                            numValueOf5 = null;
                        }
                        linkedTreeMap4.put("cloud_game_direction", numValueOf5);
                        if (templateData != null) {
                            promptText = templateData.getPromptText();
                        } else {
                            promptText = null;
                        }
                        linkedTreeMap4.put("prompt_text", promptText);
                        if (templateData != null) {
                            webUrl = templateData.getWebUrl();
                        } else {
                            webUrl = null;
                        }
                        linkedTreeMap4.put("web_url", webUrl);
                        if (templateData != null) {
                            webTitle = templateData.getWebTitle();
                        } else {
                            webTitle = null;
                        }
                        linkedTreeMap4.put("web_title", webTitle);
                        if (templateData != null && (creativeComponent10 = templateData.getCreativeComponent()) != null) {
                            compliance = creativeComponent10.getCompliance();
                        } else {
                            compliance = null;
                        }
                        linkedTreeMap4.put("compliance", compliance);
                        if (templateData != null && (creativeComponent9 = templateData.getCreativeComponent()) != null) {
                            compliance2 = creativeComponent9.getCompliance();
                        } else {
                            compliance2 = null;
                        }
                        if (compliance2 instanceof LinkedTreeMap) {
                            linkedTreeMap = (LinkedTreeMap) compliance2;
                        } else {
                            linkedTreeMap = null;
                        }
                        if (linkedTreeMap != null) {
                            obj2 = linkedTreeMap.get("agreement_url");
                        } else {
                            obj2 = null;
                        }
                        linkedTreeMap4.put("agreement_url", obj2);
                        if (templateData != null) {
                            buttonColor = templateData.getButtonColor();
                        } else {
                            buttonColor = null;
                        }
                        linkedTreeMap4.put("theme_color", buttonColor);
                        cardStruct3.setCardData(linkedTreeMap4);
                        if (templateData != null) {
                            trackUrlList2 = templateData.getTrackUrlList();
                        } else {
                            trackUrlList2 = null;
                        }
                        try {
                            AwemeRawAdMigrationUtils.INSTANCE.getClass();
                            Gson gsonLIZIZ3 = AwemeRawAdMigrationUtils.LIZIZ();
                            if (gsonLIZIZ3 != null) {
                                objCreateFailure3 = gsonLIZIZ3.fromJson(trackUrlList2, new TypeToken<UrlModel>() { // from class: com.ss.android.ugc.aweme.feed.model.migration.CreativeComponentHandler$doMigration$lambda$9$lambda$8$lambda$5$$inlined$stringToBean$1
                                }.getType());
                            } else {
                                objCreateFailure3 = null;
                            }
                            Result.m1866constructorimpl(objCreateFailure3);
                        } catch (Throwable th4) {
                            CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.f.mo.mig.cre6", "domig", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure3 = ResultKt.createFailure(th4);
                            Result.m1866constructorimpl(objCreateFailure3);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure3)) {
                            objCreateFailure3 = null;
                        }
                        cardStruct3.setTrackUrlList((UrlModel) objCreateFailure3);
                        if (templateData != null) {
                            showSeconds2 = templateData.getShowSeconds();
                        } else {
                            showSeconds2 = 0;
                        }
                        cardStruct3.setShowSeconds(showSeconds2);
                        if (templateData != null) {
                            showDuration = templateData.getShowDuration();
                        } else {
                            showDuration = 0;
                        }
                        cardStruct3.setShowDuration(showDuration);
                        if (templateData != null) {
                            cardType2 = templateData.getCardType();
                        } else {
                            cardType2 = 0;
                        }
                        cardStruct3.setCardType(cardType2);
                        if (templateData != null && (creativeComponent8 = templateData.getCreativeComponent()) != null) {
                            cardUrl = creativeComponent8.getCardUrl();
                        } else {
                            cardUrl = null;
                        }
                        cardStruct3.setCardUrl(cardUrl);
                        cardInfos4.put("3", cardStruct3);
                        return;
                    }
                    return;
                }
                if (numValueOf.intValue() == 10 && (cardInfos = awemeRawAd.getCardInfos()) != null) {
                    CardStruct cardStruct4 = new CardStruct();
                    LinkedTreeMap linkedTreeMap5 = new LinkedTreeMap();
                    if (templateData != null && (creativeComponent7 = templateData.getCreativeComponent()) != null) {
                        desc = creativeComponent7.getDesc();
                    } else {
                        desc = null;
                    }
                    linkedTreeMap5.put("desc", desc);
                    if (templateData != null && (creativeComponent6 = templateData.getCreativeComponent()) != null) {
                        numValueOf2 = Integer.valueOf(creativeComponent6.getStyleType());
                    } else {
                        numValueOf2 = null;
                    }
                    linkedTreeMap5.put("style_type", numValueOf2);
                    if (templateData != null && (creativeComponent5 = templateData.getCreativeComponent()) != null) {
                        iconUrl = creativeComponent5.getIconUrl();
                    } else {
                        iconUrl = null;
                    }
                    linkedTreeMap5.put("icon_url", iconUrl);
                    if (templateData != null && (creativeComponent4 = templateData.getCreativeComponent()) != null) {
                        title = creativeComponent4.getTitle();
                    } else {
                        title = null;
                    }
                    linkedTreeMap5.put(MiPushMessage.KEY_TITLE, title);
                    if (templateData != null && (creativeComponent3 = templateData.getCreativeComponent()) != null) {
                        buttonList = creativeComponent3.getButtonList();
                    } else {
                        buttonList = null;
                    }
                    linkedTreeMap5.put("button_list", buttonList);
                    if (templateData != null && (creativeComponent2 = templateData.getCreativeComponent()) != null) {
                        numValueOf3 = Integer.valueOf(creativeComponent2.getCloudGameDirection());
                    } else {
                        numValueOf3 = null;
                    }
                    linkedTreeMap5.put("cloud_game_direction", numValueOf3);
                    cardStruct4.setCardData(linkedTreeMap5);
                    if (templateData != null) {
                        trackUrlList = templateData.getTrackUrlList();
                    } else {
                        trackUrlList = null;
                    }
                    try {
                        AwemeRawAdMigrationUtils.INSTANCE.getClass();
                        Gson gsonLIZIZ4 = AwemeRawAdMigrationUtils.LIZIZ();
                        if (gsonLIZIZ4 != null) {
                            objCreateFailure2 = gsonLIZIZ4.fromJson(trackUrlList, new TypeToken<UrlModel>() { // from class: com.ss.android.ugc.aweme.feed.model.migration.CreativeComponentHandler$doMigration$lambda$9$lambda$8$lambda$7$$inlined$stringToBean$1
                            }.getType());
                        } else {
                            objCreateFailure2 = null;
                        }
                        Result.m1866constructorimpl(objCreateFailure2);
                    } catch (Throwable th5) {
                        CatcherTrace.reportThrowable(th5, "c.s.a.u.aw.f.mo.mig.cre6", "domig", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure2 = ResultKt.createFailure(th5);
                        Result.m1866constructorimpl(objCreateFailure2);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure2)) {
                        objCreateFailure2 = null;
                    }
                    cardStruct4.setTrackUrlList((UrlModel) objCreateFailure2);
                    if (templateData != null && (creativeComponent = templateData.getCreativeComponent()) != null) {
                        cardType = creativeComponent.getCardType();
                    } else {
                        cardType = 0;
                    }
                    cardStruct4.setCardType(cardType);
                    cardStruct4.setCardUrl(componentData.getUri());
                    if (templateData != null) {
                        showSeconds = templateData.getShowSeconds();
                    } else {
                        showSeconds = 0;
                    }
                    cardStruct4.setShowSeconds(showSeconds);
                    cardInfos.put("3", cardStruct4);
                }
            }
        }
    }
}
