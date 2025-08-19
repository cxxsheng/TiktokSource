package com.bytedance.android.livesdkapi.service;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.livesdk.performance.LiveCleanScreenManager")
/* loaded from: classes27.dex */
public interface ICleanScreenManager extends IService {
    void enterCleanScreen(int i);

    void exitCleanScreen(int i);
}
