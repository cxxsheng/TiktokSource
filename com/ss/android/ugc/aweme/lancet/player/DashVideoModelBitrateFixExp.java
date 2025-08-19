package com.ss.android.ugc.aweme.lancet.player;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("enable_dash_bitrate_fix")
/* loaded from: classes.dex */
public interface DashVideoModelBitrateFixExp {

    @Group(isDefault = true, value = "disable")
    public static final boolean DISABLE = false;

    @Group("enable")
    public static final boolean ENABLE = true;
    public static final boolean val = ABManager.getInstance().getBooleanValue(true, "enable_dash_bitrate_fix", 31744, false);
}
