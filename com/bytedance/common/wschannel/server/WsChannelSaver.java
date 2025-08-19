package com.bytedance.common.wschannel.server;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.wschannel.WsChannelSettings;
import com.bytedance.common.wschannel.app.IWsApp;
import com.bytedance.common.wschannel.model.SsWsApp;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONArray;

/* loaded from: classes3.dex */
public class WsChannelSaver implements IWsChannelSaver {
    public static final String TAG = "WsChannelSaver";
    public final Context mContext;

    @Override // com.bytedance.common.wschannel.server.IWsChannelSaver
    public Map<Integer, IWsApp> loadWsChannels() {
        JSONArray jSONArray;
        int length;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            String wsApp = WsChannelSettings.inst(this.mContext).getWsApp();
            Logger.debug();
            if (TextUtils.isEmpty(wsApp) || (length = (jSONArray = new JSONArray(wsApp)).length()) <= 0) {
                return linkedHashMap;
            }
            ArrayList<Integer> autoConnectDisabledChannelIds = WsChannelSettings.inst(this.mContext).getAutoConnectDisabledChannelIds();
            Logger.debug();
            for (int i = 0; i < length; i++) {
                SsWsApp ssWsAppBuildFromJson = new SsWsApp.SsWsAppBuilder().buildFromJson(jSONArray.optJSONObject(i));
                if (checkValidWsApp(ssWsAppBuildFromJson) && (autoConnectDisabledChannelIds == null || !autoConnectDisabledChannelIds.contains(Integer.valueOf(WsChannelService.getClientKey(ssWsAppBuildFromJson))))) {
                    linkedHashMap.put(Integer.valueOf(WsChannelService.getClientKey(ssWsAppBuildFromJson)), ssWsAppBuildFromJson);
                }
            }
            Logger.debug();
            return linkedHashMap;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.ser4.WsChannelSaver", "loadWsChannels", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return linkedHashMap;
        }
    }

    public WsChannelSaver(Context context) {
        this.mContext = context;
    }

    private boolean checkValidWsApp(IWsApp iWsApp) {
        if (iWsApp == null || iWsApp.getChannelId() <= 0 || iWsApp.getAppId() <= 0 || StringUtils.isEmpty(iWsApp.getAppKey()) || iWsApp.getAppVersion() <= 0 || iWsApp.getConnectUrls().isEmpty() || StringUtils.isEmpty(iWsApp.getDeviceId()) || iWsApp.getFPID() <= 0 || StringUtils.isEmpty(iWsApp.getInstallId()) || iWsApp.getPlatform() != 0) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.common.wschannel.server.IWsChannelSaver
    public void saveWsChannels(Map<Integer, IWsApp> map) {
        if (map == null) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        synchronized (WsChannelService.class) {
            for (Map.Entry<Integer, IWsApp> entry : map.entrySet()) {
                try {
                    if (checkValidWsApp(entry.getValue())) {
                        jSONArray.put(entry.getValue().toJson());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.com.wsc4.ser4.WsChannelSaver", "saveWsChannels", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        try {
            WsChannelSettings.inst(this.mContext).setWsApp(jSONArray.toString());
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.com.wsc4.ser4.WsChannelSaver", "saveWsChannels", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }
}
