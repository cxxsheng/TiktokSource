package com.bytedance.android.livesdkapi.service;

import X.C0CIT;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;

/* loaded from: classes52.dex */
public interface IMiddlewareInnerLiveFloatWindowService extends IService {
    boolean floatWindowIsShowing();

    void showLiveSteamFloatWindow(IRoom iRoom, C0CIT c0cit);
}
