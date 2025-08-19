package com.bytedance.live.livelink.kmp.api;

import X.InterfaceC630700Ohl;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.ss.avframework.livestreamv2.core.LiveCore;

@ServiceLookup("com.bytedance.live.livelink.kmp.impl.core.instance.AndroidLiveLinkService")
/* loaded from: classes8.dex */
public interface IAndroidLiveLinkService extends IService {
    InterfaceC630700Ohl createInteractEngine(LiveCore liveCore);
}
