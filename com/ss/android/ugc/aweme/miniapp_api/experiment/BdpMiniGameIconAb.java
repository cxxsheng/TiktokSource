package com.ss.android.ugc.aweme.miniapp_api.experiment;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;

@ABKey("mg_replace_game_icon")
/* loaded from: classes.dex */
public final class BdpMiniGameIconAb {

    @Group(isDefault = true, value = "default")
    public static final boolean DEFAULT = false;
    public static final BdpMiniGameIconAb INSTANCE = new BdpMiniGameIconAb();

    public final boolean isMiniGameNewIcon() {
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "mg_replace_game_icon", 31744, false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isMiniGameIconAb: ");
        sb.append(booleanValue);
        sb.append(' ');
        BdpLogger.i("BdpMiniGameIconAb", StringBuilderCache.release(sb));
        return booleanValue;
    }
}
