package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.ClearCacheWhenAccountChange;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.annotations.NoCache;
import kotlin.jvm.JvmStatic;

@ClearCacheWhenAccountChange
@NoCache
@ABKey(exposure = true, preciseExperiment = true, value = "ttlive_rev_link_hub_reuse_opt")
/* loaded from: classes.dex */
public final class LiveRevLinkHubReuseOptConfig {

    @Group(isDefault = true, value = "未优化")
    public static final boolean DEFAULT = false;
    public static final LiveRevLinkHubReuseOptConfig INSTANCE = new LiveRevLinkHubReuseOptConfig();

    @JvmStatic
    public static final boolean enabled() {
        return ABManager.getInstance().getBooleanValue(false, "ttlive_rev_link_hub_reuse_opt", 31744, false);
    }
}
