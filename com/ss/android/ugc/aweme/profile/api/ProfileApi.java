package com.ss.android.ugc.aweme.profile.api;

import X.C08RA;
import X.C0VVF;
import X.C10K4;
import X.C10RI;
import X.C1292900jdl;
import X.C1440650nU4;
import X.C19274310Ly;
import X.C19343610fH;
import X.C19346110fg;
import X.C19362310iI;
import X.C19512111Fk;
import X.C2263821DcP;
import X.C2376851HuK;
import X.C797102xC;
import X.C815490Vs8;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.UserResponse;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class ProfileApi {
    public static boolean LIZ = true;

    public static String LJ(boolean z) {
        return z ? "/aweme/v1/user/profile/self/" : "/aweme/v1/user/profile/other/";
    }

    public static boolean LIZIZ() {
        if (!AccountProxyService.userService().isLogin()) {
            return false;
        }
        Keva repo = Keva.getRepo("keva_repo_profile_component");
        if (!C19512111Fk.LIZIZ.needShowCompleteProfileGuideBar() || repo.getBoolean(C08RA.LIZ("profile_page_complete_profile_guide_bar_has_click_close"), false) || repo.getInt(C08RA.LIZ("profile_page_complete_profile_guide_bar_show_times"), 0) >= 3 || System.currentTimeMillis() - repo.getLong(C08RA.LIZ("profile_page_complete_profile_guide_bar_last_show_time"), 0L) <= 2592000000L) {
            return false;
        }
        return true;
    }

    public static UserResponse LIZLLL(String str) {
        Object objLJ = Api.LJ(str, UserResponse.class, "", LIZ(str));
        Intrinsics.checkNotNullExpressionValue(objLJ, "executeGetJSONObjectUseCacheGson(...)");
        return (UserResponse) objLJ;
    }

    public static C1292900jdl LIZ(String str) {
        final boolean z;
        try {
            String queryParameter = Uri.parse(str).getQueryParameter("source");
            if (queryParameter != null && queryParameter.hashCode() == 1800553854 && queryParameter.equals("AccountUserService_queryUserWhenLaunch")) {
                z = true;
            } else {
                z = false;
            }
            C1292900jdl c1292900jdl = new C1292900jdl();
            Pair<String, String> pairBuildBDNetworkTag = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.profile.api.ProfileApi$buildHeaders$requestTag$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return !z ? 1 : 0;
                }
            });
            if (pairBuildBDNetworkTag != null) {
                ((ArrayList) c1292900jdl.a).add(new C2376851HuK((String) pairBuildBDNetworkTag.first, (String) pairBuildBDNetworkTag.second));
            }
            return c1292900jdl;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.api.pro207", "buhea4", "java/lang/Throwable", ProfileManager.VERSION);
            C10RI.LIZIZ(th);
            return new C1292900jdl();
        }
    }

    public static User LIZJ(String str, boolean z, String str2) {
        String str3;
        C1440650nU4 c1440650nU4 = new C1440650nU4(str);
        if (LIZ) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        c1440650nU4.LIZLLL("is_cold_start", str3);
        LIZ = false;
        C2263821DcP c2263821DcP = C2263821DcP.LIZIZ;
        String strLJ = c1440650nU4.LJ();
        Intrinsics.checkNotNullExpressionValue(strLJ, "toString(...)");
        return (User) c2263821DcP.LJII(strLJ, User.class, LIZ(str), z, str2);
    }

    public static String LJFF(String str, String str2, String str3, int i, int i2, String str4, int i3, Integer num, C19346110fg c19346110fg, boolean z) {
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        boolean z2;
        String str11;
        boolean z3;
        boolean z4;
        String str12;
        String str13;
        Map<String, String> map;
        Set<String> setKeySet;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        Uri.Builder builderBuildUpon = Uri.parse(CommonConstants.LIZIZ).buildUpon();
        Intrinsics.checkNotNull(builderBuildUpon);
        if (c19346110fg == null || (str5 = c19346110fg.LJII) == null) {
            str5 = "";
        }
        builderBuildUpon.appendQueryParameter("enter_from", str5);
        if (c19346110fg != null) {
            str6 = c19346110fg.LJIIIIZZ;
        } else {
            str6 = null;
        }
        if (StringUtilKt.isNotNullOrEmpty(str6)) {
            if (c19346110fg == null || (str19 = c19346110fg.LJIIIIZZ) == null) {
                str19 = "";
            }
            builderBuildUpon.appendQueryParameter("enter_method", str19);
        }
        if (c19346110fg != null) {
            str7 = c19346110fg.LJIIIZ;
        } else {
            str7 = null;
        }
        if (StringUtilKt.isNotNullOrEmpty(str7)) {
            if (c19346110fg == null || (str18 = c19346110fg.LJIIIZ) == null) {
                str18 = "";
            }
            builderBuildUpon.appendQueryParameter("enter_aweme_id", str18);
        }
        if (c19346110fg != null) {
            str8 = c19346110fg.LJIIJ;
        } else {
            str8 = null;
        }
        if (StringUtilKt.isNotNullOrEmpty(str8)) {
            if (c19346110fg == null || (str17 = c19346110fg.LJIIJ) == null) {
                str17 = "";
            }
            builderBuildUpon.appendQueryParameter("enter_aweme_type", str17);
        }
        if (c19346110fg != null) {
            str9 = c19346110fg.LJIIJJI;
        } else {
            str9 = null;
        }
        if (StringUtilKt.isNotNullOrEmpty(str9)) {
            if (c19346110fg == null || (str16 = c19346110fg.LJIIJ) == null) {
                str16 = "";
            }
            builderBuildUpon.appendQueryParameter("previous_page", str16);
        }
        if (c19346110fg != null) {
            str10 = c19346110fg.LJIIL;
        } else {
            str10 = null;
        }
        if (StringUtilKt.isNotNullOrEmpty(str10)) {
            if (c19346110fg == null || (str15 = c19346110fg.LJIIL) == null) {
                str15 = "";
            }
            builderBuildUpon.appendQueryParameter("landing_tab", str15);
        }
        if (c19346110fg != null && (map = c19346110fg.LJIILL) != null && (setKeySet = ((HashMap) map).keySet()) != null) {
            z2 = false;
            for (String str20 : setKeySet) {
                Intrinsics.checkNotNull(str20);
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                String lowerCase = str20.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (Intrinsics.areEqual(lowerCase, "tpsa_version")) {
                    z2 = true;
                }
                Map<String, String> map2 = c19346110fg.LJIILL;
                if (map2 == null || (str14 = (String) MapsKt__MapsKt.getValue(map2, str20)) == null) {
                    str14 = "";
                }
                builderBuildUpon.appendQueryParameter(str20, str14);
            }
        } else {
            z2 = false;
        }
        if (!z2) {
            builderBuildUpon.appendQueryParameter("tpsa_version", ProfileManager.VERSION);
        }
        if (c19346110fg != null) {
            str11 = c19346110fg.LJI;
        } else {
            str11 = null;
        }
        if (StringUtilKt.isNotNullOrEmpty(str11)) {
            if (c19346110fg != null) {
                str13 = c19346110fg.LJI;
            } else {
                str13 = null;
            }
            builderBuildUpon.appendQueryParameter("enter_from_context", str13);
        }
        if (c19346110fg != null && Intrinsics.areEqual(c19346110fg.LJIILIIL, Boolean.TRUE)) {
            builderBuildUpon.appendQueryParameter("is_familiar", ProfileManager.VERSION);
        }
        String curUserId = AccountProxyService.userService().getCurUserId();
        String curSecUserId = AccountProxyService.userService().getCurSecUserId();
        String uniqueId = AccountProxyService.userService().getCurUser().getUniqueId();
        if (z) {
            builderBuildUpon.path("/aweme/v1/user/profile/scene/").appendQueryParameter(Scene.SCENE_SERVICE, String.valueOf(C0VVF.LIZ(str4)));
            if (!TextUtils.isEmpty(str)) {
                builderBuildUpon.appendQueryParameter("sec_user_id", str);
            } else if (!TextUtils.isEmpty(str2)) {
                builderBuildUpon.appendQueryParameter("user_id", str2);
            } else if (!TextUtils.isEmpty(str3)) {
                builderBuildUpon.appendQueryParameter("unique_id", str3);
            } else {
                builderBuildUpon.path(LJ(false));
            }
        } else if ((!TextUtils.isEmpty(str2) && TextUtils.equals(curUserId, str2)) || ((!TextUtils.isEmpty(str) && TextUtils.equals(curSecUserId, str)) || (!TextUtils.isEmpty(str3) && TextUtils.equals(uniqueId, str3)))) {
            builderBuildUpon.path(LJ(true));
            if (LIZIZ()) {
                builderBuildUpon.appendQueryParameter("need_pv", "true");
            }
        } else if (!TextUtils.isEmpty(str)) {
            builderBuildUpon.path(LJ(false)).appendQueryParameter("sec_user_id", str);
        } else if (!TextUtils.isEmpty(str2)) {
            builderBuildUpon.path(LJ(false)).appendQueryParameter("user_id", str2);
        } else if (!TextUtils.isEmpty(str3)) {
            builderBuildUpon.path(LJ(false)).appendQueryParameter("unique_id", str3);
        } else if (AccountProxyService.userService().isLogin()) {
            builderBuildUpon.path(LJ(true));
            if (LIZIZ()) {
                builderBuildUpon.appendQueryParameter("need_pv", "true");
            }
        } else {
            builderBuildUpon.path(LJ(false));
        }
        if (str2 != null && str2.equals(AccountProxyService.userService().getCurUserId())) {
            z3 = true;
        } else {
            z3 = false;
        }
        String str21 = "0";
        if (z3) {
            if (!C19362310iI.LIZIZ.LJIIIIZZ()) {
                str12 = "0";
            } else {
                str12 = ProfileManager.VERSION;
            }
            builderBuildUpon.appendQueryParameter("is_hit_mate", str12);
        }
        builderBuildUpon.appendQueryParameter("address_book_access", String.valueOf(C19343610fH.LIZIZ.LIZIZ().LIZIZ()));
        builderBuildUpon.appendQueryParameter("from", String.valueOf(i));
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null && iLiveOuterServiceLLLLLLIL.isLiveAvailable()) {
            z4 = true;
        } else {
            z4 = false;
        }
        builderBuildUpon.appendQueryParameter("webcast_plugin_ready", String.valueOf(z4));
        if (!TextUtils.isEmpty(str4)) {
            builderBuildUpon.appendQueryParameter("source", str4);
        } else {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity != null) {
                builderBuildUpon.appendQueryParameter("source", currentActivity.getClass().getSimpleName());
            }
        }
        builderBuildUpon.appendQueryParameter("card_partition", "0");
        builderBuildUpon.appendQueryParameter("card_style", "0");
        builderBuildUpon.appendQueryParameter("hit_ab_test", ProfileManager.VERSION);
        builderBuildUpon.appendQueryParameter("btn_in_value", "0");
        builderBuildUpon.appendQueryParameter("use_profile_show_identify_auth_info", "true");
        builderBuildUpon.appendQueryParameter("btn_in_value", "0");
        if (C797102xC.LIZ != 0) {
            if (!Keva.getRepo("REPO_FREQUENTLY_VISITED_GUIDE_BUBBLE_HAS_SHOWN").getBoolean(str2, false)) {
                str21 = ProfileManager.VERSION;
            }
            builderBuildUpon.appendQueryParameter("show_freq_visit_card_bubble", str21);
        }
        builderBuildUpon.appendQueryParameter("publish_video_strategy_type", String.valueOf(C815490Vs8.LIZ()));
        if (i2 != -1) {
            builderBuildUpon.appendQueryParameter("prefer_profile_tab_type", String.valueOf(i2));
        }
        String string = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "/aweme/v1/user/profile/self/", false, 2, (Object) null) && C19274310Ly.LIZ()) {
            builderBuildUpon.appendQueryParameter("collection_tab_to_cards", String.valueOf(C19274310Ly.LIZIZ()));
        }
        String string2 = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        if (StringsKt__StringsKt.contains$default((CharSequence) string2, (CharSequence) "/aweme/v1/user/profile/other/", false, 2, (Object) null)) {
            int[] iArrLIZ = C10K4.LIZ(102);
            StringBuilder sb = StringBuilderCache.get();
            Intrinsics.checkNotNull(iArrLIZ);
            sb.append(iArrLIZ[0]);
            sb.append('_');
            sb.append(iArrLIZ[1]);
            String strRelease = StringBuilderCache.release(sb);
            int[] iArrLIZ2 = C10K4.LIZ(700);
            StringBuilder sb2 = StringBuilderCache.get();
            Intrinsics.checkNotNull(iArrLIZ2);
            sb2.append(iArrLIZ2[0]);
            sb2.append('_');
            sb2.append(iArrLIZ2[1]);
            String strRelease2 = StringBuilderCache.release(sb2);
            builderBuildUpon.appendQueryParameter("user_avatar_shrink", strRelease);
            builderBuildUpon.appendQueryParameter("user_cover_shrink", strRelease2);
            builderBuildUpon.appendQueryParameter("land_to", String.valueOf(i3));
            builderBuildUpon.appendQueryParameter("profile_other_record_enable", ProfileManager.VERSION);
            if (num != null) {
                builderBuildUpon.appendQueryParameter("auto_landing_tab", num.toString());
            }
        }
        String string3 = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        return string3;
    }
}
