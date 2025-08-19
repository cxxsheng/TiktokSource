package com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes12.dex */
public class PoiStickerHollowTextView extends View {
    public String a;
    public float b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public Paint g;
    public float h;
    public int i;
    public int j;
    public RectF k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public final float f12439m;
    public int n;
    public int o;

    public String getText() {
        return this.a;
    }

    public int getTextViewWidth() {
        return ((int) this.c.measureText(this.a)) + ((int) this.f.measureText(this.l)) + this.o + getPaddingLeft() + getPaddingRight();
    }

    public void setMaxWidth(int i) {
        this.n = i;
    }

    public void setText(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.a = str;
        requestLayout();
        invalidate();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.int3.v.poi184", "com_ss_android_ugc_aweme_shortvideo_edit_infosticker_interact_view_PoiStickerHollowTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setTextSize(float f) {
        this.b = f;
        this.c.setTextSize(f);
        this.d.setTextSize(this.b);
        this.f.setTextSize(this.b * this.f12439m);
        this.g.setTextSize(this.b * this.f12439m);
        requestLayout();
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.k.set(0.0f, 0.0f, this.i, this.j);
        String strLIZ = LIZ(this.n, this.a);
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), null);
        this.c.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        RectF rectF = this.k;
        float f = this.h;
        canvas.drawRoundRect(rectF, f, f, this.e);
        this.c.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        Paint.FontMetrics fontMetrics = this.c.getFontMetrics();
        float measuredHeight = getMeasuredHeight() - fontMetrics.bottom;
        float f2 = fontMetrics.top;
        int i = (int) (((measuredHeight + f2) / 2.0f) - f2);
        Paint.FontMetrics fontMetrics2 = this.f.getFontMetrics();
        float measuredHeight2 = getMeasuredHeight() - fontMetrics2.bottom;
        float f3 = fontMetrics2.top;
        float f4 = (int) (((measuredHeight2 + f3) / 2.0f) - f3);
        canvas.drawText(this.l, getPaddingLeft(), f4, this.f);
        canvas.drawText(this.l, getPaddingLeft(), f4, this.g);
        float fMeasureText = this.f.measureText(this.l);
        float f5 = i;
        canvas.drawText(strLIZ, getPaddingLeft() + fMeasureText + this.o, f5, this.c);
        canvas.drawText(strLIZ, getPaddingLeft() + fMeasureText + this.o, f5, this.d);
        canvas.restoreToCount(iSaveLayer);
    }

    public final String LIZ(int i, String str) {
        int iMeasureText = (int) this.c.measureText("...");
        int iMeasureText2 = (int) ((((i - this.f.measureText(this.l)) - getPaddingLeft()) - getPaddingRight()) - this.o);
        if (((int) this.c.measureText(str)) <= iMeasureText2) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < str.length(); i2++) {
            sb.append(str.charAt(i2));
            if (iMeasureText2 - this.c.measureText(sb.toString()) < iMeasureText) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str.substring(0, i2));
                sb2.append("...");
                return StringBuilderCache.release(sb2);
            }
        }
        return str;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        String strLIZ = LIZ(this.n, this.a);
        Rect rect = new Rect();
        this.c.getTextBounds(strLIZ, 0, strLIZ.length(), rect);
        this.i = rect.width() + ((int) this.f.measureText(this.l)) + this.o + getPaddingLeft() + getPaddingRight();
        int iHeight = rect.height() + getPaddingTop() + getPaddingBottom();
        this.j = iHeight;
        setMeasuredDimension(this.i, iHeight);
    }

    public PoiStickerHollowTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.b = 15.0f;
        this.f12439m = 0.7f;
        this.b = (int) UIUtils.dip2Px(context, 28.0f);
        this.h = UIUtils.dip2Px(context, 5.0f);
        this.o = (int) UIUtils.dip2Px(context, 10.0f);
        UIUtils.dip2Px(context, 6.0f);
        Paint paint = new Paint();
        this.c = paint;
        paint.setTextSize(this.b);
        this.c.setAntiAlias(true);
        this.c.setFakeBoldText(true);
        this.c.setColor(ViewCompat.MEASURED_STATE_MASK);
        Paint paint2 = new Paint(this.c);
        this.d = paint2;
        paint2.setColor(1073741824);
        Paint paint3 = new Paint(this.c);
        this.e = paint3;
        paint3.setColor(-1);
        Paint paint4 = new Paint(this.c);
        this.f = paint4;
        paint4.setTextSize(this.b * 0.7f);
        Paint paint5 = new Paint(this.d);
        this.g = paint5;
        paint5.setTextSize(this.b * 0.7f);
        try {
            Typeface typefaceCreateFromAsset = Typeface.createFromAsset(context.getAssets(), "poi_sticker_iconfont_tools.ttf");
            this.f.setTypeface(typefaceCreateFromAsset);
            this.g.setTypeface(typefaceCreateFromAsset);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.int3.v.poi184", "in", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.k = new RectF();
        this.l = context.getResources().getString(R.string.__res_0x7f116aca);
    }
}
