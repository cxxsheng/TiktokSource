package com.ss.android.ugc.aweme.feed.api.bodyinject.camera;

import X.C1293250jeK;
import X.C1293260jeL;
import X.C787702vg;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.api.bodyinject.FeedApiBodyExt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.ITemplateService;
import com.ss.android.ugc.aweme.services.external.pixelplastic.IPixelPlasticService;
import com.ss.android.ugc.aweme.services.moments.IMomentsService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedEffectBodyExt implements FeedApiBodyExt {
    public static FeedEffectBodyExt LJJIIJ() {
        return new FeedEffectBodyExt();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.api.bodyinject.FeedApiBodyExt
    public final void LJJI(JsonObject json, C1293260jeL recommendApiParam, C1293250jeK feedParams) {
        String effectSdkVersion;
        String cutSameSdkVersion;
        IMomentsService iMomentsServiceMomentsService;
        String effectSdkVersion2;
        String cutSameSdkVersion2;
        IPixelPlasticService iPixelPlasticServicePixelPlasticService;
        String featureBits;
        IMomentsService iMomentsServiceMomentsService2;
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(recommendApiParam, "recommendApiParam");
        Intrinsics.checkNotNullParameter(feedParams, "feedParams");
        if (((Boolean) RecommendFeedSupportEffectParams.LIZ.getValue()).booleanValue()) {
            try {
                String str = "";
                if (((Boolean) RecommendFeedSupportFeatureBits.LIZ.getValue()).booleanValue()) {
                    Integer num = recommendApiParam.LJI;
                    if (num == null || num.intValue() != 0) {
                        Integer num2 = recommendApiParam.LJI;
                        if (num2 == null || num2.intValue() != 4) {
                            Integer num3 = recommendApiParam.LJI;
                            if (num3 == null || num3.intValue() != 17) {
                                IExternalService.Companion companion = IExternalService.Companion;
                                IExternalService orNull = companion.getOrNull();
                                if (orNull == null || (iMomentsServiceMomentsService2 = orNull.momentsService()) == null || (effectSdkVersion2 = iMomentsServiceMomentsService2.getEffectSdkVersion()) == null) {
                                    effectSdkVersion2 = "";
                                }
                                ITemplateService iTemplateService = (ITemplateService) ServiceManagerExt.getOrNull(ITemplateService.class);
                                if (iTemplateService == null || (cutSameSdkVersion2 = iTemplateService.getCutSameSdkVersion()) == null) {
                                    cutSameSdkVersion2 = "";
                                }
                                IExternalService orNull2 = companion.getOrNull();
                                if (orNull2 != null && (iPixelPlasticServicePixelPlasticService = orNull2.pixelPlasticService()) != null && (featureBits = iPixelPlasticServicePixelPlasticService.getFeatureBits()) != null) {
                                    str = featureBits;
                                }
                                json.addProperty("effect_sdk_version", effectSdkVersion2);
                                json.addProperty("cut_same_sdk_version", cutSameSdkVersion2);
                                json.addProperty("feature_bits", str);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                IExternalService orNull3 = IExternalService.Companion.getOrNull();
                if (orNull3 == null || (iMomentsServiceMomentsService = orNull3.momentsService()) == null || (effectSdkVersion = iMomentsServiceMomentsService.getEffectSdkVersion()) == null) {
                    effectSdkVersion = "";
                }
                ITemplateService iTemplateService2 = (ITemplateService) ServiceManagerExt.getOrNull(ITemplateService.class);
                if (iTemplateService2 != null && (cutSameSdkVersion = iTemplateService2.getCutSameSdkVersion()) != null) {
                    str = cutSameSdkVersion;
                }
                json.addProperty("effect_sdk_version", effectSdkVersion);
                json.addProperty("cut_same_sdk_version", str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.api.bod1.cam1.fee207", "apar2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
