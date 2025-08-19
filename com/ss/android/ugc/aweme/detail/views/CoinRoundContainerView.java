package com.ss.android.ugc.aweme.detail.views;

import X.C0XNL;
import X.C1102804Cx;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.cardview.widget.CardView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CoinRoundContainerView extends CardView {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public Path e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CoinRoundContainerView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CoinRoundContainerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final Path getPath() {
        return this.e;
    }

    private final RectF getRectF() {
        Rect rect = new Rect();
        getDrawingRect(rect);
        return new RectF(rect);
    }

    public final void setPath(Path path) {
        this.e = path;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Path path = this.e;
        if (path != null) {
            canvas.clipPath(path, Region.Op.INTERSECT);
        }
        super.onDraw(canvas);
    }

    @Override // androidx.cardview.widget.CardView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.vie3.CoinRoundContainerView", "com_ss_android_ugc_aweme_detail_views_CoinRoundContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [T, java.lang.Float] */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, java.lang.Float] */
    public CoinRoundContainerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setRadius(0.0f);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Float.valueOf(12.0f);
        }
        this.a = C1102804Cx.LIZ(context, ((Number) callScope.getCallResult().value).floatValue());
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope2.getHasMatched()) {
            callScope2.getCallResult().value = Float.valueOf(2.0f);
        }
        this.d = C1102804Cx.LIZ(context, ((Number) callScope2.getCallResult().value).floatValue());
        this.b = C1102804Cx.LIZ(context, 20.0f);
        this.c = C1102804Cx.LIZ(context, 20.0f);
        setBackground(new ColorDrawable());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CoinRoundContainerView(Context context, AttributeSet attributeSet, int i, int i2) {
        int i3;
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        if ((i & 4) != 0) {
            i3 = R.attr.__res_0x7f040860;
        } else {
            i3 = 0;
        }
        this(context, attributeSet, i3);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.a != 0.0f) {
            Path path = new Path();
            this.e = path;
            float f = this.a;
            float f2 = this.b;
            float f3 = this.c;
            float f4 = this.d;
            path.addRoundRect(getRectF(), new float[]{f, f, f2, f2, f3, f3, f4, f4}, Path.Direction.CW);
        }
    }
}
