package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@SettingsKey("common_feed_surface_size_monitor_settings")
/* loaded from: classes37.dex */
public final class FeedSurfaceSizeMonitorSettings {

    @Group("关闭监控")
    public static final SurfaceSizeMonitorConfig LIZ = new SurfaceSizeMonitorConfig(true, false, 5, 300, 2, 3600);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(284));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(282));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(283));

    public static SurfaceSizeMonitorConfig LIZ() {
        return (SurfaceSizeMonitorConfig) LIZIZ.getValue();
    }
}
