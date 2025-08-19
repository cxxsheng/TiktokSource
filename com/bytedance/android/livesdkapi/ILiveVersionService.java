package com.bytedance.android.livesdkapi;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.livesdk.provideservices.LiveVersionService")
/* loaded from: classes25.dex */
public interface ILiveVersionService extends IService {
    String getLiveCoreVersion();
}
