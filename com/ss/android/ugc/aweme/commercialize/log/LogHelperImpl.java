package com.ss.android.ugc.aweme.commercialize.log;

import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.notice.api.helper.LogHelper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class LogHelperImpl implements LogHelper {
    public static volatile LogHelperImpl LIZ;

    public static LogHelperImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (LogHelperImpl.class) {
                if (LIZ == null) {
                    LIZ = new LogHelperImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.helper.LogHelper
    public final void LIZ(String toUserId, String ruleId) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(ruleId, "ruleId");
        FollowUserEvent followUserEvent = new FollowUserEvent("follow_from_push");
        followUserEvent.LIZJ = "message";
        followUserEvent.LJJJLL = toUserId;
        followUserEvent.LLFII = toUserId;
        followUserEvent.LJJJJZI = "previous_page";
        followUserEvent.LJJJLIIL = "other_places";
        followUserEvent.LJJLIIIJL = ruleId;
        followUserEvent.post();
    }
}
