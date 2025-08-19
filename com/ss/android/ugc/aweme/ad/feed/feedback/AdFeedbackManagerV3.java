package com.ss.android.ugc.aweme.ad.feed.feedback;

import X.AbstractC1518490pVc;
import X.C1561650qdE;
import X.C21539619Bf;
import X.InterfaceC1271930j5w;
import X.InterfaceC976940bQ9;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.feed.feedback.AdFeedbackManagerV3;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.feed.model.AdFeedbackTag;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class AdFeedbackManagerV3 implements InterfaceC976940bQ9 {
    public static final AdFeedbackManagerV3 LIZ = new AdFeedbackManagerV3();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(359));
    public static AdFeedbackTag LIZJ;
    public static int LIZLLL;
    public static volatile boolean LJ;

    public static void LIZJ() {
        LIZJ = null;
        LIZLLL = 0;
        LIZLLL().clear();
    }

    public static Keva LIZLLL() {
        return (Keva) LIZIZ.getValue();
    }

    @Override // X.InterfaceC976940bQ9
    public final void LIZIZ() {
        if (LJ) {
            return;
        }
        LJ = true;
        Task.callInBackground(new Callable() { // from class: X.19Be
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                int i;
                String id;
                AdFeedbackManagerV3.LIZ.getClass();
                String str = "";
                String string = AdFeedbackManagerV3.LIZLLL().getString("latest_selected_tag_key", "");
                int i2 = AdFeedbackManagerV3.LIZLLL().getInt("latest_selected_status", 0);
                if (!Intrinsics.areEqual(string, "") || i2 != 0) {
                    AdFeedbackTag adFeedbackTag = (AdFeedbackTag) GsonProtectorUtils.fromJson(GsonUtil.getGson(), string, AdFeedbackTag.class);
                    long j = AdFeedbackManagerV3.LIZLLL().getLong("latest_creative_id_key", 0L);
                    if (j != 0) {
                        String string2 = AdFeedbackManagerV3.LIZLLL().getString("latest_enter_from_key", "");
                        String string3 = AdFeedbackManagerV3.LIZLLL().getString("latest_dislike_type_key", "");
                        if (!TextUtils.isEmpty(string3)) {
                            String string4 = AdFeedbackManagerV3.LIZLLL().getString("latest_log_extra_key", "");
                            if (adFeedbackTag != null ? adFeedbackTag.isPositive() : i2 == 1) {
                                i = 1;
                            } else {
                                i = 0;
                            }
                            String name = null;
                            String string5 = AdFeedbackManagerV3.LIZLLL().getString("latest_top_view_log_extra_key", null);
                            String string6 = AdFeedbackManagerV3.LIZLLL().getString("latest_top_view_creative_id_key", null);
                            String string7 = AdFeedbackManagerV3.LIZLLL().getString("latest_top_view_group_id_key", null);
                            if (i == 0 && string5 != null && string6 != null && string7 != null) {
                                AdLogService.LJI().LIZ("draw_ad", "topview_splash_dislike", string6, string5, string7, null).LJIIIZ();
                            }
                            Long lValueOf = Long.valueOf(j);
                            String[] strArr = new String[1];
                            if (adFeedbackTag != null && (id = adFeedbackTag.getId()) != null) {
                                str = id;
                            }
                            strArr[0] = str;
                            ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(strArr);
                            if (adFeedbackTag != null) {
                                name = adFeedbackTag.getName();
                            }
                            Intrinsics.checkNotNull(string2);
                            Intrinsics.checkNotNull(string3);
                            AdFeedbackManagerV3.LJ(new C21539619Bf(i, lValueOf, name, string4, string2, string3, arrayListArrayListOf));
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJII(AwemeRawAd awemeRawAd) {
        String string;
        Long groupId;
        if (SplashAdServices.getSplashAdService().LJJ(awemeRawAd)) {
            InterfaceC1271930j5w preloadManager = SplashAdServices.getSplashAdService().getPreloadManager();
            String string2 = preloadManager.LJIILIIL(awemeRawAd).toString();
            String strLJ = preloadManager.LJ(awemeRawAd);
            Intrinsics.checkNotNullExpressionValue(strLJ, "getSplashAdLogExtra(...)");
            LIZLLL().storeString("latest_top_view_creative_id_key", string2);
            LIZLLL().storeString("latest_top_view_log_extra_key", strLJ);
            Keva kevaLIZLLL = LIZLLL();
            if (awemeRawAd == null || (groupId = awemeRawAd.getGroupId()) == null || (string = groupId.toString()) == null) {
                string = "0";
            }
            kevaLIZLLL.storeString("latest_top_view_group_id_key", string);
        }
    }

    public static String LJ(C21539619Bf c21539619Bf) throws JSONException {
        String strLJ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("creative_id", c21539619Bf.LIZ);
        jSONObject.put("dislike_id", c21539619Bf.LIZIZ);
        String str = c21539619Bf.LIZJ;
        if (str == null) {
            str = "";
        }
        jSONObject.put("dislike_name", str);
        String str2 = c21539619Bf.LIZLLL;
        if (str2 == null) {
            str2 = "";
        }
        jSONObject.put("log_extra", str2);
        jSONObject.put("enter_method", "long_press");
        jSONObject.put("dislike_ad_type", c21539619Bf.LJFF);
        jSONObject.put("is_positive", c21539619Bf.LJI);
        try {
            C1561650qdE c1561650qdE = new C1561650qdE(AdFeedbackManager.K);
            c1561650qdE.LJFF = "application/json";
            c1561650qdE.LIZJ = true;
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            Charset charsetForName = Charset.forName("UTF-8");
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
            byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(charsetForName);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            c1561650qdE.LJ = bytes;
            AbstractC1518490pVc abstractC1518490pVcLIZIZ = c1561650qdE.LIZIZ();
            if (abstractC1518490pVcLIZIZ != null) {
                strLJ = abstractC1518490pVcLIZIZ.LJ();
            } else {
                strLJ = null;
            }
            return strLJ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.fee2.adf6", "re", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        } finally {
            LIZJ();
        }
    }

    @Override // X.InterfaceC976940bQ9
    public final String LIZ(AwemeRawAd awemeRawAd, String dislikeType) {
        int i;
        int i2;
        String name;
        String id;
        Intrinsics.checkNotNullParameter(dislikeType, "dislikeType");
        String str = "";
        if (awemeRawAd == null || (i = LIZLLL) == 0) {
            return "";
        }
        AdFeedbackTag adFeedbackTag = LIZJ;
        if (adFeedbackTag != null ? adFeedbackTag.isPositive() : i == 1) {
            i2 = 1;
        } else {
            i2 = 0;
            SplashAdServices.getSplashAdService().LJJIIZ(awemeRawAd, "draw_ad", "topview_splash_dislike", null, null);
        }
        Long creativeId = awemeRawAd.getCreativeId();
        String[] strArr = new String[1];
        AdFeedbackTag adFeedbackTag2 = LIZJ;
        if (adFeedbackTag2 != null && (id = adFeedbackTag2.getId()) != null) {
            str = id;
        }
        strArr[0] = str;
        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(strArr);
        AdFeedbackTag adFeedbackTag3 = LIZJ;
        if (adFeedbackTag3 != null) {
            name = adFeedbackTag3.getName();
        } else {
            name = null;
        }
        return LJ(new C21539619Bf(i2, creativeId, name, awemeRawAd.getLogExtra(), "long_press", dislikeType, arrayListArrayListOf));
    }

    public static void LJFF(int i, String enterMethod, String dislikeType, AwemeRawAd awemeRawAd) {
        long jLongValue;
        String logExtra;
        Long creativeId;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(dislikeType, "dislikeType");
        LJ = false;
        LIZLLL = i;
        LJII(awemeRawAd);
        LIZLLL().storeInt("latest_selected_status", i);
        Keva kevaLIZLLL = LIZLLL();
        if (awemeRawAd != null && (creativeId = awemeRawAd.getCreativeId()) != null) {
            jLongValue = creativeId.longValue();
        } else {
            jLongValue = 0;
        }
        kevaLIZLLL.storeLong("latest_creative_id_key", jLongValue);
        Keva kevaLIZLLL2 = LIZLLL();
        if (awemeRawAd != null) {
            logExtra = awemeRawAd.getLogExtra();
        } else {
            logExtra = null;
        }
        kevaLIZLLL2.storeString("latest_log_extra_key", logExtra);
        LIZLLL().storeString("latest_enter_from_key", enterMethod);
        LIZLLL().storeString("latest_dislike_type_key", dislikeType);
    }

    public static void LJI(AdFeedbackTag adFeedbackTag, String enterMethod, String dislikeType, AwemeRawAd awemeRawAd) {
        long jLongValue;
        String logExtra;
        Long creativeId;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(dislikeType, "dislikeType");
        LJ = false;
        LIZJ = adFeedbackTag;
        LJII(awemeRawAd);
        LIZLLL().storeString("latest_selected_tag_key", GsonProtectorUtils.toJson(GsonUtil.getGson(), adFeedbackTag));
        Keva kevaLIZLLL = LIZLLL();
        if (awemeRawAd != null && (creativeId = awemeRawAd.getCreativeId()) != null) {
            jLongValue = creativeId.longValue();
        } else {
            jLongValue = 0;
        }
        kevaLIZLLL.storeLong("latest_creative_id_key", jLongValue);
        Keva kevaLIZLLL2 = LIZLLL();
        if (awemeRawAd != null) {
            logExtra = awemeRawAd.getLogExtra();
        } else {
            logExtra = null;
        }
        kevaLIZLLL2.storeString("latest_log_extra_key", logExtra);
        LIZLLL().storeString("latest_enter_from_key", enterMethod);
        LIZLLL().storeString("latest_dislike_type_key", dislikeType);
    }
}
