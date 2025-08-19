package com.bytedance.android.livesdk.revenue.perf.wto;

import X.AbstractC1643390sl4;
import java.util.List;

/* loaded from: classes49.dex */
public interface IRevWTOTask {
    boolean cancelable();

    boolean isEffective();

    void run();

    String taskBusinessInfo();

    List<Integer> taskCategoryList();

    AbstractC1643390sl4 taskExecutePeriod();

    int taskID();

    WTOPriorityType taskPriorityType();

    WTOThreadType taskThreadType();
}
