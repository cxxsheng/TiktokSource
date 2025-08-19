package com.tt.miniapp.component.nativeview.webview;

import android.app.Application;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.bytedance.unisus.uniservice.base_bundle.UnisusBaseBundleModel;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapphost.util.TimeMeter;
import java.io.File;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class WebViewAuthProcess {
    public static final Companion Companion = new Companion();
    public final int allSwitch;
    public final BdpAppContext appContext;
    public final int clipboardSwitch;
    public final int enableBridgeClipboard;
    public final int enableBridgeLocation;
    public final int enableGeolocationPermissions;
    public String lastInjectedUrl;
    public final int locationSwitch;
    public final int recorderSwitch;
    public final String routeId;
    public final WebView webView;

    public static final class Companion {
    }

    public final boolean enableGeolocationPermissions() {
        if (this.enableGeolocationPermissions == 1) {
            return true;
        }
        return false;
    }

    public final boolean enableJs() {
        if (this.allSwitch == 1) {
            return true;
        }
        return false;
    }

    public final boolean webViewAuthProcess(String str) throws JSONException {
        UnisusBaseBundleModel baseBundleModel;
        String string;
        if (!enableJs()) {
            BdpLogger.i("WebViewAuthProcess", "webView auth: js inject feature is closed");
            return false;
        }
        if (str == null || Intrinsics.areEqual(str, this.lastInjectedUrl)) {
            return false;
        }
        this.lastInjectedUrl = str;
        BaseBundleModel baseBundle = ((JsRuntimeService) this.appContext.getService(JsRuntimeService.class)).getBaseBundle();
        if (baseBundle != null && (baseBundleModel = baseBundle.getBaseBundleModel()) != null) {
            final Ref.LongRef longRef = new Ref.LongRef();
            longRef.element = TimeMeter.currentMillis();
            File file = baseBundleModel.getFile("rwvapi.js");
            if (!file.exists()) {
                BdpLogger.i("WebViewAuthProcess", "js file rwvapi.js not exist");
                return false;
            }
            String string2 = IOUtils.readString(file.getAbsolutePath(), "utf-8");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load file rwvapi.js costTime: ");
            sb.append(TimeMeter.nowDiff(longRef.element));
            BdpLogger.i("WebViewAuthProcess", StringBuilderCache.release(sb));
            longRef.element = TimeMeter.currentMillis();
            File file2 = baseBundleModel.getFile("polyfills.js");
            if (file2.exists()) {
                string = IOUtils.readString(file2.getAbsolutePath(), "utf-8");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("load file polyfills.js costTime: ");
                sb2.append(TimeMeter.nowDiff(longRef.element));
                BdpLogger.i("WebViewAuthProcess", StringBuilderCache.release(sb2));
            } else {
                string = null;
            }
            int i = this.recorderSwitch & (WebviewSafeUtil.INSTANCE.isUrlInRecorderWhiteList(this.appContext, this.webView.getUrl()) ? 1 : 0);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("location", this.locationSwitch);
            jSONObject.put("clipboard", this.clipboardSwitch);
            jSONObject.put("recorder", i);
            jSONObject.put("bridgeLocation", this.enableBridgeLocation);
            jSONObject.put("bridgeClipboard", this.enableBridgeClipboard);
            if (DebugUtil.DEBUGLOG) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("switch:");
                sb3.append(jSONObject);
                BdpLogger.d("WebViewAuthProcess", StringBuilderCache.release(sb3));
            }
            WebView webView = this.webView;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("window.__webviewAPISwitch__=");
            sb4.append(jSONObject);
            webView.evaluateJavascript(StringBuilderCache.release(sb4), null);
            if (string != null) {
                this.webView.evaluateJavascript(string, new ValueCallback() { // from class: com.tt.miniapp.component.nativeview.webview.WebViewAuthProcess.webViewAuthProcess.1
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(String str2) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("eval polyfills.js script result:");
                        sb5.append(str2);
                        sb5.append(" costTime:");
                        BdpLogger.i("WebViewAuthProcess", StringBuilderCache.release(sb5), Long.valueOf(TimeMeter.nowDiff(longRef.element)));
                    }
                });
            }
            if (string2 != null) {
                this.webView.evaluateJavascript(string2, new ValueCallback() { // from class: com.tt.miniapp.component.nativeview.webview.WebViewAuthProcess.webViewAuthProcess.2
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(String str2) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("eval rwvapi.js script result:");
                        sb5.append(str2);
                        sb5.append(" costTime:");
                        BdpLogger.i("WebViewAuthProcess", StringBuilderCache.release(sb5), Long.valueOf(TimeMeter.nowDiff(longRef.element)));
                    }
                });
            }
            return true;
        }
        BdpLogger.i("WebViewAuthProcess", "webViewAuthProcess baseBundle == null");
        return false;
    }

    public WebViewAuthProcess(BdpAppContext appContext, WebView webView, String str) {
        int i;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(webView, "webView");
        this.appContext = appContext;
        this.webView = webView;
        this.routeId = str;
        this.lastInjectedUrl = "";
        if (MiniAppBaseBundleManager.INSTANCE.getCurrentVersionInfo().getUpdateVersionInt() >= 2880000) {
            i = SettingsDAO.getInt(appContext.getApplicationContext(), 1, Settings.BDP_WEBVIEW_AUTH, Settings.BdpWebViewAuth.ENABLE_ALL);
        } else {
            i = 0;
        }
        this.allSwitch = i;
        Application applicationContext = appContext.getApplicationContext();
        Settings settings = Settings.BDP_WEBVIEW_AUTH;
        this.locationSwitch = SettingsDAO.getInt(applicationContext, 1, settings, Settings.BdpWebViewAuth.ENABLE_LOCATION) & i;
        this.clipboardSwitch = SettingsDAO.getInt(appContext.getApplicationContext(), 1, settings, Settings.BdpWebViewAuth.ENABLE_CLIPBOARD) & i;
        this.recorderSwitch = i & SettingsDAO.getInt(appContext.getApplicationContext(), 1, settings, Settings.BdpWebViewAuth.ENABLE_RECORDER);
        this.enableGeolocationPermissions = SettingsDAO.getInt(appContext.getApplicationContext(), 1, settings, Settings.BdpWebViewAuth.ENABLE_GEO_LOCATION_PERMISSIONS);
        this.enableBridgeLocation = SettingsDAO.getInt(appContext.getApplicationContext(), 1, settings, Settings.BdpWebViewAuth.ENABLE_BRIDGE_LOCATION);
        this.enableBridgeClipboard = SettingsDAO.getInt(appContext.getApplicationContext(), 1, settings, Settings.BdpWebViewAuth.ENABLE_BRIDGE_CLIPBOARD);
        if (enableJs()) {
            webView.addJavascriptInterface(new Object() { // from class: com.tt.miniapp.component.nativeview.webview.WebViewAuthProcess.1
                @JavascriptInterface
                public final void mpAuthEvent(String str2) {
                    if (str2 != null) {
                        WebViewAuthProcess webViewAuthProcess = WebViewAuthProcess.this;
                        try {
                            String strOptString = new JSONObject(str2).optString("event");
                            if (!TextUtils.isEmpty(strOptString)) {
                                Chain<Object> chainCreate = Chain.Companion.create();
                                chainCreate.runOnMain();
                                Chain<N> map = chainCreate.map(new ALambdaS948S0100000_11(webViewAuthProcess, 519));
                                map.runOnLogic();
                                map.map(new ALambdaS230S1100000_11(webViewAuthProcess, strOptString, 89)).start();
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.we.WebViewAuthProcess$1", "mpAuthEvent", "java/lang/Exception", ProfileManager.VERSION);
                            BdpLogger.e("WebViewAuthProcess", e);
                        }
                        if (DebugUtil.DEBUGLOG) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("event:");
                            sb.append(str2);
                            BdpLogger.d("WebViewAuthProcess", StringBuilderCache.release(sb));
                        }
                    }
                }
            }, "ttWebBridge");
        }
    }
}
