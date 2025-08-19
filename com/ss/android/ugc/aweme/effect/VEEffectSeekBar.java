package com.ss.android.ugc.aweme.effect;

import X.C0XNL;
import X.C2182671ANq;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import java.util.ArrayList;

/* loaded from: classes42.dex */
public class VEEffectSeekBar extends View {
    public float a;
    public int b;
    public int c;
    public Paint d;
    public Paint e;
    public ArrayList<EffectPointModel> f;
    public boolean g;
    public RectF h;
    public RectF i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9687m;

    public void setDuration(int i) {
        this.j = i;
        this.a = this.b / i;
    }

    public void setNormalColor(int i) {
        this.k = i;
        if (!this.f9687m) {
            invalidate();
        }
    }

    public void setOverlayColor(int i) {
        if (this.l != i) {
            this.l = i;
            invalidate();
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ef.VEEffectSeekBar", "com_ss_android_ugc_aweme_effect_VEEffectSeekBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f9687m) {
            this.d.setColor(this.l);
            if (this.l != 0) {
                this.d.setAlpha(230);
            }
            canvas.drawRect(this.h, this.d);
            return;
        }
        this.d.setColor(this.k);
        RectF rectF = this.h;
        int i = this.c;
        canvas.drawRoundRect(rectF, i / 2, i / 2, this.d);
        for (int i2 = 0; i2 < this.f.size(); i2++) {
            EffectPointModel effectPointModel = this.f.get(i2);
            if (effectPointModel.getSelectedColor() != 0) {
                this.e.setColor(effectPointModel.getSelectedColor());
                this.e.setAlpha(230);
                int uiStartPoint = effectPointModel.getUiStartPoint();
                int uiEndPoint = effectPointModel.getUiEndPoint();
                boolean zIsFromEnd = effectPointModel.isFromEnd() ^ this.g;
                this.i.set((zIsFromEnd ? this.j - uiEndPoint : uiStartPoint) * this.a, 0.0f, (zIsFromEnd ? this.j - uiStartPoint : uiEndPoint) * this.a, this.c);
                if (uiStartPoint == 0 && uiEndPoint == this.j) {
                    RectF rectF2 = this.i;
                    int i3 = this.c;
                    canvas.drawRoundRect(rectF2, i3 / 2, i3 / 2, this.e);
                } else {
                    canvas.drawRect(this.i, this.e);
                }
            }
        }
    }

    public VEEffectSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.b = C2182671ANq.LIZ;
        this.c = (int) UIUtils.dip2Px(getContext(), 5.0f);
        Paint paint = new Paint();
        this.d = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.e = paint2;
        paint2.setAntiAlias(true);
        this.f = new ArrayList<>();
        this.i = new RectF();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.c = View.MeasureSpec.getSize(i2);
        if (this.h == null) {
            this.h = new RectF();
        }
        this.h.set(0.0f, 0.0f, this.b, this.c);
    }
}
