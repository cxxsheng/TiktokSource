package com.bytedance.android.shopping.anchorv3.commentv2.view;

import X.C0XNL;
import X.C2141108Kg;
import X.C2147208Mp;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class CommentFilterCardView extends C2141108Kg {
    public C2147208Mp b;
    public boolean c;
    public int d;
    public final int e;

    public final void setConfigParams(C2147208Mp params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.c = false;
        this.d = 0;
        this.b = params;
    }

    @Override // X.C2141108Kg, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com17.v.CommentFilterCardView", "com_bytedance_android_shopping_anchorv3_commentv2_view_CommentFilterCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentFilterCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new C2147208Mp(null);
        this.e = 5;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (!this.b.LIZ) {
            return;
        }
        boolean z = true;
        if (getMeasuredHeight() > this.d || (getMeasuredHeight() > 0 && !this.c)) {
            this.c = true;
            this.d = getMeasuredHeight();
            if (Math.abs(getMeasuredHeight() - this.b.LIZIZ) <= this.e || getMeasuredHeight() <= this.b.LIZIZ) {
                z = false;
            }
            Function2<? super Boolean, ? super Integer, Unit> function2 = this.b.LIZJ;
            if (function2 != null) {
                function2.invoke(Boolean.valueOf(z), Integer.valueOf(getMeasuredHeight()));
            }
        }
        Function0<Boolean> function0 = this.b.LIZLLL;
        if (function0 != null && function0.invoke().booleanValue() && getMeasuredHeight() > this.b.LIZIZ + this.e) {
            setMeasuredDimension(getMeasuredWidth(), this.b.LIZIZ);
        }
    }
}
