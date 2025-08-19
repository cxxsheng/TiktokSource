package com.tt.miniapp.base.ui.viewwindow;

import X.C0XNL;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.MotionEvent;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.base.ui.viewwindow.ViewWindow;
import com.tt.miniapp.base.ui.viewwindow.ViewWindowRoot;
import com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout;
import defpackage.v2;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class ViewWindow<VIEW_WINDOW extends ViewWindow<VIEW_WINDOW, VIEW_WINDOW_ROOT>, VIEW_WINDOW_ROOT extends ViewWindowRoot<VIEW_WINDOW, VIEW_WINDOW_ROOT>> extends ViewWindowSlideLayout implements IViewWindow {
    public boolean isResumed;
    public VIEW_WINDOW_ROOT mRoot;

    public boolean com_tt_miniapp_base_ui_viewwindow_ViewWindow__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.IViewWindow
    public void onActivityDestroy() {
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.IViewWindow
    public void onActivityPause() {
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.IViewWindow
    public void onActivityResult(int i, int i2, Intent data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.IViewWindow
    public void onActivityResume() {
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.IViewWindow
    public boolean onBackPressed() {
        return false;
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.IViewWindow
    public void onCreate() {
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.IViewWindow
    public void onDestroy() {
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.IViewWindow
    public void onThemeChanged(String themeId) {
        Intrinsics.checkNotNullParameter(themeId, "themeId");
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_base_ui_viewwindow_ViewWindow_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.IViewWindow
    public void onViewPause(int i) {
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.IViewWindow
    public void onViewResume(int i) {
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.IViewWindow
    public void onViewStop() {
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

    public final void doStop() {
        onViewStop();
    }

    public final VIEW_WINDOW_ROOT getMRoot() {
        return this.mRoot;
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.IViewWindow
    public VIEW_WINDOW_ROOT getRoot() {
        return this.mRoot;
    }

    public final boolean isResumed() {
        return this.isResumed;
    }

    public final boolean isViewResume() {
        return this.isResumed;
    }

    public final void doFinish() {
        close();
        onDestroy();
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.IViewWindow
    public Activity getActivity() {
        VIEW_WINDOW_ROOT view_window_root = this.mRoot;
        if (view_window_root != null) {
            return view_window_root.getActivity();
        }
        return null;
    }

    public void onSwipeBack() {
        VIEW_WINDOW_ROOT view_window_root = this.mRoot;
        if (view_window_root != null) {
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type VIEW_WINDOW of com.tt.miniapp.base.ui.viewwindow.ViewWindow");
            view_window_root.onChildViewSwipedBack(this);
        }
    }

    public void onSwipeCancel() {
        VIEW_WINDOW_ROOT view_window_root = this.mRoot;
        if (view_window_root != null) {
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type VIEW_WINDOW of com.tt.miniapp.base.ui.viewwindow.ViewWindow");
            view_window_root.onChildViewSwipedCancel(this);
        }
    }

    public final void onSwipeStart() {
        VIEW_WINDOW_ROOT view_window_root = this.mRoot;
        if (view_window_root != null) {
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type VIEW_WINDOW of com.tt.miniapp.base.ui.viewwindow.ViewWindow");
            view_window_root.onChildViewSwipedStart(this);
        }
    }

    public final boolean isActivityResume() {
        Lifecycle activityLifecycle;
        Lifecycle.State currentState;
        VIEW_WINDOW_ROOT view_window_root = this.mRoot;
        if (view_window_root != null && (activityLifecycle = view_window_root.getActivityLifecycle()) != null && (currentState = activityLifecycle.getCurrentState()) != null) {
            return currentState.isAtLeast(Lifecycle.State.RESUMED);
        }
        return false;
    }

    public final void setMRoot(VIEW_WINDOW_ROOT view_window_root) {
        this.mRoot = view_window_root;
    }

    public final void setResumed(boolean z) {
        this.isResumed = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewWindow(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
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

    public final void doOnCreate(VIEW_WINDOW_ROOT root) {
        Intrinsics.checkNotNullParameter(root, "root");
        Type genericSuperclass = root.getClass().getGenericSuperclass();
        if (genericSuperclass != null) {
            Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
            Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "type as ParameterizedType).actualTypeArguments");
            if (actualTypeArguments.length != 0) {
                Type type = actualTypeArguments[0];
                Intrinsics.checkNotNull(type, "null cannot be cast to non-null type java.lang.Class<*>");
                Class cls = (Class) type;
                Class<?> cls2 = getClass();
                if (!cls.isAssignableFrom(cls2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Type mismatch，rootThe desired generic parameter type is：");
                    sb.append(cls);
                    sb.append("，But it is.：");
                    sb.append(cls2);
                    throw new RuntimeException(StringBuilderCache.release(sb));
                }
            }
        }
        this.mRoot = root;
        setClickable(true);
        setDragListener(new ViewWindowSlideLayout.OnDragListener(this) { // from class: com.tt.miniapp.base.ui.viewwindow.ViewWindow.doOnCreate.1
            public final /* synthetic */ ViewWindow<VIEW_WINDOW, VIEW_WINDOW_ROOT> this$0;

            @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout.OnDragListener
            public void onFirstTriggerDrag() {
                ViewWindowSlideLayout.OnDragListener.DefaultImpls.onFirstTriggerDrag(this);
            }

            @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout.OnDragListener
            public void onScrollStart() {
                this.this$0.onSwipeStart();
            }

            {
                this.this$0 = this;
            }

            @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout.OnDragListener
            public void onScrollFinish(boolean z) {
                if (z) {
                    this.this$0.onSwipeBack();
                } else {
                    this.this$0.onSwipeCancel();
                }
            }
        });
        onCreate();
    }

    public static boolean com_tt_miniapp_base_ui_viewwindow_ViewWindow_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ViewWindow viewWindow, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(viewWindow.com_tt_miniapp_base_ui_viewwindow_ViewWindow__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, viewWindow);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.ba.ui.vie24.ViewWindow", "com_tt_miniapp_base_ui_viewwindow_ViewWindow_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void doOnActivityResult(int i, int i2, Intent data) {
        Intrinsics.checkNotNullParameter(data, "data");
        onActivityResult(i, i2, data);
    }
}
