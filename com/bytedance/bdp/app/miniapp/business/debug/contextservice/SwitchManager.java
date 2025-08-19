package com.bytedance.bdp.app.miniapp.business.debug.contextservice;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpEnvVarUtils;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.util.SpUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.developmode.BdpDevelopModeService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.tt.miniapp.util.ChannelUtil;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class SwitchManager extends ContextService<BdpAppContext> {
    public static final String PERFORMANCE_CONFIG_SP_NAME = "performance_config";
    public static final String VCONSOLE_CONFIG_SP_NAME = "vconsole_config";
    public static final String VCONSOLE_FORCE_OPEN_SP_NAME = "vconsole_force_open";
    public boolean a;
    public Callback b;
    public Boolean c;
    public Boolean d;

    public interface Callback {
        boolean isVConsoleSwitchOn();
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        this.b = null;
    }

    public final boolean LIZ() {
        boolean zEquals;
        JSONObject jsonObjectCustomField;
        JSONObject jSONObjectOptJSONObject;
        Boolean bool = this.d;
        if (bool != null) {
            return bool.booleanValue();
        }
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo != null && (jsonObjectCustomField = schemeInfo.getJsonObjectCustomField("ide_config")) != null && (jSONObjectOptJSONObject = jsonObjectCustomField.optJSONObject("extra_info")) != null) {
            zEquals = ProfileManager.VERSION.equals(jSONObjectOptJSONObject.optString("open_vconsole", "0"));
        } else {
            zEquals = false;
        }
        this.d = Boolean.valueOf(zEquals);
        return zEquals;
    }

    public boolean isPerformanceSwitchOn() {
        IAppInfo appInfo = getAppContext().getAppInfo();
        if (BdpEnvVarUtils.isInjectOpt()) {
            if (!this.a || appInfo.isLocalTest()) {
                return false;
            }
            if (((BdpDevelopModeService) BdpManager.getInst().getService(BdpDevelopModeService.class)).isDevelopMode() && SpUtils.getDebugConsoleStatus(appInfo.getAppId())) {
                return false;
            }
            return true;
        }
        boolean zIsDevelopMode = ((BdpDevelopModeService) BdpManager.getInst().getService(BdpDevelopModeService.class)).isDevelopMode();
        boolean debugConsoleStatus = SpUtils.getDebugConsoleStatus(getAppContext().getAppInfo().getAppId());
        if (!appInfo.isLocalTest() && (!zIsDevelopMode || !debugConsoleStatus)) {
            return false;
        }
        return this.a;
    }

    public boolean isVConsoleSwitchOn() {
        Callback callback = this.b;
        if (callback != null) {
            return callback.isVConsoleSwitchOn();
        }
        if (BdpEnvVarUtils.isInjectOpt()) {
            IAppInfo appInfo = getAppContext().getAppInfo();
            String appId = appInfo.getAppId();
            if (appInfo.isLocalTest() && appInfo.isLiveInteractTool()) {
                return LIZ();
            }
            if (!appInfo.isLocalTest() && (!((BdpDevelopModeService) BdpManager.getInst().getService(BdpDevelopModeService.class)).isDevelopMode() || !SpUtils.getDebugConsoleStatus(appId))) {
                if (!ChannelUtil.isLocalTest() && !DebugUtil.debug()) {
                    return false;
                }
                if (this.c == null) {
                    this.c = Boolean.valueOf(SpUtils.LIZ());
                }
                return this.c.booleanValue();
            }
            return SpUtils.getVConsoleConfig(appId);
        }
        IAppInfo appInfo2 = getAppContext().getAppInfo();
        if (appInfo2.isLocalTest() && appInfo2.isLiveInteractTool()) {
            return LIZ();
        }
        boolean zIsDevelopMode = ((BdpDevelopModeService) BdpManager.getInst().getService(BdpDevelopModeService.class)).isDevelopMode();
        boolean debugConsoleStatus = SpUtils.getDebugConsoleStatus(getAppContext().getAppInfo().getAppId());
        if (!appInfo2.isLocalTest() && (!zIsDevelopMode || !debugConsoleStatus)) {
            if (!ChannelUtil.isLocalTest() && !DebugUtil.debug()) {
                return false;
            }
            if (this.c == null) {
                this.c = Boolean.valueOf(SpUtils.LIZ());
            }
            return this.c.booleanValue();
        }
        return SpUtils.getVConsoleConfig(appInfo2.getAppId());
    }

    public SwitchManager(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }

    public void setPerformanceSwitchOn(boolean z) {
        this.a = z;
    }

    public void setVConsoleCallback(Callback callback) {
        this.b = callback;
    }

    public void setVConsoleSwitchOn(boolean z) {
        String appId = getAppContext().getAppInfo().getAppId();
        if (!TextUtils.isEmpty(appId)) {
            SpUtils.setVConsoleConfig(appId, z);
        }
    }
}
