package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.ClearCacheWhenAccountChange;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.annotations.NoCache;
import kotlin.jvm.JvmStatic;

@ClearCacheWhenAccountChange
@NoCache
@ABKey(exposure = true, preciseExperiment = true, value = "ttlive_rev_link_feed_opt")
/* loaded from: classes.dex */
public final class LiveRevLinkFeedOptConfig {

    @Group(isDefault = true, value = "未优化")
    public static final boolean DEFAULT = false;
    public static final LiveRevLinkFeedOptConfig INSTANCE = new LiveRevLinkFeedOptConfig();

    @JvmStatic
    public static final boolean enabled() {
        return ABManager.getInstance().getBooleanValue(false, "ttlive_rev_link_feed_opt", 31744, false);
    }
}
