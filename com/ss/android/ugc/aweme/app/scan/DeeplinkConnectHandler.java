package com.ss.android.ugc.aweme.app.scan;

import X.C1271920j5v;
import X.C1281460jLJ;
import X.C1281470jLK;
import X.C942670aWs;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.google.gson.Gson;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;

@ScanHandler(desc = "测试deeplink长链接", isDebug = true, owner = "liyu.1996@bytedance.com", priority = 7000, uri = {".*///.*"})
/* loaded from: classes21.dex */
public final class DeeplinkConnectHandler extends AbstractScanResultHandler {
    public static final C1281470jLK Companion = new Object() { // from class: X.0jLK
    };

    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        return "test";
    }

    public static final class ConnectHandler extends WebSocketListener {
        public final String LIZ;
        public final Lazy LIZIZ;

        public ConnectHandler(String wsUrl) {
            Intrinsics.checkNotNullParameter(wsUrl, "wsUrl");
            this.LIZ = wsUrl;
            this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(426));
        }

        @Override // okhttp3.WebSocketListener
        public final void onMessage(WebSocket webSocket, ByteString bytes) {
            Intrinsics.checkNotNullParameter(webSocket, "webSocket");
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            super.onMessage(webSocket, bytes);
        }

        @Override // okhttp3.WebSocketListener
        public final void onOpen(WebSocket webSocket, Response response) {
            Intrinsics.checkNotNullParameter(webSocket, "webSocket");
            Intrinsics.checkNotNullParameter(response, "response");
            super.onOpen(webSocket, response);
        }

        @Override // okhttp3.WebSocketListener
        public final void onMessage(WebSocket webSocket, String str) {
            String strLIZ;
            Intrinsics.checkNotNullParameter(webSocket, "webSocket");
            super.onMessage(webSocket, str);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                C1281460jLJ c1281460jLJ = (C1281460jLJ) ((Gson) this.LIZIZ.getValue()).fromJson(str, C1281460jLJ.class);
                Intent intent = new Intent();
                if (c1281460jLJ == null) {
                    strLIZ = null;
                } else {
                    strLIZ = c1281460jLJ.LIZ();
                }
                Uri uri = Uri.parse(strLIZ);
                if (TextUtils.equals("aweme", uri.getScheme())) {
                    Context currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                    if (currentActivity == null) {
                        currentActivity = AppContextManager.INSTANCE.getApplicationContext();
                    }
                    SmartRouter.buildRoute(currentActivity, c1281460jLJ.LIZ()).open();
                    return;
                }
                if (!TextUtils.equals("http", uri.getScheme()) && !TextUtils.equals("https", uri.getScheme())) {
                    intent.setData(uri.buildUpon().scheme("snssdk" + C1271920j5v.LIZ).build());
                    if (c1281460jLJ != null && Intrinsics.areEqual(c1281460jLJ.LIZIZ(), Boolean.TRUE)) {
                        intent.putExtra("ws", this.LIZ);
                    }
                } else {
                    intent.setData(uri);
                    intent.setAction("android.intent.action.VIEW");
                    intent.addCategory("android.intent.category.BROWSABLE");
                }
                intent.setFlags(268435456);
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(AppContextManager.INSTANCE.getApplicationContext(), intent);
                if (c1281460jLJ != null && Intrinsics.areEqual(c1281460jLJ.LIZIZ(), Boolean.TRUE)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.sca.dee18", "ome", "java/lang/Exception", ProfileManager.VERSION);
            }
        }

        @Override // okhttp3.WebSocketListener
        public final void onClosed(WebSocket webSocket, int i, String reason) {
            Intrinsics.checkNotNullParameter(webSocket, "webSocket");
            Intrinsics.checkNotNullParameter(reason, "reason");
            super.onClosed(webSocket, i, reason);
        }

        @Override // okhttp3.WebSocketListener
        public final void onClosing(WebSocket webSocket, int i, String reason) {
            Intrinsics.checkNotNullParameter(webSocket, "webSocket");
            Intrinsics.checkNotNullParameter(reason, "reason");
            super.onClosing(webSocket, i, reason);
        }

        @Override // okhttp3.WebSocketListener
        public final void onFailure(WebSocket webSocket, Throwable t2, Response response) {
            Intrinsics.checkNotNullParameter(webSocket, "webSocket");
            Intrinsics.checkNotNullParameter(t2, "t");
            super.onFailure(webSocket, t2, response);
        }
    }

    public final void connectWebSocket(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Request.Builder builder = new Request.Builder();
        builder.url(url);
        Request requestBuild = builder.build();
        OkHttpClient okHttpClient = new OkHttpClient();
        okHttpClient.newWebSocket(requestBuild, new ConnectHandler(url));
        okHttpClient.dispatcher().executorService().shutdown();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public boolean doHandle(ScanResult scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        String result = scanResult.getResult();
        if (result != null && !TextUtils.isEmpty(result)) {
            Uri uri = Uri.parse(result);
            if (TextUtils.equals("", uri.getHost())) {
                Intrinsics.checkNotNull(uri);
                connectWebSocket(buildDeepLinkUrl(uri));
                C942670aWs.LIZIZ("DeeplinkConnectHandler", "the host is empty", true);
                return true;
            }
            C942670aWs.LIZIZ("DeeplinkConnectHandler", null, false);
            return false;
        }
        C942670aWs.LIZIZ("DeeplinkConnectHandler", "the result.result is null or empty", false);
        return false;
    }

    private final String buildDeepLinkUrl(Uri uri) {
        String curUserId;
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.appendQueryParameter("app_name", AppContextManager.INSTANCE.getApplicationContext().getString(R.string.app_name));
        builderBuildUpon.appendQueryParameter("device_id", TeaAgent.getServerDeviceId());
        builderBuildUpon.appendQueryParameter(Constants.APP_ID, String.valueOf(C1271920j5v.LIZ));
        builderBuildUpon.appendQueryParameter(Constants.EXTRA_KEY_APP_VERSION, "");
        builderBuildUpon.appendQueryParameter("ios_version", String.valueOf(Build.VERSION.SDK_INT));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Android ");
        sb.append(Build.BRAND);
        sb.append(' ');
        sb.append(Build.MODEL);
        builderBuildUpon.appendQueryParameter("device_name", StringBuilderCache.release(sb));
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService == null || (curUserId = iAccountUserServiceUserService.getCurUserId()) == null) {
            curUserId = "null";
        }
        builderBuildUpon.appendQueryParameter("user_id", curUserId);
        String string = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
