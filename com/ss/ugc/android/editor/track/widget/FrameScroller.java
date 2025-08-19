package com.ss.ugc.android.editor.track.widget;

import X.C0SW1;
import X.C0SYK;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.android.editor.track.utils.OrientationManager;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class FrameScroller extends EditScroller {
    @Override // com.ss.ugc.android.editor.track.widget.EditScroller
    public final void LIZ(View child) {
        Intrinsics.checkNotNullParameter(child, "child");
    }

    static {
        C0SW1.LIZ(5.0f);
        C0SW1.LIZ(10.0f);
    }

    @Override // com.ss.ugc.android.editor.track.widget.EditScroller, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.tr.w.FrameScroller", "com_ss_ugc_android_editor_track_widget_FrameScroller_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrameScroller(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        C0SW1.LIZJ(context);
        setClipToPadding(false);
        setClipChildren(false);
        C0SW1.LIZIZ(C0SYK.LIZ());
        OrientationManager orientationManager = OrientationManager.LIZ;
        int i = OrientationManager.LIZIZ;
    }
}
