package com.bytedance.ies.ugc.aweme.evil.view;

import X.AbstractC1870930yg4;
import X.C1872900yjF;
import X.C1874560ylv;
import X.InterfaceC1872570yii;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.text.TextPaint;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;
import com.bytedance.ies.ugc.aweme.evil.node.EvilStretchNode;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.ALambdaS974S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class EvilTextView extends AppCompatTextView implements InterfaceC1872570yii {
    public boolean a;
    public float b;
    public boolean c;
    public float d;
    public C1874560ylv e;

    public final boolean getEnableFontScale() {
        return this.c;
    }

    public final C1874560ylv getTextLinearGradientDrawer() {
        return this.e;
    }

    @Override // X.InterfaceC1872570yii
    public boolean getClipsToBounds() {
        return C1872900yjF.LIZ(this);
    }

    @Override // X.InterfaceC1872570yii
    public DrawDecorator getDrawDecorator() {
        return C1872900yjF.LIZIZ(this);
    }

    @Override // X.InterfaceC1872570yii
    public C1874560ylv getLinearGradientDrawer() {
        return C1872900yjF.LIZJ(this);
    }

    @Override // X.InterfaceC1872570yii
    public EvilStretchNode getNodeData() {
        return C1872900yjF.LIZLLL(this);
    }

    public String getSlot() {
        return C1872900yjF.LJ(this);
    }

    @Override // X.InterfaceC1872570yii
    public AbstractC1870930yg4 getViewHolder() {
        return C1872900yjF.LJFF(this);
    }

    @Override // android.view.View
    public final void requestLayout() {
        C1872900yjF.LJIIIIZZ(this);
        super.requestLayout();
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (this.a) {
            return false;
        }
        return super.performClick();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean performLongClick() {
        if (this.a) {
            return false;
        }
        return super.performLongClick();
    }

    public final void LJIL() {
        float f;
        if (this.c) {
            f = this.b * this.d;
        } else {
            f = this.b;
        }
        setTextSize(1, f);
    }

    @Override // X.InterfaceC1872570yii
    public void setClipsToBounds(boolean z) {
        C1872900yjF.LJIIIZ(this, z);
    }

    @Override // X.InterfaceC1872570yii
    public void setLinearGradientDrawer(C1874560ylv c1874560ylv) {
        C1872900yjF.LJIIJ(this, c1874560ylv);
    }

    @Override // X.InterfaceC1872570yii
    public void setNodeData(EvilStretchNode evilStretchNode) {
        C1872900yjF.LJIIJJI(this, evilStretchNode);
    }

    @Override // X.InterfaceC1872570yii
    public void setSlot(String str) {
        C1872900yjF.LJIIL(this, str);
    }

    public final void setTextLinearGradientDrawer(C1874560ylv c1874560ylv) {
        this.e = c1874560ylv;
    }

    @Override // X.InterfaceC1872570yii
    public void setViewHolder(AbstractC1870930yg4 abstractC1870930yg4) {
        C1872900yjF.LJIILIIL(this, abstractC1870930yg4);
    }

    public final void setFontScale(float f) {
        this.d = f;
        LJIL();
    }

    public final void setOriginTextSize(float f) {
        this.b = f;
        LJIL();
    }

    @Override // android.view.View
    public final void draw(Canvas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        C1872900yjF.LJI(this, c, new ALambdaS921S0100000_37(this, 209));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EvilTextView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = 16.0f;
        this.c = true;
        this.d = 1.0f;
        setTextColor(ViewCompat.MEASURED_STATE_MASK);
        setOriginTextSize(this.b);
        setGravity(8388627);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        LinearGradient linearGradientLIZ;
        C1874560ylv c1874560ylv = this.e;
        if (c1874560ylv != null) {
            linearGradientLIZ = c1874560ylv.LIZ(getWidth(), getHeight());
        } else {
            linearGradientLIZ = null;
        }
        if (linearGradientLIZ != null) {
            TextPaint paint = getPaint();
            Intrinsics.checkNotNullExpressionValue(paint, "paint");
            paint.setShader(linearGradientLIZ);
        } else {
            TextPaint paint2 = getPaint();
            Intrinsics.checkNotNullExpressionValue(paint2, "paint");
            paint2.setShader(null);
        }
        super.onDraw(canvas);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005d  */
    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            r8 = this;
            if (r9 == 0) goto L5d
            java.lang.CharSequence r6 = r8.getText()
            java.lang.String r0 = "this.text"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            boolean r0 = r6 instanceof android.text.Spanned
            r4 = 1
            r5 = 0
            if (r0 == 0) goto L5d
            android.text.Spanned r6 = (android.text.Spanned) r6
            int r3 = r9.getAction()
            if (r3 == r4) goto L1b
            if (r3 != 0) goto L5d
        L1b:
            float r0 = r9.getX()
            int r7 = (int) r0
            float r0 = r9.getY()
            int r1 = (int) r0
            int r0 = r8.getTotalPaddingLeft()
            int r7 = r7 - r0
            int r0 = r8.getTotalPaddingTop()
            int r1 = r1 - r0
            int r0 = r8.getScrollX()
            int r7 = r7 + r0
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r8)
            int r1 = r1 + r0
            android.text.Layout r2 = r8.getLayout()
            java.lang.String r0 = "this.layout"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            int r1 = r2.getLineForVertical(r1)
            float r0 = (float) r7
            int r1 = r2.getOffsetForHorizontal(r1, r0)
            java.lang.Class<android.text.style.ClickableSpan> r0 = android.text.style.ClickableSpan.class
            java.lang.Object[] r1 = r6.getSpans(r1, r1, r0)
            java.lang.String r0 = "buffer.getSpans(off, off…lickableSpan::class.java)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            android.text.style.ClickableSpan[] r1 = (android.text.style.ClickableSpan[]) r1
            int r0 = r1.length
            if (r0 != 0) goto L6c
            r8.a = r5
        L5d:
            boolean r4 = super.onTouchEvent(r9)
        L61:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            if (r0 == 0) goto L95
            boolean r5 = r0.booleanValue()
            goto L76
        L6c:
            r0 = r1[r5]
            if (r3 != r4) goto L61
            r0.onClick(r8)
            r8.a = r4
            goto L61
        L76:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L88
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L88
            if (r0 == 0) goto L94
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L88
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L88
            if (r0 == 0) goto L94
            defpackage.v2.LIZJ(r5, r9, r8)     // Catch: java.lang.Exception -> L88
            return r5
        L88:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.ie.u.aw.evi.v.EvilTextView"
            java.lang.String r0 = "com_bytedance_ies_ugc_aweme_evil_view_EvilTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L94:
            return r5
        L95:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.evil.view.EvilTextView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        C1872900yjF.LJII(i, i2, new ALambdaS974S0100000_37(this, 8));
    }
}
