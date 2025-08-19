package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.ClearCacheWhenAccountChange;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.annotations.NoCache;
import kotlin.jvm.JvmStatic;

@ClearCacheWhenAccountChange
@NoCache
@ABKey(exposure = true, preciseExperiment = true, value = "ttlive_rev_link_feed_multi_enable")
/* loaded from: classes.dex */
public final class LiveRevMultiFeedConfig {

    @Group(isDefault = true, value = "不显示")
    public static final boolean DEFAULT = false;
    public static final LiveRevMultiFeedConfig INSTANCE = new LiveRevMultiFeedConfig();

    @JvmStatic
    public static final boolean enabled() {
        return ABManager.getInstance().getBooleanValue(false, "ttlive_rev_link_feed_multi_enable", 31744, false);
    }
}
