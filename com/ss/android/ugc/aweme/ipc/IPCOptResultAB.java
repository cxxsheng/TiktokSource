package com.ss.android.ugc.aweme.ipc;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("ipc_opt_result")
/* loaded from: classes.dex */
public final class IPCOptResultAB {

    @Group(isDefault = true, value = "disable")
    public static final boolean DISABLE = false;

    @Group("enable")
    public static final boolean ENABLE = true;
    public static final IPCOptResultAB INSTANCE = new IPCOptResultAB();
    public static boolean isEnable;

    public final boolean isEnable() {
        return isEnable;
    }

    public final void update() {
        boolean booleanValue = false;
        try {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "ipc_opt_result", 31744, false);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ip.ipc10", "u", "java/lang/Throwable", ProfileManager.VERSION);
        }
        isEnable = booleanValue;
    }

    public final void setEnable(boolean z) {
        isEnable = z;
    }
}
