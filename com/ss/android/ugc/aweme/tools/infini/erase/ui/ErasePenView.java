package com.ss.android.ugc.aweme.tools.infini.erase.ui;

import X.C048I;
import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ErasePenView extends View {
    public final ArrayList<Path> a;
    public final Lazy b;
    public Path c;
    public final Lazy d;

    public final void setOnPenDrawListener(C048I listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    private final Paint getPaint() {
        return (Paint) this.b.getValue();
    }

    private final float getTargetMargin() {
        return ((Number) this.d.getValue()).floatValue();
    }

    public final void setLineWidth(float f) {
        getPaint().setStrokeWidth(f);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.save();
        Iterator<Path> it = this.a.iterator();
        while (it.hasNext()) {
            canvas.drawPath(it.next(), getPaint());
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (motionEvent == null) {
            z = false;
        } else {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action == 2) {
                        Path path = this.c;
                        if (path != null) {
                            path.lineTo(motionEvent.getX(), motionEvent.getY());
                        }
                        invalidate();
                    }
                } else {
                    Path path2 = this.c;
                    if (path2 != null) {
                        path2.lineTo(motionEvent.getX(), motionEvent.getY());
                    }
                    invalidate();
                }
            } else {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                Path path3 = new Path();
                this.c = path3;
                path3.moveTo(x, y);
                Path path4 = this.c;
                if (path4 != null) {
                    this.a.add(path4);
                }
            }
            z = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.era.ui.ErasePenView", "com_ss_android_ugc_aweme_tools_infini_erase_ui_ErasePenView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ErasePenView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList<>();
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(887));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(context, 435));
    }
}
