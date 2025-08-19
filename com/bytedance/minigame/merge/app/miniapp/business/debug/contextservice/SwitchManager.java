package com.bytedance.minigame.merge.app.miniapp.business.debug.contextservice;

import X.C0JRY;
import X.C472780IZd;
import X.C484670Iso;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.util.SpUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.developmode.BdpDevelopModeService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.core.GameAppInfo;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.tt.miniapp.mmkv.KVUtil;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class SwitchManager extends ContextService<C484670Iso> {
    public static final String VCONSOLE_CONFIG_SP_NAME = "vconsole_config";
    public boolean isAutoRecordSwitchOn;
    public List<String> whiteList;

    public boolean getAutoRecordSwitchState() {
        return this.isAutoRecordSwitchOn;
    }

    public boolean isAutoRecordSwitchOn() {
        if (!isInAutoRecordWhiteList()) {
            return false;
        }
        if (getAppContext().e.getSchemeInfo() == null) {
            return true;
        }
        return !"false".equals(r1.getCustomField("auto_record"));
    }

    public boolean isVConsoleSwitchOn() {
        GameAppInfo gameAppInfo = getAppContext().e;
        if (!gameAppInfo.isLocalTest() && (!((BdpDevelopModeService) BdpManager.getInst().getService(BdpDevelopModeService.class)).isDevelopMode() || !SpUtils.getDebugConsoleStatus(gameAppInfo.getAppId()))) {
            return false;
        }
        return SpUtils.getVConsoleConfig(gameAppInfo.getAppId());
    }

    public String getVConsoleSwitchFrom() {
        GameAppInfo gameAppInfo = getAppContext().e;
        if (!gameAppInfo.isLocalTest() && (!((BdpDevelopModeService) BdpManager.getInst().getService(BdpDevelopModeService.class)).isDevelopMode() || !SpUtils.getDebugConsoleStatus(gameAppInfo.getAppId()))) {
            return "";
        }
        String appId = gameAppInfo.getAppId();
        SharedPreferences sharedPreferences = KVUtil.getSharedPreferences(BdpBaseApp.getApplication(), "vconsole_config");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(appId);
        sb.append("_from");
        return sharedPreferences.getString(StringBuilderCache.release(sb), "");
    }

    public boolean isPerformanceSwitchOn() {
        GameAppInfo gameAppInfo = getAppContext().e;
        if (!gameAppInfo.isLocalTest() && (!((BdpDevelopModeService) BdpManager.getInst().getService(BdpDevelopModeService.class)).isDevelopMode() || !SpUtils.getDebugConsoleStatus(gameAppInfo.getAppId()))) {
            return false;
        }
        return getPerformanceConfig(getAppContext().a).getBoolean(gameAppInfo.getAppId(), false);
    }

    public boolean isInAutoRecordWhiteList() {
        JSONObject jSONObjectLIZLLL = C472780IZd.LIZLLL(GameSettings.MG_AUTO_RECORD.toString());
        if (jSONObjectLIZLLL == null) {
            return false;
        }
        if (!jSONObjectLIZLLL.optBoolean("jump_audit_check", false) && getAppContext().e.getVersionType() != SchemaInfo.VersionType.audit) {
            return false;
        }
        if (String.valueOf(7).equals(getAppContext().e.getTechType()) && !jSONObjectLIZLLL.optBoolean("unity_switch", false)) {
            return false;
        }
        String deviceId = HostAppInfoUtil.getInstance().getDeviceId();
        List<String> list = this.whiteList;
        if (list != null) {
            return list.contains(deviceId);
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectLIZLLL.optJSONArray("white_list");
        this.whiteList = new LinkedList();
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (!strOptString.isEmpty()) {
                    this.whiteList.add(strOptString);
                }
            }
        }
        return this.whiteList.contains(deviceId);
    }

    public void setAutoRecordSwitchOn(boolean z) {
        this.isAutoRecordSwitchOn = z;
    }

    public SwitchManager(C484670Iso c484670Iso) {
        super(c484670Iso);
        this.isAutoRecordSwitchOn = true;
    }

    private SharedPreferences getPerformanceConfig(Context context) {
        return C0JRY.LIZIZ(context, com.bytedance.bdp.app.miniapp.business.debug.contextservice.SwitchManager.PERFORMANCE_CONFIG_SP_NAME);
    }

    public void setPerformanceSwitchOn(boolean z) {
        String appId = getAppContext().e.getAppId();
        if (!TextUtils.isEmpty(appId)) {
            getPerformanceConfig(HostAppInfoUtil.getHostApplication()).edit().putBoolean(appId, z).commit();
        }
    }

    public void setVConsoleSwitchOn(Context context, boolean z, String str) {
        String appId = getAppContext().e.getAppId();
        if (!TextUtils.isEmpty(appId)) {
            SharedPreferences.Editor editorEdit = SpUtils.getVConsoleConfig().edit();
            editorEdit.putBoolean(appId, z);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(appId);
            sb.append("_from");
            editorEdit.putString(StringBuilderCache.release(sb), str);
            editorEdit.commit();
        }
    }
}
