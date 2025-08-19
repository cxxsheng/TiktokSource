package com.bytedance.ies.ugc.aweme.slides.minidetail.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.views.MentionTextView;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class MentionTextViewForFlow extends MentionTextView {
    public float r;
    public final Lazy s;

    private final int getTouchSlop() {
        return ((Number) this.s.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.views.MentionTextView, X.C1210990hVe, com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = false;
        if (motionEvent != null) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 3) {
                        zOnTouchEvent = super.onTouchEvent(motionEvent);
                    } else {
                        this.r = -1.0f;
                        zOnTouchEvent = super.onTouchEvent(motionEvent);
                    }
                } else {
                    if (this.r <= 0.0f || motionEvent.getX() - this.r <= getTouchSlop()) {
                        zOnTouchEvent = super.onTouchEvent(motionEvent);
                    }
                    this.r = -1.0f;
                }
            } else {
                this.r = motionEvent.getX();
                super.onTouchEvent(motionEvent);
                zOnTouchEvent = true;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.sli.min42.w.MentionTextViewForFlow", "com_bytedance_ies_ugc_aweme_slides_minidetail_widget_MentionTextViewForFlow_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MentionTextViewForFlow(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MentionTextViewForFlow(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.r = -1.0f;
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(context, 88));
    }
}
