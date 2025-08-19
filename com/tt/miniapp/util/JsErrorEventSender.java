package com.tt.miniapp.util;

import androidx.collection.RenamedArraySet;
import com.bytedance.bdp.app.miniapp.base.helper.MiniAppVersionHelper;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;

/* loaded from: classes4.dex */
public final class JsErrorEventSender {
    public static final JsErrorEventSender INSTANCE = new JsErrorEventSender();
    public static final Lazy appIdArraySet$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(627));

    private final RenamedArraySet<String> getAppIdArraySet() {
        return (RenamedArraySet) appIdArraySet$delegate.getValue();
    }

    private final boolean enableJSErrorFullSend() {
        if (SettingsDAO.getInt(BdpBaseApp.getApplication(), 0, Settings.BDP_STABILITY_CONFIG, Settings.BdpStabilityConfig.FULL_API_JS_RUNTIME_ERROR_ENABLE) != 1) {
            return false;
        }
        return true;
    }

    private final boolean enableSendJSErrorToTea() {
        if (SettingsDAO.getInt(BdpBaseApp.getApplication(), 0, Settings.BDP_STABILITY_CONFIG, Settings.BdpStabilityConfig.TEA_JS_RUNTIME_ERROR_ENABLE) != 1) {
            return false;
        }
        return true;
    }

    public static final class ExtraParam {
        public final String pagePath;
        public final String ttwebviewVersionCode;

        public ExtraParam(String str, String str2) {
            this.pagePath = str;
            this.ttwebviewVersionCode = str2;
        }
    }

    @JvmStatic
    public static final void sendJSErrorEvent(BdpAppContext bdpAppContext, String str, String str2, int i, int i2, ExtraParam extraParam) {
        String str3;
        String baseBundleVerString;
        String strValueOf;
        String version;
        String str4;
        JsErrorEventSender jsErrorEventSender = INSTANCE;
        if (!jsErrorEventSender.enableSendJSErrorToTea()) {
            return;
        }
        if (extraParam != null) {
            str3 = extraParam.pagePath;
        } else {
            str3 = null;
        }
        String str5 = "";
        if (bdpAppContext == null) {
            baseBundleVerString = "";
            strValueOf = "";
            version = "";
        } else {
            strValueOf = String.valueOf(bdpAppContext.getAppInfo().getAppId());
            version = bdpAppContext.getAppInfo().getVersion();
            baseBundleVerString = ((JsRuntimeService) bdpAppContext.getService(JsRuntimeService.class)).getBaseBundleVerString();
        }
        if (strValueOf.length() <= 0) {
            strValueOf = "null";
        }
        if (!jsErrorEventSender.enableJSErrorFullSend() && jsErrorEventSender.getAppIdArraySet().contains(strValueOf)) {
            return;
        }
        jsErrorEventSender.getAppIdArraySet().add(strValueOf);
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_js_runtime_error", (IAppInfo) null);
        if (str == null) {
            str = "";
        }
        builder.kv(PushMessageHelper.ERROR_MESSAGE, str);
        if (str2 == null) {
            str2 = "";
        }
        builder.kv(PushMessageHelper.ERROR_TYPE, str2);
        builder.kv("mp_id", strValueOf);
        builder.kv("_param_for_special", "micro_app");
        builder.kv("sdk_version", MiniAppVersionHelper.INSTANCE.getFullAppSdkVersion());
        if (baseBundleVerString == null) {
            baseBundleVerString = "";
        }
        builder.kv("lib_version", baseBundleVerString);
        if (version == null) {
            version = "";
        }
        builder.kv("mp_version", version);
        if (extraParam != null && (str4 = extraParam.ttwebviewVersionCode) != null) {
            str5 = str4;
        }
        builder.kv("tt_webview_version_code", str5);
        builder.kv("page_path", str3);
        builder.kv("source", Integer.valueOf(i));
        builder.kv("runtime_state", Integer.valueOf(i2));
        builder.build().flush();
    }
}
