package com.ss.android.ugc.aweme.playlet.feed.leftabove.entrancebutton;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PlayletEntranceProgressView extends DuxTextView {
    public final RectF i;
    public final Path j;
    public final RectF k;
    public final Path l;

    /* renamed from: m, reason: collision with root package name */
    public final Path f11633m;
    public float n;
    public int o;
    public int p;
    public final Paint q;

    /* JADX WARN: Removed duplicated region for block: B:6:0x000b A[PHI: r1
      0x000b: PHI (r1v1 float) = (r1v0 float), (r1v2 float) binds: [B:3:0x0003, B:5:0x0009] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setCurrentProgress(float r3) {
        /*
            r2 = this;
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto Lb
            r1 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto Lc
        Lb:
            r3 = r1
        Lc:
            r2.n = r3
            r2.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.feed.leftabove.entrancebutton.PlayletEntranceProgressView.setCurrentProgress(float):void");
    }

    @Override // com.bytedance.dux.text.DuxTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.f.leftabove.entrancebutton.PlayletEntranceProgressView", "com_ss_android_ugc_aweme_playlet_feed_leftabove_entrancebutton_PlayletEntranceProgressView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.n <= 0.0f) {
            return;
        }
        int i = this.p;
        float f = 2;
        float f2 = i / f;
        this.i.set(0.0f, 0.0f, this.o, i);
        this.j.reset();
        this.j.addRoundRect(this.i, f2, f2, Path.Direction.CCW);
        canvas.clipPath(this.j);
        this.f11633m.reset();
        this.f11633m.moveTo(this.o / f, 0.0f);
        float f3 = this.n;
        if (f3 <= 0.25f) {
            this.f11633m.lineTo(this.o / f, this.p / f);
            Path path = this.f11633m;
            int i2 = this.o;
            path.lineTo((i2 / f) + (((this.n / 0.25f) * i2) / f), this.p / f);
            Path path2 = this.f11633m;
            int i3 = this.o;
            path2.lineTo((i3 / f) + (((this.n / 0.25f) * i3) / f), 0.0f);
            this.f11633m.lineTo(this.o / f, 0.0f);
        } else if (f3 <= 0.5f) {
            this.f11633m.lineTo(this.o / f, this.p / f);
            Path path3 = this.f11633m;
            int i4 = this.o;
            float f4 = 1;
            path3.lineTo((i4 / f) + (((f4 - ((this.n - 0.25f) / 0.25f)) * i4) / f), this.p / f);
            Path path4 = this.f11633m;
            int i5 = this.o;
            path4.lineTo((i5 / f) + (((f4 - ((this.n - 0.25f) / 0.25f)) * i5) / f), this.p);
            this.f11633m.lineTo(this.o, this.p);
            this.f11633m.lineTo(this.o, 0.0f);
            this.f11633m.lineTo(this.o / f, 0.0f);
        } else if (f3 <= 0.75f) {
            this.f11633m.lineTo(this.o / f, this.p / f);
            Path path5 = this.f11633m;
            int i6 = this.o;
            path5.lineTo((i6 / f) - ((((this.n - 0.5f) / 0.25f) * i6) / f), this.p / f);
            Path path6 = this.f11633m;
            int i7 = this.o;
            path6.lineTo((i7 / f) - ((((this.n - 0.5f) / 0.25f) * i7) / f), this.p);
            this.f11633m.lineTo(this.o, this.p);
            this.f11633m.lineTo(this.o, 0.0f);
            this.f11633m.lineTo(this.o / f, 0.0f);
        } else if (f3 <= 1.0f) {
            this.f11633m.lineTo(this.o / f, this.p / f);
            this.f11633m.lineTo((((this.n - 0.75f) / 0.25f) * this.o) / f, this.p / f);
            this.f11633m.lineTo((((this.n - 0.75f) / 0.25f) * this.o) / f, 0.0f);
            this.f11633m.lineTo(0.0f, 0.0f);
            this.f11633m.lineTo(0.0f, this.p);
            this.f11633m.lineTo(this.o, this.p);
            this.f11633m.lineTo(this.o, 0.0f);
            this.f11633m.lineTo(this.o / f, 0.0f);
        }
        this.f11633m.close();
        canvas.clipPath(this.f11633m);
        this.k.set(0.0f, 0.0f, this.o, this.p);
        this.l.reset();
        this.l.addRoundRect(this.k, f2, f2, Path.Direction.CCW);
        canvas.drawPath(this.l, this.q);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlayletEntranceProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.o = getMeasuredWidth();
        this.p = getMeasuredHeight();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletEntranceProgressView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = new RectF();
        this.j = new Path();
        this.k = new RectF();
        this.l = new Path();
        this.f11633m = new Path();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(UIUtils.dip2Px(context, 1.5f));
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
        this.q = paint;
    }
}
