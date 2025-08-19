package com.ss.android.ugc.aweme.view;

import X.C0XNL;
import X.C290140BIr;
import X.InterfaceC285470B0s;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class CheckDrawChildRelativeLayout extends RelativeLayout {
    public static InterfaceC285470B0s a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CheckDrawChildRelativeLayout(Context context) {
        this(context, null, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CheckDrawChildRelativeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @JvmStatic
    public static final void setHookDrawChild(InterfaceC285470B0s hookDrawChild) {
        Intrinsics.checkNotNullParameter(hookDrawChild, "hookDrawChild");
        a = hookDrawChild;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.v.CheckDrawChildRelativeLayout", "com_ss_android_ugc_aweme_view_CheckDrawChildRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CheckDrawChildRelativeLayout(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0, 0);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View child, long j) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(child, "child");
        InterfaceC285470B0s interfaceC285470B0s = a;
        if (interfaceC285470B0s != null) {
            Intrinsics.checkNotNull(interfaceC285470B0s);
            if (interfaceC285470B0s.LIZ(this, child, j)) {
                return false;
            }
        }
        if (!C290140BIr.LIZ(child) || !super.drawChild(canvas, child, j)) {
            return false;
        }
        return true;
    }
}
