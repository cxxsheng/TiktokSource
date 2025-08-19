package com.ss.android.ugc.aweme.playlet.tab.exp;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@SettingsKey("playlet_tab_preload_config")
/* loaded from: classes42.dex */
public final class PlayletTabColdStartFetchExp {

    @Group(isDefault = true)
    public static final PlayletTabColdStartPreloadConfig LIZ = new PlayletTabColdStartPreloadConfig(5, true, 1800, true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(541));

    public static PlayletTabColdStartPreloadConfig LIZ() {
        return (PlayletTabColdStartPreloadConfig) LIZIZ.getValue();
    }
}
