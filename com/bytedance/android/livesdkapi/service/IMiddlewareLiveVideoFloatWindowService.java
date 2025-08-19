package com.bytedance.android.livesdkapi.service;

import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;

/* loaded from: classes16.dex */
public interface IMiddlewareLiveVideoFloatWindowService extends IService {
    void addFloatManagerListenerForOuter(IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener);

    void hideFloatWindow(Fragment fragment, FrameLayout frameLayout);

    boolean isFloatOpen();

    boolean isFloatWindowShowing();

    boolean onFloatWindowInterceptTouchEvent(Fragment fragment, MotionEvent motionEvent);

    void removeFloatManagerListenerForOuter(IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener);

    void showFloatWindow(Fragment fragment, FrameLayout frameLayout, InnerContextEntity.InnerFloatExtra innerFloatExtra);

    void toggleLiveAudio(boolean z);
}
