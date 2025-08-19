package com.bytedance.android.livesdkapi.service;

import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;

@ServiceLookup("com.bytedance.android.livesdkapi.service.IInnerLiveFloatWindowService")
/* loaded from: classes37.dex */
public interface IInnerLiveFloatWindowService extends IMiddlewareInnerLiveFloatWindowService {
    void addVideoFloatManagerListener(IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener);

    void dismissFloatWindow(String str);

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareInnerLiveFloatWindowService
    /* synthetic */ boolean floatWindowIsShowing();

    String getFloatWindowTag();

    void removeVideoFloatManagerListener(IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener);
}
