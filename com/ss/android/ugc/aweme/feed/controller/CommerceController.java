package com.ss.android.ugc.aweme.feed.controller;

import X.C0YR2;
import X.C1025820cgz;
import X.C1027180cjB;
import X.C1027220cjF;
import X.C1027270cjK;
import X.C1046810dEq;
import X.C1690690tzM;
import X.C16EO;
import X.C1971507h8;
import X.C1994307ko;
import X.C21629419e5;
import X.C562730LvQ;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.commerce.base.json.JsonUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.legou.biz.api.ILegouBizService;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class CommerceController extends C1971507h8 {
    static {
        new Object() { // from class: X.0cjM
        };
    }

    public final boolean LJFF(String str) {
        if (str != null && str.length() > 0) {
            return true;
        }
        return false;
    }

    public final JSONObject LJII(String str) {
        try {
            if (LJFF(str)) {
                return new JSONObject(str);
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.con2.com104", "tjsonobornu", "java/lang/Exception", ProfileManager.VERSION);
            ExceptionMonitor.ensureNotReachHere("json_format_error");
            return null;
        }
    }

    public CommerceController(String str, int i) {
        super(str, i);
    }

    @Override // X.C1971507h8
    public final void LIZIZ(Activity activity, Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (activity == null) {
            C1046810dEq.LIZIZ("ATTACH ACTIVITY == NULL");
        }
        this.a = activity;
        this.b = fragment;
    }

    public final void LJI(C21629419e5 c21629419e5, String str, String str2, String str3, FeedParam feedParam, int i, OnShowHeightChangeListener onShowHeightChangeListener, boolean z, double d, View view, Boolean bool) {
        Object obj;
        Aweme aweme;
        FeedParam feedParamLIZ;
        String tracker;
        JSONObject jSONObject;
        JSONObject jSONObjectLJII;
        String strOptString;
        String strOptString2;
        String strOptString3;
        JSONObject jSONObject2;
        String str4;
        String str5;
        String logExtra;
        String anchorContent;
        String strOptString4;
        String str6;
        Object type;
        JSONObject jSONObjectLIZJ;
        String strOptString5;
        String strOptString6;
        String strOptString7;
        int adType;
        Iterator<String> itKeys;
        String str7;
        String str8;
        String str9;
        String str10;
        HashMap<String, String> map;
        String str11 = str;
        String str12 = str3;
        Activity activity = this.a;
        if (activity == null) {
            return;
        }
        if (c21629419e5 != null) {
            obj = c21629419e5.LIZIZ;
        } else {
            obj = null;
        }
        if (!(obj instanceof Aweme) || (aweme = (Aweme) obj) == null || !aweme.hasPromotion()) {
            return;
        }
        if (aweme.getAuthor() == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ECCommerce , author is null and awemeid is ");
            sb.append(aweme.getAid());
            ExceptionMonitor.ensureNotReachHere(StringBuilderCache.release(sb));
            return;
        }
        if (LJFF(aweme.getAid())) {
            if (feedParam == null) {
                C1994307ko.b.getClass();
                feedParamLIZ = C562730LvQ.LIZ(activity);
            } else {
                feedParamLIZ = feedParam;
            }
            String previousPage = feedParamLIZ.getPreviousPage();
            if (previousPage == null) {
                previousPage = str12;
            }
            if (Intrinsics.areEqual(str12, "xtab_homepage_allpage_single")) {
                previousPage = "homepage_top_tab_allpage_single";
            }
            String str13 = c21629419e5.LJII;
            if (!Intrinsics.areEqual(str12, "xtab_homepage_allpage_single") ? (tracker = feedParamLIZ.getTracker()) != null : !(feedParam == null || (tracker = feedParam.getTracker()) == null)) {
                jSONObject = LJII(tracker);
            } else {
                jSONObject = null;
            }
            String commerceTracker = aweme.getCommerceTracker();
            if (commerceTracker != null) {
                jSONObjectLJII = LJII(commerceTracker);
            } else {
                jSONObjectLJII = null;
            }
            String str14 = "";
            if (jSONObject == null || (strOptString = jSONObject.optString("ecom_entrance_form", "")) == null) {
                strOptString = "";
            }
            if (jSONObject == null || (strOptString2 = jSONObject.optString("ecom_scene_id", "")) == null) {
                strOptString2 = "";
            }
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strOptString2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listSplit$default) {
                String str15 = (String) obj2;
                if (!Intrinsics.areEqual(str15, "1002") && str15.length() > 0) {
                    arrayList.add(obj2);
                }
            }
            arrayList.add("1002");
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            if (Intrinsics.areEqual(str12, "homepage_learn")) {
                jSONObject.put("inner_rank", i);
                if (feedParam == null || (map = feedParam.logExtra) == null || (str10 = map.get("outer_type")) == null) {
                    str10 = "single_column";
                }
                jSONObject.put("outer_type", str10);
            }
            jSONObject.put("ecom_scene_id", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            try {
                String str16 = aweme.recommendInfo;
                if (str16 != null) {
                    jSONObject.put("recommend_info", str16);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.con2.com104", "ofeanccl", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
            JSONObject jSONObjectLJII2 = LJII(feedParamLIZ.getEcParams());
            if (LJFF(feedParamLIZ.getEntranceInfo())) {
                strOptString3 = feedParamLIZ.getEntranceInfo();
            } else {
                strOptString3 = jSONObject.optString("entrance_info", "");
            }
            if (strOptString3 == null || (jSONObject2 = JsonUtilKt.toJsonObject(strOptString3)) == null) {
                jSONObject2 = new JSONObject();
            }
            jSONObject2.put("previous_page", previousPage);
            if (LJFF(jSONObject2.optString("source_method"))) {
                jSONObject2.put("source_method", strOptString);
            }
            if (str13 != null) {
                JSONObject jSONObject3 = new JSONObject(str13);
                jSONObject2.put("anchor_extras_info", str13);
                ILegouBizService iLegouBizServiceLJJIJLIJ = LegouBizServiceDefault.LJJIJLIJ();
                if (iLegouBizServiceLJJIJLIJ != null) {
                    iLegouBizServiceLJJIJLIJ.LJII();
                }
                Object objOpt = jSONObject3.opt("ecom_entrance_form");
                if (objOpt instanceof String) {
                    str4 = (String) objOpt;
                } else {
                    str4 = null;
                }
                if (LJFF(str4)) {
                    Intrinsics.checkNotNull(str4);
                } else {
                    str4 = strOptString;
                }
                Object objOpt2 = jSONObject3.opt("user_type");
                if (objOpt2 instanceof String) {
                    str7 = (String) objOpt2;
                } else {
                    str7 = null;
                }
                Object objOpt3 = jSONObject3.opt("button_name");
                if (objOpt3 instanceof String) {
                    str8 = (String) objOpt3;
                } else {
                    str8 = null;
                }
                Object objOpt4 = jSONObject3.opt("coupon_name");
                if (objOpt4 instanceof String) {
                    str9 = (String) objOpt4;
                } else {
                    str9 = null;
                }
                Object objOpt5 = jSONObject3.opt("opt_code");
                if (objOpt5 instanceof String) {
                    str5 = (String) objOpt5;
                } else {
                    str5 = null;
                }
                if (LJFF(str7)) {
                    jSONObject2.put("user_type", str7);
                }
                if (LJFF(str8)) {
                    jSONObject2.put("button_name", str8);
                }
                if (LJFF(str9)) {
                    jSONObject2.put("coupon_name", str9);
                }
            } else {
                str4 = strOptString;
                str5 = null;
            }
            if (jSONObjectLJII != null && (itKeys = jSONObjectLJII.keys()) != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject2.put(next, jSONObjectLJII.optString(next));
                }
            }
            Iterator<String> itKeys2 = jSONObject.keys();
            if (itKeys2 != null) {
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    if (!Intrinsics.areEqual(next2, "entrance_info")) {
                        jSONObject2.put(next2, jSONObject.optString(next2));
                    }
                    if (TextUtils.equals(next2, "recommend_info") && !TextUtils.isEmpty(aweme.recommendInfo)) {
                        jSONObject2.put(next2, aweme.recommendInfo);
                    }
                    String strOptString8 = jSONObject.optString("enter_from", "");
                    if (strOptString8 == null) {
                        strOptString8 = "";
                    }
                    if (StringsKt__StringsJVMKt.startsWith$default(strOptString8, "order_center", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(strOptString8, "xtab_homepage", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(strOptString8, "guessyoulike_", false, 2, null)) {
                        if (TextUtils.equals(next2, "ecom_entrance_form")) {
                            jSONObject2.remove(next2);
                        }
                    }
                }
            }
            if (!jSONObject2.has("ad_type")) {
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ != null) {
                    adType = awemeRawAdLIZIZ.getAdType();
                } else {
                    adType = 0;
                }
                jSONObject2.put("ad_type", adType);
            }
            if (!jSONObject2.has("draw_order")) {
                jSONObject2.put("draw_order", "" + i);
            }
            if (jSONObject2.has("outflow_order") && !jSONObject2.has("click_order")) {
                jSONObject2.put("click_order", jSONObject.optString("outflow_order", ""));
            }
            String strOptString9 = jSONObject2.optString("log_extra");
            if (strOptString9 == null || strOptString9.length() == 0) {
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ2 != null) {
                    logExtra = awemeRawAdLIZIZ2.getLogExtra();
                } else {
                    logExtra = null;
                }
                jSONObject2.put("log_extra", logExtra);
            }
            if (jSONObjectLJII2 != null && jSONObjectLJII2.optString("is_ec_shopping", "").equals(ProfileManager.VERSION)) {
                Iterator<String> itKeys3 = jSONObjectLJII2.keys();
                while (itKeys3.hasNext()) {
                    String next3 = itKeys3.next();
                    jSONObject2.put(next3, jSONObjectLJII2.optString(next3));
                }
            }
            SimplePromotion promotion = aweme.getPromotion();
            if (promotion != null) {
                anchorContent = promotion.getAnchorContent();
            } else {
                anchorContent = null;
            }
            JSONObject jSONObjectLJII3 = LJII(anchorContent);
            if (jSONObjectLJII3 != null) {
                strOptString4 = jSONObjectLJII3.optString("tag_extra_list");
            } else {
                strOptString4 = null;
            }
            C1027270cjK c1027270cjKLIZIZ = C1027180cjB.LIZIZ(strOptString4);
            String str17 = c1027270cjKLIZIZ.LIZ;
            if (str17 != null) {
                jSONObject2.put("anchor_detail_info", str17);
            }
            String str18 = c1027270cjKLIZIZ.LIZIZ;
            if (str18 != null) {
                jSONObject2.put("sellpoint_bp_video", str18);
            }
            if (c21629419e5.LJJII) {
                str6 = ProfileManager.VERSION;
            } else {
                str6 = "0";
            }
            jSONObject2.put("is_label_show", str6);
            jSONObject2.put("request_id", aweme.getRequestId());
            jSONObject2.put("aweme_type", aweme.getAwemeType());
            jSONObject2.put("fast_type", C16EO.LJIILIIL(aweme));
            jSONObject2.put("video_action_type", feedParamLIZ.getEnterMethodValue());
            AnchorInfo anchorInfo = aweme.getAnchorInfo();
            if (anchorInfo == null || (type = anchorInfo.getType()) == null) {
                type = "";
            }
            jSONObject2.put("anchor_type", type);
            Activity activity2 = this.a;
            if (activity2 != null) {
                jSONObjectLIZJ = EventTrackingUtils.getSearchParamsFromPipeline(aweme, activity2);
            } else {
                jSONObjectLIZJ = null;
            }
            Map<String, String> mapLIZLLL = C0YR2.LIZLLL(aweme, "product_entrance_click", feedParamLIZ.getEventType());
            if (jSONObjectLIZJ != null) {
                strOptString5 = jSONObjectLIZJ.optString("search_id", "");
            } else {
                strOptString5 = null;
            }
            if (LJFF(strOptString5)) {
                Activity activity3 = this.a;
                if (activity3 != null) {
                    jSONObjectLIZJ = EventTrackingUtils.LIZJ(activity3, aweme, "product_entrance_click");
                } else {
                    jSONObjectLIZJ = null;
                }
                try {
                    HashMap map2 = (HashMap) mapLIZLLL;
                    if (LJFF((String) map2.get("search_id")) && jSONObjectLIZJ != null) {
                        jSONObjectLIZJ.put("search_id", map2.get("search_id"));
                    }
                    if (jSONObjectLIZJ == null) {
                        strOptString7 = null;
                    } else {
                        strOptString7 = jSONObjectLIZJ.optString("search_result_id");
                    }
                    if (TextUtils.isEmpty(strOptString7) && !TextUtils.isEmpty((CharSequence) map2.get("search_result_id"))) {
                        if (jSONObjectLIZJ != null) {
                            jSONObjectLIZJ.put("search_result_id", map2.get("search_result_id"));
                            jSONObjectLIZJ.put("search_method", "video_anchor");
                        }
                    } else if (jSONObjectLIZJ != null) {
                        jSONObjectLIZJ.put("search_method", "video_anchor");
                    }
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.con2.com104", "con6seapar", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
            if (jSONObjectLIZJ != null) {
                jSONObject2.put("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZJ));
            }
            String strOptString10 = jSONObject.optString("enter_from", "");
            if (strOptString10 != null) {
                str14 = strOptString10;
            }
            LinkedHashMap linkedHashMap = null;
            if (StringsKt__StringsJVMKt.startsWith$default(str14, "order_center", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(str14, "xtab_homepage", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(str14, "guessyoulike_", false, 2, null)) {
                jSONObject2.put("source_method", "video_cart_tag");
            }
            C1025820cgz c1025820cgz = new C1025820cgz();
            c1025820cgz.LIZIZ = Boolean.valueOf(z);
            c1025820cgz.LIZJ = Double.valueOf(d);
            c1025820cgz.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            c1025820cgz.LJ = c21629419e5.LJJII;
            c1025820cgz.LJFF = c21629419e5.LJJIIJZLJL;
            c1025820cgz.LJI = c21629419e5.LJJIIZ;
            if (str5 != null) {
                c1025820cgz.LJIIIIZZ = str5;
            }
            if (Intrinsics.areEqual(str12, "xtab_homepage_allpage_single")) {
                str11 = "click";
            }
            SimplePromotion promotion2 = aweme.getPromotion();
            if (promotion2 != null) {
                JSONObject jSONObjectLJII4 = LJII(promotion2.getAnchorContent());
                if (jSONObjectLJII4 != null && (strOptString6 = jSONObjectLJII4.optString("product_promise_info")) != null) {
                    linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("product_promise_info", strOptString6);
                }
                promotion2.setExtraLog(linkedHashMap);
            }
            ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
            Activity activity4 = this.a;
            Intrinsics.checkNotNullExpressionValue(activity4, "getActivity(...)");
            if (str12 == null) {
                str12 = "INVALID_ENTER_FROM";
            }
            long currentPosition = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition();
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            if (TextUtils.isEmpty(str4)) {
                str4 = "video_cart_tag";
            }
            iCommerceServiceLIZIZ.onFeedAnchorClick(activity4, aweme, promotion2, false, str12, str11, str2, currentPosition, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, str4, jSONObjectLIZJ, null, c1025820cgz, null, onShowHeightChangeListener, i, "feed", view, bool, null, c21629419e5.LJJIIJ);
        }
    }
}
