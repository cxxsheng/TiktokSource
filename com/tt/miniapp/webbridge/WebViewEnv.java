package com.tt.miniapp.webbridge;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.webkit.JavascriptInterface;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.base.helper.MiniAppVersionHelper;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.language.LocaleManager;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.bdp.serviceapi.hostimpl.saas.BdpSaasService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.he.jsbinding.JsEngine;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.view.webcore.NestWebView;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Locale;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS101S0210000_11;
import kotlin.jvm.internal.ALambdaS998S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class WebViewEnv {
    public static final Companion Companion = new Companion();
    public final NestWebView webView;

    public static final class Companion {

        public static final class MenuButtonParams {
            public final int height;
            public final int top;

            public final int getHeight() {
                return this.height;
            }

            public final int getTop() {
                return this.top;
            }

            public MenuButtonParams(int i, int i2) {
                this.top = i;
                this.height = i2;
            }
        }

        @JvmStatic
        public final JSONObject getColorSheet() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            Companion companion = WebViewEnv.Companion;
            String strConvert2WebColorStr = companion.convert2WebColorStr(BdpCustomUiConfig.getVideoProgressColor());
            String strConvert2WebColorStr2 = companion.convert2WebColorStr(BdpCustomUiConfig.getVideoProgressColorV2());
            jSONObject.put("videoPlayedProgressColor", strConvert2WebColorStr);
            jSONObject.put("videoPlayedProgressColorV2", strConvert2WebColorStr2);
            return jSONObject;
        }

        @JvmStatic
        public final String convert2WebColorStr(int i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("rgba(");
            sb.append(Color.red(i));
            sb.append(',');
            sb.append(Color.green(i));
            sb.append(',');
            sb.append(Color.blue(i));
            sb.append(',');
            sb.append(Color.alpha(i) / 255.0f);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        @JvmStatic
        public final MenuButtonParams getMenuButtonParams(Context context) throws Resources.NotFoundException {
            Resources resources = context.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.__res_0x7f0707c5);
            int iPx2dip = UIUtils.px2dip(context, (UIUtils.getTitleBarHeight(context) - dimensionPixelSize) + ((dimensionPixelSize - resources.getDimensionPixelSize(R.dimen.__res_0x7f070780)) / 2));
            return new MenuButtonParams(iPx2dip, UIUtils.px2dip(context, r3 + r1) - iPx2dip);
        }

        @JvmStatic
        public final JSONObject initEnv(NestWebView webView) throws JSONException, Resources.NotFoundException {
            String language;
            boolean z;
            Intrinsics.checkNotNullParameter(webView, "webView");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("platform", "android");
            jSONObject.put("statusBarHeight", UIUtils.px2dip(webView.getContext().getApplicationContext(), DevicesUtil.getStatusBarHeight(webView.getContext().getApplicationContext())));
            jSONObject.put("pixelRatio", Float.valueOf(DevicesUtil.getPixelRadio(webView.getContext())));
            jSONObject.put(Constants.PHONE_BRAND, Build.BRAND);
            jSONObject.put("model", Build.MODEL);
            String str = "";
            String deviceId = BdpAppInfoUtil.getInstance().getDeviceId("");
            if (deviceId != null) {
                str = deviceId;
            }
            jSONObject.put("did", str);
            jSONObject.put("system", Build.VERSION.RELEASE);
            Locale currentLocale = LocaleManager.getInst().getCurrentLocale(BdpBaseApp.getApplication());
            if (currentLocale != null) {
                language = currentLocale.getLanguage();
            } else {
                language = null;
            }
            jSONObject.put("lang", language);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("supportTTWebviewRender", webView.isRenderInBrowserEnabled());
            jSONObject2.put("colorSheet", WebViewEnv.Companion.getColorSheet());
            BdpHostInfo hostInfo = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo();
            jSONObject2.put("appName", hostInfo.getAppName());
            jSONObject2.put("version", hostInfo.getVersionCode());
            jSONObject2.put("aid", hostInfo.getAppId());
            jSONObject2.put("channel", hostInfo.getChannel());
            jSONObject2.put("isSaas", ((BdpSaasService) BdpManager.getInst().getService(BdpSaasService.class)).isSaas());
            Context context = webView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "webView.context");
            MenuButtonParams menuButtonParams = getMenuButtonParams(context);
            JSONObject jSONObject3 = new JSONObject();
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("height", menuButtonParams.getHeight());
            jSONObject4.put("top", menuButtonParams.getTop());
            jSONObject3.put("menuButton", jSONObject4);
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("pageId", webView.webviewId);
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("nativeSDKVersion", MiniAppVersionHelper.INSTANCE.getMiniAppSdkVersion());
            jSONObject6.put("sdkVersion", webView.baseBundle.getBaseBundleModel().getVersionInfo().getUpdateVersionStr());
            if (JsEngine.type == JsEngine.Type.V8) {
                z = true;
            } else {
                z = false;
            }
            jSONObject6.put("isArrayBufferSupport", z);
            jSONObject6.put("hasBridgeModule", true);
            JSONObject jSONObject7 = new JSONObject();
            jSONObject7.put("deviceInfo", jSONObject);
            jSONObject7.put("hostInfo", jSONObject2);
            jSONObject7.put("appInfo", jSONObject3);
            jSONObject7.put("pageInfo", jSONObject5);
            jSONObject7.put("sdkInfo", jSONObject6);
            JSONObject jSONObject8 = new JSONObject();
            boolean zIsLargeScreenAndABOpen = WindowAdapterUtil.isLargeScreenAndABOpen();
            jSONObject8.put("padAdapterABEnable", zIsLargeScreenAndABOpen);
            if (zIsLargeScreenAndABOpen) {
                JSONObject jSONObject9 = new JSONObject();
                JSONObject jSONObject10 = new JSONObject();
                jSONObject10.put("width", UIUtils.px2dip(webView.getContext(), WindowAdapterUtil.getScreenAvailableWidthByResizeable(webView.getContext(), false)));
                jSONObject9.put("default", jSONObject10);
                JSONObject jSONObject11 = new JSONObject();
                jSONObject11.put("width", UIUtils.px2dip(webView.getContext(), WindowAdapterUtil.getScreenAvailableWidthByResizeable(webView.getContext(), true)));
                jSONObject9.put("advance", jSONObject11);
                jSONObject8.put("padAdapterSize", jSONObject9);
            }
            jSONObject7.put("padAdapterConfig", jSONObject8);
            return jSONObject7;
        }

        @JvmStatic
        public final AbsentValue<Boolean> injectRuntimeEnv(NestWebView webView, MiniAppFileDao fileDao, boolean z) {
            Intrinsics.checkNotNullParameter(webView, "webView");
            Intrinsics.checkNotNullParameter(fileDao, "fileDao");
            AbsentValue<Boolean> absentValue = new AbsentValue<>();
            Chain<Object> chainCreate = Chain.Companion.create();
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.priority(BdpTask.Priority.V_HIGH);
            builder.onOWN();
            chainCreate.postOnTask(builder);
            chainCreate.join(new ALambdaS101S0210000_11(z, webView, fileDao, 10)).certain(new ALambdaS998S0100000_11(absentValue, 94)).start();
            return absentValue;
        }
    }

    @JvmStatic
    public static final String convert2WebColorStr(int i) {
        return Companion.convert2WebColorStr(i);
    }

    @JvmStatic
    public static final JSONObject getColorSheet() {
        return Companion.getColorSheet();
    }

    @JvmStatic
    public static final Companion.MenuButtonParams getMenuButtonParams(Context context) {
        return Companion.getMenuButtonParams(context);
    }

    @JvmStatic
    public static final JSONObject initEnv(NestWebView nestWebView) {
        return Companion.initEnv(nestWebView);
    }

    @JvmStatic
    public static final AbsentValue<Boolean> injectRuntimeEnv(NestWebView nestWebView, MiniAppFileDao miniAppFileDao, boolean z) {
        return Companion.injectRuntimeEnv(nestWebView, miniAppFileDao, z);
    }

    @JavascriptInterface
    public final String initEnv() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(Companion.initEnv(this.webView));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "initEnv(webView).toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public WebViewEnv(NestWebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        this.webView = webView;
    }

    @JavascriptInterface
    public final void loadScript(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.webView.loadScript(filePath);
    }
}
