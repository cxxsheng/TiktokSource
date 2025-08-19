package com.ss.android.ugc.aweme.feed.ui.visibility;

import X.C0XNL;
import X.C1681980tlJ;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public final class VisibilityControlledImageView extends ImageView {
    public final Lazy a;

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    private final C1681980tlJ getVisibilityManager() {
        return (C1681980tlJ) this.a.getValue();
    }

    public final void LIZIZ(int i) {
        super.setVisibility(i);
    }

    /* renamed from: com.ss.android.ugc.aweme.feed.ui.visibility.VisibilityControlledImageView$setVisibility$1, reason: invalid class name */
    public final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, VisibilityControlledImageView.class, "superSetVisibility", "superSetVisibility(I)V", 0);
        }

        public final void invoke(int i) {
            ((VisibilityControlledImageView) this.receiver).LIZIZ(i);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i) {
        LIZ(i, Integer.MIN_VALUE);
    }

    public VisibilityControlledImageView(Context context) {
        super(context);
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 345));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.visibility.VisibilityControlledImageView", "com_ss_android_ugc_aweme_feed_ui_visibility_VisibilityControlledImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(int i, int i2) {
        getVisibilityManager().LIZ(i, i2, new AnonymousClass1(this));
    }

    public VisibilityControlledImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 345));
    }
}
