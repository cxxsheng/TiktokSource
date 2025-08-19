package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("im_sdk_fts_fix_reset_cursor")
/* loaded from: classes.dex */
public final class ImSDKFTSCursorReset {

    @Group(isDefault = true, value = "默认启用")
    public static final int Enable = 1;
    public static final ImSDKFTSCursorReset INSTANCE = new ImSDKFTSCursorReset();
}
