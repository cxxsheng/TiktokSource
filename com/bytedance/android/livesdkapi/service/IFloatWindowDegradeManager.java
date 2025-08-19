package com.bytedance.android.livesdkapi.service;

import X.C1481540oY1;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.livesdk.performance.LiveFloatWindowDegradeManager")
/* loaded from: classes25.dex */
public interface IFloatWindowDegradeManager extends IService, IMiddleWareWindowDegradeManager {
    public static final C1481540oY1 Companion = new Object() { // from class: X.0oY1
    };

    /* synthetic */ void checkDegradeForHybrid(String str);

    /* synthetic */ void checkDegradeForNative(String str);

    /* synthetic */ void checkRecoverForHybrid(String str, String str2);

    /* synthetic */ void checkRecoverForNative(String str, String str2);

    void clear();

    void registerDegradeTask(int i, IDegradeTask iDegradeTask);

    void unregisterDegradeTask(int i);
}
