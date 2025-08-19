package com.ss.android.ugc.aweme.lego.utils;

import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.business.dynamic.DynamicConfig;
import com.ss.android.ugc.nimbleworker.Task;

/* loaded from: classes21.dex */
public final class ExecuteUtils {
    public static Task<?> getExecuteTask(LegoComponent legoComponent, DynamicConfig dynamicConfig) {
        Task<?> dynamicTask;
        if (!Lego.INSTANCE.checkProcess(legoComponent)) {
            return null;
        }
        if (dynamicConfig != null && (dynamicTask = dynamicConfig.getDynamicTask(legoComponent)) != null) {
            if (dynamicTask == DynamicConfig.DISABLE_TASK) {
                return null;
            }
            return dynamicTask;
        }
        return legoComponent;
    }
}
