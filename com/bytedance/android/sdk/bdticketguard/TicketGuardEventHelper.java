package com.bytedance.android.sdk.bdticketguard;

import X.C809820Viz;
import X.C809830Vj0;
import X.C812800Vnn;
import X.C812910Vny;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS114S1000000_19;
import kotlin.jvm.internal.ALambdaS43S2000000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class TicketGuardEventHelper {
    public static final /* synthetic */ KProperty[] LIZ;
    public static Function0<Boolean> LIZIZ;
    public static boolean LIZJ;
    public static final Lazy LIZLLL;
    public static final TicketGuardEventHelper LJ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TicketGuardEventHelper.class), "didReportSp", "getDidReportSp()Landroid/content/SharedPreferences;");
        Reflection.property1(propertyReference1Impl);
        LIZ = new KProperty[]{propertyReference1Impl};
        LJ = new TicketGuardEventHelper();
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(95));
    }

    public static String LIZIZ(Throwable th) {
        if (th == null) {
            return "";
        }
        String stackTraceString = Log.getStackTraceString(th);
        Intrinsics.checkExpressionValueIsNotNull(stackTraceString, "Log.getStackTraceString(throwable)");
        return stackTraceString;
    }

    @JvmStatic
    public static final void LJIIL(String str) throws JSONException {
        TicketGuardEventHelper ticketGuardEventHelper = LJ;
        ALambdaS114S1000000_19 aLambdaS114S1000000_19 = new ALambdaS114S1000000_19(str, 1);
        ticketGuardEventHelper.getClass();
        LJ("load_remote_cert_finish", "all", null, null, 0, aLambdaS114S1000000_19);
    }

    public final void LJIIJJI(String str) throws JSONException {
        ALambdaS114S1000000_19 aLambdaS114S1000000_19 = new ALambdaS114S1000000_19(str, 0);
        getClass();
        LJ("load_local_cert_finish", "all", null, null, 0, aLambdaS114S1000000_19);
    }

    public final void LJIJI(String str) throws JSONException {
        ALambdaS114S1000000_19 aLambdaS114S1000000_19 = new ALambdaS114S1000000_19(str, 2);
        getClass();
        LJ("update_local_cert", "all", null, null, 0, aLambdaS114S1000000_19);
    }

    public final void LJIIJ(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("error_code", -1);
        jSONObject.put("error_desc", str);
        onEvent("bd_ticket_guard_load_local_cert_fail", jSONObject);
        getClass();
        LJ("load_local_cert_finish", "all", str, null, -1, null);
    }

    public static String LIZ(Throwable th) {
        String strLIZIZ;
        String strRelease;
        if (th != null) {
            if (th instanceof AttestationRemoteException) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AttestationFailedException: ");
                sb.append(((AttestationRemoteException) th).getErrorCode());
                return StringBuilderCache.release(sb);
            }
            String message = th.getMessage();
            if (message != null && message.length() != 0) {
                strLIZIZ = th.getMessage();
            } else {
                strLIZIZ = LIZIZ(th);
            }
            String strRelease2 = "";
            if (th.getCause() == null) {
                strRelease = "";
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" [Cause: ");
                sb2.append(LIZ(th.getCause()));
                sb2.append("]");
                strRelease = StringBuilderCache.release(sb2);
            }
            if (!(th instanceof AttestationLocalException)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(th.getClass().getName());
                sb3.append(": ");
                strRelease2 = StringBuilderCache.release(sb3);
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease2);
            sb4.append(strLIZIZ);
            sb4.append(strRelease);
            return StringBuilderCache.release(sb4);
        }
        return "null";
    }

    public static String LIZJ(String str, boolean z) {
        if (!z) {
            if (StringsKt__StringsJVMKt.startsWith$default(str, "/passport/", false, 2, null)) {
                return "bd_ticket_guard_use_ticket_fail_no_sign";
            }
            return "bd_ticket_guard_downstream_use_ticket_fail_no_sign";
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str, "/passport/", false, 2, null)) {
            return "bd_ticket_guard_use_ticket_fail";
        }
        return "bd_ticket_guard_downstream_use_ticket_fail";
    }

    public final void LJIIIZ(String str, String str2) throws JSONException {
        ALambdaS43S2000000_19 aLambdaS43S2000000_19 = new ALambdaS43S2000000_19(str, str2, 1);
        getClass();
        LJ("ticket_sign_update", "x-tt-token", null, null, 0, aLambdaS43S2000000_19);
    }

    public static void LIZLLL(long j, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        int i = 0;
        if (str != null && str.length() != 0) {
            i = -1;
        }
        jSONObject.put("error_code", i);
        jSONObject.put("error_desc", str);
        jSONObject.put("duration", j);
        onEvent("bd_ticket_guard_decrypt_result", jSONObject);
    }

    @JvmStatic
    public static final void onEvent(String str, JSONObject jSONObject) throws JSONException {
        jSONObject.put("params_for_special", "uc_login");
        jSONObject.put("bd_ticket_sdk_version", "2.1.15-rc.44");
        C809820Viz.LJJIJIIJI.getClass();
        C809830Vj0 c809830Vj0 = C809820Viz.LJFF;
        KProperty[] kPropertyArr = C809820Viz.LIZLLL;
        jSONObject.put("ticket_guard_config_version", c809830Vj0.LIZ.LIZ());
        TicketGuardManager ticketGuardManager = C812800Vnn.LIZ;
        if (ticketGuardManager != null) {
            ticketGuardManager.onEvent(str, jSONObject);
        }
    }

    @JvmStatic
    public static final void LJIILIIL(String str, String str2, String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, str);
        jSONObject.put("original_text", str2);
        jSONObject.put("stacktrace", str3);
        onEvent("bd_ticket_guard_parse_json_error", jSONObject);
    }

    @JvmStatic
    public static final void LJI(int i, int i2, Throwable th) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("error_code", i);
        LJ.getClass();
        jSONObject.put("error_desc", LIZIZ(th));
        jSONObject.put("attempt_count", i2);
        onEvent("bd_ticket_guard_get_csr", jSONObject);
    }

    @JvmStatic
    public static final void LJIILLIIL(long j, String str, String str2, boolean z) throws JSONException {
        int i;
        JSONObject jSONObject = new JSONObject();
        if (z) {
            i = 0;
        } else {
            i = -1;
        }
        jSONObject.put("error_code", i);
        jSONObject.put("error_desc", str);
        jSONObject.put("duration", j);
        jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str2);
        jSONObject.put("key_type", "ree");
        onEvent("bd_ticket_guard_create_signature", jSONObject);
    }

    @JvmStatic
    public static final void LJIILJJIL(boolean z, Throwable th, int i, long j, String str) throws JSONException {
        int i2;
        JSONObject jSONObject = new JSONObject();
        if (z) {
            i2 = 0;
        } else {
            i2 = -1;
        }
        jSONObject.put("error_code", i2);
        LJ.getClass();
        jSONObject.put("error_desc", LIZIZ(th));
        jSONObject.put("attempt_count", i);
        jSONObject.put("duration", j);
        jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
        jSONObject.put("key_type", "tee");
        onEvent("bd_ticket_guard_create_signature", jSONObject);
    }

    @JvmStatic
    public static final void LJIJ(int i, int i2, long j, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("error_code", i);
        jSONObject.put("error_desc", str);
        jSONObject.put("duration", j);
        jSONObject.put("attempt_count", i2);
        jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str2);
        onEvent("bd_ticket_guard_sign_client_data", jSONObject);
    }

    public static void LJ(String str, String str2, String str3, String str4, int i, Function0 function0) throws JSONException {
        Object objInvoke = str4;
        if (!LIZJ) {
            return;
        }
        if (str4 == null) {
            if (function0 != null) {
                objInvoke = function0.invoke();
            } else {
                objInvoke = null;
            }
        }
        String strValueOf = String.valueOf(objInvoke);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ticket full log: event_type=");
        sb.append(str);
        sb.append(", error_code=");
        sb.append(i);
        sb.append(", error_desc=");
        sb.append(str3);
        sb.append(", extraInfo=");
        sb.append(strValueOf);
        C812910Vny.LIZ("TicketGuardEventHelper", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event_type", str);
        jSONObject.put("ticket_name", str2);
        jSONObject.put("error_code", i);
        jSONObject.put("error_desc", str3);
        jSONObject.put("extra_info", strValueOf);
        onEvent("bd_ticket_guard_full_path", jSONObject);
    }

    @JvmStatic
    public static final void LJII(int i, Throwable th, final long j, boolean z, final int i2, final String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("error_code", i);
        TicketGuardEventHelper ticketGuardEventHelper = LJ;
        ticketGuardEventHelper.getClass();
        jSONObject.put("error_desc", LIZIZ(th));
        jSONObject.put("duration", j);
        jSONObject.put("is_first_generate", z ? 1 : 0);
        jSONObject.put("attempt_count", i2);
        jSONObject.put(Scene.SCENE_SERVICE, str);
        jSONObject.put("key_type", "tee");
        onEvent("bd_ticket_guard_get_private_key", jSONObject);
        Function0<String> function0 = new Function0<String>() { // from class: com.bytedance.android.sdk.bdticketguard.TicketGuardEventHelper$monitorGetKeyPair$buildExtraInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("attempt_count", i2);
                jSONObject2.put(Scene.SCENE_SERVICE, str);
                jSONObject2.put("duration", j);
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            }
        };
        if (z) {
            String strLIZIZ = LIZIZ(th);
            ticketGuardEventHelper.getClass();
            LJ("create_tee_private_key", "all", strLIZIZ, null, i, function0);
        } else {
            String strLIZIZ2 = LIZIZ(th);
            ticketGuardEventHelper.getClass();
            LJ("load_tee_private_key", "all", strLIZIZ2, null, i, function0);
        }
    }

    @JvmStatic
    public static final void LJIIIIZZ(long j, long j2, long j3, String str, String str2, int i, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("error_code", i);
        if (str != null) {
            jSONObject.put("error_desc", str);
        }
        jSONObject.put("duration", j);
        jSONObject.put("delta_duration", j2);
        jSONObject.put("sp_duration", j3);
        TicketGuardEventHelper ticketGuardEventHelper = LJ;
        ticketGuardEventHelper.getClass();
        jSONObject.put("is_first_generate", z ? 1 : 0);
        jSONObject.put(Scene.SCENE_SERVICE, str2);
        jSONObject.put("key_type", "ree");
        ALambdaS850S0100000_19 aLambdaS850S0100000_19 = new ALambdaS850S0100000_19(jSONObject, 49);
        onEvent("bd_ticket_guard_get_private_key", jSONObject);
        if (z) {
            ticketGuardEventHelper.getClass();
            LJ("create_ree_private_key", "all", str, null, i, aLambdaS850S0100000_19);
        } else {
            ticketGuardEventHelper.getClass();
            LJ("load_ree_private_key", "all", str, null, i, aLambdaS850S0100000_19);
        }
    }

    @JvmStatic
    public static final void LJIILL(boolean z, String str, long j, long j2, String str2, boolean z2, boolean z3) throws JSONException {
        int i;
        Boolean boolInvoke;
        JSONObject jSONObject = new JSONObject();
        int i2 = 0;
        if (z) {
            i = 0;
        } else {
            i = -1;
        }
        jSONObject.put("error_code", i);
        jSONObject.put("error_desc", str);
        jSONObject.put("duration", j);
        jSONObject.put("elapsed_nano_time", j2);
        LJ.getClass();
        Function0<Boolean> function0 = LIZIZ;
        if (function0 != null) {
            boolInvoke = function0.invoke();
        } else {
            boolInvoke = null;
        }
        if (Intrinsics.areEqual(boolInvoke, Boolean.TRUE)) {
            i2 = 1;
        } else if (!Intrinsics.areEqual(boolInvoke, Boolean.FALSE)) {
            if (boolInvoke == null) {
                i2 = -1;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        jSONObject.put("is_in_foreground", i2);
        jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str2);
        jSONObject.put("key_type", "ree_ecdh_hmac");
        jSONObject.put("is_standardized_hmac", z2 ? 1 : 0);
        jSONObject.put("is_hmac_cache_enabled", z3 ? 1 : 0);
        onEvent("bd_ticket_guard_create_signature", jSONObject);
    }

    @JvmStatic
    public static final void LJIIZILJ(long j, String str, String str2, String str3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) throws JSONException {
        int i;
        JSONObject jSONObject = new JSONObject();
        if (z) {
            i = 0;
        } else {
            i = -1;
        }
        jSONObject.put("error_code", i);
        jSONObject.put("error_desc", str);
        jSONObject.put("duration", j);
        jSONObject.put(Scene.SCENE_SERVICE, str2);
        jSONObject.put("logid", str3);
        TicketGuardEventHelper ticketGuardEventHelper = LJ;
        ticketGuardEventHelper.getClass();
        jSONObject.put("local_client_cert", z2 ? 1 : 0);
        ticketGuardEventHelper.getClass();
        jSONObject.put("local_server_cert", z3 ? 1 : 0);
        ticketGuardEventHelper.getClass();
        jSONObject.put("local_server_cert_sn", z3 ? 1 : 0);
        ticketGuardEventHelper.getClass();
        jSONObject.put("remote_client_cert", z4 ? 1 : 0);
        ticketGuardEventHelper.getClass();
        jSONObject.put("remote_server_cert", z5 ? 1 : 0);
        ticketGuardEventHelper.getClass();
        jSONObject.put("remote_server_cert_sn", z6 ? 1 : 0);
        onEvent("bd_ticket_guard_get_cert", jSONObject);
    }
}
