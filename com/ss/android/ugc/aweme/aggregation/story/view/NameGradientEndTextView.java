package com.ss.android.ugc.aweme.aggregation.story.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class NameGradientEndTextView extends DmtTextView {
    public CharSequence a;
    public boolean b;
    public boolean c;
    public final PorterDuffXfermode d;
    public Function2<? super Canvas, ? super Paint, Unit> e;

    public final boolean getEnable() {
        return this.c;
    }

    public final void setEnable(boolean z) {
        this.c = z;
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Function2<? super Canvas, ? super Paint, Unit> function2 = this.e;
        if (function2 != null) {
            TextPaint paint = getPaint();
            Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
            function2.invoke(canvas, paint);
        }
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ag.sto2.v.NameGradientEndTextView", "com_ss_android_ugc_aweme_aggregation_story_view_NameGradientEndTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NameGradientEndTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        this.a = charSequence;
        this.b = false;
        super.setText(charSequence, bufferType);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x01a1  */
    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r12, int r13) {
        /*
            Method dump skipped, instructions count: 421
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aggregation.story.view.NameGradientEndTextView.onMeasure(int, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NameGradientEndTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
        setLayerType(1, null);
    }

    public final void LJIL(final float f, final float f2, final boolean z) {
        final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse);
        final LinearGradient linearGradient = new LinearGradient(Math.max(0.0f, ((f2 - f) / 2.0f) + f), 0.0f, f2, 0.0f, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, 0, Shader.TileMode.CLAMP);
        this.e = new Function2<Canvas, Paint, Unit>() { // from class: com.ss.android.ugc.aweme.aggregation.story.view.NameGradientEndTextView$createGradientOnView$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas, Paint paint) {
                Canvas canvas2 = canvas;
                Paint paint2 = paint;
                Intrinsics.checkNotNullParameter(canvas2, "canvas");
                Intrinsics.checkNotNullParameter(paint2, "paint");
                paint2.setXfermode(this.this$0.d);
                paint2.setShader(linearGradient);
                canvas2.drawRoundRect(f, 0.0f, f2, this.this$0.getHeight(), 0.0f, 0.0f, paint2);
                if (z) {
                    paint2.setColor(0);
                    paint2.setShader(null);
                    canvas2.drawRoundRect(f2, 0.0f, this.this$0.getWidth(), this.this$0.getHeight(), 0.0f, 0.0f, paint2);
                }
                paint2.setXfermode(null);
                paint2.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                return Unit.INSTANCE;
            }
        };
    }
}
