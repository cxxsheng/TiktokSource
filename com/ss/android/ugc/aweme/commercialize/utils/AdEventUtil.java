package com.ss.android.ugc.aweme.commercialize.utils;

import X.C09E0;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.commercialize.model.AdEventData;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class AdEventUtil {
    public static final AdEventUtil INSTANCE = new AdEventUtil();

    public final void updateAnchorInfoFromLynRawData(Aweme aweme) throws JSONException {
        AwemeRawAd awemeRawAdLIZIZ;
        List<AdLynxContainerModel> adLynxContainerModel;
        if (aweme != null) {
            try {
                if (aweme.getAnchorInfo() != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (adLynxContainerModel = awemeRawAdLIZIZ.getAdLynxContainerModel()) != null) {
                    for (AdLynxContainerModel adLynxContainerModel2 : adLynxContainerModel) {
                        String lynxRawData = adLynxContainerModel2.getLynxRawData();
                        if (StringExtKt.isNotNullOrEmpty(lynxRawData)) {
                            JSONObject jSONObject = new JSONObject(lynxRawData);
                            jSONObject.put("anchor_info", FastJSONObject.anyToJSONObject(C09E0.LIZ(), aweme.getAnchorInfo()));
                            adLynxContainerModel2.setLynxRawData(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        }
                    }
                }
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.ade", "uanciflyn1rad", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AwemeRawAd LIZIZ(DynamicPatch dynamicPatch) {
        AwemeRawAd awemeRawAdLIZIZ;
        T t2 = 0;
        Long lValueOf = null;
        t2 = 0;
        if (dynamicPatch == null) {
            return null;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        List<Aweme> awemeList = dynamicPatch.getAwemeList();
        if (awemeList != null) {
            for (Aweme aweme : awemeList) {
                if (aweme.isAd() || AwemeRawAdExtensions.LIZIZ(aweme) != null) {
                    return AwemeRawAdExtensions.LIZIZ(aweme);
                }
            }
        }
        try {
            String rawData = dynamicPatch.getRawData();
            if (rawData != null) {
                if (!StringsKt__StringsKt.contains$default((CharSequence) rawData, (CharSequence) "raw_ad_data", false, 2, (Object) null)) {
                    return null;
                }
                Object objFromJson = C09E0.LIZ().fromJson(rawData, JsonElement.class);
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                JSONObject jSONObject = FormatExtensionKtKt.toJSONObject(objFromJson);
                if (jSONObject.has("aweme_info")) {
                    Aweme aweme2 = (Aweme) C09E0.LIZ().fromJson(jSONObject.optString("aweme_info"), Aweme.class);
                    if (aweme2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
                        if (awemeRawAdLIZIZ.getCreativeId() == null) {
                            AdEventData adEventData = awemeRawAdLIZIZ.getAdEventData();
                            if (adEventData != null) {
                                lValueOf = Long.valueOf(adEventData.getCreativeId());
                            }
                            awemeRawAdLIZIZ.setCreativeId(lValueOf);
                        }
                        t2 = awemeRawAdLIZIZ;
                    }
                    objectRef.element = t2;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.ade", "glyawraadfoitdel", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return (AwemeRawAd) objectRef.element;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b0 A[Catch: Exception -> 0x00cd, TryCatch #1 {Exception -> 0x00cd, blocks: (B:41:0x00aa, B:43:0x00b0, B:45:0x00c2, B:47:0x00c8), top: B:60:0x00aa }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.feed.model.AwemeRawAd getLynxAwemeRawAd(com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch r9) {
        /*
            r8 = this;
            java.lang.String r7 = "raw_ad_data"
            r5 = 0
            if (r9 != 0) goto L6
            return r5
        L6:
            java.util.List r0 = r9.getAwemeList()
            if (r0 == 0) goto L2f
            java.util.Iterator r2 = r0.iterator()
        L10:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2f
            java.lang.Object r1 = r2.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r1
            if (r1 == 0) goto L10
            boolean r0 = r1.isAd()
            if (r0 != 0) goto L2a
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r1)
            if (r0 == 0) goto L10
        L2a:
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r1)
            return r0
        L2f:
            com.ss.android.ugc.aweme.ad.search.experiment.SearchLynxBindOptimisationExperiment r0 = com.ss.android.ugc.aweme.ad.search.experiment.SearchLynxBindOptimisationExperiment.INSTANCE
            boolean r0 = r0.getValue()
            if (r0 == 0) goto L44
            androidx.collection.RenamedLruCache<com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch, com.ss.android.ugc.aweme.feed.model.AwemeRawAd> r0 = X.C0YOY.LIZ
            androidx.collection.RenamedLruCache<com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch, com.ss.android.ugc.aweme.feed.model.AwemeRawAd> r0 = X.C0YOY.LIZ
            java.lang.Object r0 = r0.get(r9)
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = (com.ss.android.ugc.aweme.feed.model.AwemeRawAd) r0
            if (r0 == 0) goto L44
            return r0
        L44:
            java.lang.String r4 = r9.getRawData()     // Catch: java.lang.Exception -> Ld0
            if (r4 == 0) goto Le1
            r3 = 2
            r1 = 0
            boolean r0 = kotlin.text.StringsKt.contains$default(r4, r7, r1, r3, r5)     // Catch: java.lang.Exception -> Ld0
            java.lang.String r6 = "ad_module_info"
            java.lang.String r2 = "ad_data"
            if (r0 != 0) goto L62
            boolean r0 = kotlin.text.StringsKt.contains$default(r4, r2, r1, r3, r5)     // Catch: java.lang.Exception -> Ld0
            if (r0 != 0) goto L62
            boolean r0 = kotlin.text.StringsKt.contains$default(r4, r6, r1, r3, r5)     // Catch: java.lang.Exception -> Ld0
            if (r0 == 0) goto Le1
        L62:
            com.google.gson.Gson r1 = X.C09E0.LIZ()     // Catch: java.lang.Exception -> Ld0
            java.lang.Class<com.google.gson.JsonElement> r0 = com.google.gson.JsonElement.class
            java.lang.Object r1 = r1.fromJson(r4, r0)     // Catch: java.lang.Exception -> Ld0
            java.lang.String r0 = "fromJson(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> Ld0
            org.json.JSONObject r4 = com.ss.android.ugc.aweme.utils.FormatExtensionKtKt.toJSONObject(r1)     // Catch: java.lang.Exception -> Ld0
            boolean r0 = r4.has(r7)     // Catch: java.lang.Exception -> Ld0
            if (r0 == 0) goto L8e
            java.lang.Object r0 = r4.opt(r7)     // Catch: java.lang.Exception -> Ld0
            java.lang.String r2 = r0.toString()     // Catch: java.lang.Exception -> Ld0
            com.google.gson.Gson r1 = X.C09E0.LIZ()     // Catch: java.lang.Exception -> Ld0
            java.lang.Class<com.ss.android.ugc.aweme.feed.model.AwemeRawAd> r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAd.class
            java.lang.Object r3 = r1.fromJson(r2, r0)     // Catch: java.lang.Exception -> Ld0
            goto La6
        L8e:
            boolean r0 = r4.has(r2)     // Catch: java.lang.Exception -> Ld0
            if (r0 == 0) goto La9
            java.lang.Object r0 = r4.opt(r2)     // Catch: java.lang.Exception -> Ld0
            java.lang.String r2 = r0.toString()     // Catch: java.lang.Exception -> Ld0
            com.google.gson.Gson r1 = X.C09E0.LIZ()     // Catch: java.lang.Exception -> Ld0
            java.lang.Class<com.ss.android.ugc.aweme.feed.model.AwemeRawAd> r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAd.class
            java.lang.Object r3 = r1.fromJson(r2, r0)     // Catch: java.lang.Exception -> Ld0
        La6:
            if (r3 != 0) goto Le0
            goto Laa
        La9:
            r3 = r5
        Laa:
            boolean r0 = r4.has(r6)     // Catch: java.lang.Exception -> Lcd
            if (r0 == 0) goto Le0
            com.google.gson.Gson r2 = X.C09E0.LIZ()     // Catch: java.lang.Exception -> Lcd
            java.lang.String r1 = r4.optString(r6)     // Catch: java.lang.Exception -> Lcd
            java.lang.Class<X.0YOR> r0 = X.C0YOR.class
            java.lang.Object r0 = r2.fromJson(r1, r0)     // Catch: java.lang.Exception -> Lcd
            X.0YOR r0 = (X.C0YOR) r0     // Catch: java.lang.Exception -> Lcd
            if (r0 == 0) goto Le1
            X.0FfZ r0 = r0.LIZ()     // Catch: java.lang.Exception -> Lcd
            if (r0 == 0) goto Le1
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r5 = r0.LIZ()     // Catch: java.lang.Exception -> Lcd
            goto Le1
        Lcd:
            r4 = move-exception
            r5 = r3
            goto Ld1
        Ld0:
            r4 = move-exception
        Ld1:
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.com1.ut.ade"
            java.lang.String r0 = "glyawraad"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            goto Le1
        Le0:
            r5 = r3
        Le1:
            com.ss.android.ugc.aweme.ad.search.experiment.SearchLynxBindOptimisationExperiment r0 = com.ss.android.ugc.aweme.ad.search.experiment.SearchLynxBindOptimisationExperiment.INSTANCE
            boolean r0 = r0.getValue()
            if (r0 == 0) goto Lf2
            if (r5 == 0) goto Lf2
            androidx.collection.RenamedLruCache<com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch, com.ss.android.ugc.aweme.feed.model.AwemeRawAd> r0 = X.C0YOY.LIZ
            androidx.collection.RenamedLruCache<com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch, com.ss.android.ugc.aweme.feed.model.AwemeRawAd> r0 = X.C0YOY.LIZ
            r0.put(r9, r5)
        Lf2:
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r5 = (com.ss.android.ugc.aweme.feed.model.AwemeRawAd) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.utils.AdEventUtil.getLynxAwemeRawAd(com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch):com.ss.android.ugc.aweme.feed.model.AwemeRawAd");
    }

    public final String getAdEventTokenType(AwemeRawAd awemeRawAd, String str) {
        AdEventData adEventData;
        String tokenType;
        if (awemeRawAd != null && (adEventData = awemeRawAd.getAdEventData()) != null && (tokenType = adEventData.getTokenType()) != null && tokenType.length() > 0) {
            return tokenType;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String LIZ(AwemeRawAd awemeRawAd, boolean z) {
        String lynxButtonUrl;
        if (awemeRawAd != null) {
            lynxButtonUrl = awemeRawAd.getLynxButtonUrl();
            List<AdLynxContainerModel> adLynxContainerModel = awemeRawAd.getAdLynxContainerModel();
            if (adLynxContainerModel != null) {
                for (AdLynxContainerModel adLynxContainerModel2 : adLynxContainerModel) {
                    if (adLynxContainerModel2 != null && (adLynxContainerModel2.getLynxType() == 103 || adLynxContainerModel2.getLynxType() == 104)) {
                        lynxButtonUrl = adLynxContainerModel2.getTemplateUrl();
                    }
                }
            }
        } else {
            lynxButtonUrl = null;
        }
        return getChannelBundle(lynxButtonUrl, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0079 A[ADDED_TO_REGION, ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getChannelBundle(java.lang.String r8, boolean r9) {
        /*
            r7 = this;
            r6 = 0
            if (r8 == 0) goto L22
            android.net.Uri r1 = android.net.Uri.parse(r8)     // Catch: java.lang.Throwable -> L2b
            java.lang.String r0 = "channel"
            java.lang.String r2 = r1.getQueryParameter(r0)     // Catch: java.lang.Throwable -> L2b
            java.lang.String r0 = "bundle"
            java.lang.String r1 = r1.getQueryParameter(r0)     // Catch: java.lang.Throwable -> L1e
            if (r1 == 0) goto L1b
            java.lang.String r0 = "/template.js"
            java.lang.String r6 = kotlin.text.StringsKt.removeSuffix(r1, r0)     // Catch: java.lang.Throwable -> L1e
        L1b:
            r5 = r6
            r6 = r2
            goto L23
        L1e:
            r4 = move-exception
            r5 = r6
            r6 = r2
            goto L2d
        L22:
            r5 = r6
        L23:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L29
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L29
            goto L3f
        L29:
            r4 = move-exception
            goto L2d
        L2b:
            r4 = move-exception
            r5 = r6
        L2d:
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.com1.ut.ade"
            java.lang.String r0 = "gcha2bun"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L3f:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r6)
            if (r0 == 0) goto L79
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r5)
            if (r0 == 0) goto L79
            if (r9 == 0) goto L64
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "anchor_"
            r1.<init>(r0)
            r1.append(r6)
            java.lang.String r0 = "|anchor_"
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = r1.toString()
            return r0
        L64:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r6)
            r0 = 124(0x7c, float:1.74E-43)
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = r1.toString()
            return r0
        L79:
            java.lang.String r0 = ""
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.utils.AdEventUtil.getChannelBundle(java.lang.String, boolean):java.lang.String");
    }

    public final String getCardName(int i, Integer num, String str, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append('|');
        sb.append(num);
        sb.append('|');
        sb.append(getChannelBundle(str, z));
        return StringBuilderCache.release(sb);
    }

    public final String getCardName(int i, Integer num, AwemeRawAd awemeRawAd, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append('|');
        sb.append(num);
        sb.append('|');
        sb.append(LIZ(awemeRawAd, z));
        return StringBuilderCache.release(sb);
    }
}
