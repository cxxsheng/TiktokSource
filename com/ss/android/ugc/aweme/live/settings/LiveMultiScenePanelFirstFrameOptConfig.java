package com.ss.android.ugc.aweme.live.settings;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.ClearCacheWhenAccountChange;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.annotations.NoCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ClearCacheWhenAccountChange
@NoCache
@ABKey(exposure = true, preciseExperiment = true, value = "live_multi_scene_panel_first_frame_opt_uid_config")
/* loaded from: classes17.dex */
public final class LiveMultiScenePanelFirstFrameOptConfig {
    public static final LiveMultiScenePanelFirstFrameOptConfig INSTANCE = new LiveMultiScenePanelFirstFrameOptConfig();

    @Group(isDefault = true, value = "线上逻辑")
    public static final String DEFAULT = "";
    public static final Lazy config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(741));

    @JvmStatic
    public static final String enabled() {
        return INSTANCE.getConfig();
    }

    private final String getConfig() {
        return (String) config$delegate.getValue();
    }
}
