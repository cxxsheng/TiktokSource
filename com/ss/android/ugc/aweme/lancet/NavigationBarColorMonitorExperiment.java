package com.ss.android.ugc.aweme.lancet;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("hp_navigation_bar_color_monitor")
/* loaded from: classes.dex */
public interface NavigationBarColorMonitorExperiment {

    @Group(isDefault = true, value = "默认不开启")
    public static final int CLOSE_MONITOR = 0;

    @Group("开启所有变化监控")
    public static final int OPEN_ALL_MONITOR = 2;

    @Group("开启非框架变化监控")
    public static final int OPEN_OTHER_MONITOR = 1;
}
