package com.bytedance.minigame.merge.appbase.base.ui.viewwindow;

import X.C0XNL;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.ui.viewwindow.ViewWindowDragRightLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* loaded from: classes48.dex */
public abstract class ViewWindow extends ViewWindowDragRightLayout implements IViewWindow {
    public boolean isResumed;
    public Bundle mArgs;
    public Activity mLatestBindActivity;
    public ViewWindowRoot mRoot;

    public boolean com_bytedance_minigame_merge_appbase_base_ui_viewwindow_ViewWindow__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public boolean isCustomAppContainerMode() {
        return false;
    }

    public void onActivityBinded(Activity activity) {
    }

    @Override // com.bytedance.minigame.merge.appbase.base.ui.viewwindow.IViewWindow
    public void onActivityDestroy() {
    }

    @Override // com.bytedance.minigame.merge.appbase.base.ui.viewwindow.IViewWindow
    public void onActivityPause() {
    }

    @Override // com.bytedance.minigame.merge.appbase.base.ui.viewwindow.IViewWindow
    public void onActivityResult(int i, int i2, Intent intent) {
    }

    @Override // com.bytedance.minigame.merge.appbase.base.ui.viewwindow.IViewWindow
    public void onActivityResume() {
    }

    @Override // com.bytedance.minigame.merge.appbase.base.ui.viewwindow.IViewWindow
    public boolean onBackPressed() {
        return false;
    }

    @Override // com.bytedance.minigame.merge.appbase.base.ui.viewwindow.IViewWindow
    public void onCreate() {
    }

    @Override // com.bytedance.minigame.merge.appbase.base.ui.viewwindow.IViewWindow
    public void onDestroy() {
    }

    @Override // com.bytedance.minigame.merge.appbase.base.ui.viewwindow.IViewWindow
    public void onThemeChanged(String str) {
    }

    @Override // com.bytedance.minigame.merge.appbase.base.ui.viewwindow.ViewWindowDragRightLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_minigame_merge_appbase_base_ui_viewwindow_ViewWindow_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.bytedance.minigame.merge.appbase.base.ui.viewwindow.IViewWindow
    public void onViewPause(int i) {
    }

    @Override // com.bytedance.minigame.merge.appbase.base.ui.viewwindow.IViewWindow
    public void onViewResume(int i) {
    }

    public final void doOnActivityDestroy() {
        onActivityDestroy();
    }

    public final void doOnActivityPause() {
        onActivityPause();
    }

    public final void doOnActivityResume() {
        onActivityResume();
    }

    public Bundle getParams() {
        return this.mArgs;
    }

    @Override // com.bytedance.minigame.merge.appbase.base.ui.viewwindow.IViewWindow
    public ViewWindowRoot getRoot() {
        return this.mRoot;
    }

    public boolean isViewResume() {
        return this.isResumed;
    }

    public final void doFinish() {
        destroyDrag();
        onDestroy();
    }

    public void finish() {
        getRoot().closeViewWindow(this);
    }

    public void onSwipeBack() {
        this.mRoot.onChildViewSwipedBack(this);
    }

    @Override // com.bytedance.minigame.merge.appbase.base.ui.viewwindow.IViewWindow
    public Activity getActivity() {
        ViewWindowRoot viewWindowRoot = this.mRoot;
        if (viewWindowRoot != null) {
            return viewWindowRoot.getActivity();
        }
        return null;
    }

    @Override // com.bytedance.minigame.merge.appbase.base.ui.viewwindow.IViewWindow
    public Intent getIntent() {
        Activity activity = getActivity();
        if (activity != null) {
            return activity.getIntent();
        }
        return null;
    }

    public boolean isActivityResume() {
        if (this.mRoot.getActivityLifecycleState() == 3) {
            return true;
        }
        return false;
    }

    public ViewWindow(Context context) {
        super(context);
    }

    public void setParams(Bundle bundle) {
        this.mArgs = bundle;
    }

    public void doOnActivityBinded(Activity activity) {
        if (this.mLatestBindActivity == activity) {
            return;
        }
        onActivityBinded(activity);
        this.mLatestBindActivity = activity;
    }

    public final void doPause(int i) {
        if (this.isResumed) {
            this.isResumed = false;
            onViewPause(i);
        }
    }

    public final void doResume(int i) {
        if (!this.isResumed) {
            this.isResumed = true;
            onViewResume(i);
        }
    }

    public final void doOnCreate(ViewWindowRoot viewWindowRoot) {
        if (viewWindowRoot != null) {
            Type genericSuperclass = viewWindowRoot.getClass().getGenericSuperclass();
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                if (actualTypeArguments.length > 0) {
                    Class cls = (Class) actualTypeArguments[0];
                    Class<?> cls2 = getClass();
                    if (!cls.isAssignableFrom(cls2)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("type not fit，root require generic type is：");
                        sb.append(cls);
                        sb.append("，but it is：");
                        sb.append(cls2);
                        throw new RuntimeException(StringBuilderCache.release(sb));
                    }
                }
            }
            this.mRoot = viewWindowRoot;
            setClickable(true);
            setDragFinishListener(new ViewWindowDragRightLayout.OnDragListener() { // from class: com.bytedance.minigame.merge.appbase.base.ui.viewwindow.ViewWindow.1
                @Override // com.bytedance.minigame.merge.appbase.base.ui.viewwindow.ViewWindowDragRightLayout.OnDragListener
                public void onScrollFinish(boolean z) {
                    if (z) {
                        ViewWindow.this.onSwipeBack();
                    }
                }
            });
            onCreate();
            if (viewWindowRoot.getActivity() != null) {
                doOnActivityBinded(viewWindowRoot.getActivity());
            }
        }
    }

    public static boolean com_bytedance_minigame_merge_appbase_base_ui_viewwindow_ViewWindow_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ViewWindow viewWindow, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(viewWindow.com_bytedance_minigame_merge_appbase_base_ui_viewwindow_ViewWindow__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, viewWindow);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ba.ui.vie24.ViewWindow", "com_bytedance_minigame_merge_appbase_base_ui_viewwindow_ViewWindow_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void doOnActivityResult(int i, int i2, Intent intent) {
        onActivityResult(i, i2, intent);
    }
}
