package com.ss.android.ugc.aweme.follow.presenter;

import X.C20218813x9;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FollowFeedListWrapper extends FollowFeedList {
    public final C20218813x9 a;
    public final FollowFeedList b;
    public final boolean c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FollowFeedListWrapper) {
            return CheckNpe.checkEqual(((FollowFeedListWrapper) obj).getObjects(), getObjects());
        }
        return false;
    }

    public final Object[] getObjects() {
        return new Object[]{this.a, this.b, Boolean.valueOf(this.c)};
    }

    public final int hashCode() {
        return Objects.hash(getObjects());
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        return CheckNpe.toStringFormat("FollowFeedListWrapper:%s,%s,%s", getObjects());
    }

    public FollowFeedListWrapper(C20218813x9 followFeedParams, FollowFeedList followFeedList, boolean z) {
        Intrinsics.checkNotNullParameter(followFeedParams, "followFeedParams");
        Intrinsics.checkNotNullParameter(followFeedList, "followFeedList");
        this.a = followFeedParams;
        this.b = followFeedList;
        this.c = z;
    }
}
