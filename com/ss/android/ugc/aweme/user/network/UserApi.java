package com.ss.android.ugc.aweme.user.network;

import X.C02D3;
import X.C0VTE;
import X.C0VVF;
import X.C1440650nU4;
import X.C19343610fH;
import X.C19384710lu;
import X.C19512111Fk;
import X.C815490Vs8;
import X.InterfaceC803270VWg;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.SelfUserQueryContext;
import com.ss.android.ugc.aweme.account.network.NetworkProxyAccount;
import com.ss.android.ugc.aweme.profile.UserResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class UserApi {
    public static HashMap<String, String> LIZ() {
        HashMap<String, String> map = new HashMap<>();
        map.put("user_api_need_combine", ProfileManager.VERSION);
        return map;
    }

    public static String LIZJ(String str, boolean z, boolean z2) {
        String str2;
        String curUserId;
        InterfaceC803270VWg profileApi = C19512111Fk.LIZIZ.getProfileApi();
        Uri.Builder builderBuildUpon = Uri.parse(CommonConstants.LIZIZ).buildUpon();
        int i = 1;
        if (z) {
            builderBuildUpon.path("/aweme/v1/user/profile/scene/");
            builderBuildUpon.appendQueryParameter(Scene.SCENE_SERVICE, String.valueOf(C0VVF.LIZ(str)));
            builderBuildUpon.appendQueryParameter("cold_start_query_user_opt", String.valueOf(true));
            builderBuildUpon.appendQueryParameter("cold_start_query_user_report", String.valueOf(true));
        } else {
            builderBuildUpon.path(profileApi.LIZJ());
        }
        if (profileApi.LIZLLL()) {
            builderBuildUpon.appendQueryParameter("need_pv", "true");
        }
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        builderBuildUpon.appendQueryParameter("is_cold_start", str2);
        builderBuildUpon.appendQueryParameter("publish_video_strategy_type", String.valueOf(C815490Vs8.LIZ()));
        if (!TextUtils.isEmpty(str)) {
            builderBuildUpon.appendQueryParameter("source", str);
        } else {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity != null) {
                builderBuildUpon.appendQueryParameter("source", currentActivity.getClass().getSimpleName());
            }
        }
        builderBuildUpon.appendQueryParameter("address_book_access", String.valueOf(C19343610fH.LIZIZ.LIZIZ().LIZIZ()));
        C19384710lu c19384710luLIZ = profileApi.LIZ();
        if (c19384710luLIZ != null) {
            if (z2) {
                curUserId = "";
            } else {
                curUserId = AccountProxyService.userService().getCurUserId();
                i = 0;
            }
            new SelfUserQueryContext(i, str, curUserId);
            for (Map.Entry entry : ((HashMap) c19384710luLIZ.LIZ()).entrySet()) {
                builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
        }
        return builderBuildUpon.toString();
    }

    public static User LIZIZ(String str, boolean z, String str2) {
        String str3;
        User user;
        JSONObject jSONObjectAnyToJSONObject;
        User user2;
        boolean z2;
        if (TextUtils.isEmpty(str)) {
            if (TextUtils.isEmpty(str2)) {
                str2 = "UserApi_queryUser";
            }
            str = LIZJ(str2, false, z);
        }
        C1440650nU4 c1440650nU4 = new C1440650nU4(str);
        if (z) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        c1440650nU4.LIZLLL("is_after_login", str3);
        String strLJ = c1440650nU4.LJ();
        ArrayList arrayList = new ArrayList();
        try {
            final boolean zEquals = TextUtils.equals(Uri.parse(strLJ).getQueryParameter("is_cold_start"), ProfileManager.VERSION);
            Pair<String, String> pairBuildBDNetworkTag = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.user.network.UserApi.1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return !zEquals ? 1 : 0;
                }
            });
            arrayList.add(new C0VTE((String) pairBuildBDNetworkTag.first, (String) pairBuildBDNetworkTag.second));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.us.n.use18", "qus", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        String str4 = NetworkProxyAccount.LIZ.LIZJ(0, strLJ, arrayList).LIZJ;
        if (TextUtils.equals(str2, "AccountUserService_queryUserWhenLaunch")) {
            user = AccountProxyService.userService().getCurUser();
            try {
                if (user.getUserType() == 2) {
                    user2 = (User) GsonProvider.CC.get().getGson().fromJson(str4, User.class);
                } else {
                    int i = C02D3.LIZ;
                    if ((i & 1) > 0) {
                        String curUserJsonString = AccountProxyService.userService().getCurUserJsonString();
                        if (TextUtils.isEmpty(curUserJsonString)) {
                            curUserJsonString = GsonProvider.CC.get().getGson().toJson(user);
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        jSONObjectAnyToJSONObject = new JSONObject(curUserJsonString);
                        if ((i & 2) > 0 && z2) {
                            String json = GsonProvider.CC.get().getGson().toJson(user);
                            JSONObject jSONObject = new JSONObject(json);
                            if (!C02D3.LIZIZ(jSONObjectAnyToJSONObject, jSONObject)) {
                                HashMap map = new HashMap();
                                map.put("user", json);
                                map.put("str", curUserJsonString);
                                EnsureManager.ensureNotReachHere("user info not match", map);
                                jSONObjectAnyToJSONObject = jSONObject;
                            }
                        }
                    } else {
                        jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(GsonUtil.getGson(), user);
                    }
                    JSONObject jSONObject2 = new JSONObject(str4);
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObjectAnyToJSONObject.put(next, jSONObject2.get(next));
                    }
                    user2 = (User) GsonProvider.CC.get().getGson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectAnyToJSONObject), User.class);
                }
                user = user2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.us.n.use18", "pares1", "java/lang/Throwable", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(th);
            }
        } else {
            user = ((UserResponse) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), str4, UserResponse.class)).getUser();
        }
        if (TextUtils.equals(str2, "AccountUserService_queryUserWhenLaunch") || z) {
            RelationService.INSTANCE.mobRemarkEntranceStatus(user);
        }
        return user;
    }
}
