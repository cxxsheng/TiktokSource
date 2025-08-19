package com.bytedance.highperformanceview.fps;

import X.C0XNL;
import X.C1CRX;
import X.C1CRY;
import X.C2234541CRd;
import X.InterfaceC8308036h;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.highperformanceview.hpview.HPFrameLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes43.dex */
public class FpsControlFrameLayout extends HPFrameLayout implements InterfaceC8308036h {
    public final C2234541CRd d;
    public final C1CRY e;

    public String getFpsGroup() {
        return this.d.LIZJ;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.LIZIZ();
    }

    @Override // X.InterfaceC8308036h
    public void setFpsGroup(String str) {
        this.d.LJ(str);
    }

    @Override // com.bytedance.highperformanceview.hpview.HPFrameLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.highperformanceview.fp.FpsControlFrameLayout", "com_bytedance_highperformanceview_fps_FpsControlFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1CRY] */
    public FpsControlFrameLayout(Context context) {
        super(context);
        this.d = new C2234541CRd();
        this.e = new C1CRX() { // from class: X.1CRY
            @Override // X.C1CRX
            public final void LIZ(View view, View view2) {
                super/*android.widget.FrameLayout*/.onDescendantInvalidated(view, view2);
            }
        };
    }

    public final void LJIILJJIL(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1CRY] */
    public FpsControlFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = new C2234541CRd();
        this.e = new C1CRX() { // from class: X.1CRY
            @Override // X.C1CRX
            public final void LIZ(View view, View view2) {
                super/*android.widget.FrameLayout*/.onDescendantInvalidated(view, view2);
            }
        };
        LJIILIIL(context, attributeSet);
    }

    private void LJIILIIL(Context context, AttributeSet attributeSet) {
        if (context == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040607});
        String string = typedArrayObtainStyledAttributes.getString(0);
        typedArrayObtainStyledAttributes.recycle();
        this.d.LJ(string);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onDescendantInvalidated(View view, View view2) {
        if (isAttachedToWindow() && !isInLayout() && !this.d.LIZJ()) {
            C2234541CRd c2234541CRd = this.d;
            C1CRY c1cry = this.e;
            c1cry.LIZ = view;
            c1cry.LIZIZ = view2;
            c2234541CRd.LJFF(c1cry.LIZLLL);
            return;
        }
        super.onDescendantInvalidated(view, view2);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1CRY] */
    public FpsControlFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = new C2234541CRd();
        this.e = new C1CRX() { // from class: X.1CRY
            @Override // X.C1CRX
            public final void LIZ(View view, View view2) {
                super/*android.widget.FrameLayout*/.onDescendantInvalidated(view, view2);
            }
        };
        LJIILIIL(context, attributeSet);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1CRY] */
    public FpsControlFrameLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.d = new C2234541CRd();
        this.e = new C1CRX() { // from class: X.1CRY
            @Override // X.C1CRX
            public final void LIZ(View view, View view2) {
                super/*android.widget.FrameLayout*/.onDescendantInvalidated(view, view2);
            }
        };
        LJIILIIL(context, attributeSet);
    }
}
