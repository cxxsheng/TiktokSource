package com.bytedance.android.ui.base.widget.round;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class RoundConstraintLayout extends ConstraintLayout {
    public final boolean a;
    public Path b;

    private final Path getPath() {
        Path path = this.b;
        if (path == null) {
            this.b = new Path();
        } else {
            Intrinsics.checkNotNull(path);
            path.reset();
        }
        Path path2 = this.b;
        Intrinsics.checkNotNull(path2);
        path2.reset();
        Drawable background = getBackground();
        Intrinsics.checkNotNull(background, "null cannot be cast to non-null type com.bytedance.android.ui.base.widget.round.BackgroundDrawable");
        BackgroundDrawable backgroundDrawable = (BackgroundDrawable) background;
        Path path3 = this.b;
        Intrinsics.checkNotNull(path3);
        RectF rectF = new RectF(getBackground().getBounds());
        float f = backgroundDrawable.r;
        float f2 = backgroundDrawable.s;
        float f3 = backgroundDrawable.u;
        float f4 = backgroundDrawable.f7310t;
        path3.addRoundRect(rectF, new float[]{f, f, f2, f2, f3, f3, f4, f4}, Path.Direction.CW);
        Path path4 = this.b;
        Intrinsics.checkNotNull(path4);
        return path4;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundConstraintLayout(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) throws NumberFormatException {
        int iSave;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.a) {
            iSave = canvas.save();
            canvas.clipPath(getPath());
        } else {
            iSave = 0;
        }
        super.dispatchDraw(canvas);
        if (this.a) {
            canvas.restoreToCount(iSave);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.ui.ba.w.round.RoundConstraintLayout", "com_bytedance_android_ui_base_widget_round_RoundConstraintLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundConstraintLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = true;
        setBackground(new BackgroundDrawable(context, attributeSet, true));
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040166, R.attr.__res_0x7f040167, R.attr.__res_0x7f040168, R.attr.__res_0x7f040169, R.attr.__res_0x7f04016a, R.attr.__res_0x7f04016b, R.attr.__res_0x7f04016c, R.attr.__res_0x7f04016f, R.attr.__res_0x7f040175, R.attr.__res_0x7f040177, R.attr.__res_0x7f040179, R.attr.__res_0x7f040b8b});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.a = typedArrayObtainStyledAttributes.getBoolean(11, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
