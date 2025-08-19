package com.ss.android.ugc.aweme.shortvideo;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("tool_mock_story_permission_failed")
/* loaded from: classes11.dex */
public final class StoryPermissionMockFailed {
    public static final StoryPermissionMockFailed INSTANCE = new StoryPermissionMockFailed();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(393));

    public static final int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    public final boolean isBeforePublishDontShareListNull() {
        if ((LIZ() & 16) != 0) {
            return true;
        }
        return false;
    }

    public final boolean isBeforePublishNotFriends() {
        if ((LIZ() & 8) != 0) {
            return true;
        }
        return false;
    }

    public final boolean isNotFriends() {
        if ((LIZ() & 4) != 0) {
            return true;
        }
        return false;
    }

    public final boolean isNotNewStory() {
        if ((LIZ() & 2) != 0) {
            return true;
        }
        return false;
    }

    public final boolean isNotStory() {
        if ((LIZ() & 1) != 0) {
            return true;
        }
        return false;
    }
}
