package com.ss.android.ugc.aweme.miniapp_impl.settings;

import X.C0J9C;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("live_miniapp_anchor_config")
/* loaded from: classes4.dex */
public final class LiveMiniAppAnchorConfigSetting {
    public static final LiveMiniAppAnchorConfigSetting INSTANCE = new LiveMiniAppAnchorConfigSetting();

    @Group(isDefault = true)
    public static final C0J9C LIZ = new C0J9C();

    public final String getDefaultHideAnchorButtonErrorToast() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C0J9C c0j9c = LIZ;
        C0J9C c0j9c2 = (C0J9C) settingsManager.getValueSafely("live_miniapp_anchor_config", C0J9C.class, c0j9c);
        if (c0j9c2 != null) {
            c0j9c = c0j9c2;
        }
        String strLIZ = c0j9c.LIZ();
        if (!StringExtKt.isNotNullOrEmpty(strLIZ) || strLIZ == null) {
            return "该页面暂不支持添加";
        }
        return strLIZ;
    }

    public final boolean isHideAnchorButtonNewBehavior(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        SettingsManager settingsManager = SettingsManager.getInstance();
        C0J9C c0j9c = LIZ;
        C0J9C c0j9c2 = (C0J9C) settingsManager.getValueSafely("live_miniapp_anchor_config", C0J9C.class, c0j9c);
        if (c0j9c2 != null) {
            c0j9c = c0j9c2;
        }
        List<String> listLIZJ = c0j9c.LIZJ();
        if (listLIZJ == null) {
            listLIZJ = CollectionsKt__CollectionsKt.emptyList();
        }
        List<String> listLIZLLL = c0j9c.LIZLLL();
        if (listLIZLLL == null) {
            listLIZLLL = CollectionsKt__CollectionsKt.emptyList();
        }
        if (listLIZJ.contains(appId)) {
            BdpLogger.i("LiveMiniAppAnchorConfigSetting", "hide anchor button new behavior, appid is in allowlist");
        } else {
            if (listLIZLLL.contains(appId)) {
                BdpLogger.i("LiveMiniAppAnchorConfigSetting", "hide anchor button old behavior, appid is in blocklist");
                return false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hide anchor button behavior: ");
            sb.append(c0j9c.LIZIZ());
            BdpLogger.i("LiveMiniAppAnchorConfigSetting", StringBuilderCache.release(sb));
            if (c0j9c.LIZIZ() != 1) {
                return false;
            }
        }
        return true;
    }
}
