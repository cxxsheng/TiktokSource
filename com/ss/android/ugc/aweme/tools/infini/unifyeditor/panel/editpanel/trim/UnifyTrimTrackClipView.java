package com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim;

import X.C0SW1;
import X.C2283521EJn;
import X.C818160VwR;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class UnifyTrimTrackClipView extends View {
    public final float a;
    public final int b;
    public final float c;
    public final Drawable d;
    public final Drawable e;
    public final Rect f;
    public final Rect g;
    public final C2283521EJn h;
    public boolean i;
    public boolean j;
    public final Paint k;

    public final C2283521EJn getTrackClipHandler() {
        return this.h;
    }

    public final int getContentLength() {
        return this.g.left - this.f.right;
    }

    public final void setTouchable(boolean z) {
        this.i = z;
    }

    public final void setHandleAlpha(float f) {
        int i = (int) (255 * f);
        this.d.setAlpha(i);
        this.e.setAlpha(i);
    }

    public final void setTrimable(boolean z) {
        this.j = z;
        C2283521EJn c2283521EJn = this.h;
        c2283521EJn.LIZJ.LJ = z;
        c2283521EJn.LIZLLL.LJ = z;
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (Looper.getMainLooper() != Looper.myLooper() && (this instanceof ViewGroup)) {
            synchronized (C818160VwR.g) {
                super.setLayoutParams(layoutParams);
            }
            return;
        }
        super.setLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float f = this.a;
        float f2 = 2;
        float width = getWidth() - (this.a / f2);
        float height = getHeight() - (this.a / f2);
        float f3 = this.c;
        canvas.drawRoundRect(f / f2, f / f2, width, height, f3, f3, this.k);
        if (this.j) {
            this.d.setBounds(this.f);
            this.d.draw(canvas);
            this.e.setBounds(this.g);
            this.e.draw(canvas);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00c4  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            boolean r0 = r6.i
            if (r0 == 0) goto Lc4
            X.1EJn r3 = r6.h
            r3.getClass()
            if (r7 == 0) goto Lc4
            int r0 = r7.getAction()
            if (r0 != 0) goto L40
            r0 = 0
            r3.LJ = r0
            android.graphics.Rect r2 = r3.LIZ
            float r0 = r7.getX()
            int r1 = (int) r0
            float r0 = r7.getY()
            int r0 = (int) r0
            boolean r0 = r2.contains(r1, r0)
            if (r0 == 0) goto L2a
            X.1EJm r0 = r3.LIZJ
            r3.LJ = r0
        L2a:
            android.graphics.Rect r2 = r3.LIZIZ
            float r0 = r7.getX()
            int r1 = (int) r0
            float r0 = r7.getY()
            int r0 = (int) r0
            boolean r0 = r2.contains(r1, r0)
            if (r0 == 0) goto L40
            X.1EJm r0 = r3.LIZLLL
            r3.LJ = r0
        L40:
            X.1EJm r4 = r3.LJ
            if (r4 == 0) goto Lc4
            boolean r0 = r4.LJ
            if (r0 == 0) goto Lc4
            int r0 = r7.getAction()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            r3 = 1
            if (r2 == 0) goto L78
            int r0 = r2.intValue()
            if (r0 != 0) goto L83
            float r0 = r7.getRawX()
            r4.LJFF = r0
            float r0 = r7.getX()
            r4.LIZ = r0
            float r0 = r7.getRawX()
            r4.LJI = r0
            kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r1 = r4.LIZLLL
            if (r1 == 0) goto L78
            float r0 = r4.LIZ
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r1.invoke(r0)
        L78:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            if (r0 == 0) goto Le5
            boolean r5 = r0.booleanValue()
            goto Lc6
        L83:
            int r1 = r2.intValue()
            r0 = 2
            if (r1 != r0) goto Lab
            kotlin.jvm.functions.Function2<? super java.lang.Float, ? super java.lang.Float, kotlin.Unit> r2 = r4.LIZIZ
            if (r2 == 0) goto La4
            float r1 = r7.getRawX()
            float r0 = r4.LJI
            float r1 = r1 - r0
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            float r0 = r7.getRawX()
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r2.invoke(r1, r0)
        La4:
            float r0 = r7.getRawX()
            r4.LJI = r0
            goto L78
        Lab:
            int r0 = r2.intValue()
            if (r0 != r3) goto L78
            float r2 = r7.getRawX()
            kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r1 = r4.LIZJ
            if (r1 == 0) goto L78
            float r0 = r4.LJFF
            float r2 = r2 - r0
            java.lang.Float r0 = java.lang.Float.valueOf(r2)
            r1.invoke(r0)
            goto L78
        Lc4:
            r3 = 0
            goto L78
        Lc6:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Ld8
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Ld8
            if (r0 == 0) goto Le4
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Ld8
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Ld8
            if (r0 == 0) goto Le4
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> Ld8
            return r5
        Ld8:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.t.inf.uni4.pa.edi9.tri3.UnifyTrimTrackClipView"
            java.lang.String r0 = "com_ss_android_ugc_aweme_tools_infini_unifyeditor_panel_editpanel_trim_UnifyTrimTrackClipView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Le4:
            return r5
        Le5:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.UnifyTrimTrackClipView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public UnifyTrimTrackClipView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        float fLIZ = C0SW1.LIZ(3.0f);
        this.a = fLIZ;
        this.b = C0SW1.LIZ(18.0f);
        this.c = C0SW1.LIZ(11.0f);
        this.d = getResources().getDrawable(R.drawable.__res_0x7f0841d7);
        this.e = getResources().getDrawable(R.drawable.__res_0x7f0852f0);
        Rect rect = new Rect();
        this.f = rect;
        Rect rect2 = new Rect();
        this.g = rect2;
        this.h = new C2283521EJn(rect, rect2);
        this.i = true;
        this.j = true;
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setAntiAlias(true);
        paint.setStrokeWidth(fLIZ);
        this.k = paint;
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        this.f.set(0, 0, this.b, i6);
        this.g.set(i5 - this.b, 0, i5, i6);
    }
}
