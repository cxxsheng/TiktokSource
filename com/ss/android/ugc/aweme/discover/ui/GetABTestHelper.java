package com.ss.android.ugc.aweme.discover.ui;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class GetABTestHelper {
    public static final GetABTestHelper LIZ = new GetABTestHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.discover.ui.GetABTestHelper$KEVA_REPO$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("repo_hybrid_abtests", 0);
        }
    });
    public static final Set<String> LIZJ = SetsKt__SetsKt.mutableSetOf("disable_hot_spot", "show_sort_and_filter", "use_profile_collection_tab", "use_profile_collection_tab_new_syle");
    public static JSONObject LIZLLL;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Set LIZ() {
        /*
            r6 = 0
            com.bytedance.ies.abmock.SettingsManager r2 = com.bytedance.ies.abmock.SettingsManager.getInstance()     // Catch: java.lang.Throwable -> L18
            java.lang.String r1 = "hybrid_get_ab_test"
            java.lang.Class<java.lang.String[]> r0 = java.lang.String[].class
            java.lang.Object r5 = r2.getValue(r1, r0)     // Catch: java.lang.Throwable -> L18
            java.lang.String[] r5 = (java.lang.String[]) r5     // Catch: java.lang.Throwable -> L18
            X.1IUN r0 = X.C1IUN.LIZJ     // Catch: java.lang.Throwable -> L16
            java.lang.String[] r6 = r0.LLLLLIL()     // Catch: java.lang.Throwable -> L16
            goto L25
        L16:
            r4 = move-exception
            goto L1a
        L18:
            r4 = move-exception
            r5 = r6
        L1a:
            java.lang.String r3 = "c.s.a.u.aw.d.ui.get7"
            java.lang.String r2 = "gabtespic2se"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L25:
            if (r5 == 0) goto L2c
            java.util.Set<java.lang.String> r0 = com.ss.android.ugc.aweme.discover.ui.GetABTestHelper.LIZJ
            kotlin.collections.CollectionsKt.addAll(r0, r5)
        L2c:
            if (r6 == 0) goto L33
            java.util.Set<java.lang.String> r0 = com.ss.android.ugc.aweme.discover.ui.GetABTestHelper.LIZJ
            kotlin.collections.CollectionsKt.addAll(r0, r6)
        L33:
            java.util.Set<java.lang.String> r0 = com.ss.android.ugc.aweme.discover.ui.GetABTestHelper.LIZJ
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.GetABTestHelper.LIZ():java.util.Set");
    }

    public final synchronized JSONObject LIZIZ() {
        JSONObject jSONObject = LIZLLL;
        if (jSONObject != null) {
            Intrinsics.checkNotNull(jSONObject, "null cannot be cast to non-null type org.json.JSONObject");
            return jSONObject;
        }
        try {
            Object value = LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return new JSONObject(((Keva) value).getString("hybrid_abtest", ""));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.get7", "gpic6abtes2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return new JSONObject();
        }
    }

    public final synchronized void LIZLLL(JsonObject rawJson) {
        JsonObject jsonObject;
        Intrinsics.checkNotNullParameter(rawJson, "rawJson");
        JsonElement jsonElement = rawJson.get("data");
        if (jsonElement instanceof JsonObject) {
            jsonObject = (JsonObject) jsonElement;
        } else {
            jsonObject = null;
        }
        JSONObject jSONObject = new JSONObject();
        if (jsonObject != null) {
            for (String str : LIZ()) {
                JsonElement jsonElement2 = jsonObject.get(str);
                if (jsonElement2 != null) {
                    jSONObject.put(str, jsonElement2.deepCopy());
                }
            }
        }
        LIZLLL = jSONObject;
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((Keva) value).storeString("hybrid_abtest", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }

    public final void LIZJ(JSONObject jSONObject, Function1<? super String, Unit> onSuccess, Function1<? super Exception, Unit> onFail) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        Object objOpt;
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        if (jSONObject == null) {
            jSONArrayOptJSONArray = null;
        } else {
            try {
                jSONArrayOptJSONArray = jSONObject.optJSONArray("ab_test_names");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.get7", "h", "java/lang/Exception", ProfileManager.VERSION);
                onFail.invoke(e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        JSONObject jSONObjectLIZIZ = LIZIZ();
        if (jSONArrayOptJSONArray == null) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZIZ);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            onSuccess.invoke(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            String strOptString = jSONArrayOptJSONArray.optString(i);
            if (strOptString != null && (objOpt = jSONObjectLIZIZ.opt(strOptString)) != null) {
                jSONObject2.put(strOptString, objOpt);
            }
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
        onSuccess.invoke(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
    }
}
