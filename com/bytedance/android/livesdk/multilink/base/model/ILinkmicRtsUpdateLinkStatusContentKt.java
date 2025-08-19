package com.bytedance.android.livesdk.multilink.base.model;

import com.bytedance.android.live.base.model.user.UserIdCompat;

/* loaded from: classes51.dex */
public final class ILinkmicRtsUpdateLinkStatusContentKt {
    public static final String getTargetUid(ILinkmicRtsUpdateLinkStatusContent iLinkmicRtsUpdateLinkStatusContent) {
        Long lValueOf;
        UserIdCompat.Companion companion = UserIdCompat.Companion;
        String targetOpenId = null;
        if (iLinkmicRtsUpdateLinkStatusContent != null) {
            lValueOf = Long.valueOf(iLinkmicRtsUpdateLinkStatusContent.getTargetAwemeUid());
            targetOpenId = iLinkmicRtsUpdateLinkStatusContent.getTargetOpenId();
        } else {
            lValueOf = null;
        }
        return companion.userId(lValueOf, targetOpenId);
    }
}
