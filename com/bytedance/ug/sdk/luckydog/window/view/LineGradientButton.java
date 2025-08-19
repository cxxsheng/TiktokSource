package com.bytedance.ug.sdk.luckydog.window.view;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes12.dex */
public class LineGradientButton extends View {
    public final int a;
    public final int b;
    public final int c;
    public String d;
    public int[] e;
    public float[] f;
    public int[] g;
    public float[] h;
    public int i;
    public LinearGradient j;
    public LinearGradient k;
    public RectF l;

    /* renamed from: m, reason: collision with root package name */
    public RectF f8142m;
    public Paint n;

    public void setText(String str) {
        this.d = str;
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
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.wi.v.LineGradientButton", "com_bytedance_ug_sdk_luckydog_window_view_LineGradientButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.j = new LinearGradient(0.0f, 0.0f, 0.0f, getHeight(), this.e, this.f, Shader.TileMode.CLAMP);
        float f = this.i;
        this.l = new RectF(f, f, getWidth() - this.i, getHeight() - this.i);
        if (this.i > 0 && this.g.length > 0 && this.h.length > 0) {
            this.k = new LinearGradient(0.0f, 0.0f, 0.0f, getHeight(), this.g, this.h, Shader.TileMode.CLAMP);
            this.f8142m = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        }
        Paint paint = new Paint();
        this.n = paint;
        if (this.i > 0 && this.g.length > 0 && this.h.length > 0) {
            paint.setShader(this.k);
            canvas.drawRoundRect(this.f8142m, getHeight(), getHeight(), this.n);
        }
        this.n.setShader(this.j);
        canvas.drawRoundRect(this.l, getHeight(), getHeight(), this.n);
        if (!TextUtils.isEmpty(this.d)) {
            this.n.setShader(null);
            this.n.setAntiAlias(true);
            this.n.setStyle(Paint.Style.FILL);
            this.n.setTextAlign(Paint.Align.CENTER);
            this.n.setColor(this.c);
            this.n.setTextSize(this.b);
            Paint.FontMetrics fontMetrics = this.n.getFontMetrics();
            canvas.drawText(this.d, getWidth() / 2, (int) (((getHeight() / 2) - (fontMetrics.top / 2.0f)) - (fontMetrics.bottom / 2.0f)), this.n);
        }
    }

    public LineGradientButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.e = new int[0];
        this.f = new float[0];
        this.g = new int[0];
        this.h = new float[0];
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040815, R.attr.__res_0x7f040816, R.attr.__res_0x7f040817, R.attr.__res_0x7f040818});
            this.a = typedArrayObtainStyledAttributes.getInt(0, 0);
            this.b = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, (int) UIUtils.dip2Px(getContext(), 16.0f));
            this.c = typedArrayObtainStyledAttributes.getColor(2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061288));
            this.d = typedArrayObtainStyledAttributes.getString(1);
            typedArrayObtainStyledAttributes.recycle();
        }
        setLayerType(1, null);
        if (this.a == 0) {
            this.e = new int[]{-31637, -30353, -36264, -311246, -185499};
            this.f = new float[]{0.0f, 0.1425f, 0.2583f, 0.7656f, 1.0f};
            this.g = new int[]{-5500, -5500};
            this.h = new float[]{0.0f, 1.0f};
            this.i = (int) UIUtils.dip2Px(getContext(), 1.0f);
        }
    }
}
