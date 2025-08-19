package com.bytedance.android.livesdkapi.wto;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.initialize.IWTORepeatableTask;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.livesdk.performance.WTOManager")
/* loaded from: classes37.dex */
public interface IWTOManager extends IService {
    void cancelRepeatableTask(IWTORepeatableTask iWTORepeatableTask);

    void commitRepeatableTask(IWTORepeatableTask iWTORepeatableTask);
}
