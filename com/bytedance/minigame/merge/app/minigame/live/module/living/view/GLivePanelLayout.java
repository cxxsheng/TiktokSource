package com.bytedance.minigame.merge.app.minigame.live.module.living.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class GLivePanelLayout extends LinearLayout {
    public OnInterceptTouchListener mInterceptTouchListener;
    public int mMaxHeight;
    public OnTouchEventListener mOnTouchEventListener;

    public interface OnInterceptTouchListener {
        boolean onInterceptTouchEvent(MotionEvent motionEvent);
    }

    public interface OnTouchEventListener {
        boolean onTouchEvent(MotionEvent motionEvent);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLivePanelLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(this, motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLivePanelLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final void setMaxHeight(int i) {
        this.mMaxHeight = i;
    }

    public final void setOnInterceptTouchListener(OnInterceptTouchListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mInterceptTouchListener = listener;
    }

    public final void setOnTouchEventListener(OnTouchEventListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mOnTouchEventListener = listener;
    }

    public boolean com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLivePanelLayout__onInterceptTouchEvent$___twin___(MotionEvent motionEvent) {
        OnInterceptTouchListener onInterceptTouchListener = this.mInterceptTouchListener;
        if ((onInterceptTouchListener == null || !onInterceptTouchListener.onInterceptTouchEvent(motionEvent)) && !super.onInterceptTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public boolean com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLivePanelLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        OnTouchEventListener onTouchEventListener = this.mOnTouchEventListener;
        if ((onTouchEventListener == null || !onTouchEventListener.onTouchEvent(motionEvent)) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GLivePanelLayout(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GLivePanelLayout(Context context, AttributeSet attr) {
        super(context, attr);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int i3 = this.mMaxHeight;
        if (size > i3) {
            size = i3;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, mode));
    }

    public static boolean com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLivePanelLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(GLivePanelLayout gLivePanelLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(gLivePanelLayout.com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLivePanelLayout__onInterceptTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, gLivePanelLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.l.mod.liv114.v.GLivePanelLayout", "com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLivePanelLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static boolean com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLivePanelLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(GLivePanelLayout gLivePanelLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(gLivePanelLayout.com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLivePanelLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, gLivePanelLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.l.mod.liv114.v.GLivePanelLayout", "com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLivePanelLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GLivePanelLayout(Context context, AttributeSet attr, int i) {
        super(context, attr, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
    }
}
