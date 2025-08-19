package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("p_im_sdk_auto_report_unread_count")
/* loaded from: classes.dex */
public final class SdkOptionsAutoReportUnreadCountSetting {
    public static final SdkOptionsAutoReportUnreadCountSetting INSTANCE = new SdkOptionsAutoReportUnreadCountSetting();

    @Group(isDefault = true)
    public static final boolean DEFAULT = true;
    public static final boolean enable = true;

    public final boolean getDEFAULT() {
        return DEFAULT;
    }

    public final boolean getEnable() {
        return enable;
    }
}
