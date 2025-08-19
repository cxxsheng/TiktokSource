package com.ss.android.ugc.aweme.feed.settings;

import X.C14R2;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@ABKey("feed_live_bottom_reserve_style")
/* loaded from: classes37.dex */
public final class FeedLiveReserveBottomSettings {

    @Group(isDefault = true, value = "default")
    public static final C14R2 LIZ = new C14R2();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(316));

    public static C14R2 LIZ() {
        return (C14R2) LIZIZ.getValue();
    }
}
