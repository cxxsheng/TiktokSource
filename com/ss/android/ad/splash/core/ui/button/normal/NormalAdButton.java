package com.ss.android.ad.splash.core.ui.button.normal;

import X.C0X7D;
import X.C0XNL;
import X.C21342318Xi;
import X.C21348218Zp;
import X.C21351818aP;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class NormalAdButton extends LinearLayout {
    public final Paint a;
    public final Paint b;
    public final TextView c;
    public C21348218Zp d;
    public final Lazy e;
    public C21348218Zp f;
    public final Lazy g;
    public float h;
    public final int i;
    public final int j;

    public final float getCornerRadius() {
        return this.h;
    }

    public int getHorizontalSpace() {
        return this.i;
    }

    public final C21348218Zp getMIconTvAdImageLoader() {
        return this.d;
    }

    public final C21348218Zp getStatusImageLoader() {
        return this.f;
    }

    public final TextView getTitleTv() {
        return this.c;
    }

    public int getVerticalSpace() {
        return this.j;
    }

    public void LJFF() {
        addView(getStatusIcon());
    }

    public final int getBgAlpha() {
        return this.b.getAlpha();
    }

    public final int getBgColor() {
        return this.b.getColor();
    }

    public final int getStrokeColor() {
        return this.a.getColor();
    }

    public final float getStrokeWidth() {
        return this.a.getStrokeWidth();
    }

    public final ImageView getIconIv() {
        return (ImageView) this.e.getValue();
    }

    public final ImageView getStatusIcon() {
        return (ImageView) this.g.getValue();
    }

    public final void setMIconTvAdImageLoader(C21348218Zp c21348218Zp) {
        this.d = c21348218Zp;
    }

    public final void setStatusImageLoader(C21348218Zp c21348218Zp) {
        this.f = c21348218Zp;
    }

    public final void setCornerRadius(float f) {
        this.h = f;
        invalidate();
    }

    @Override // android.widget.LinearLayout
    @Deprecated(level = DeprecationLevel.ERROR, message = "hidden", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public void setOrientation(int i) {
        super.setOrientation(0);
    }

    public final void setBgAlpha(int i) {
        this.b.setAlpha(i);
        invalidate();
    }

    public final void setBgColor(int i) {
        this.b.setColor(i);
        invalidate();
    }

    public final void setStrokeColor(int i) {
        this.a.setColor(i);
        invalidate();
    }

    public final void setStrokeWidth(float f) {
        this.a.setStrokeWidth(f);
        invalidate();
    }

    public void LIZIZ(C21351818aP clickArea) {
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        LJFF();
        LJI(clickArea);
        getIconIv();
        LJ(clickArea);
        LIZLLL(clickArea);
        requestLayout();
    }

    public void LJ(C21351818aP clickArea) {
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        ImageView iconIv = getIconIv();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(iconIv, new LinearLayout.LayoutParams(C0X7D.LIZLLL(14, iconIv), C0X7D.LIZLLL(14, iconIv)));
        Intrinsics.checkNotNullParameter(iconIv, "<this>");
        iconIv.setImageResource(R.drawable.__res_0x7f085c77);
        addView(iconIv);
    }

    public void LJI(C21351818aP clickArea) {
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        TextView textView = this.c;
        textView.setText(clickArea.LIZ());
        textView.setMaxLines(1);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setTextColor(-1);
        textView.setTextSize(1, clickArea.LJIIL);
        textView.setShadowLayer(3.0f, 0.0f, 0.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4D000000"));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new LinearLayout.LayoutParams(-2, -2));
        addView(textView);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float strokeWidth = this.a.getStrokeWidth();
        LIZJ(canvas, this.b, strokeWidth);
        if (strokeWidth > 0.0f) {
            LIZJ(canvas, this.a, strokeWidth / 2);
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.ui.but.nor.NormalAdButton", "com_ss_android_ad_splash_core_ui_button_normal_NormalAdButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public NormalAdButton(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        new LinkedHashMap();
        super(context);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(0);
        this.a = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(-1728053248);
        this.b = paint2;
        TextView textView = new TextView(context);
        textView.setId(R.id.ysr);
        SceneContextHookUtil.setViewInvokePoint(textView, "com.ss.android.ad.splash.core.ui.button.normal.NormalAdButton.<init>()");
        textView.setEllipsize(TextUtils.TruncateAt.END);
        this.c = textView;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS545S0200000_20(context, this, 26));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS529S0200000_4(context, this, 16));
        this.i = C0X7D.LIZLLL(36, this);
        this.j = C0X7D.LIZLLL(20, this);
    }

    public void LIZLLL(C21351818aP clickArea) {
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        setGravity(17);
        setPadding(getHorizontalSpace(), getVerticalSpace(), getHorizontalSpace(), getVerticalSpace());
        setWillNotDraw(false);
        setBackgroundDrawable(null);
        setStrokeWidth(C0X7D.LIZIZ((float) clickArea.LJ, this));
        setStrokeColor(C21342318Xi.LJIIL(0, clickArea.LIZLLL));
        setBgColor(C21342318Xi.LJIIL(-1728053248, clickArea.LJFF));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setCornerRadius(Math.min(getMeasuredWidth(), getMeasuredHeight()) / 2.0f);
    }

    public final void LIZJ(Canvas canvas, Paint paint, float f) {
        RectF rectF = new RectF(f, f, getWidth() - f, getHeight() - f);
        float fMin = Math.min(this.h, rectF.height() / 2);
        canvas.drawRoundRect(rectF, fMin, fMin, paint);
    }
}
