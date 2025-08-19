package com.tt.miniapphost.ad.util;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.keys.Settings;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class BdpAdOptUtil {
    public static final BdpAdOptUtil INSTANCE = new BdpAdOptUtil();
    public static final Lazy bdpAdEnableConfig$delegate = LazyKt__LazyJVMKt.lazy((BdpAdOptUtil$bdpAdEnableConfig$2) new Function0<JSONObject>() { // from class: com.tt.miniapphost.ad.util.BdpAdOptUtil$bdpAdEnableConfig$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ JSONObject invoke() {
            return MiniAppSettingsHelper.getSettings((Enum<?>[]) new Enum[]{Settings.BDP_AD_OPT});
        }
    });
    public static final Lazy bdpAdOptConfigAB$delegate = LazyKt__LazyJVMKt.lazy((BdpAdOptUtil$bdpAdOptConfigAB$2) new Function0<JSONObject>() { // from class: com.tt.miniapphost.ad.util.BdpAdOptUtil$bdpAdOptConfigAB$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ JSONObject invoke() {
            return ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_ad_opti_config");
        }
    });

    private final JSONObject getBdpAdEnableConfig() {
        return (JSONObject) bdpAdEnableConfig$delegate.getValue();
    }

    private final JSONObject getBdpAdOptConfigAB() {
        return (JSONObject) bdpAdOptConfigAB$delegate.getValue();
    }

    public final boolean isInsertScreenBackgroundOptEnable() {
        JSONObject bdpAdEnableConfig = getBdpAdEnableConfig();
        if (bdpAdEnableConfig == null) {
            return true;
        }
        return bdpAdEnableConfig.optBoolean("insertscreen_background_opt", true);
    }

    public final boolean isInsertScreenReuseOptEnable() {
        JSONObject bdpAdOptConfigAB = getBdpAdOptConfigAB();
        if (bdpAdOptConfigAB == null) {
            return false;
        }
        return bdpAdOptConfigAB.optBoolean("insertScreenAdReuse", false);
    }

    public final boolean isVideoAdBackgroundOptEnable() {
        JSONObject bdpAdEnableConfig = getBdpAdEnableConfig();
        if (bdpAdEnableConfig == null) {
            return false;
        }
        return bdpAdEnableConfig.optBoolean("videoad_background_opt", false);
    }
}
