package com.ss.android.ugc.aweme.setting.performance;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("studio_create_24_story_permission_change")
/* loaded from: classes11.dex */
public final class FriendsDailyStoryPermissionChange {
    public static final FriendsDailyStoryPermissionChange INSTANCE = new FriendsDailyStoryPermissionChange();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(367));

    public final boolean isOpen() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
