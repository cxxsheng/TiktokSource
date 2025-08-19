package com.ss.android.ugc.aweme.account.utils;

import X.C0V2E;
import X.C0V5V;
import X.C0VCP;
import X.C0VE7;
import X.C0VED;
import X.C793560Uxr;
import X.C793650Uy0;
import X.C797950VBu;
import X.C798360VDj;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.integration.bean.IntegratedUser;
import com.ss.android.ugc.aweme.account.business.integration.bean.ShareInfo;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class AccountIntegratedMobUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(IntegratedUser integratedUser) {
        int i;
        if (integratedUser != null) {
            if (integratedUser.LIZIZ()) {
                return "trust_user";
            }
            if (integratedUser.LIZ()) {
                ShareInfo shareInfo = integratedUser.e;
                if (shareInfo != null && (i = shareInfo.a) != 1128) {
                    if (i != 2329) {
                        if (i == 8663) {
                            return "douyin_hotsoon";
                        }
                        return "douyin";
                    }
                    return "douyin_lite";
                }
                return "douyin";
            }
            return "";
        }
        return "";
    }

    public static String LIZIZ(List integratedUsers) {
        Intrinsics.checkNotNullParameter(integratedUsers, "integratedUsers");
        StringBuilder sb = new StringBuilder();
        Iterator it = integratedUsers.iterator();
        while (it.hasNext()) {
            sb.append(LIZ((IntegratedUser) it.next()));
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        return StringsKt__StringsKt.removeSuffix(sb, Constants.ACCEPT_TIME_SEPARATOR_SP).toString();
    }

    public static int LIZJ(List integratedUsers) {
        Intrinsics.checkNotNullParameter(integratedUsers, "integratedUsers");
        int i = 0;
        if (!(integratedUsers instanceof Collection) || !integratedUsers.isEmpty()) {
            Iterator it = integratedUsers.iterator();
            i = 0;
            while (it.hasNext()) {
                IntegratedUser integratedUser = (IntegratedUser) it.next();
                if (!integratedUser.LIZIZ() && integratedUser.LIZ() && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        return i;
    }

    public static int LIZLLL(List integratedUsers) {
        Intrinsics.checkNotNullParameter(integratedUsers, "integratedUsers");
        int i = 0;
        if (!(integratedUsers instanceof Collection) || !integratedUsers.isEmpty()) {
            Iterator it = integratedUsers.iterator();
            while (it.hasNext()) {
                if (((IntegratedUser) it.next()).LIZIZ() && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        return i;
    }

    public static void LJ(List shareData) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        C0VED c0ved = ((C0VE7) shareData.get(0)).LIZ;
        if (c0ved != null) {
            numValueOf = Integer.valueOf(c0ved.LJ);
        } else {
            numValueOf = null;
        }
        c793650Uy0.LIZJ(numValueOf, "account_type");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("fetch_group_trust_user", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.utils.AccountIntegratedMobUtils", "com.ss.android.ugc.aweme.account.utils.AccountIntegratedMobUtils", "mobEnterGroupTrustUser", "(Ljava/util/List;)V", "0");
    }

    public static HashMap LJIILIIL(JSONObject jSONObject) {
        String str;
        if (jSONObject == null) {
            return new HashMap();
        }
        Pair[] pairArr = new Pair[2];
        if (jSONObject.optInt("new_user") != 0) {
            str = ProfileManager.VERSION;
        } else {
            str = "2";
        }
        pairArr[0] = TuplesKt.to("is_register", str);
        String strOptString = jSONObject.optString("user_id");
        if (strOptString == null) {
            strOptString = "";
        }
        pairArr[1] = TuplesKt.to("user_id", strOptString);
        return MapsKt__MapsKt.hashMapOf(pairArr);
    }

    public static void LJIILJJIL(C0VCP param) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(param, "param");
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("login_method_type", param.LIZ);
        pairArr[1] = TuplesKt.to("stage", param.LIZIZ);
        boolean z = param.LIZJ;
        String str = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[2] = TuplesKt.to("is_from_switch_account", obj);
        pairArr[3] = TuplesKt.to("filter_list_size", String.valueOf(param.LIZLLL));
        pairArr[4] = TuplesKt.to("trusted_user_size", String.valueOf(param.LJFF));
        if (!param.LJI) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        pairArr[5] = TuplesKt.to("is_cache", obj2);
        if (!param.LJII) {
            str = "0";
        }
        pairArr[6] = TuplesKt.to("is_timeout", str);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        Integer num = param.LJ;
        if (num != null) {
            mapMutableMapOf.put("last_login_methods_size", String.valueOf(num.intValue()));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("trust_login_show_track", (Map<String, String>) mapMutableMapOf, "com.ss.android.ugc.aweme.account.utils.AccountIntegratedMobUtils", "com.ss.android.ugc.aweme.account.utils.AccountIntegratedMobUtils", "trackTrustLoginShow", "(Lcom/ss/android/ugc/aweme/account/utils/TrustLoginShowTrackParam;)V", "0");
    }

    public static HashMap LJIIL(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new HashMap();
        }
        HashMap map = new HashMap();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("monitor_info");
        if (jSONObjectOptJSONObject != null) {
            C0V5V.LIZ(jSONObjectOptJSONObject.optString("login_through_method", ""), new ALambdaS903S0100000_19(map, (HashMap<String, String>) 397));
            C0V5V.LIZ(jSONObjectOptJSONObject.optString("login_success_method", ""), new ALambdaS903S0100000_19(map, (HashMap<String, String>) 398));
            if (jSONObjectOptJSONObject.has("trust_device_one_login_error_code")) {
                map.put("trust_device_one_login_error_code", String.valueOf(jSONObjectOptJSONObject.optInt("trust_device_one_login_error_code", 0)));
            }
            if (jSONObjectOptJSONObject.has("normal_one_login_error_code")) {
                map.put("normal_one_login_error_code", String.valueOf(jSONObjectOptJSONObject.optInt("normal_one_login_error_code", 0)));
            }
            if (jSONObjectOptJSONObject.has("carrier_mask_login_error_code")) {
                map.put("carrier_mask_login_error_code", String.valueOf(jSONObjectOptJSONObject.optInt("carrier_mask_login_error_code", 0)));
            }
            if (jSONObjectOptJSONObject.has("carrier_one_login_error_code")) {
                map.put("carrier_one_login_error_code", String.valueOf(jSONObjectOptJSONObject.optInt("carrier_one_login_error_code", 0)));
            }
            if (jSONObjectOptJSONObject.has("validate_mobile_login_error_code")) {
                map.put("validate_mobile_login_error_code", String.valueOf(jSONObjectOptJSONObject.optInt("validate_mobile_login_error_code", 0)));
            }
            if (jSONObjectOptJSONObject.has("mobile_card_login_error_code")) {
                map.put("mobile_card_login_error_code", String.valueOf(jSONObjectOptJSONObject.optInt("mobile_card_login_error_code", 0)));
            }
            C0V5V.LIZ(jSONObjectOptJSONObject.optString("trust_device_one_login_fail_info", ""), new ALambdaS888S0100000_4(map, (HashMap<String, String>) 124));
            C0V5V.LIZ(jSONObjectOptJSONObject.optString("normal_one_login_fail_info", ""), new ALambdaS888S0100000_4(map, (HashMap<String, String>) 119));
            C0V5V.LIZ(jSONObjectOptJSONObject.optString("carrier_mask_login_fail_info", ""), new ALambdaS888S0100000_4(map, (HashMap<String, String>) 120));
            C0V5V.LIZ(jSONObjectOptJSONObject.optString("carrier_one_login_fail_info", ""), new ALambdaS888S0100000_4(map, (HashMap<String, String>) BuildConfig.VERSION_CODE));
            C0V5V.LIZ(jSONObjectOptJSONObject.optString("validate_mobile_login_fail_info", ""), new ALambdaS888S0100000_4(map, (HashMap<String, String>) 122));
            C0V5V.LIZ(jSONObjectOptJSONObject.optString("mobile_card_login_fail_info", ""), new ALambdaS888S0100000_4(map, (HashMap<String, String>) 123));
        }
        return map;
    }

    public static void LJFF(boolean z, boolean z2) {
        String str;
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        String str2 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        c793650Uy0.LIZLLL("is_cache", str);
        if (!z2) {
            str2 = "0";
        }
        c793650Uy0.LIZLLL("is_timeout", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("use_group_trust_user", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.utils.AccountIntegratedMobUtils", "com.ss.android.ugc.aweme.account.utils.AccountIntegratedMobUtils", "mobFetchGroupTrustUser", "(ZZ)V", "0");
    }

    public static void LJIIJJI(BaseAccountLoginFragment fragment, HashMap mobParams) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        HashMap<String, String> map = new HashMap<>();
        map.putAll(mobParams);
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        fragment.appendCommonParams(c793650Uy0, map);
        Map<String, String> map2 = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map2, "builder(...)");
        AccountMobHelper.LJIILIIL(map2);
    }

    public static void LJIIIIZZ(BaseAccountLoginFragment fragment, List integratedUsers) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(integratedUsers, "integratedUsers");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        fragment.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_suggest_method", fragment.getSuggestMethod()), TuplesKt.to("account_source", LIZIZ(integratedUsers)), TuplesKt.to("is_integrated_verify_panel", ProfileManager.VERSION), TuplesKt.to("trust_account_num", String.valueOf(LIZLLL(integratedUsers))), TuplesKt.to("normal_account_num", String.valueOf(LIZJ(integratedUsers))), TuplesKt.to("sub_channel", AppContextManager.INSTANCE.getSubChannel())));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_notify", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.utils.AccountIntegratedMobUtils", "com.ss.android.ugc.aweme.account.utils.AccountIntegratedMobUtils", "mobLoginNotify", "(Lcom/ss/android/ugc/aweme/account/business/common/BaseAccountLoginFragment;Ljava/util/List;)V", "0");
    }

    public static void LJIIIZ(BaseAccountLoginFragment fragment, JSONObject jSONObject, HashMap mobParams) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        HashMap<String, String> map = new HashMap<>();
        map.putAll(mobParams);
        map.putAll(LJIILIIL(jSONObject));
        map.putAll(LJIIL(jSONObject));
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        fragment.appendCommonParams(c793650Uy0, map);
        Map<String, String> map2 = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map2, "builder(...)");
        C0V2E.LIZJ(0, map2);
    }

    public static void LJII(BaseAccountLoginFragment fragment, JSONObject jSONObject, HashMap mobParams) {
        HashMap mapHashMapOf;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        HashMap<String, String> map = new HashMap<>();
        map.putAll(mobParams);
        if (jSONObject == null) {
            mapHashMapOf = new HashMap();
        } else {
            Pair[] pairArr = new Pair[1];
            String strOptString = jSONObject.optString(MiPushMessage.KEY_DESC);
            if (strOptString == null) {
                strOptString = "";
            }
            pairArr[0] = TuplesKt.to("fail_info", strOptString);
            mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
            String strOptString2 = jSONObject.optString("error_code");
            if (strOptString2 == null) {
                strOptString2 = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            if (Intrinsics.areEqual(strOptString2, "-1008")) {
                strOptString2 = jSONObject.optString("original_error_code", strOptString2);
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            }
            mapHashMapOf.put("error_code", strOptString2);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("monitor_info");
            if (jSONObjectOptJSONObject != null) {
                C0V5V.LIZ(jSONObjectOptJSONObject.optString("failure_stage", ""), new ALambdaS903S0100000_19(mapHashMapOf, (HashMap<String, String>) 399));
            }
        }
        map.putAll(mapHashMapOf);
        map.putAll(LJIIL(jSONObject));
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        fragment.appendCommonParams(c793650Uy0, map);
        Map<String, String> map2 = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map2, "builder(...)");
        C0V2E.LIZJ(1, map2);
    }

    public static void LJI(int i, boolean z, boolean z2, boolean z3) {
        String str;
        String str2;
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        String str3 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        c793650Uy0.LIZLLL("is_cache", str);
        if (!z2) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        c793650Uy0.LIZLLL("is_timeout", str2);
        c793650Uy0.LIZ(i, "trusted_user_size");
        if (!z3) {
            str3 = "0";
        }
        c793650Uy0.LIZLLL("is_integrated_login", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("use_trusted_user", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.utils.AccountIntegratedMobUtils", "com.ss.android.ugc.aweme.account.utils.AccountIntegratedMobUtils", "mobFetchTrustedUser", "(ZZIZ)V", "0");
    }

    public static void LJIIJ(BaseAccountLoginFragment fragment, JSONObject jSONObject, HashMap mobParams, String loginType) {
        C793560Uxr c793560Uxr;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(loginType, "loginType");
        C797950VBu c797950VBu = C798360VDj.LIZIZ;
        if (c797950VBu.LIZJ && (c793560Uxr = c797950VBu.LJI) != null) {
            c793560Uxr.LJ = 1;
        }
        c797950VBu.LJI(loginType);
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        Intrinsics.checkNotNull(c793650Uy0);
        HashMap<String, String> map = new HashMap<>();
        map.putAll(mobParams);
        map.putAll(LJIILIIL(jSONObject));
        map.putAll(LJIIL(jSONObject));
        fragment.appendCommonParams(c793650Uy0, map);
        Map<String, String> map2 = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map2, "builder(...)");
        c797950VBu.LIZ(map2);
    }
}
