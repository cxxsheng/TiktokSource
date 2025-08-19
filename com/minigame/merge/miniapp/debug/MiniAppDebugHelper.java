package com.minigame.merge.miniapp.debug;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.AppbrandSupport;
import java.io.IOException;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MiniAppDebugHelper {
    public static MiniAppDebugHelper sInstance;

    public static MiniAppDebugHelper getInstance() {
        if (sInstance == null) {
            synchronized (MiniAppDebugHelper.class) {
                if (sInstance == null) {
                    sInstance = new MiniAppDebugHelper();
                }
            }
        }
        return sInstance;
    }

    public void prepareForLiveReloadDebug(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Tma test schema: ");
        sb.append(str);
        AppBrandLogger.d("MiniAppDebugHelper", StringBuilderCache.release(sb));
        Uri uri = Uri.parse(str);
        if (!"debugServer".equals(uri.getQueryParameter("action"))) {
            return;
        }
        String queryParameter = uri.getQueryParameter("server");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Tma test debug server: ");
        sb2.append(queryParameter);
        AppBrandLogger.d("MiniAppDebugHelper", StringBuilderCache.release(sb2));
        Request.Builder builder = new Request.Builder();
        builder.url(queryParameter);
        GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(new OkHttpClient.Builder()).newWebSocket(builder.build(), new WebSocketListener() { // from class: X.0JCS
            @Override // okhttp3.WebSocketListener
            public final void onOpen(WebSocket webSocket, Response response) {
                super.onOpen(webSocket, response);
                try {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onOpen: ");
                    sb3.append(response.body().string());
                    AppBrandLogger.d("MiniAppDebugHelper", StringBuilderCache.release(sb3));
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.deb.MiniAppDebugHelper$1", "oop", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }

            @Override // okhttp3.WebSocketListener
            public final void onMessage(WebSocket webSocket, String str2) {
                super.onMessage(webSocket, str2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onMessage: ");
                sb3.append(str2);
                AppBrandLogger.d("MiniAppDebugHelper", StringBuilderCache.release(sb3));
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    if ("cmd".equals(JSONObjectProtectorUtils.getString(jSONObject, "type"))) {
                        JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "body");
                        if ("open".equals(JSONObjectProtectorUtils.getString(jSONObject2, "cmd"))) {
                            String string = JSONObjectProtectorUtils.getString(JSONObjectProtectorUtils.getJSONObject(jSONObject2, "params"), "schema");
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("schema: ");
                            sb4.append(string);
                            AppBrandLogger.d("MiniAppDebugHelper", StringBuilderCache.release(sb4));
                            AppbrandSupport.inst().openAppbrand(string);
                        }
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.deb.MiniAppDebugHelper$1", "ome", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }

            @Override // okhttp3.WebSocketListener
            public final void onClosed(WebSocket webSocket, int i, String str2) {
                super.onClosed(webSocket, i, str2);
                AppBrandLogger.d("MiniAppDebugHelper", "onClosed");
            }

            @Override // okhttp3.WebSocketListener
            public final void onFailure(WebSocket webSocket, Throwable th, Response response) {
                super.onFailure(webSocket, th, response);
                AppBrandLogger.d("MiniAppDebugHelper", "onFailure");
            }
        });
    }
}
