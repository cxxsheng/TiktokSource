package com.ss.android.ugc.aweme.account.business.multiaccounts;

import X.AnonymousClass0180;
import X.C0VQM;
import X.C0VQS;
import X.C800460VLl;
import X.C801500VPl;
import X.C810030VjK;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.account.business.logout.AccountSwitcher;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.user.compat.UserInfoCompat;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class MultiAccountsDataManager {
    public static final MultiAccountsDataManager LIZ = new MultiAccountsDataManager();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsDataManager$KEVA_REPO$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            return Keva.getRepo("multi_account_repo");
        }
    });
    public static volatile List<String> LIZJ;
    public static volatile Map<String, C801500VPl> LIZLLL;

    public static Keva LJ() {
        return (Keva) LIZIZ.getValue();
    }

    static {
        List<String> listEmptyList;
        String string = LJ().getString("multi_account_uids", "");
        if (string != null && string.length() != 0) {
            listEmptyList = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{"|"}, false, 0, 6, (Object) null);
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        LIZJ = listEmptyList;
        LIZLLL = new LinkedHashMap();
    }

    @JvmStatic
    public static final List<String> LIZLLL() {
        boolean z;
        List<String> list = LIZJ;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z && !C800460VLl.LJI()) {
            AccountLog.LIZJ("MultiAccount", "getAllAccounts，当前未登录，返回空。");
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<String> list2 = LIZJ;
        if ((list2 == null || list2.isEmpty()) && C800460VLl.LJI()) {
            User userLIZJ = C800460VLl.LIZJ();
            Intrinsics.checkNotNullExpressionValue(userLIZJ, "getCurUser(...)");
            C801500VPl c801500VPlLIZIZ = C0VQS.LIZIZ(userLIZJ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update when getAllAccounts with appid(");
            sb.append(c801500VPlLIZIZ.LIZ());
            sb.append(") uid(");
            sb.append(c801500VPlLIZIZ.LJIIIZ());
            sb.append(") nickName(");
            sb.append(c801500VPlLIZIZ.LJFF());
            sb.append(')');
            AccountLog.LIZJ("MultiAccount", StringBuilderCache.release(sb));
            LIZJ = CollectionsKt__CollectionsJVMKt.listOf(C800460VLl.LIZLLL());
            LIZLLL.put(C800460VLl.LIZLLL(), c801500VPlLIZIZ);
            LIZ.getClass();
            LJIIIZ(c801500VPlLIZIZ);
            LJIIIIZZ(LIZJ);
            return LIZJ;
        }
        return CollectionsKt___CollectionsKt.distinct(LIZJ);
    }

    public static void LIZIZ(String str) {
        if (str != null && str.length() != 0) {
            LJ().erase(LJI(str));
        }
    }

    @JvmStatic
    public static final void LIZJ(String vcdUid) {
        Intrinsics.checkNotNullParameter(vcdUid, "vcdUid");
        List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) LIZJ);
        mutableList.remove(vcdUid);
        LIZ.getClass();
        LIZIZ(vcdUid);
        LIZJ = mutableList;
        LJIIIIZZ(LIZJ);
    }

    public static String LJI(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_account_info_data");
        return StringBuilderCache.release(sb);
    }

    public static void LJIIIIZZ(List list) {
        LJ().storeString("multi_account_uids", CollectionsKt___CollectionsKt.joinToString$default(list, "|", null, null, 0, null, null, 62, null));
    }

    public static void LJIIIZ(C801500VPl c801500VPl) {
        String json;
        if (c801500VPl != null && (json = GsonUtil.toJson(c801500VPl)) != null && json.length() != 0) {
            LJ().storeString(LJI(c801500VPl.LJIIIZ()), json);
        }
    }

    @JvmStatic
    public static final void LIZ(String deleteUid) {
        Intrinsics.checkNotNullParameter(deleteUid, "deleteUid");
        List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) LIZJ);
        mutableList.remove(deleteUid);
        LIZ.getClass();
        LIZIZ(deleteUid);
        LIZJ = mutableList;
        LJIIIIZZ(LIZJ);
        EventBusWrapper.post(new C0VQM(deleteUid));
    }

    @JvmStatic
    public static final boolean LJIIJJI(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) LIZJ);
        mutableList.remove(uid);
        LIZJ = mutableList;
        LIZ.getClass();
        LIZIZ(uid);
        LJIIIIZZ(LIZJ);
        return !mutableList.isEmpty();
    }

    @JvmStatic
    public static final C801500VPl LJFF(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        if (LIZLLL.containsKey(str)) {
            return (C801500VPl) ((LinkedHashMap) LIZLLL).get(str);
        }
        LIZ.getClass();
        String strLJI = LJI(str);
        if (!LJ().contains(strLJI)) {
            return null;
        }
        String string = LJ().getString(strLJI, "");
        if (!StringExtKt.isNotNullOrEmpty(string)) {
            return null;
        }
        try {
            C801500VPl c801500VPl = (C801500VPl) GsonUtil.fromJson(string, C801500VPl.class);
            if (c801500VPl == null) {
                return null;
            }
            LIZLLL.put(str, c801500VPl);
            return c801500VPl;
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.mul16.mul33", "trtgusfloc", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
            return null;
        } catch (NumberFormatException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ac.bu.mul16.mul33", "trtgusfloc", "java/lang/NumberFormatException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e2, "aweme-account-throwable");
            return null;
        }
    }

    @JvmStatic
    public static final void LJIIL(C810030VjK c810030VjK) {
        if (c810030VjK.LIZ == 0) {
            AccountLog.LIZJ("MultiAccount", "info null or userId = 0 in update cur user");
            return;
        }
        if (!C800460VLl.LJI()) {
            AccountLog.LIZJ("MultiAccount", "not login in update cur user");
            return;
        }
        C801500VPl c801500VPlLIZ = C0VQS.LIZ(c810030VjK);
        if (!LIZJ.contains(c801500VPlLIZ.LJIIIZ())) {
            List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) LIZJ);
            mutableList.add(c801500VPlLIZ.LJIIIZ());
            LIZJ = mutableList;
            MultiAccountsDataManager multiAccountsDataManager = LIZ;
            List<String> list = LIZJ;
            multiAccountsDataManager.getClass();
            LJIIIIZZ(list);
        }
        LIZLLL.put(c801500VPlLIZ.LJIIIZ(), c801500VPlLIZ);
        LIZ.getClass();
        LJIIIZ(c801500VPlLIZ);
    }

    @JvmStatic
    public static final boolean LJIIJ(C810030VjK ttUser) {
        boolean z;
        C801500VPl c801500VPl;
        C801500VPl c801500VPl2;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray jSONArrayOptJSONArray;
        String strOptString;
        boolean zLJIIL;
        Intrinsics.checkNotNullParameter(ttUser, "ttUser");
        C801500VPl c801500VPlLIZ = C0VQS.LIZ(ttUser);
        if (LIZJ.contains(c801500VPlLIZ.LJIIIZ())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateAfterLogin login old user not record with appid(");
            sb.append(c801500VPlLIZ.LIZ());
            sb.append(") uid(");
            sb.append(c801500VPlLIZ.LJIIIZ());
            sb.append(") nickName(");
            sb.append(c801500VPlLIZ.LJFF());
            sb.append(')');
            StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateAfterLogin with appid(");
            sb2.append(c801500VPlLIZ.LIZ());
            sb2.append(") uid(");
            sb2.append(c801500VPlLIZ.LJIIIZ());
            sb2.append(") nickName(");
            sb2.append(c801500VPlLIZ.LJFF());
            sb2.append(')');
            StringBuilderCache.release(sb2);
        }
        C801500VPl c801500VPl3 = (C801500VPl) ((LinkedHashMap) LIZLLL).get(c801500VPlLIZ.LJIIIZ());
        if (c801500VPl3 != null) {
            c801500VPlLIZ.LJIJ(c801500VPl3.LJIIJ());
            c801500VPlLIZ.LJIIZILJ(c801500VPl3.LJI());
            c801500VPlLIZ.LJIILIIL(c801500VPl3.LIZIZ());
        }
        int size = LIZJ.size();
        ArrayList arrayList = new ArrayList();
        arrayList.add(c801500VPlLIZ.LJIIIZ());
        JSONObject jSONObject = ttUser.LJIILJJIL;
        if (jSONObject != null && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("app_user_info")) != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("relation_user_info")) != null) {
            int length = jSONArrayOptJSONArray.length();
            c801500VPl = c801500VPlLIZ;
            c801500VPl2 = null;
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject3 != null && (strOptString = jSONObjectOptJSONObject3.optString("user_id")) != null && !TextUtils.equals(strOptString, "0")) {
                    if (LIZJ.contains(strOptString)) {
                        C801500VPl c801500VPlLJFF = LJFF(strOptString);
                        if (c801500VPlLJFF != null) {
                            zLJIIL = c801500VPlLJFF.LJIIL();
                        } else {
                            zLJIIL = true;
                        }
                    } else {
                        zLJIIL = false;
                    }
                    String strOptString2 = jSONObjectOptJSONObject3.optString("sec_uid");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    String strOptString3 = jSONObjectOptJSONObject3.optString("avatar");
                    String str = "";
                    if (strOptString3 == null) {
                        strOptString3 = "";
                    }
                    String strOptString4 = jSONObjectOptJSONObject3.optString("name");
                    if (strOptString4 == null) {
                        strOptString4 = "";
                    }
                    long jOptLong = jSONObjectOptJSONObject3.optLong("appId");
                    boolean zOptBoolean = jSONObjectOptJSONObject3.optBoolean("assist_register");
                    String strOptString5 = jSONObjectOptJSONObject3.optString("relation_user_token");
                    if (strOptString5 == null) {
                        strOptString5 = "";
                    }
                    int iOptInt = jSONObjectOptJSONObject3.optInt("passport_enterprise_user_type", 0);
                    String strOptString6 = jSONObjectOptJSONObject3.optString("business_identity_name");
                    if (strOptString6 != null) {
                        str = strOptString6;
                    }
                    C801500VPl c801500VPl4 = new C801500VPl(strOptString, "", "", strOptString4, strOptString3, strOptString2, jOptLong, Boolean.valueOf(zOptBoolean), zLJIIL, strOptString5, iOptInt, str, null, null);
                    if (c801500VPl4.LJIIJJI()) {
                        c801500VPl2 = c801500VPl4;
                    } else if (Intrinsics.areEqual(c801500VPl4.LIZIZ(), Boolean.FALSE)) {
                        c801500VPl = c801500VPl4;
                    }
                    LIZ.getClass();
                    LJII(c801500VPlLIZ, c801500VPl4);
                    c801500VPl4.LJIIZILJ(c801500VPlLIZ.LJIIIZ());
                    arrayList.add(strOptString);
                    LIZLLL.put(strOptString, c801500VPl4);
                    if (jSONObjectOptJSONObject3.optBoolean("assist_register")) {
                        UserInfoCompat.LIZJ(strOptString);
                    }
                    LJIIIZ(c801500VPl4);
                    if (AnonymousClass0180.LIZ == 1) {
                        Lazy lazy = UserInfoCompat.LIZ;
                        UserInfoCompat.LIZLLL(c801500VPl4.LJIIIZ(), jSONObjectOptJSONObject3.optString("mobile"));
                        String strOptString7 = jSONObjectOptJSONObject3.optString("user_safe_mobile_2fa");
                        String strLJIIIZ = c801500VPl4.LJIIIZ();
                        Intrinsics.checkNotNull(strOptString7);
                        UserInfoCompat.LJ(strLJIIIZ, strOptString7);
                    }
                }
            }
            z = true;
        } else {
            z = true;
            c801500VPl = c801500VPlLIZ;
            c801500VPl2 = null;
        }
        JSONObject jSONObject2 = ttUser.LJIILJJIL;
        if (jSONObject2 != null && (jSONObjectOptJSONObject = jSONObject2.optJSONObject("app_user_info")) != null && jSONObjectOptJSONObject.optBoolean("assist_register")) {
            Lazy lazy2 = UserInfoCompat.LIZ;
            UserInfoCompat.LIZJ(c801500VPlLIZ.LJIIIZ());
            LIZ.getClass();
            LJII(c801500VPl, c801500VPl2);
        }
        arrayList.addAll(LIZJ);
        LIZJ = CollectionsKt___CollectionsKt.distinct(arrayList);
        LIZLLL.put(c801500VPlLIZ.LJIIIZ(), c801500VPlLIZ);
        LIZ.getClass();
        LJIIIZ(c801500VPlLIZ);
        LJIIIIZZ(LIZJ);
        AccountSwitcher accountSwitcher = AccountSwitcher.LIZ;
        String strValueOf = String.valueOf(ttUser.LIZ);
        accountSwitcher.getClass();
        AccountSwitcher.LJI(strValueOf);
        if (LIZJ.size() <= size) {
            return false;
        }
        return z;
    }

    @JvmStatic
    public static final void LJIILIIL(String str, String str2) {
        if (!LIZLLL.containsKey(C800460VLl.LIZLLL())) {
            return;
        }
        C801500VPl c801500VPl = (C801500VPl) ((LinkedHashMap) LIZLLL).get(C800460VLl.LIZLLL());
        if (str != null && str.length() != 0 && c801500VPl != null) {
            c801500VPl.LJIILLIIL(str);
        }
        if (str2 != null && str2.length() != 0 && c801500VPl != null) {
            c801500VPl.LJIILJJIL(str2);
        }
        LIZ.getClass();
        LJIIIZ(c801500VPl);
    }

    public static void LJII(C801500VPl c801500VPl, C801500VPl c801500VPl2) {
        if (c801500VPl.LIZ() == 1112) {
            if (c801500VPl2 != null) {
                if (c801500VPl2.LIZ() != 1112) {
                    if (!Intrinsics.areEqual(c801500VPl2.LIZIZ(), Boolean.TRUE) && c801500VPl2 != null && c801500VPl2.LJ() == 0) {
                        c801500VPl2.LJIJ(c801500VPl.LJIIIZ());
                        c801500VPl.LJIJ(c801500VPl2.LJIIIZ());
                        return;
                    }
                    return;
                }
            } else {
                return;
            }
        }
        if (c801500VPl.LIZ() == 1112 || c801500VPl2 == null || c801500VPl2.LIZ() != 1112 || Intrinsics.areEqual(c801500VPl.LIZIZ(), Boolean.TRUE) || c801500VPl.LJ() != 0) {
            return;
        }
        c801500VPl2.LJIJ(c801500VPl.LJIIIZ());
        c801500VPl.LJIJ(c801500VPl2.LJIIIZ());
    }
}
