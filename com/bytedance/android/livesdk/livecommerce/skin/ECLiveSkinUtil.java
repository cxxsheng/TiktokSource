package com.bytedance.android.livesdk.livecommerce.skin;

import O.O;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.helper.ECLocalError;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.skin.model.AbsECLiveSkinBaseUIConfig;
import com.bytedance.android.livesdk.livecommerce.skin.model.ECLiveLayoutConfig;
import com.bytedance.android.livesdk.livecommerce.skin.model.ECLiveSkinBaseViewUIConfig;
import com.bytedance.android.livesdk.livecommerce.skin.model.ECLiveSkinBtnUIConfig;
import com.bytedance.android.livesdk.livecommerce.skin.model.ECLiveSkinPriceUIConfig;
import com.bytedance.android.livesdk.livecommerce.skin.model.ECLiveSkinTabUIConfig;
import com.bytedance.android.livesdk.livecommerce.skin.model.tab.ECLiveSkinTabEnhanceElement;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS232S1100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECLiveSkinUtil {
    public static final ECLiveSkinUtil LIZ = new ECLiveSkinUtil();
    public static final Map<String, KClass<?>> LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("tab", Reflection.getOrCreateKotlinClass(ECLiveSkinTabUIConfig.class)), TuplesKt.to("add_cart_btn", Reflection.getOrCreateKotlinClass(ECLiveSkinBtnUIConfig.class)), TuplesKt.to("buy_btn", Reflection.getOrCreateKotlinClass(ECLiveSkinBtnUIConfig.class)), TuplesKt.to("buy_btn_placeholder_nobg", Reflection.getOrCreateKotlinClass(ECLiveSkinBtnUIConfig.class)), TuplesKt.to("buy_btn_placeholder", Reflection.getOrCreateKotlinClass(ECLiveSkinBtnUIConfig.class)), TuplesKt.to("find_similar_btn", Reflection.getOrCreateKotlinClass(ECLiveSkinBtnUIConfig.class)), TuplesKt.to("stepper_count", Reflection.getOrCreateKotlinClass(ECLiveSkinBaseViewUIConfig.class)), TuplesKt.to("stepper_add", Reflection.getOrCreateKotlinClass(ECLiveSkinBtnUIConfig.class)), TuplesKt.to("stepper_sub", Reflection.getOrCreateKotlinClass(ECLiveSkinBtnUIConfig.class)), TuplesKt.to("explain_banner", Reflection.getOrCreateKotlinClass(ECLiveSkinBaseViewUIConfig.class)), TuplesKt.to("explain_bg", Reflection.getOrCreateKotlinClass(ECLiveSkinBaseViewUIConfig.class)), TuplesKt.to("price", Reflection.getOrCreateKotlinClass(ECLiveSkinPriceUIConfig.class)), TuplesKt.to("origin_price", Reflection.getOrCreateKotlinClass(ECLiveSkinPriceUIConfig.class)), TuplesKt.to("price_desc", Reflection.getOrCreateKotlinClass(ECLiveSkinBaseViewUIConfig.class)));
    public static final Map<String, String> LIZJ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("live_music_wave_icon_normal", "live_music_wave_icon_normal.json"));
    public static final Map<String, Integer> LIZLLL = MapsKt__MapsKt.mapOf(TuplesKt.to("ec_list_tab_selected_bg_upgrade", Integer.valueOf(R.drawable.__res_0x7f081a34)), TuplesKt.to("ec_list_add_to_cart_unabled_instant_store", Integer.valueOf(R.drawable.__res_0x7f081a30)), TuplesKt.to("ec_list_add_to_cart_enabled_instant_store", Integer.valueOf(R.drawable.__res_0x7f081a2d)), TuplesKt.to("ec_list_add_to_cart_unabled_design", Integer.valueOf(R.drawable.__res_0x7f081a2e)), TuplesKt.to("ec_list_add_to_cart_enabled_design", Integer.valueOf(R.drawable.__res_0x7f081a2b)), TuplesKt.to("ec_list_add_to_cart_enabled_instant", Integer.valueOf(R.drawable.__res_0x7f081a2c)), TuplesKt.to("ec_list_add_to_cart_unabled_instant", Integer.valueOf(R.drawable.__res_0x7f081a2f)), TuplesKt.to("ec_ic_add_cart_unable", Integer.valueOf(R.drawable.__res_0x7f0819c7)), TuplesKt.to("ec_ic_add_cart_enable", Integer.valueOf(R.drawable.__res_0x7f0819c6)), TuplesKt.to("ec_ic_cart_stepper_add", Integer.valueOf(R.drawable.__res_0x7f0819ca)), TuplesKt.to("ec_ic_cart_stepper_add_disable", Integer.valueOf(R.drawable.__res_0x7f0819cb)), TuplesKt.to("ec_ic_cart_stepper_sub", Integer.valueOf(R.drawable.__res_0x7f0819cc)));
    public static final Lazy LJ;
    public static final Map<String, Map<String, JSONObject>> LJFF;
    public static final Lazy LJI;
    public static final Map<String, Map<String, JSONObject>> LJII;
    public static final Map<String, LruCache<String, Map<String, ECLiveLayoutConfig>>> LJIIIIZZ;
    public static final Lazy LJIIIZ;
    public static Map<String, ECLiveSkinTabEnhanceElement> LJIIJ;
    public static final Map<String, LruCache<String, Map<String, AbsECLiveSkinBaseUIConfig>>> LJIIJJI;

    public static ECLogService.ECLogger LIZJ() {
        return ECLogService.INSTANCE.tag("LiveSkin");
    }

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(CameraPositionSearchWaitTime.DEFAULT));
        LJ = lazy;
        LJFF = LIZLLL("{\"pop_card\":{\"normal\":{\"buy_btn\":{\"enabled\":{\"bg\":{\"color\":[\"#FFFF7075\"]},\"radius\":[12]}}}},\"list\":{\"normal\":{\"tab\":{\"selected\":{\"text\":{\"font_size\":12,\"color\":[\"#FFFE2C55\"]},\"bg\":{\"color\":[\"#00FFFFFF\"]},\"border\":{\"color\":[\"#FFFE2C55\"]}},\"unselected\":{\"text\":{\"font_size\":12,\"color\":[\"#80161823\"]},\"bg\":{\"color\":[\"#00FFFFFF\"]},\"border\":{\"color\":[\"#25161823\"]}},\"disabled\":{\"text\":{\"font_size\":12,\"color\":[\"#80161823\"]},\"bg\":{\"color\":[\"#00FFFFFF\"]},\"border\":{\"color\":[\"#25161823\"]}}}}},\"promotion_card\":{\"normal\":{\"add_cart_btn\":{\"radius\":[4],\"disabled\":{\"image\":{\"name\":\"ec_list_add_to_cart_unabled_design\",\"tint_color\":[],\"url\":\"\"}},\"enabled\":{\"image\":{\"name\":\"ec_list_add_to_cart_enabled_design\",\"tint_color\":[],\"url\":\"\"},\"bg\":{\"color\":[\"#08161823\"]}}},\"find_similar_btn\":{\"enabled\":{\"text\":{\"font_size\":13,\"color\":[\"#FFFF3355\"]},\"bg\":{\"color\":[\"#FFFFEEEF\"]}}},\"buy_btn\":{\"enabled\":{\"text\":{\"font_size\":13,\"color\":[\"#FFFFFFFF\"]},\"bg\":{\"color\":[\"#FFFF7075\",\"#FFFF3344\"]}},\"disabled\":{\"bg\":{\"color\":[\"#80FF7075\",\"#80FF3344\"]}},\"radius\":[4]},\"stepper_text\":{\"text\":{\"font_size\":14,\"color\":[\"#FF161823\"]}},\"stepper_add\":{\"disabled\":{\"image\":{\"name\":\"ec_ic_cart_stepper_add_disable\",\"tint_color\":[],\"url\":\"\"}},\"enabled\":{\"image\":{\"name\":\"ec_ic_cart_stepper_add\",\"tint_color\":[],\"url\":\"\"}}},\"stepper_sub\":{\"enabled\":{\"image\":{\"name\":\"ec_ic_cart_stepper_sub\",\"tint_color\":[],\"url\":\"\"}}},\"explain_banner\":{\"text\":{\"font_size\":12,\"color\":[\"#FFFFFFFF\"]},\"bg\":{\"color\":[\"#D9FF3344\"]},\"image\":{\"name\":\"live_music_wave_icon_normal\",\"tint_color\":[],\"url\":\"\"}},\"explain_bg\":{\"bg\":{\"color\":[\"#0DFF3344\"]},\"border\":{\"color\":[\"#00FFFFFF\"]}},\"price\":{\"dollar_tag_font_size\":14,\"integer_font_size\":17,\"decimal_font_size\":12,\"prefix_font_size\":10,\"suffix_font_size\":10,\"color\":[\"#FFFF3344\"]},\"origin_price\":{\"dollar_tag_font_size\":10,\"integer_font_size\":10,\"decimal_font_size\":10,\"prefix_font_size\":10,\"suffix_font_size\":10,\"color\":[\"#57161823\"]},\"price_desc\":{\"text\":{\"font_size\":10,\"color\":[\"#73161823\"]}}}}}", (String) lazy.getValue());
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(199));
        LJI = lazy2;
        LJII = LIZLLL("{\"promotion_card\":{\"normal\":{\"button\":{\"width\":80,\"height\":30},\"cover\":{\"width\":116,\"height\":116,\"left_margin\":8,\"top_margin\":8},\"title\":{\"left_margin\":8,\"right_margin\":8},\"price\":{\"right_padding\":0},\"stepper_icon\":{\"width\":24,\"height\":24},\"parent\":{\"bottom_padding\":8,\"left_margin\":8,\"right_margin\":8},\"hot_atmosphere\":{\"left_margin\":0}}}}", (String) lazy2.getValue());
        LJIIIIZZ = new LinkedHashMap();
        LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(201));
        LJIIJJI = new LinkedHashMap();
    }

    public static Integer LIZIZ(String str) {
        return LIZLLL.get(str);
    }

    public static String LJII(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.isEmpty()) {
            return LiveAudienceAvatarConfig.DEFAULT;
        }
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, "", "", 0, null, null, 56, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("normal,");
        sb.append(strJoinToString$default);
        return StringBuilderCache.release(sb);
    }

    public static JSONObject LJI(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        try {
            Iterator<String> itKeys = jSONObject2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (jSONObject.has(next)) {
                    Object objOpt = jSONObject.opt(next);
                    Object objOpt2 = jSONObject2.opt(next);
                    if ((objOpt instanceof JSONObject) && (objOpt2 instanceof JSONObject)) {
                        JSONObject jSONObject3 = (JSONObject) objOpt;
                        LIZ.getClass();
                        LJI(jSONObject3, (JSONObject) objOpt2);
                        jSONObject.put(next, jSONObject3);
                    } else {
                        jSONObject.put(next, objOpt2);
                    }
                } else {
                    jSONObject.put(next, jSONObject2.opt(next));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ski.ecl1", "merandrepjsonob", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
        return jSONObject;
    }

    public static JSONObject LIZ(String str, String str2) {
        boolean z;
        String str3;
        if (str != null) {
            try {
                if (str.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    str3 = str;
                } else {
                    str3 = null;
                }
                if (str3 != null) {
                    return new JSONObject(str3);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.liv.ski.ecl1", "con1tjobornu", "java/lang/Throwable", ProfileManager.VERSION);
                if (Intrinsics.areEqual(str2, LiveAudienceAvatarConfig.DEFAULT)) {
                    ECLocalError eCLocalError = ECLocalError.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('[');
                    sb.append(str2);
                    sb.append("] 直播电商本地UI配置错误, 会影响到对应UI的正常显示, 请检查本地UI配置, 或联系@zhangziang.1997辅助排查");
                    eCLocalError.e("直播电商换肤", StringBuilderCache.release(sb), MapsKt__MapsKt.mapOf(TuplesKt.to("from", str2), TuplesKt.to("config", str)), th);
                } else {
                    ECLocalError eCLocalError2 = ECLocalError.INSTANCE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('[');
                    sb2.append(str2);
                    sb2.append("] 皮肤JSON配置格式错误, 可能会引起线上不同场景下的UI展示异常, 请检查换肤配置, 或联系@zhangziang.1997辅助排查");
                    eCLocalError2.w("直播电商换肤", StringBuilderCache.release(sb2), MapsKt__MapsKt.mapOf(TuplesKt.to("from", str2), TuplesKt.to("config", str)), th);
                }
                ECExceptionMonitor.ensureNotReachHere(th);
            }
        }
        return null;
    }

    public static Map LJ(String layoutType, List themes) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        Map map;
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        Intrinsics.checkNotNullParameter(themes, "themes");
        try {
            Map<String, LruCache<String, Map<String, ECLiveLayoutConfig>>> map2 = LJIIIIZZ;
            LruCache lruCache = (LruCache) ((LinkedHashMap) map2).get(layoutType);
            if (lruCache != null && (map = (Map) lruCache.get(LJII(themes))) != null) {
                ECLiveSkinUtil eCLiveSkinUtil = LIZ;
                LIZJ().i(O.C("[layout from cache] [", layoutType, "][", LJII(themes), ']'));
                return map;
            }
            LruCache<String, Map<String, ECLiveLayoutConfig>> lruCache2 = (LruCache) ((LinkedHashMap) map2).get(layoutType);
            if (lruCache2 == null) {
                lruCache2 = new LruCache<>(ECLiveABUtils.INSTANCE.getEC_LIVE_SKIN_LRU_CACHE_SIZE());
                map2.put(layoutType, lruCache2);
            }
            Map map3 = (Map) ((LinkedHashMap) LJII).get(layoutType);
            if (map3 == null || (jSONObject = (JSONObject) map3.get(LiveAudienceAvatarConfig.DEFAULT)) == null) {
                return null;
            }
            JSONObject jSONObject3 = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            Iterator it = themes.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                Map map4 = (Map) ((LinkedHashMap) LJII).get(layoutType);
                if (map4 != null && (jSONObject2 = (JSONObject) map4.get(str)) != null) {
                    ECLiveSkinUtil eCLiveSkinUtil2 = LIZ;
                    LJI(jSONObject3, jSONObject2);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<String> itKeys = jSONObject3.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                UtilityKotlinExtentionsKt.LIZLLL(jSONObject3.optJSONObject(next), ECLiveLayoutConfig.class, new ALambdaS232S1100000_14((Map) linkedHashMap, (Map<String, AbsECLiveSkinBaseUIConfig>) next, (String) 2));
            }
            lruCache2.put(LJII(themes), linkedHashMap);
            ECLogService.ECLogger eCLoggerLIZJ = LIZJ();
            new StringBuilder();
            eCLoggerLIZJ.i(O.C("[layout new] [", layoutType, "][", LJII(themes), ']'));
            return linkedHashMap;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ski.ecl1", "gthelay", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return null;
        }
    }

    public static Map LIZLLL(String str, String str2) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        LIZJ().i("init live skin start.");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONObject jSONObjectLIZ = LIZ(str, LiveAudienceAvatarConfig.DEFAULT);
        if (jSONObjectLIZ != null) {
            JSONObject jSONObjectOptJSONObject4 = jSONObjectLIZ.optJSONObject("pop_card");
            if (jSONObjectOptJSONObject4 != null && (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject4.optJSONObject(LiveAudienceAvatarConfig.DEFAULT)) != null) {
                linkedHashMap.put("pop_card", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(LiveAudienceAvatarConfig.DEFAULT, jSONObjectOptJSONObject3)));
            }
            JSONObject jSONObjectOptJSONObject5 = jSONObjectLIZ.optJSONObject("list");
            if (jSONObjectOptJSONObject5 != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject5.optJSONObject(LiveAudienceAvatarConfig.DEFAULT)) != null) {
                linkedHashMap.put("list", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(LiveAudienceAvatarConfig.DEFAULT, jSONObjectOptJSONObject2)));
            }
            JSONObject jSONObjectOptJSONObject6 = jSONObjectLIZ.optJSONObject("promotion_card");
            if (jSONObjectOptJSONObject6 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject6.optJSONObject(LiveAudienceAvatarConfig.DEFAULT)) != null) {
                linkedHashMap.put("promotion_card", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(LiveAudienceAvatarConfig.DEFAULT, jSONObjectOptJSONObject)));
            }
        }
        JSONObject jSONObjectLIZ2 = LIZ(str2, "settings");
        if (jSONObjectLIZ2 != null) {
            JSONObject jSONObjectOptJSONObject7 = jSONObjectLIZ2.optJSONObject("pop_card");
            if (jSONObjectOptJSONObject7 != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject7.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject7.optJSONObject(next);
                    if (jSONObjectOptJSONObject8 != null) {
                        Map map = (Map) linkedHashMap.get("pop_card");
                        if (map != null) {
                            map.put(next, jSONObjectOptJSONObject8);
                        } else {
                            linkedHashMap.put("pop_card", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(next, jSONObjectOptJSONObject8)));
                        }
                    }
                }
            }
            JSONObject jSONObjectOptJSONObject9 = jSONObjectLIZ2.optJSONObject("list");
            if (jSONObjectOptJSONObject9 != null) {
                Iterator<String> itKeys2 = jSONObjectOptJSONObject9.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    JSONObject jSONObjectOptJSONObject10 = jSONObjectOptJSONObject9.optJSONObject(next2);
                    if (jSONObjectOptJSONObject10 != null) {
                        Map map2 = (Map) linkedHashMap.get("list");
                        if (map2 != null) {
                            map2.put(next2, jSONObjectOptJSONObject10);
                        } else {
                            linkedHashMap.put("list", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(next2, jSONObjectOptJSONObject10)));
                        }
                    }
                }
            }
            JSONObject jSONObjectOptJSONObject11 = jSONObjectLIZ2.optJSONObject("promotion_card");
            if (jSONObjectOptJSONObject11 != null) {
                Iterator<String> itKeys3 = jSONObjectOptJSONObject11.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys3, "keys(...)");
                while (itKeys3.hasNext()) {
                    String next3 = itKeys3.next();
                    JSONObject jSONObjectOptJSONObject12 = jSONObjectOptJSONObject11.optJSONObject(next3);
                    if (jSONObjectOptJSONObject12 != null) {
                        Map map3 = (Map) linkedHashMap.get("promotion_card");
                        if (map3 != null) {
                            map3.put(next3, jSONObjectOptJSONObject12);
                        } else {
                            linkedHashMap.put("promotion_card", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(next3, jSONObjectOptJSONObject12)));
                        }
                    }
                }
            }
        }
        LIZJ().i("init live skin end.");
        return linkedHashMap;
    }

    public static Map LJFF(String skinType, List themes) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        Map map;
        Intrinsics.checkNotNullParameter(skinType, "skinType");
        Intrinsics.checkNotNullParameter(themes, "themes");
        try {
            Map<String, LruCache<String, Map<String, AbsECLiveSkinBaseUIConfig>>> map2 = LJIIJJI;
            LruCache lruCache = (LruCache) ((LinkedHashMap) map2).get(skinType);
            if (lruCache != null && (map = (Map) lruCache.get(LJII(themes))) != null) {
                ECLiveSkinUtil eCLiveSkinUtil = LIZ;
                LIZJ().i(O.C("[from cache] [", skinType, "][", LJII(themes), ']'));
                return map;
            }
            LruCache<String, Map<String, AbsECLiveSkinBaseUIConfig>> lruCache2 = (LruCache) ((LinkedHashMap) map2).get(skinType);
            if (lruCache2 == null) {
                lruCache2 = new LruCache<>(ECLiveABUtils.INSTANCE.getEC_LIVE_SKIN_LRU_CACHE_SIZE());
                map2.put(skinType, lruCache2);
            }
            Map map3 = (Map) ((LinkedHashMap) LJFF).get(skinType);
            if (map3 == null || (jSONObject = (JSONObject) map3.get(LiveAudienceAvatarConfig.DEFAULT)) == null) {
                return null;
            }
            JSONObject jSONObject3 = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            Iterator it = themes.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                Map map4 = (Map) ((LinkedHashMap) LJFF).get(skinType);
                if (map4 != null && (jSONObject2 = (JSONObject) map4.get(str)) != null) {
                    ECLiveSkinUtil eCLiveSkinUtil2 = LIZ;
                    LJI(jSONObject3, jSONObject2);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<String> itKeys = jSONObject3.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                UtilityKotlinExtentionsKt.LIZLLL(jSONObject3.optJSONObject(next), LIZIZ.get(next), new ALambdaS232S1100000_14((Map) linkedHashMap, (Map<String, AbsECLiveSkinBaseUIConfig>) next, (String) 1));
            }
            lruCache2.put(LJII(themes), linkedHashMap);
            ECLogService.ECLogger eCLoggerLIZJ = LIZJ();
            new StringBuilder();
            eCLoggerLIZJ.i(O.C("[new] [", skinType, "][", LJII(themes), ']'));
            return linkedHashMap;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ski.ecl1", "gtheski", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return null;
        }
    }
}
