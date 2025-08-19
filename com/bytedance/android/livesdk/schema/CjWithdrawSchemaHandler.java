package com.bytedance.android.livesdk.schema;

import X.C21160317kc;
import X.C21163017l3;
import X.InterfaceC275950Akw;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.recharge.IRechargeServiceExternal;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.config.LiveInitSettingKeys;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.schema.model.CjWithdrawSchemaModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.common.applog.AppLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes25.dex */
public class CjWithdrawSchemaHandler implements IBaseSchemaHandler<CjWithdrawSchemaModel> {
    public List<String> safeHostList = new ArrayList();

    private String getUserAgent() {
        String property;
        try {
            property = System.getProperty("http.agent");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.sc.cjw", "gusag", "java/lang/Throwable", ProfileManager.VERSION);
            property = "";
        }
        if (property == null) {
            return "";
        }
        return property;
    }

    public CjWithdrawSchemaHandler() {
        List<String> _cj_schema_risk_info_hosts = LiveInitSettingKeys.get_CJ_SCHEMA_RISK_INFO_HOSTS();
        if (Lists.isEmpty(_cj_schema_risk_info_hosts)) {
            this.safeHostList.add("snssdk.com");
        } else {
            this.safeHostList.addAll(_cj_schema_risk_info_hosts);
        }
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        if (uri == null) {
            return false;
        }
        return TextUtils.equals("cjpay", uri.getHost());
    }

    public static byte[] safeUrlBase64Decode(String str) {
        String strReplace = str.replace('-', '+').replace('_', '/');
        int length = strReplace.length() % 4;
        if (length > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strReplace);
            sb.append("====".substring(length));
            strReplace = StringBuilderCache.release(sb);
        }
        return Base64.decode(strReplace, 11);
    }

    public static String safeUrlBase64Encode(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return new String(Base64.encode(str.getBytes(), 11)).replace('+', '-').replace('/', '_').replaceAll("=", "");
    }

    private String appendInfo(Map<String, String> map) {
        if (map != null) {
            map.put("version_code", ((IHostContext) ServiceManager.getService(IHostContext.class)).getVersionCode());
            map.put("user_agent", getUserAgent());
            map.put("app_name", ((IHostContext) ServiceManager.getService(IHostContext.class)).appName());
            map.put("did", ((IHostContext) ServiceManager.getService(IHostContext.class)).getServerDeviceId());
            map.put("channel", ((IHostContext) ServiceManager.getService(IHostContext.class)).getChannel());
            map.put("device_platform", "android");
            map.put("device_type", Build.MODEL);
            map.put("os_version", Build.VERSION.RELEASE);
            map.put("aid", String.valueOf(((IHostContext) ServiceManager.getService(IHostContext.class)).appId()));
            map.put("iid", AppLog.getInstallId());
            return safeUrlBase64Encode(GsonProtectorUtils.toJson(GsonHelper.get(), map));
        }
        return "";
    }

    private String appendTag(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        Uri.Builder builderBuildUpon = Uri.parse(str2).buildUpon();
        builderBuildUpon.appendQueryParameter("tag", str);
        return builderBuildUpon.build().toString();
    }

    private String appendParamOnUrl(String str, String str2) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            builderBuildUpon.appendQueryParameter("risk_info", str2);
            return builderBuildUpon.build().toString();
        }
        return str;
    }

    private String appendRiskDataIfNeeded(Uri uri, String str) {
        if (!shouldAppendRiskInfo(uri, str)) {
            return str;
        }
        String queryParameter = uri.getQueryParameter("risk_data");
        if (!TextUtils.isEmpty(queryParameter)) {
            return appendParamOnUrl(str, appendInfo((Map) GsonProtectorUtils.fromJson(GsonHelper.get(), new String(safeUrlBase64Decode(queryParameter)), new TypeToken<HashMap<String, String>>() { // from class: X.089O
            }.getType())));
        }
        return str;
    }

    public static boolean isSubDomain(String str, String str2) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str) || str.length() < str2.length() || !str.endsWith(str2)) {
            return false;
        }
        if (str2.equals(str)) {
            return true;
        }
        int iIndexOf = str.indexOf(str2);
        if (iIndexOf <= 0 || str.charAt(iIndexOf - 1) != '.') {
            return false;
        }
        return true;
    }

    private boolean shouldAppendRiskInfo(Uri uri, String str) {
        if (uri == null || str == null || str.contains("risk_info") || TextUtils.isEmpty(uri.getQueryParameter("risk_data"))) {
            return false;
        }
        String host = Uri.parse(str).getHost();
        Iterator<String> it = this.safeHostList.iterator();
        while (it.hasNext()) {
            if (isSubDomain(host, it.next())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, CjWithdrawSchemaModel cjWithdrawSchemaModel) {
        if (cjWithdrawSchemaModel != null && cjWithdrawSchemaModel.getUri() != null) {
            if (!LiveFlavorUtils.isDouyin && !LiveFlavorUtils.isDylite) {
                String url = cjWithdrawSchemaModel.getUrl();
                String title = cjWithdrawSchemaModel.getTitle();
                String tag = cjWithdrawSchemaModel.getTag();
                String hideStatusBar = cjWithdrawSchemaModel.getHideStatusBar();
                if (TextUtils.isEmpty(hideStatusBar)) {
                    hideStatusBar = "0";
                }
                String strAppendTag = appendTag(tag, url);
                String statusBarColor = cjWithdrawSchemaModel.getStatusBarColor();
                try {
                    strAppendTag = appendRiskDataIfNeeded(cjWithdrawSchemaModel.getUri(), strAppendTag);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.sc.cjw", "h", "java/lang/Throwable", ProfileManager.VERSION);
                }
                ((IRechargeServiceExternal) ServiceManager.getService(IRechargeServiceExternal.class)).getCJExternalService().getClass();
                C21160317kc.LIZIZ(C21163017l3.LIZIZ()).LJIIZILJ(context, strAppendTag, title, hideStatusBar, statusBarColor);
                return true;
            }
            InterfaceC275950Akw cJExternalService = ((IRechargeServiceExternal) ServiceManager.getService(IRechargeServiceExternal.class)).getCJExternalService();
            String string = cjWithdrawSchemaModel.getUri().toString();
            cJExternalService.getClass();
            C21160317kc.LIZIZ(C21163017l3.LIZIZ()).LJJJIL(context, string);
            return true;
        }
        return false;
    }
}
