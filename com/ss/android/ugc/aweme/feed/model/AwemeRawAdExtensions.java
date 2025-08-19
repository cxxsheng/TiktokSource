package com.ss.android.ugc.aweme.feed.model;

import X.C399650Fey;
import X.C405150Fnq;
import X.InterfaceC891803Tt;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.StyleTemplate;
import com.ss.android.mannor_data.model.styletemplatemodel.TemplateData;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.model.CommentStruct;
import com.ss.android.ugc.aweme.commercialize.model.SearchData;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AwemeRawAdExtensions {
    public static final boolean LJIIIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ = LIZIZ(aweme);
        if (awemeRawAdLIZIZ == null || !awemeRawAdLIZIZ.isFeedPlayable()) {
            return false;
        }
        return true;
    }

    public static final boolean LJIILLIIL(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ = LIZIZ(aweme);
        if (awemeRawAdLIZIZ == null || !awemeRawAdLIZIZ.isInteractiveVideo()) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIZILJ(String str) {
        if (str != null && str.length() > 0) {
            return true;
        }
        return false;
    }

    public static final AwemeRawAd LIZIZ(Aweme aweme) {
        Object objLIZ;
        if (aweme != null) {
            objLIZ = C399650Fey.LIZ(aweme);
            if (objLIZ != null && !(objLIZ instanceof AwemeRawAd)) {
                ApmAgent.monitorEvent("awemerawad_error", null, null, null);
                return null;
            }
        } else {
            objLIZ = null;
        }
        return (AwemeRawAd) objLIZ;
    }

    public static final String LIZJ(Aweme aweme) {
        String creativeIdStr;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        AwemeRawAd awemeRawAdLIZIZ = LIZIZ(aweme);
        if (awemeRawAdLIZIZ == null || (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) == null) {
            return "";
        }
        return creativeIdStr;
    }

    public static final boolean LIZLLL(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        List<String> lokiComponents;
        if (aweme == null || !aweme.isAd() || (awemeRawAdLIZIZ = LIZIZ(aweme)) == null || (lokiComponents = awemeRawAdLIZIZ.getLokiComponents()) == null || lokiComponents.size() <= 0) {
            return false;
        }
        return true;
    }

    public static final List<String> LJFF(Aweme aweme) {
        UrlModel clickTrackUrlList;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        AwemeRawAd awemeRawAdLIZIZ = LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && (clickTrackUrlList = awemeRawAdLIZIZ.getClickTrackUrlList()) != null) {
            return clickTrackUrlList.getUrlList();
        }
        return null;
    }

    public static final boolean LJI(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme == null || !aweme.isAd() || (awemeRawAdLIZIZ = LIZIZ(aweme)) == null || !awemeRawAdLIZIZ.isAdxCoinLiveAd()) {
            return false;
        }
        return true;
    }

    public static final boolean LJII(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        if (!aweme.isAd() || (awemeRawAdLIZIZ = LIZIZ(aweme)) == null || !awemeRawAdLIZIZ.isAppAd()) {
            return false;
        }
        return true;
    }

    public static final boolean LJIJ(Aweme aweme) {
        List<ImageUrlStruct> list;
        ImageUrlStruct imageUrlStruct;
        if (aweme == null || !LJIIJ(aweme) || (list = aweme.images) == null || (imageUrlStruct = list.get(0)) == null || imageUrlStruct.video == null) {
            return false;
        }
        return true;
    }

    public static final CommentStruct getAdCommentStruct(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        AwemeRawAd awemeRawAdLIZIZ = LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null) {
            return awemeRawAdLIZIZ.getCommentArea();
        }
        return null;
    }

    public static final boolean LJIIJ(Aweme aweme) {
        List<ImageUrlStruct> list;
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme == null || !aweme.isMultiImage() || (list = aweme.images) == null || list.size() <= 0 || !aweme.isAd() || (awemeRawAdLIZIZ = LIZIZ(aweme)) == null || !awemeRawAdLIZIZ.isHardAd()) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIL(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        StyleTemplate styleTemplate;
        Map<String, ComponentData> componentDataMap;
        ComponentData componentData;
        if (aweme == null || (awemeRawAdLIZIZ = LIZIZ(aweme)) == null || (styleTemplate = awemeRawAdLIZIZ.styleTemplate) == null || (componentDataMap = styleTemplate.getComponentDataMap()) == null || (componentData = componentDataMap.get("1275")) == null || !componentData.getMannorEnable()) {
            return false;
        }
        return true;
    }

    public static final boolean LJIILIIL(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        StyleTemplate styleTemplate;
        Map<String, ComponentData> componentDataMap;
        ComponentData componentData;
        if (aweme == null || (awemeRawAdLIZIZ = LIZIZ(aweme)) == null || (styleTemplate = awemeRawAdLIZIZ.styleTemplate) == null || (componentDataMap = styleTemplate.getComponentDataMap()) == null || (componentData = componentDataMap.get("1270")) == null || !componentData.getMannorEnable()) {
            return false;
        }
        return true;
    }

    public static final boolean LJIILJJIL(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        StyleTemplate styleTemplate;
        Map<String, ComponentData> componentDataMap;
        ComponentData componentData;
        if (aweme == null || (awemeRawAdLIZIZ = LIZIZ(aweme)) == null || (styleTemplate = awemeRawAdLIZIZ.styleTemplate) == null || (componentDataMap = styleTemplate.getComponentDataMap()) == null || (componentData = componentDataMap.get("1282")) == null || !componentData.getMannorEnable()) {
            return false;
        }
        return true;
    }

    public static final boolean LJIILL(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        StyleTemplate styleTemplate;
        Map<String, ComponentData> componentDataMap;
        ComponentData componentData;
        if (aweme == null || (awemeRawAdLIZIZ = LIZIZ(aweme)) == null || (styleTemplate = awemeRawAdLIZIZ.styleTemplate) == null || (componentDataMap = styleTemplate.getComponentDataMap()) == null || (componentData = componentDataMap.get("1256")) == null || !componentData.getMannorEnable()) {
            return false;
        }
        return true;
    }

    public static final boolean getHasAdFeedbackTags(AwemeRawAd awemeRawAd) {
        List<AdFeedbackCategoryTag> adNewFeedbackTags;
        Intrinsics.checkNotNullParameter(awemeRawAd, "<this>");
        List<AdFeedbackTag> adFeedbackTags = awemeRawAd.getAdFeedbackTags();
        if ((adFeedbackTags == null || adFeedbackTags.isEmpty()) && ((adNewFeedbackTags = awemeRawAd.getAdNewFeedbackTags()) == null || adNewFeedbackTags.isEmpty())) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIIIZZ(Aweme aweme) {
        String strLJI;
        SearchData searchAdData;
        List<AdQpons> adQpons;
        AdQpons adQpons2;
        SearchData searchAdData2;
        List<AdQpons> adQpons3;
        AdQpons adQpons4;
        AwemeRawAd awemeRawAdLIZIZ = LIZIZ(aweme);
        String strLJ = null;
        if (awemeRawAdLIZIZ != null && (searchAdData2 = awemeRawAdLIZIZ.getSearchAdData()) != null && (adQpons3 = searchAdData2.getAdQpons()) != null && (adQpons4 = (AdQpons) CollectionsKt___CollectionsKt.firstOrNull((List) adQpons3)) != null) {
            strLJI = adQpons4.LJI();
        } else {
            strLJI = null;
        }
        if (LJIIZILJ(strLJI)) {
            AwemeRawAd awemeRawAdLIZIZ2 = LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null && (searchAdData = awemeRawAdLIZIZ2.getSearchAdData()) != null && (adQpons = searchAdData.getAdQpons()) != null && (adQpons2 = (AdQpons) CollectionsKt___CollectionsKt.firstOrNull((List) adQpons)) != null) {
                strLJ = adQpons2.LJ();
            }
            if (LJIIZILJ(strLJ)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJIIJJI(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        StyleTemplate styleTemplate;
        AwemeRawAd awemeRawAdLIZIZ2;
        StyleTemplate styleTemplate2;
        Map<String, ComponentData> componentDataMap;
        MannorComponentCheckOptimization.INSTANCE.getClass();
        if (MannorComponentCheckOptimization.LIZ()) {
            if (aweme != null && (awemeRawAdLIZIZ2 = LIZIZ(aweme)) != null && (styleTemplate2 = awemeRawAdLIZIZ2.styleTemplate) != null && (componentDataMap = styleTemplate2.getComponentDataMap()) != null) {
                Iterator<Map.Entry<String, ComponentData>> it = componentDataMap.entrySet().iterator();
                while (it.hasNext()) {
                    if (it.next().getValue().getMannorEnable()) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        }
        if (aweme != null && (awemeRawAdLIZIZ = LIZIZ(aweme)) != null && (styleTemplate = awemeRawAdLIZIZ.styleTemplate) != null) {
            return AwemeRawAdMigrationUtils.LIZJ(styleTemplate, "1282", "1253", "1254", "1269", "1271", "1274", "1281", "1256", "1270", "1275", "2837", "2838", "2923", "107", "3457");
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0012 A[Catch: all -> 0x0081, TryCatch #0 {all -> 0x0081, blocks: (B:4:0x000c, B:7:0x0017, B:9:0x0023, B:11:0x0029, B:26:0x006e, B:29:0x0079, B:25:0x0064, B:30:0x007c, B:6:0x0012, B:17:0x0036, B:19:0x003c, B:22:0x0055, B:23:0x005b), top: B:36:0x000c, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r12) {
        /*
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/lang/Throwable"
            java.lang.String r5 = "ecpistr2"
            java.lang.String r4 = "c.s.a.u.aw.f.mo.awe35"
            java.lang.String r11 = ""
            if (r12 == 0) goto L12
            org.json.JSONObject r9 = r12.getEcomPitayaJSONObject()     // Catch: java.lang.Throwable -> L81
            if (r9 != 0) goto L17
        L12:
            org.json.JSONObject r9 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L81
            r9.<init>()     // Catch: java.lang.Throwable -> L81
        L17:
            com.ss.android.ugc.aweme.feed.model.EcomAdvertisementSettings r0 = com.ss.android.ugc.aweme.feed.model.EcomAdvertisementSettings.INSTANCE     // Catch: java.lang.Throwable -> L81
            r0.getClass()     // Catch: java.lang.Throwable -> L81
            com.ss.android.ugc.aweme.feed.model.NonClosedEcomConfig r0 = com.ss.android.ugc.aweme.feed.model.EcomAdvertisementSettings.LIZ()     // Catch: java.lang.Throwable -> L81
            r10 = 1
            if (r0 == 0) goto L31
            java.lang.Integer r0 = r0.getSwitch()     // Catch: java.lang.Throwable -> L81
            if (r0 == 0) goto L31
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L81
            if (r0 != r10) goto L31
            r0 = 1
            goto L32
        L31:
            r0 = 0
        L32:
            if (r0 == 0) goto L7c
            if (r12 == 0) goto L5b
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r8 = LIZIZ(r12)     // Catch: java.lang.Throwable -> L63
            if (r8 == 0) goto L5b
            java.lang.String r3 = "ad_info"
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L63
            r2.<init>()     // Catch: java.lang.Throwable -> L63
            java.lang.String r1 = "ad_id"
            java.lang.Long r0 = r8.getAdId()     // Catch: java.lang.Throwable -> L63
            r2.put(r1, r0)     // Catch: java.lang.Throwable -> L63
            java.lang.String r1 = "non_closed_loop"
            boolean r0 = com.ss.android.ugc.aweme.feed.model.EcomAdvertisementSettings.LIZIZ(r8)     // Catch: java.lang.Throwable -> L63
            if (r0 != 0) goto L55
            r10 = 0
        L55:
            r2.put(r1, r10)     // Catch: java.lang.Throwable -> L63
            r9.put(r3, r2)     // Catch: java.lang.Throwable -> L63
        L5b:
            java.lang.String r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r9)     // Catch: java.lang.Throwable -> L63
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L63
            goto L6e
        L63:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L81
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r0)     // Catch: java.lang.Throwable -> L81
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L81
        L6e:
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r9)     // Catch: java.lang.Throwable -> L81
            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)     // Catch: java.lang.Throwable -> L81
            if (r0 == 0) goto L79
            r2 = r1
        L79:
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L81
            goto L89
        L7c:
            java.lang.String r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r9)     // Catch: java.lang.Throwable -> L81
            goto L89
        L81:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            r2 = r11
        L89:
            if (r2 == 0) goto L8c
            return r2
        L8c:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme):java.lang.String");
    }

    public static final boolean LJ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        StyleTemplate styleTemplate;
        Map<String, ComponentData> componentDataMap;
        Object objCreateFailure;
        Object obj;
        if (aweme != null && (awemeRawAdLIZIZ = LIZIZ(aweme)) != null && (styleTemplate = awemeRawAdLIZIZ.styleTemplate) != null && (componentDataMap = styleTemplate.getComponentDataMap()) != null) {
            Iterator<Map.Entry<String, ComponentData>> it = componentDataMap.entrySet().iterator();
            while (it.hasNext()) {
                ComponentData value = it.next().getValue();
                if (value != null) {
                    Object obj2 = null;
                    if (value.getDataModel() != null) {
                        Object dataModel = value.getDataModel();
                        if (dataModel instanceof TemplateData) {
                            obj2 = dataModel;
                        }
                        obj = (TemplateData) obj2;
                    } else {
                        try {
                            objCreateFailure = (InterfaceC891803Tt) new Gson().fromJson(value.getData(), new TypeToken<TemplateData>() { // from class: com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions$_get_hideMannorNativeButton_$lambda$9$lambda$8$$inlined$getDecodedDataModel$1
                            }.getType());
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mo.awe35", "ghiman2natbut", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (!Result.m1872isFailureimpl(objCreateFailure)) {
                            obj2 = objCreateFailure;
                        }
                        obj = (InterfaceC891803Tt) obj2;
                        value.setDataModel(obj);
                    }
                    TemplateData templateData = (TemplateData) obj;
                    if (templateData != null && templateData.getBlockNativeLearnMoreButton()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final void LJIJI(Aweme aweme, AwemeRawAd awemeRawAd) {
        if (aweme != null) {
            C405150Fnq.LIZJ(aweme, "awemeRawAd", awemeRawAd);
        }
    }
}
