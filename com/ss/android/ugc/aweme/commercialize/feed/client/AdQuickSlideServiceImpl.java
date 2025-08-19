package com.ss.android.ugc.aweme.commercialize.feed.client;

import X.C1251490iYy;
import X.C136I;
import X.C136J;
import X.C199875132g;
import X.C20016513Dk;
import X.C20016913Do;
import X.CallableC20016413Dj;
import X.CallableC20016713Dm;
import android.content.Context;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.commercialize.feed.client.ai.AdQuickSlideCardPreloadExp;
import com.ss.android.ugc.aweme.commercialize.feed.client.ai.AdQuickSlideStyleConfig;
import com.ss.android.ugc.aweme.commercialize.feed.client.ai.AdQuickSlideStyleExperiment;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.commercialize.service.IAdQuickSlideService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import com.ss.android.ugc.aweme.ml.ab.OnePlaytimePredictConfig;
import com.ss.android.ugc.aweme.ml.api.ISmartPlaytimePredictService;
import com.ss.android.ugc.aweme.ml.api.SmartPlaytimePredictService;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class AdQuickSlideServiceImpl implements IAdQuickSlideService {
    public static volatile AdQuickSlideServiceImpl LIZ;

    public static AdQuickSlideServiceImpl LJ() {
        if (LIZ == null) {
            synchronized (AdQuickSlideServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AdQuickSlideServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdQuickSlideService
    public final void LIZLLL() {
        if (!C1251490iYy.LIZ) {
            C1251490iYy.LIZ = true;
            Task.callInBackground(CallableC20016413Dj.a);
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdQuickSlideService
    public final boolean LIZ() {
        C20016513Dk adQuickSlideCardPreloadConfig = AdQuickSlideCardPreloadExp.INSTANCE.getAdQuickSlideCardPreloadConfig();
        if (adQuickSlideCardPreloadConfig == null || !adQuickSlideCardPreloadConfig.LIZ()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdQuickSlideService
    public final void checkAndInit() {
        C20016913Do.LIZ.getClass();
        if (!C20016913Do.LIZIZ) {
            C20016913Do.LIZIZ = true;
            Task.callInBackground(CallableC20016713Dm.a);
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdQuickSlideService
    public final void LIZJ(Context context, final Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        List<AdLynxContainerModel> adLynxContainerModel;
        final AdQuickSlideStyleConfig adQuickSlideStyleConfig;
        String scene;
        String scene2;
        SmartSceneConfig sceneConfig;
        String creativeIdStr;
        SmartSceneConfig sceneConfig2;
        SmartSceneConfig sceneConfig3;
        Map<String, CardStruct> cardInfos;
        Intrinsics.checkNotNullParameter(context, "context");
        C20016913Do.LIZ.getClass();
        if (aweme != null && aweme.isAd() && !CommonAdDataBaseUtils.LJJJ(aweme) && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && !awemeRawAdLIZIZ.isQuickSlideInBlackList()) {
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            String scene3 = null;
            if (awemeRawAdLIZIZ2 != null) {
                adLynxContainerModel = awemeRawAdLIZIZ2.getAdLynxContainerModel();
            } else {
                adLynxContainerModel = null;
            }
            AdLynxContainerModel adLynxContainerModelLIZ = C20016913Do.LIZ(adLynxContainerModel);
            if (adLynxContainerModelLIZ != null && !adLynxContainerModelLIZ.getQuickSlide()) {
                adLynxContainerModelLIZ.setLynxType(13);
                adLynxContainerModelLIZ.setRefer("card_new");
                AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ3 != null && (cardInfos = awemeRawAdLIZIZ3.getCardInfos()) != null) {
                    cardInfos.remove("3");
                    return;
                }
                return;
            }
            if (!C20016913Do.LIZIZ) {
                C20016913Do.LIZIZ = true;
                Task.callInBackground(CallableC20016713Dm.a);
                return;
            }
            AdQuickSlideStyleExperiment adQuickSlideStyleExperiment = AdQuickSlideStyleExperiment.INSTANCE;
            AdQuickSlideStyleConfig adQuickSlideStyleConfig2 = adQuickSlideStyleExperiment.getAdQuickSlideStyleConfig();
            if (adQuickSlideStyleConfig2 == null || !adQuickSlideStyleConfig2.getEnableClientAiStyle() || (adQuickSlideStyleConfig = adQuickSlideStyleExperiment.getAdQuickSlideStyleConfig()) == null) {
                return;
            }
            SmartPlaytimePredictService.Companion.getClass();
            ISmartPlaytimePredictService iSmartPlaytimePredictService = C136J.LIZ;
            OnePlaytimePredictConfig model = adQuickSlideStyleConfig.getModel();
            if (model != null && (sceneConfig3 = model.getSceneConfig()) != null) {
                scene = sceneConfig3.getScene();
            } else {
                scene = null;
            }
            if (!iSmartPlaytimePredictService.enable(scene)) {
                return;
            }
            OnePlaytimePredictConfig model2 = adQuickSlideStyleConfig.getModel();
            String str = "";
            if (model2 == null || (sceneConfig2 = model2.getSceneConfig()) == null || (scene2 = sceneConfig2.getScene()) == null) {
                scene2 = "";
            }
            Pair[] pairArr = new Pair[2];
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            pairArr[0] = TuplesKt.to("aid", aid);
            AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ4 != null && (creativeIdStr = awemeRawAdLIZIZ4.getCreativeIdStr()) != null) {
                str = creativeIdStr;
            }
            pairArr[1] = TuplesKt.to("cid", str);
            C20016913Do.LIZJ("start_request", scene2, MapsKt__MapsKt.mapOf(pairArr));
            SmartInputData smartInputDataLJFF = C199875132g.LJFF(aweme, null);
            OnePlaytimePredictConfig model3 = adQuickSlideStyleConfig.getModel();
            if (model3 != null && (sceneConfig = model3.getSceneConfig()) != null) {
                scene3 = sceneConfig.getScene();
            }
            iSmartPlaytimePredictService.predict(scene3, smartInputDataLJFF, new C136I() { // from class: X.13Dn
                @Override // X.C136I
                public final void LIZ(boolean z, int i, SmartOutputData smartOutputData) {
                    String scene4;
                    String creativeIdStr2;
                    SmartSceneConfig sceneConfig4;
                    String label;
                    String scene5;
                    String creativeIdStr3;
                    String label2;
                    SmartSceneConfig sceneConfig5;
                    List<AdLynxContainerModel> adLynxContainerModel2;
                    List<AdLynxContainerModel> adLynxContainerModel3;
                    JsonObject jsonObject;
                    String lynxRawData;
                    String scene6;
                    String creativeIdStr4;
                    String strJoinToString$default;
                    SmartSceneConfig sceneConfig6;
                    Map<String, CardStruct> cardInfos2;
                    String str2 = "";
                    if (z) {
                        C2074107xg c2074107xg = null;
                        if (smartOutputData != null) {
                            label = smartOutputData.getLabel();
                        } else {
                            label = null;
                        }
                        if (Intrinsics.areEqual(label, "fast")) {
                            C20016913Do c20016913Do = C20016913Do.LIZ;
                            Aweme aweme2 = aweme;
                            AdQuickSlideStyleConfig adQuickSlideStyleConfig3 = adQuickSlideStyleConfig;
                            c20016913Do.getClass();
                            AwemeRawAd awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme2);
                            if (awemeRawAdLIZIZ5 != null) {
                                adLynxContainerModel2 = awemeRawAdLIZIZ5.getAdLynxContainerModel();
                            } else {
                                adLynxContainerModel2 = null;
                            }
                            AdLynxContainerModel adLynxContainerModelLIZ2 = C20016913Do.LIZ(adLynxContainerModel2);
                            ArrayList arrayList = new ArrayList();
                            if (adLynxContainerModelLIZ2 != null && adLynxContainerModelLIZ2.getQuickSlide()) {
                                adLynxContainerModelLIZ2.setLynxType(13);
                                adLynxContainerModelLIZ2.setRefer("card_quick_slide");
                                AwemeRawAd awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(aweme2);
                                if (awemeRawAdLIZIZ6 != null && (cardInfos2 = awemeRawAdLIZIZ6.getCardInfos()) != null) {
                                    cardInfos2.remove("3");
                                }
                                arrayList.add("mix_card");
                            } else {
                                AwemeRawAd awemeRawAdLIZIZ7 = AwemeRawAdExtensions.LIZIZ(aweme2);
                                if (awemeRawAdLIZIZ7 != null) {
                                    adLynxContainerModel3 = awemeRawAdLIZIZ7.getAdLynxContainerModel();
                                } else {
                                    adLynxContainerModel3 = null;
                                }
                                AdLynxContainerModel adLynxContainerModelLIZ3 = C1567550qmk.LIZ(adLynxContainerModel3);
                                if (adLynxContainerModelLIZ3 != null) {
                                    adLynxContainerModelLIZ3.setFastSlideBind(true);
                                    String quickSlideParams = adLynxContainerModelLIZ3.getQuickSlideParams();
                                    if (quickSlideParams != null) {
                                        c2074107xg = (C2074107xg) GsonUtil.fromJson(quickSlideParams, C2074107xg.class);
                                    }
                                }
                                if (c2074107xg != null) {
                                    adLynxContainerModelLIZ3.setShowButtonSeconds(c2074107xg.LIZJ());
                                }
                                try {
                                    JsonParser jsonParser = new JsonParser();
                                    if (adLynxContainerModelLIZ3 == null || (lynxRawData = adLynxContainerModelLIZ3.getLynxRawData()) == null) {
                                        lynxRawData = "{}";
                                    }
                                    jsonObject = jsonParser.parse(lynxRawData).getAsJsonObject();
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.f.cli.ai.adq1", "adjadcom2sti", "java/lang/Exception", ProfileManager.VERSION);
                                    jsonObject = new JsonObject();
                                }
                                if (jsonObject.has("mixed_area_info") && c2074107xg != null) {
                                    JsonObject asJsonObject = jsonObject.get("mixed_area_info").getAsJsonObject();
                                    asJsonObject.addProperty("show_button_seconds", Integer.valueOf(c2074107xg.LIZJ()));
                                    asJsonObject.addProperty("show_button_color_seconds", Integer.valueOf(c2074107xg.LIZIZ()));
                                    asJsonObject.addProperty("switch_style_seconds", Integer.valueOf(c2074107xg.LIZLLL()));
                                }
                                if (adLynxContainerModelLIZ3 != null) {
                                    adLynxContainerModelLIZ3.setLynxRawData(jsonObject.toString());
                                }
                                arrayList.add("ad_feed_mix_card");
                            }
                            OnePlaytimePredictConfig model4 = adQuickSlideStyleConfig3.getModel();
                            if (model4 == null || (sceneConfig6 = model4.getSceneConfig()) == null || (scene6 = sceneConfig6.getScene()) == null) {
                                scene6 = "";
                            }
                            Pair[] pairArr2 = new Pair[3];
                            String aid2 = aweme2.getAid();
                            if (aid2 == null) {
                                aid2 = "";
                            }
                            pairArr2[0] = TuplesKt.to("aid", aid2);
                            AwemeRawAd awemeRawAdLIZIZ8 = AwemeRawAdExtensions.LIZIZ(aweme2);
                            if (awemeRawAdLIZIZ8 == null || (creativeIdStr4 = awemeRawAdLIZIZ8.getCreativeIdStr()) == null) {
                                creativeIdStr4 = "";
                            }
                            pairArr2[1] = TuplesKt.to("cid", creativeIdStr4);
                            if (arrayList.isEmpty()) {
                                strJoinToString$default = "";
                            } else {
                                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                            }
                            pairArr2[2] = TuplesKt.to("refers", strJoinToString$default);
                            C20016913Do.LIZJ("do_result", scene6, MapsKt__MapsKt.mapOf(pairArr2));
                        } else {
                            C20016913Do c20016913Do2 = C20016913Do.LIZ;
                            Aweme aweme3 = aweme;
                            c20016913Do2.getClass();
                            C20016913Do.LIZIZ(aweme3);
                        }
                        C20016913Do c20016913Do3 = C20016913Do.LIZ;
                        OnePlaytimePredictConfig model5 = adQuickSlideStyleConfig.getModel();
                        if (model5 == null || (sceneConfig5 = model5.getSceneConfig()) == null || (scene5 = sceneConfig5.getScene()) == null) {
                            scene5 = "";
                        }
                        Pair[] pairArr3 = new Pair[3];
                        String aid3 = aweme.getAid();
                        if (aid3 == null) {
                            aid3 = "";
                        }
                        pairArr3[0] = TuplesKt.to("aid", aid3);
                        AwemeRawAd awemeRawAdLIZIZ9 = AwemeRawAdExtensions.LIZIZ(aweme);
                        if (awemeRawAdLIZIZ9 == null || (creativeIdStr3 = awemeRawAdLIZIZ9.getCreativeIdStr()) == null) {
                            creativeIdStr3 = "";
                        }
                        pairArr3[1] = TuplesKt.to("cid", creativeIdStr3);
                        if (smartOutputData != null && (label2 = smartOutputData.getLabel()) != null) {
                            str2 = label2;
                        }
                        pairArr3[2] = TuplesKt.to("result", str2);
                        Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr3);
                        c20016913Do3.getClass();
                        C20016913Do.LIZJ("request_success", scene5, mapMapOf);
                        return;
                    }
                    C20016913Do c20016913Do4 = C20016913Do.LIZ;
                    Aweme aweme4 = aweme;
                    c20016913Do4.getClass();
                    C20016913Do.LIZIZ(aweme4);
                    OnePlaytimePredictConfig model6 = adQuickSlideStyleConfig.getModel();
                    if (model6 == null || (sceneConfig4 = model6.getSceneConfig()) == null || (scene4 = sceneConfig4.getScene()) == null) {
                        scene4 = "";
                    }
                    Pair[] pairArr4 = new Pair[3];
                    String aid4 = aweme.getAid();
                    if (aid4 == null) {
                        aid4 = "";
                    }
                    pairArr4[0] = TuplesKt.to("aid", aid4);
                    AwemeRawAd awemeRawAdLIZIZ10 = AwemeRawAdExtensions.LIZIZ(aweme);
                    if (awemeRawAdLIZIZ10 != null && (creativeIdStr2 = awemeRawAdLIZIZ10.getCreativeIdStr()) != null) {
                        str2 = creativeIdStr2;
                    }
                    pairArr4[1] = TuplesKt.to("cid", str2);
                    pairArr4[2] = TuplesKt.to("err_code", String.valueOf(i));
                    C20016913Do.LIZJ("request_failed", scene4, MapsKt__MapsKt.mapOf(pairArr4));
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdQuickSlideService
    public final void LIZIZ(final Aweme aweme, final Function1<? super Integer, Unit> successCallback, final Function0<Unit> errorCallback) {
        String scene;
        SmartSceneConfig sceneConfig;
        String creativeIdStr;
        SmartSceneConfig sceneConfig2;
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(errorCallback, "errorCallback");
        if (aweme.isAd() && !CommonAdDataBaseUtils.LJJJ(aweme)) {
            final C20016513Dk adQuickSlideCardPreloadConfig = AdQuickSlideCardPreloadExp.INSTANCE.getAdQuickSlideCardPreloadConfig();
            String scene2 = null;
            if (adQuickSlideCardPreloadConfig != null) {
                final Integer numLIZIZ = adQuickSlideCardPreloadConfig.LIZIZ();
                if (adQuickSlideCardPreloadConfig != null && adQuickSlideCardPreloadConfig.LIZ() && numLIZIZ != null) {
                    if (!C1251490iYy.LIZ) {
                        C1251490iYy.LIZ = true;
                        Task.callInBackground(CallableC20016413Dj.a);
                        errorCallback.invoke();
                        return;
                    }
                    OnePlaytimePredictConfig onePlaytimePredictConfigLIZJ = adQuickSlideCardPreloadConfig.LIZJ();
                    String str = "";
                    if (onePlaytimePredictConfigLIZJ == null || (sceneConfig2 = onePlaytimePredictConfigLIZJ.getSceneConfig()) == null || (scene = sceneConfig2.getScene()) == null) {
                        scene = "";
                    }
                    Pair[] pairArr = new Pair[2];
                    String aid = aweme.getAid();
                    if (aid == null) {
                        aid = "";
                    }
                    pairArr[0] = TuplesKt.to("aid", aid);
                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                    if (awemeRawAdLIZIZ != null && (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) != null) {
                        str = creativeIdStr;
                    }
                    pairArr[1] = TuplesKt.to("cid", str);
                    C1251490iYy.LIZ("start_request", scene, MapsKt__MapsKt.mapOf(pairArr));
                    SmartInputData smartInputDataLJFF = C199875132g.LJFF(aweme, null);
                    SmartPlaytimePredictService.Companion.getClass();
                    ISmartPlaytimePredictService iSmartPlaytimePredictService = C136J.LIZ;
                    OnePlaytimePredictConfig onePlaytimePredictConfigLIZJ2 = adQuickSlideCardPreloadConfig.LIZJ();
                    if (onePlaytimePredictConfigLIZJ2 != null && (sceneConfig = onePlaytimePredictConfigLIZJ2.getSceneConfig()) != null) {
                        scene2 = sceneConfig.getScene();
                    }
                    iSmartPlaytimePredictService.predict(scene2, smartInputDataLJFF, new C136I() { // from class: X.13Dl
                        @Override // X.C136I
                        public final void LIZ(boolean z, int i, SmartOutputData smartOutputData) {
                            String scene3;
                            String creativeIdStr2;
                            SmartSceneConfig sceneConfig3;
                            String scene4;
                            String creativeIdStr3;
                            String label;
                            String label2;
                            String scene5;
                            String creativeIdStr4;
                            SmartSceneConfig sceneConfig4;
                            SmartSceneConfig sceneConfig5;
                            String str2 = "";
                            if (z) {
                                OnePlaytimePredictConfig onePlaytimePredictConfigLIZJ3 = adQuickSlideCardPreloadConfig.LIZJ();
                                if (onePlaytimePredictConfigLIZJ3 == null || (sceneConfig5 = onePlaytimePredictConfigLIZJ3.getSceneConfig()) == null || (scene4 = sceneConfig5.getScene()) == null) {
                                    scene4 = "";
                                }
                                Pair[] pairArr2 = new Pair[3];
                                String aid2 = aweme.getAid();
                                if (aid2 == null) {
                                    aid2 = "";
                                }
                                pairArr2[0] = TuplesKt.to("aid", aid2);
                                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                                if (awemeRawAdLIZIZ2 == null || (creativeIdStr3 = awemeRawAdLIZIZ2.getCreativeIdStr()) == null) {
                                    creativeIdStr3 = "";
                                }
                                pairArr2[1] = TuplesKt.to("cid", creativeIdStr3);
                                if (smartOutputData == null || (label = smartOutputData.getLabel()) == null) {
                                    label = "";
                                }
                                pairArr2[2] = TuplesKt.to("result", label);
                                C1251490iYy.LIZ("request_success", scene4, MapsKt__MapsKt.mapOf(pairArr2));
                                if (smartOutputData != null) {
                                    label2 = smartOutputData.getLabel();
                                } else {
                                    label2 = null;
                                }
                                if (Intrinsics.areEqual(label2, "fast")) {
                                    successCallback.invoke(numLIZIZ);
                                    OnePlaytimePredictConfig onePlaytimePredictConfigLIZJ4 = adQuickSlideCardPreloadConfig.LIZJ();
                                    if (onePlaytimePredictConfigLIZJ4 == null || (sceneConfig4 = onePlaytimePredictConfigLIZJ4.getSceneConfig()) == null || (scene5 = sceneConfig4.getScene()) == null) {
                                        scene5 = "";
                                    }
                                    Pair[] pairArr3 = new Pair[2];
                                    String aid3 = aweme.getAid();
                                    if (aid3 == null) {
                                        aid3 = "";
                                    }
                                    pairArr3[0] = TuplesKt.to("aid", aid3);
                                    AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
                                    if (awemeRawAdLIZIZ3 != null && (creativeIdStr4 = awemeRawAdLIZIZ3.getCreativeIdStr()) != null) {
                                        str2 = creativeIdStr4;
                                    }
                                    pairArr3[1] = TuplesKt.to("cid", str2);
                                    C1251490iYy.LIZ("do_result", scene5, MapsKt__MapsKt.mapOf(pairArr3));
                                    return;
                                }
                                errorCallback.invoke();
                                return;
                            }
                            errorCallback.invoke();
                            OnePlaytimePredictConfig onePlaytimePredictConfigLIZJ5 = adQuickSlideCardPreloadConfig.LIZJ();
                            if (onePlaytimePredictConfigLIZJ5 == null || (sceneConfig3 = onePlaytimePredictConfigLIZJ5.getSceneConfig()) == null || (scene3 = sceneConfig3.getScene()) == null) {
                                scene3 = "";
                            }
                            Pair[] pairArr4 = new Pair[3];
                            String aid4 = aweme.getAid();
                            if (aid4 == null) {
                                aid4 = "";
                            }
                            pairArr4[0] = TuplesKt.to("aid", aid4);
                            AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
                            if (awemeRawAdLIZIZ4 != null && (creativeIdStr2 = awemeRawAdLIZIZ4.getCreativeIdStr()) != null) {
                                str2 = creativeIdStr2;
                            }
                            pairArr4[1] = TuplesKt.to("cid", str2);
                            pairArr4[2] = TuplesKt.to("err_code", String.valueOf(i));
                            C1251490iYy.LIZ("request_failed", scene3, MapsKt__MapsKt.mapOf(pairArr4));
                        }
                    });
                    return;
                }
            }
            errorCallback.invoke();
        }
    }
}
