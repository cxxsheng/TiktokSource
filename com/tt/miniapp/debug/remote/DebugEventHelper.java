package com.tt.miniapp.debug.remote;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class DebugEventHelper {
    public static final DebugEventHelper INSTANCE = new DebugEventHelper();

    @JvmStatic
    public static final void mpRemoteDebugCommonMonitor(BdpAppContext bdpAppContext, String cdpCursor, String cdpBlockMethod) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        Intrinsics.checkNotNullParameter(cdpCursor, "cdpCursor");
        Intrinsics.checkNotNullParameter(cdpBlockMethod, "cdpBlockMethod");
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_remote_debug_common_monitor", bdpAppContext, null, null);
        builder.kv("cdp_cursor", cdpCursor);
        builder.kv("cdp_block_method", cdpBlockMethod);
        builder.flush();
    }

    @JvmStatic
    public static final void mpRemoteDebugRetry(BdpAppContext bdpAppContext, String str, long j, int i, String str2, int i2, String str3, boolean z, boolean z2) throws NumberFormatException {
        JSONObject jsonObjectCustomField;
        String strOptString;
        String strOptString2;
        int i3;
        String customField;
        String strOptString3;
        String strOptString4;
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        boolean zIsNetworkAvailable = NetUtil.isNetworkAvailable(bdpAppContext.getApplicationContext());
        SchemaInfo schemeInfo = bdpAppContext.getAppInfo().getSchemeInfo();
        if (schemeInfo != null) {
            jsonObjectCustomField = schemeInfo.getJsonObjectCustomField("ide_config");
        } else {
            jsonObjectCustomField = null;
        }
        if (jsonObjectCustomField != null) {
            strOptString = jsonObjectCustomField.optString("ide_version");
        } else {
            strOptString = null;
        }
        String str4 = "unknown";
        if (strOptString == null) {
            strOptString = "unknown";
        }
        if (jsonObjectCustomField != null && (strOptString4 = jsonObjectCustomField.optString("ide_os")) != null) {
            str4 = strOptString4;
        }
        if (jsonObjectCustomField != null) {
            strOptString2 = jsonObjectCustomField.optString("ide_device_id");
        } else {
            strOptString2 = null;
        }
        String str5 = "";
        if (strOptString2 == null) {
            strOptString2 = "";
        }
        if (jsonObjectCustomField != null && (strOptString3 = jsonObjectCustomField.optString("ide_user_id")) != null) {
            str5 = strOptString3;
        }
        SchemaInfo schemeInfo2 = bdpAppContext.getAppInfo().getSchemeInfo();
        if (schemeInfo2 != null && (customField = schemeInfo2.getCustomField("ide_inspect_version")) != null) {
            i3 = Integer.parseInt(customField);
        } else {
            i3 = 0;
        }
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_remote_debug_retry", bdpAppContext, null, null);
        builder.kv("ide_version", strOptString);
        builder.kv("ide_os", str4);
        builder.kv("ide_device_id", strOptString2);
        builder.kv("ide_user_id", str5);
        builder.kv("inspect_version", Integer.valueOf(i3));
        builder.kv("type", str);
        builder.kv("total_duration", Long.valueOf(j));
        builder.kv("retry_count", Integer.valueOf(i));
        builder.kv("net_available", Integer.valueOf(zIsNetworkAvailable ? 1 : 0));
        builder.kv("debug_status", str2);
        builder.kv("status", Integer.valueOf(i2));
        builder.kv("url", str3);
        builder.kv("in_local_network", Integer.valueOf(z ? 1 : 0));
        builder.kv("is_server_switch", Integer.valueOf(z2 ? 1 : 0));
        builder.flush();
    }

    @JvmStatic
    public static final void mpRemoteDebugStart(BdpAppContext bdpAppContext, String str, String str2, String str3, String str4, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_remote_debug_start", bdpAppContext, null, null);
        builder.kv("ide_version", str);
        builder.kv("ide_os", str2);
        builder.kv("ide_device_id", str3);
        builder.kv("ide_user_id", str4);
        builder.kv("inspect_version", Integer.valueOf(i));
        builder.kv("use_local_network", Integer.valueOf(z ? 1 : 0));
        builder.kv("in_local_network", Integer.valueOf(z2 ? 1 : 0));
        builder.kv("in_ipv4", Integer.valueOf(z3 ? 1 : 0));
        builder.kv("is_server_switch", Integer.valueOf(z4 ? 1 : 0));
        builder.flush();
    }

    @JvmStatic
    public static final void mpRemoteDebugResult(BdpAppContext bdpAppContext, String str, long j, long j2, int i, String str2, String str3, int i2, String str4, boolean z, boolean z2, boolean z3, Boolean bool, Boolean bool2) {
        JSONObject jsonObjectCustomField;
        String strOptString;
        String strOptString2;
        int i3;
        String customField;
        String strOptString3;
        String strOptString4;
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        boolean zIsNetworkAvailable = NetUtil.isNetworkAvailable(bdpAppContext.getApplicationContext());
        SchemaInfo schemeInfo = bdpAppContext.getAppInfo().getSchemeInfo();
        if (schemeInfo != null) {
            jsonObjectCustomField = schemeInfo.getJsonObjectCustomField("ide_config");
        } else {
            jsonObjectCustomField = null;
        }
        if (jsonObjectCustomField != null) {
            strOptString = jsonObjectCustomField.optString("ide_version");
        } else {
            strOptString = null;
        }
        String str5 = "unknown";
        if (strOptString == null) {
            strOptString = "unknown";
        }
        if (jsonObjectCustomField != null && (strOptString4 = jsonObjectCustomField.optString("ide_os")) != null) {
            str5 = strOptString4;
        }
        if (jsonObjectCustomField != null) {
            strOptString2 = jsonObjectCustomField.optString("ide_device_id");
        } else {
            strOptString2 = null;
        }
        String str6 = "";
        if (strOptString2 == null) {
            strOptString2 = "";
        }
        if (jsonObjectCustomField != null && (strOptString3 = jsonObjectCustomField.optString("ide_user_id")) != null) {
            str6 = strOptString3;
        }
        SchemaInfo schemeInfo2 = bdpAppContext.getAppInfo().getSchemeInfo();
        if (schemeInfo2 != null && (customField = schemeInfo2.getCustomField("ide_inspect_version")) != null) {
            i3 = Integer.parseInt(customField);
        } else {
            i3 = 0;
        }
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_remote_debug_result", bdpAppContext, null, null);
        builder.kv("ide_version", strOptString);
        builder.kv("ide_os", str5);
        builder.kv("ide_device_id", strOptString2);
        builder.kv("ide_user_id", str6);
        builder.kv("inspect_version", Integer.valueOf(i3));
        builder.kv("result", str);
        builder.kv("total_duration", Long.valueOf(j));
        builder.kv("total_duration", Long.valueOf(j));
        builder.kv("duration", Long.valueOf(j2));
        builder.kv("error_code", Integer.valueOf(i));
        builder.kv("error_msg", str2);
        builder.kv("net_available", Integer.valueOf(zIsNetworkAvailable ? 1 : 0));
        builder.kv("debug_status", str3);
        builder.kv("status", Integer.valueOf(i2));
        builder.kv("url", str4);
        builder.kv("in_local_network", Integer.valueOf(z ? 1 : 0));
        builder.kv("is_server_switch", Integer.valueOf(z2 ? 1 : 0));
        builder.kv("is_local_fast_debug", Integer.valueOf(z3 ? 1 : 0));
        builder.kv("has_hot_reload", bool);
        builder.kv("hot_reload_result", bool2);
        builder.flush();
    }
}
