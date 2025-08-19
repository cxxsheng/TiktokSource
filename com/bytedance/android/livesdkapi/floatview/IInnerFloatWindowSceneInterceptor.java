package com.bytedance.android.livesdkapi.floatview;

import X.C0CIT;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;

/* loaded from: classes16.dex */
public interface IInnerFloatWindowSceneInterceptor {
    boolean canShow();

    void showFloat(IRoom iRoom, C0CIT c0cit);

    String tag();
}
