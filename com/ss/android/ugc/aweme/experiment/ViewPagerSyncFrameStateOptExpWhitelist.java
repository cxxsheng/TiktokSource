package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("feed_sync_frame_state_opt_exp_whitelist")
/* loaded from: classes21.dex */
public final class ViewPagerSyncFrameStateOptExpWhitelist {

    @Group(isDefault = true, value = "默认")
    public static final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"MainFlippableViewPager", "MainScrollableViewPager"});

    @Group(isDefault = false, value = "仅顶Tab、侧边栏以及个人页")
    public static final Set<String> LIZIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"MainFlippableViewPager", "MainScrollableViewPager"});

    @Group(isDefault = false, value = "全开")
    public static final Set<String> LIZJ = SetsKt__SetsKt.setOf((Object[]) new String[]{"DetailScrollableViewPager", "DmtRtlViewPager", "DmtViewPager", "FlippableViewPager", "MainFlippableViewPager", "MainScrollableViewPager", "NoScrollDmtRtlViewPager", "PadDetailScrollableViewPager", "ScrollableViewPager", "VerticalViewPager"});
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(795));
}
