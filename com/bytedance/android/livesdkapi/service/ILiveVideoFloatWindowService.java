package com.bytedance.android.livesdkapi.service;

import android.app.Activity;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;

@ServiceLookup("com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService")
/* loaded from: classes16.dex */
public interface ILiveVideoFloatWindowService extends IMiddlewareLiveVideoFloatWindowService {
    void addVideoFloatManagerListener(IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener);

    boolean checkWindowConflict();

    Integer getFloatWindowBottomMargin();

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveVideoFloatWindowService
    /* synthetic */ void hideFloatWindow(Fragment fragment, FrameLayout frameLayout);

    void init();

    boolean isFloatWindowMute();

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveVideoFloatWindowService
    /* synthetic */ boolean isFloatWindowShowing();

    boolean isPipOpen();

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveVideoFloatWindowService
    /* synthetic */ boolean onFloatWindowInterceptTouchEvent(Fragment fragment, MotionEvent motionEvent);

    void preloadVideoFloatWindowView(Activity activity);

    void preloadVideoFloatWindowView(DialogFragment dialogFragment, FrameLayout frameLayout);

    void removeVideoFloatManagerListener(IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener);

    void setFloatWindowBottomMargin(int i);

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveVideoFloatWindowService
    /* synthetic */ void showFloatWindow(Fragment fragment, FrameLayout frameLayout, InnerContextEntity.InnerFloatExtra innerFloatExtra);

    void specialHideFloatWindow(Fragment fragment, FrameLayout frameLayout);

    void startShowFloat(Activity activity, InnerContextEntity.InnerFloatExtra innerFloatExtra);

    void startShowFloat(DialogFragment dialogFragment, FrameLayout frameLayout, InnerContextEntity.InnerFloatExtra innerFloatExtra);

    void startShowFloatInNextLifecycle(Activity activity, InnerContextEntity.InnerFloatExtra innerFloatExtra);

    void startShowFloatInNextLifecycle(DialogFragment dialogFragment, InnerContextEntity.InnerFloatExtra innerFloatExtra);

    void stopShowFloat();

    void stopShowFloatInNextLifecycle();

    void stopShowNow();

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveVideoFloatWindowService
    /* synthetic */ void toggleLiveAudio(boolean z);
}
