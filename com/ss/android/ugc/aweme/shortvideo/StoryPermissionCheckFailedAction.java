package com.ss.android.ugc.aweme.shortvideo;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("tool_story_permission_check_failed_action")
/* loaded from: classes11.dex */
public final class StoryPermissionCheckFailedAction {
    public static final StoryPermissionCheckFailedAction INSTANCE = new StoryPermissionCheckFailedAction();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(392));

    public final boolean sendFailed() {
        if (((Boolean) LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }
}
