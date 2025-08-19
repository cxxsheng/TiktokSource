package com.bytedance.ies.bullet.service.base.settings;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes26.dex */
public final class BridgeAuthRecoveryConfig {

    @SerializedName("settings_version")
    public int LIZ;

    @SerializedName("is_close_auth")
    public boolean LIZJ;

    @SerializedName("open_config_update")
    public boolean LIZLLL;

    @SerializedName("close_auth_urls")
    public List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"^https://i.snssdk.com/magic/eco/runtime/release", "^https://i.snssdk.com/magic/eco/runtime/beta", "^https://aweme.snssdk.com/magic/eco/runtime/release", "^https://aweme.snssdk.com/magic/eco/runtime/beta", "^https://hotsoon.snssdk.com/magic/eco/runtime/release", "^https://hotsoon.snssdk.com/magic/eco/runtime/beta", "^https://reading.snssdk.com/magic/eco/runtime/release", "^https://reading.snssdk.com/magic/eco/runtime/beta", "^https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source", "^https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source", "^https://test-aweme.snssdk.com/falcon/jsb_tester_web/dmt"});

    @SerializedName("open_auto_config_request")
    public boolean LJ = true;

    @SerializedName("auto_request_internal")
    public long LJFF = 3600;

    public final long getAuthRequestInterval() {
        return this.LJFF;
    }

    public final List<String> getCloseAuthUrls() {
        return this.LIZIZ;
    }

    public final boolean getEnableAuthConfigRequest() {
        return this.LJ;
    }

    public final boolean getEnableConfigUpdate() {
        return this.LIZLLL;
    }

    public final int getSettingsVersion() {
        return this.LIZ;
    }

    public final boolean isCloseAllAuth() {
        return this.LIZJ;
    }
}
