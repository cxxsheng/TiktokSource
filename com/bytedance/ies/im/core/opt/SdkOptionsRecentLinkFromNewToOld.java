package com.bytedance.ies.im.core.opt;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.im.core.abtest.GetUserMsgOptConfig;

@ABKey("im_sdk_recent_link_from_new_to_old")
/* loaded from: classes2.dex */
public final class SdkOptionsRecentLinkFromNewToOld {

    @Group(isDefault = true, value = "online")
    public static final GetUserMsgOptConfig DEFAULT;
    public static final SdkOptionsRecentLinkFromNewToOld INSTANCE = new SdkOptionsRecentLinkFromNewToOld();
    public static final GetUserMsgOptConfig value;

    public final GetUserMsgOptConfig getDEFAULT() {
        return DEFAULT;
    }

    public final GetUserMsgOptConfig getValue() {
        return value;
    }

    static {
        GetUserMsgOptConfig getUserMsgOptConfig = new GetUserMsgOptConfig();
        DEFAULT = getUserMsgOptConfig;
        value = (GetUserMsgOptConfig) ABManager.getInstance().getValueSafely(true, "im_sdk_recent_link_from_new_to_old", 31744, GetUserMsgOptConfig.class, getUserMsgOptConfig);
    }
}
