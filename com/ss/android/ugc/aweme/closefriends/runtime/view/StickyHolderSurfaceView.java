package com.ss.android.ugc.aweme.closefriends.runtime.view;

import X.C0XNL;
import X.SurfaceHolderC1115120f11;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class StickyHolderSurfaceView extends SurfaceView {
    public SurfaceHolderC1115120f11 a;

    @Override // android.view.SurfaceView
    public SurfaceHolder getHolder() {
        SurfaceHolderC1115120f11 surfaceHolderC1115120f11 = this.a;
        if (surfaceHolderC1115120f11 != null) {
            return surfaceHolderC1115120f11;
        }
        SurfaceHolder holder = super.getHolder();
        Intrinsics.checkNotNullExpressionValue(holder, "getHolder(...)");
        return holder;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.ru.v.StickyHolderSurfaceView", "com_ss_android_ugc_aweme_closefriends_runtime_view_StickyHolderSurfaceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public StickyHolderSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        SurfaceHolder holder = super.getHolder();
        Intrinsics.checkNotNullExpressionValue(holder, "getHolder(...)");
        this.a = new SurfaceHolderC1115120f11(holder);
    }
}
