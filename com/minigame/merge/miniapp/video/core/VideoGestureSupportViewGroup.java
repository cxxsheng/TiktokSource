package com.minigame.merge.miniapp.video.core;

import X.C0XNL;
import X.C1CAX;
import Y.ATListenerS651S0100000_47;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class VideoGestureSupportViewGroup extends RelativeLayout {
    public boolean a;
    public boolean b;
    public boolean c;
    public MotionEvent d;
    public long e;
    public ArrayList<C1CAX> f;
    public final int g;
    public final int h;
    public Integer i;

    public final boolean getEnableDoubleTapGesture() {
        return this.c;
    }

    public final boolean getEnableHorizontalGesture() {
        return this.b;
    }

    public final boolean getEnableVerticalGesture() {
        return this.a;
    }

    public final ArrayList<C1CAX> getGestureCallbacks() {
        return this.f;
    }

    public final void setEnableDoubleTapGesture(boolean z) {
        this.c = z;
    }

    public final void setGestureCallbacks(ArrayList<C1CAX> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.f = arrayList;
    }

    public final void setEnableHorizontalGesture(boolean z) {
        boolean z2;
        this.b = z;
        if (!this.a && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        setNestedScrollingEnabled(z2);
    }

    public final void setEnableVerticalGesture(boolean z) {
        boolean z2;
        this.a = z;
        if (!z && !this.b) {
            z2 = false;
        } else {
            z2 = true;
        }
        setNestedScrollingEnabled(z2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        Intrinsics.checkNotNull(motionEvent);
        AppBrandLogger.d("VideoGestureSupportViewGroup", "dispatchTouchEvent: consumed:", Boolean.valueOf(zDispatchTouchEvent), "action: ", Integer.valueOf(motionEvent.getAction()));
        return zDispatchTouchEvent;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.vi.co.VideoGestureSupportViewGroup", "com_minigame_merge_miniapp_video_core_VideoGestureSupportViewGroup_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoGestureSupportViewGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = new ArrayList<>(2);
        this.g = ViewConfiguration.getTouchSlop();
        this.h = ViewConfiguration.getDoubleTapTimeout();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, new ATListenerS651S0100000_47(this, 2));
    }
}
