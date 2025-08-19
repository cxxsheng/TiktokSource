package com.ss.android.ugc.aweme.openplatform.settings;

import X.C537730KwC;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes5.dex */
public final class OPShareFixConfig {

    @SerializedName("auto_upgrade_https_config")
    public final C537730KwC autoUpgradeHttpsConfig;

    @SerializedName("write_aweme_param_not_get_plugin")
    public final int writeAwemeParamNotGetPlugin = 1;

    public final C537730KwC getAutoUpgradeHttpsConfig() {
        return this.autoUpgradeHttpsConfig;
    }

    public final int getWriteAwemeParamNotGetPlugin() {
        return this.writeAwemeParamNotGetPlugin;
    }
}
