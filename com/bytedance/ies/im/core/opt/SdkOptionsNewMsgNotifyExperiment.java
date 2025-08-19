package com.bytedance.ies.im.core.opt;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.im.core.abtest.NewMsgNotifyOptConfig;

@ABKey("im_sdk_new_msg_notify_opt")
/* loaded from: classes17.dex */
public final class SdkOptionsNewMsgNotifyExperiment {

    @Group(isDefault = true, value = "online")
    public static final NewMsgNotifyOptConfig DEFAULT;
    public static final SdkOptionsNewMsgNotifyExperiment INSTANCE = new SdkOptionsNewMsgNotifyExperiment();
    public static final NewMsgNotifyOptConfig value;

    public final NewMsgNotifyOptConfig getDEFAULT() {
        return DEFAULT;
    }

    public final NewMsgNotifyOptConfig getValue() {
        return value;
    }

    static {
        NewMsgNotifyOptConfig newMsgNotifyOptConfig = new NewMsgNotifyOptConfig();
        DEFAULT = newMsgNotifyOptConfig;
        value = (NewMsgNotifyOptConfig) ABManager.getInstance().getValueSafely(true, "im_sdk_new_msg_notify_opt", 31744, NewMsgNotifyOptConfig.class, newMsgNotifyOptConfig);
    }
}
