package com.ss.android.ugc.aweme.lancet;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("home_light_status_bar_flag_monitor")
/* loaded from: classes.dex */
public interface LightStatusBarFlagMonitorExperiment {

    @Group(isDefault = true, value = "默认不开启")
    public static final boolean DEFAULT = false;

    @Group("开启")
    public static final boolean OPEN = true;
}
