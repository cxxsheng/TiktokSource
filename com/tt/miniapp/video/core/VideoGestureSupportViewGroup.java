package com.tt.miniapp.video.core;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class VideoGestureSupportViewGroup extends RelativeLayout {
    public static final Companion Companion = new Companion();
    public Integer determinedScrollDirection;
    public final int doubleTapTimeout;
    public boolean enableDoubleTapGesture;
    public boolean enableHorizontalGesture;
    public boolean enableVerticalGesture;
    public boolean enabledGlobalGesture;
    public ArrayList<GestureCallback> gestureCallbacks;
    public MotionEvent lastDownEvent;
    public long lastSimpleTapTime;
    public final int touchSlop;

    public static final class Companion {
    }

    public interface GestureCallback {
        void onActionDown();

        void onActionUpOrCancel(MotionEvent motionEvent);

        void onDoubleTap();

        void onScroll(Integer num, MotionEvent motionEvent, MotionEvent motionEvent2);
    }

    public boolean com_tt_miniapp_video_core_VideoGestureSupportViewGroup__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_video_core_VideoGestureSupportViewGroup_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final Integer getDeterminedScrollDirection() {
        return this.determinedScrollDirection;
    }

    public final boolean getEnabledGlobalGesture() {
        return this.enabledGlobalGesture;
    }

    public final ArrayList<GestureCallback> getGestureCallbacks() {
        return this.gestureCallbacks;
    }

    public final boolean getEnableDoubleTapGesture() {
        if (this.enableDoubleTapGesture && this.enabledGlobalGesture) {
            return true;
        }
        return false;
    }

    public final boolean getEnableHorizontalGesture() {
        if (this.enableHorizontalGesture && this.enabledGlobalGesture) {
            return true;
        }
        return false;
    }

    public final boolean getEnableVerticalGesture() {
        if (this.enableVerticalGesture && this.enabledGlobalGesture) {
            return true;
        }
        return false;
    }

    public final void setDeterminedScrollDirection(Integer num) {
        this.determinedScrollDirection = num;
    }

    public final void setEnableDoubleTapGesture(boolean z) {
        this.enableDoubleTapGesture = z;
    }

    public final void setGestureCallbacks(ArrayList<GestureCallback> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.gestureCallbacks = arrayList;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VideoGestureSupportViewGroup(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setEnableHorizontalGesture(boolean z) {
        boolean z2;
        this.enableHorizontalGesture = z;
        if (this.enabledGlobalGesture && (getEnableVerticalGesture() || getEnableHorizontalGesture())) {
            z2 = true;
        } else {
            z2 = false;
        }
        setNestedScrollingEnabled(z2);
    }

    public final void setEnableVerticalGesture(boolean z) {
        boolean z2;
        this.enableVerticalGesture = z;
        if (this.enabledGlobalGesture && (getEnableVerticalGesture() || getEnableHorizontalGesture())) {
            z2 = true;
        } else {
            z2 = false;
        }
        setNestedScrollingEnabled(z2);
    }

    public final void setEnabledGlobalGesture(boolean z) {
        boolean z2;
        this.enabledGlobalGesture = z;
        if (z && (getEnableVerticalGesture() || getEnableHorizontalGesture())) {
            z2 = true;
        } else {
            z2 = false;
        }
        setNestedScrollingEnabled(z2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VideoGestureSupportViewGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_tt_miniapp_video_core_VideoGestureSupportViewGroup_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(VideoGestureSupportViewGroup videoGestureSupportViewGroup, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(videoGestureSupportViewGroup.com_tt_miniapp_video_core_VideoGestureSupportViewGroup__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, videoGestureSupportViewGroup);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.vi.co.VideoGestureSupportViewGroup", "com_tt_miniapp_video_core_VideoGestureSupportViewGroup_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoGestureSupportViewGroup(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.enabledGlobalGesture = true;
        this.gestureCallbacks = new ArrayList<>(2);
        this.touchSlop = ViewConfiguration.getTouchSlop();
        this.doubleTapTimeout = ViewConfiguration.getDoubleTapTimeout();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, new View.OnTouchListener() { // from class: com.tt.miniapp.video.core.VideoGestureSupportViewGroup.1
            /* JADX WARN: Removed duplicated region for block: B:32:0x009f  */
            /* JADX WARN: Removed duplicated region for block: B:48:0x00fc  */
            @Override // android.view.View.OnTouchListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean onTouch(android.view.View r8, android.view.MotionEvent r9) {
                /*
                    Method dump skipped, instructions count: 326
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.video.core.VideoGestureSupportViewGroup.AnonymousClass1.onTouch(android.view.View, android.view.MotionEvent):boolean");
            }
        });
    }
}
