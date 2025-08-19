package com.bytedance.ies.ugc.aweme.photos.ui.indicator.dotline;

import X.C0XNL;
import X.InterfaceC1395540mJJ;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosProgressService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class DotLineIndicatorView extends View {
    public final InterfaceC1395540mJJ a;

    public final int getCount() {
        return this.a.getCount();
    }

    public final void setCount(int i) {
        this.a.setCount(i);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.a.LIZ(canvas);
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.ph.ui.ind1.dot.DotLineIndicatorView", "com_bytedance_ies_ugc_aweme_photos_ui_indicator_dotline_DotLineIndicatorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* renamed from: com.bytedance.ies.ugc.aweme.photos.ui.indicator.dotline.DotLineIndicatorView$onMeasure$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2<Integer, Integer, Unit> {
        public AnonymousClass1(Object obj) {
            super(2, obj, DotLineIndicatorView.class, "setMeasuredDimension", "setMeasuredDimension(II)V", 0);
        }

        public final void invoke(int i, int i2) {
            ((DotLineIndicatorView) this.receiver).setMeasuredDimension(i, i2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
            invoke(num.intValue(), num2.intValue());
            return Unit.INSTANCE;
        }
    }

    public final void scroll(int i, float f) {
        this.a.LIZJ(i, f);
    }

    public final void select(int i, boolean z) {
        this.a.LIZLLL(i, z);
    }

    public DotLineIndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = PhotosProgressService.INSTANCE.LIZ(this, attributeSet);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.LIZIZ(i, i2, new AnonymousClass1(this));
    }
}
