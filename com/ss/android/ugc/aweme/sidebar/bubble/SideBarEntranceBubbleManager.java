package com.ss.android.ugc.aweme.sidebar.bubble;

import androidx.fragment.app.Fragment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SideBarEntranceBubbleManager extends BaseSideBarBubbleManager {
    public final Lazy LJIIIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SideBarEntranceBubbleManager(Fragment mFragment) {
        super(mFragment);
        Intrinsics.checkNotNullParameter(mFragment, "mFragment");
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(591));
    }
}
