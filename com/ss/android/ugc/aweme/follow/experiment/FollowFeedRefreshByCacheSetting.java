package com.ss.android.ugc.aweme.follow.experiment;

import X.C202398141h;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@SettingsKey("follow_feed_manual_refresh_by_cache_setting")
/* loaded from: classes36.dex */
public final class FollowFeedRefreshByCacheSetting {
    public static final FollowFeedRefreshByCacheSetting LIZ = new FollowFeedRefreshByCacheSetting();

    @Group("Android关注刷新使用本地未看缓存数据设置")
    public static final C202398141h LIZIZ = new C202398141h();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(494));

    public static C202398141h LIZ() {
        return (C202398141h) LIZJ.getValue();
    }
}
