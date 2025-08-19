package com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@ABKey("feed_pause_mode_priority")
/* loaded from: classes12.dex */
public final class FeedPauseModePriority {

    @Group(isDefault = true, value = "默认推荐页")
    public static final Map<String, Integer> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(IFeedPauseModeBizModule.ModuleName.DEMO.getValue(), -100), TuplesKt.to(IFeedPauseModeBizModule.ModuleName.C2_RELATED_BOTTOM_TAB.getValue(), 100), TuplesKt.to(IFeedPauseModeBizModule.ModuleName.AI_SEARCH.getValue(), Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT)));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(376));
}
