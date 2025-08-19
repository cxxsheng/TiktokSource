package com.ss.android.ugc.aweme.miniapp_impl.dependImpl;

import X.C01Z8;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpplatform.helper.BdpLogHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.NullValueException;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.miniapp_api.depend.ISettingsDepend;
import com.ss.android.ugc.aweme.minigame_api.merge.settings.MiniGameHostAbConfigSettings;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class p implements ISettingsDepend {
    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.ISettingsDepend
    public final boolean enablePreloadLynxMini() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.ISettingsDepend
    public final long getSettingDelayTime() {
        return 60000L;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.ISettingsDepend
    public final boolean enableDisplayFavoriteMiniapp() {
        try {
            return C01Z8.LIZIZ.LIZ.getEnableDisplayFavoriteMiniapp().booleanValue();
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.dep1.set5", "enadis1favmin5", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            return true;
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.ISettingsDepend
    public final boolean enableDisplayFavoriteMinigame() {
        try {
            return C01Z8.LIZIZ.LIZ.getEnableDisplayFavoriteMinigame().booleanValue();
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.dep1.set5", "enadis1favmin2", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            return true;
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.ISettingsDepend
    public final boolean enablePreloadEmptyProcess() {
        try {
            return C01Z8.LIZIZ.LIZ.getMiniappPreloadEmptyProcessEnbale().booleanValue();
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.dep1.set5", "enapreemppr", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            return true;
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.ISettingsDepend
    public final boolean enablePreloadMini() {
        try {
            if (C01Z8.LIZIZ.LIZ.getMiniappPreloadEnbale().intValue() != 1) {
                return false;
            }
            return true;
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.dep1.set5", "enapremi", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.ISettingsDepend
    public final boolean enableUseHostClassLoader() {
        JsonElement jsonElement = (JsonElement) SettingsManager.getInstance().getValueSafely("miniapp_use_host_loader", JsonObject.class, null);
        if (jsonElement == null) {
            return true;
        }
        try {
            JSONObject jSONObjectLIZIZ = FastJSONObject.LIZIZ(jsonElement);
            BdpLogHelper.LIZ("SettingsImpl", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZIZ));
            return jSONObjectLIZIZ.optBoolean("loadAsHostClass", true);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.dep1.set5", "enausehosclaloa1", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogHelper.LIZ("SettingsImpl", "Get use host loader settings fail");
            return true;
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.ISettingsDepend
    public final JSONObject getBdpXScreenConfig() {
        try {
            return FastJSONObject.LIZIZ((JsonObject) SettingsManager.getInstance().getValue("timor_xscreen_config", JsonObject.class));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min.dep1.set5", "gbdpxscrcon", "java/lang/Throwable", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.ISettingsDepend
    public final JSONObject getCommonHostAbConfig() {
        JsonElement jsonElement = (JsonElement) SettingsManager.getInstance().getValueSafely("mg_host_ab_config", JsonObject.class, MiniGameHostAbConfigSettings.Value);
        if (jsonElement != null) {
            try {
                return FastJSONObject.LIZIZ(jsonElement);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.dep1.set5", "gcomhosabcon", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.i("SettingsImpl", "Get common host ab config settings fail");
            }
        }
        return new JSONObject();
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.ISettingsDepend
    public final JSONObject getPluginConfig() {
        JsonElement jsonElement = (JsonElement) SettingsManager.getInstance().getValueSafely("miniapp_plugin_config", JsonObject.class, null);
        if (jsonElement != null) {
            try {
                String string = jsonElement.toString();
                JSONObject jSONObject = new JSONObject(string);
                BdpLogHelper.LIZ("SettingsImpl", string);
                return jSONObject;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.dep1.set5", "gplucon", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogHelper.LIZ("SettingsImpl", "Get plugin config settings fail");
            }
        }
        return new JSONObject();
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.ISettingsDepend
    public final JSONObject getPreloadMiniappConfig() {
        JsonElement jsonElement = (JsonElement) SettingsManager.getInstance().getValueSafely("tma_preload_miniapp_config", JsonObject.class, null);
        if (jsonElement != null) {
            try {
                String string = jsonElement.toString();
                JSONObject jSONObject = new JSONObject(string);
                BdpLogHelper.LIZ("SettingsImpl", string);
                return jSONObject;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.dep1.set5", "gpremin5con", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogHelper.LIZ("SettingsImpl", "Get preload miniapp config settings fail");
            }
        }
        return new JSONObject();
    }
}
