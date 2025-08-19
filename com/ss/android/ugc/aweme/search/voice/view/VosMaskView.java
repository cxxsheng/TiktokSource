package com.ss.android.ugc.aweme.search.voice.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class VosMaskView extends View {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;

    private final Paint getBgPaint() {
        return (Paint) this.f.getValue();
    }

    public final int[] getDarkColors() {
        return (int[]) this.b.getValue();
    }

    public final float[] getDarkPositions() {
        return (float[]) this.d.getValue();
    }

    public final LinearGradient getGradient() {
        return (LinearGradient) this.e.getValue();
    }

    public final int[] getLightColors() {
        return (int[]) this.a.getValue();
    }

    public final float[] getLightPositions() {
        return (float[]) this.c.getValue();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), getBgPaint());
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.voi.v.VosMaskView", "com_ss_android_ugc_aweme_search_voice_view_VosMaskView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VosMaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(232));
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(230));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(233));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(231));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS560S0200000_35(context, this, 57));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 293));
    }
}
