package com.tt.miniapp.settings.data;

import com.bytedance.bdp.appbase.BdpBaseApp;
import com.tt.miniapp.settings.keys.Settings;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppSettingsCache {
    public static volatile MiniAppSettingsCache sInstance;
    public JSONArray mApiWhiteListFull;
    public JSONObject mBreakingChangeConfig;
    public JSONObject mTmaDynamicConfig;

    public static void release() {
        synchronized (MiniAppSettingsCache.class) {
            sInstance = null;
        }
    }

    public void preload() {
        getBreakingChangeConfig();
        getApiWhiteListFull();
        getTmaDynamicConfig();
    }

    public static MiniAppSettingsCache get() {
        if (sInstance == null) {
            synchronized (MiniAppSettingsCache.class) {
                if (sInstance == null) {
                    sInstance = new MiniAppSettingsCache();
                }
            }
        }
        return sInstance;
    }

    public JSONObject getBreakingChangeConfig() {
        if (this.mBreakingChangeConfig == null) {
            this.mBreakingChangeConfig = MiniAppSettingsHelper.getSettingsNonNull((Enum<?>[]) new Enum[]{Settings.BREAKING_CHANGE_CONFIG, Settings.BreakingChangeConfig.JS});
        }
        return this.mBreakingChangeConfig;
    }

    public JSONObject getTmaDynamicConfig() {
        if (this.mTmaDynamicConfig == null) {
            this.mTmaDynamicConfig = MiniAppSettingsHelper.getSettingsNonNull((Enum<?>[]) new Enum[]{Settings.TT_TMA_DYNAMIC_CONFIG});
        }
        return this.mTmaDynamicConfig;
    }

    public JSONArray getApiWhiteListFull() {
        if (this.mApiWhiteListFull == null) {
            this.mApiWhiteListFull = new JSONArray((Collection) SettingsDAO.getListString(BdpBaseApp.getApplication(), Settings.BDP_WHITE_LIST_CONFIG, Settings.BdpWhiteListConfig.WHITE_LIST_FULL));
        }
        return this.mApiWhiteListFull;
    }
}
