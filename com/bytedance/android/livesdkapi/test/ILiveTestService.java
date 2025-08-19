package com.bytedance.android.livesdkapi.test;

import com.bytedance.android.live.base.IService;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;
import java.util.Set;

/* loaded from: classes25.dex */
public interface ILiveTestService extends IService {
    String getLiveRoomId();

    IInterceptor getMsgInterceptor();

    TestActionHandler getTestActionHandler(String str);

    Set<String> getTestActionIds();

    void setTestPort(Integer num);
}
