package org.greenrobot.eventbus.performance;

import android.app.Application;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* loaded from: classes.dex */
public class PerformanceConfig {
    public Application context;
    public boolean enableAutoUnregister;
    public boolean enableOptMainThreadPost;
    public int maxAutoUnregisterCost = CameraPositionSearchWaitTime.DEFAULT;
    public int maxFindDeep = 3;
    public int maxMainThreadCost = 10;
}
