package com.tt.miniapp.service.netconfig;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.network.BdpRequestType;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public class AppbrandNetConfigServiceImpl implements AppbrandNetConfigService {
    public ConcurrentHashMap<String, BdpRequestType> cachedTTRequestTypeMap = new ConcurrentHashMap<>();
    public ConcurrentHashMap<String, String> cachedEngineRequestTypeMap = new ConcurrentHashMap<>();

    @Override // com.tt.miniapp.service.netconfig.AppbrandNetConfigService
    public String getEngineRequestType(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return "default";
        }
        String str2 = this.cachedEngineRequestTypeMap.get(str);
        if (str2 != null) {
            return str2;
        }
        Settings settings = Settings.MP_HELIUM_REQUEST_TYPE;
        String string = SettingsDAO.getString(context, "default", settings, Settings.MpHeliumRequestType.REQ_TYPE);
        String strOptString = MiniAppSettingsHelper.getSettingsNonNull((Enum<?>[]) new Enum[]{settings, Settings.MpHeliumRequestType.MP_IDS}).optString(str);
        if (!TextUtils.isEmpty(strOptString)) {
            string = strOptString;
        }
        this.cachedEngineRequestTypeMap.put(str, string);
        return string;
    }

    @Override // com.tt.miniapp.service.netconfig.AppbrandNetConfigService
    public BdpRequestType getTTRequestType(Context context, String str) {
        BdpRequestType bdpRequestType;
        if (str != null && (bdpRequestType = this.cachedTTRequestTypeMap.get(str)) != null) {
            return bdpRequestType;
        }
        Context applicationContext = context.getApplicationContext();
        Settings settings = Settings.BDP_TTREQUEST_CONFIG;
        BdpRequestType bdpRequestTypeFrom = BdpRequestType.from(SettingsDAO.getString(applicationContext, "okhttp", settings, Settings.BdpTtRequestConfig.REQUEST_TYPE));
        if (str != null) {
            String strOptString = SettingsDAO.getJSONObject(applicationContext, settings, Settings.BdpTtRequestConfig.MP_IDS).optString(str);
            if (!TextUtils.isEmpty(strOptString)) {
                bdpRequestTypeFrom = BdpRequestType.from(strOptString);
            }
            this.cachedTTRequestTypeMap.put(str, bdpRequestTypeFrom);
        }
        return bdpRequestTypeFrom;
    }
}
