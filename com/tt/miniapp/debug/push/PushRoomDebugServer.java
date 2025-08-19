package com.tt.miniapp.debug.push;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.base.helper.MiniAppVersionHelper;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.bdp.serviceapi.defaults.platform.BdpPlatformService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.debug.push.PushRoomDebugActivity;
import com.tt.miniapp.jsbridge.V8Serializer;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.Response;
import okhttp3.WebSocket;
import okio.ByteString;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class PushRoomDebugServer extends AbsPushDebugServer {
    public static final PushRoomDebugServer INSTANCE = new PushRoomDebugServer();

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SchemaInfo.Host.values().length];
            try {
                iArr[SchemaInfo.Host.MICROAPP.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.deb.pus.PushRoomDebugServer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[SchemaInfo.Host.MICROGAME.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.deb.pus.PushRoomDebugServer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final void mpPushRoomServerSchema() {
        EcoCoreEvent.Companion.builder("mp_push_room_server_schema", null, null, null).flush();
    }

    @Override // com.tt.miniapp.debug.push.AbsPushDebugServer
    public void onClosed(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        clearFileDiff(context);
    }

    private final void clearFileDiff(Context context) {
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context), "bdp/launch_override");
        if (file.exists()) {
            FilesKt__UtilsKt.deleteRecursively(file);
        }
    }

    private final void mpPushRoomServerReceive(String str) {
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_push_room_server_recv", null, null, null);
        builder.kv("type", str);
        builder.flush();
    }

    private final void mpPushRoomServerSend(String str) {
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_push_room_server_send", null, null, null);
        builder.kv("type", str);
        builder.flush();
    }

    private final void coldBoot(SchemaInfo schemaInfo) {
        BdpStartUpParam bdpStartUpParam = new BdpStartUpParam();
        Bundle bundle = new Bundle();
        bundle.putBoolean("isPushDebug", true);
        bdpStartUpParam.setExtras(bundle);
        ((BdpPlatformService) BdpManager.getInst().getService(BdpPlatformService.class)).open(schemaInfo.toSchema(), bdpStartUpParam, null);
    }

    private final void sendReloadEnd(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target", "ide");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("id", str);
        jSONObject2.put("type", "reloadEnd");
        jSONObject2.put("timestamp", System.currentTimeMillis());
        jSONObject.put("body", jSONObject2);
        send(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }

    public final void onConfirm(Context context, PushRoomParams params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        connect(context, params.server, params.localServer);
        mpPushRoomServerSchema();
    }

    @Override // com.tt.miniapp.debug.push.AbsPushDebugServer
    public void onReceiveMessage(Context context, String message) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            onReceiveMessage(context, new JSONObject(message));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.deb.pus.pus11", "orec1me", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("AbsPushDebugServer", e);
        }
    }

    @Override // com.tt.miniapp.debug.push.AbsPushDebugServer
    public void onReceiveMessage(Context context, ByteString str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "str");
        if (str.getByte(0) == 123 && str.getByte(1) == 34) {
            onReceiveMessage(context, str.utf8());
            return;
        }
        try {
            Object objDeserializeParam = V8Serializer.deserializeParam(str.asByteBuffer());
            if (objDeserializeParam instanceof JSONObject) {
                onReceiveMessage(context, (JSONObject) objDeserializeParam);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.deb.pus.pus11", "orec1me", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("AbsPushDebugServer", e);
        }
    }

    @Override // com.tt.miniapp.debug.push.AbsPushDebugServer
    public boolean handleTmaTest(Context context, Uri uri) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.deb.pus.pus11", "htmtes", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.i("AbsPushDebugServer", th);
        }
        if (!Intrinsics.areEqual("pushRoomServer", uri.getQueryParameter("action"))) {
            return false;
        }
        String queryParameter = uri.getQueryParameter("appid");
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
        if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "tmatest", false, 2, (Object) null)) {
            i = 1;
        } else {
            i = 2;
        }
        String queryParameter2 = uri.getQueryParameter("server");
        String queryParameter3 = uri.getQueryParameter("localServer");
        String queryParameter4 = uri.getQueryParameter("type");
        String queryParameter5 = uri.getQueryParameter("developer_name");
        String queryParameter6 = uri.getQueryParameter("local_debug");
        if (queryParameter6 == null) {
            queryParameter6 = "false";
        }
        boolean zAreEqual = Intrinsics.areEqual(queryParameter6, "true");
        if (queryParameter2 != null && queryParameter2.length() > 0 && ((StringsKt__StringsJVMKt.startsWith$default(queryParameter2, "wss:", false, 2, null) && !zAreEqual) || (StringsKt__StringsJVMKt.startsWith$default(queryParameter2, "ws:", false, 2, null) && zAreEqual))) {
            startCheckPermissionActivity(context, queryParameter2, queryParameter3, queryParameter5, queryParameter, queryParameter4, i);
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void onReceiveMessage(android.content.Context r20, org.json.JSONObject r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 576
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.debug.push.PushRoomDebugServer.onReceiveMessage(android.content.Context, org.json.JSONObject):void");
    }

    private final void mpPushRoomServerConnectSuccess(Context context, String str, int i, long j) {
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_push_room_server_connect", null, null, null);
        builder.kv("result", "success");
        builder.kv("url", str);
        builder.kv("status", Integer.valueOf(i));
        builder.kv("total_duration", Long.valueOf(j));
        builder.kv("net_available", Integer.valueOf(NetUtil.isNetworkAvailable(context) ? 1 : 0));
        builder.flush();
    }

    @Override // com.tt.miniapp.debug.push.AbsPushDebugServer
    public void onConnected(Context context, WebSocket webSocket, long j, String url, int i) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(webSocket, "webSocket");
        Intrinsics.checkNotNullParameter(url, "url");
        if (context instanceof PushRoomDebugActivity) {
            ((PushRoomDebugActivity) context).finish();
        }
        mpPushRoomServerConnectSuccess(context, url, i, SystemClock.elapsedRealtime() - j);
        BdpHostInfo hostInfo = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("target", "ide");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("type", "deviceInfo");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("appName", hostInfo.getAppName());
            jSONObject3.put("platform", "android");
            jSONObject3.put(Constants.PHONE_BRAND, DevicesUtil.getBrand());
            jSONObject3.put("model", DevicesUtil.getModel());
            jSONObject3.put("sdkVersion", MiniAppVersionHelper.INSTANCE.getMiniAppSdkVersion());
            jSONObject3.put("appChannel", BdpAppInfoUtil.getInstance().getChannel());
            jSONObject2.put("data", jSONObject3);
            jSONObject.put("body", jSONObject2);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().apply {\n   …\n            }.toString()");
            webSocket.send(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            BdpLogger.i("AbsPushDebugServer", "send", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        } catch (Exception e) {
            e = e;
        }
        try {
            mpPushRoomServerSend("deviceInfo");
        } catch (Exception e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.tt.m.deb.pus.pus11", "ocon42", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("AbsPushDebugServer", e);
        }
    }

    private final void mpPushRoomServerConnectFailed(Context context, String str, int i, long j, int i2, String str2) {
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_push_room_server_connect", null, null, null);
        builder.kv("result", "fail");
        builder.kv("url", str);
        builder.kv("status", Integer.valueOf(i));
        builder.kv("total_duration", Long.valueOf(j));
        builder.kv("error_code", Integer.valueOf(i2));
        builder.kv("error_msg", str2);
        builder.kv("net_available", Integer.valueOf(NetUtil.isNetworkAvailable(context) ? 1 : 0));
        builder.flush();
    }

    @Override // com.tt.miniapp.debug.push.AbsPushDebugServer
    public void onConnectFailed(Context context, Throwable th, Response response, long j, String url, int i) {
        int iCode;
        String strMessage;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        super.onConnectFailed(context, th, response, j, url, i);
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        if (response != null) {
            iCode = response.code();
        } else {
            iCode = -1;
        }
        if ((th == null || (strMessage = th.getMessage()) == null) && (response == null || (strMessage = response.message()) == null)) {
            strMessage = "unknown";
        }
        mpPushRoomServerConnectFailed(context, url, i, jElapsedRealtime, iCode, strMessage);
        if (context instanceof PushRoomDebugActivity) {
            ((PushRoomDebugActivity) context).showErrorDialog(StringsKt__StringsJVMKt.startsWith$default(url, "ws:", false, 2, null));
            return;
        }
        ToastUtils toastUtils = ToastUtils.INSTANCE;
        String string = context.getString(R.string.__res_0x7f115a70);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.stri…remote_debug_scan_failed)");
        toastUtils.showToast(context, string, 1);
    }

    private final void startCheckPermissionActivity(Context context, String str, String str2, String str3, String str4, String str5, int i) {
        int i2;
        try {
            PushRoomDebugActivity.Companion companion = PushRoomDebugActivity.Companion;
            if (Intrinsics.areEqual(str5, "preview")) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            Intent intentGenIntent = companion.genIntent(context, new PushRoomParams(str, str2, str3, str4, i2, i));
            intentGenIntent.addFlags(268435456);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intentGenIntent);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.deb.pus.pus11", "stchpeac", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("AbsPushDebugServer", th);
        }
    }
}
