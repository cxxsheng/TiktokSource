package com.ss.android.ugc.aweme.innerpush.api.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("inner_push_fold_leak_fix")
/* loaded from: classes.dex */
public final class InnerPushOptLeakFixExp {

    @Group(isDefault = false, value = "默认")
    public static final boolean DEFAULT = false;
    public static final InnerPushOptLeakFixExp INSTANCE = new InnerPushOptLeakFixExp();
    public static final boolean isEnable = ABManager.getInstance().getBooleanValue(true, "inner_push_fold_leak_fix", 31744, false);

    public final boolean getDEFAULT() {
        return DEFAULT;
    }

    public final boolean isEnable() {
        return isEnable;
    }
}
