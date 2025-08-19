package com.bytedance.locallife.tempo2.view;

import X.C1872930yjI;
import X.InterfaceC1871460ygv;
import X.InterfaceC1872950yjK;
import X.InterfaceC838550WoE;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;
import com.bytedance.locallife.tempo2.log.LogMonitor;
import com.bytedance.locallife.tempo2.node.StretchNode;
import com.bytedance.locallife.tempo2.view.TempoTextView;
import com.bytedance.locallife.tempo2.view.css.FontManager;
import com.bytedance.locallife.tempo2.view.holder.NodeViewHolder;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.ALambdaS974S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class TempoTextView extends AppCompatTextView implements InterfaceC1871460ygv {
    public float a;
    public boolean b;
    public float c;
    public InterfaceC1872950yjK d;
    public boolean e;
    public int f;

    @Override // X.InterfaceC1871460ygv
    public void setHasClickSpan(boolean z) {
    }

    @Override // X.InterfaceC1871030ygE
    public boolean getClipsToBounds() {
        return C1872930yjI.LIZIZ(this);
    }

    @Override // X.InterfaceC1871030ygE
    public DrawDecorator getDrawDecorator() {
        return C1872930yjI.LIZJ(this);
    }

    @Override // X.InterfaceC1871030ygE
    public boolean getEnableInterceptRequestLayoutFlag() {
        return C1872930yjI.LIZLLL(this);
    }

    @Override // X.InterfaceC1871460ygv
    public int getMeasureHeight() {
        return getMeasuredHeight();
    }

    @Override // X.InterfaceC1871460ygv
    public int getMeasureWidth() {
        return getMeasuredWidth();
    }

    @Override // X.InterfaceC1871030ygE
    public StretchNode getNodeData() {
        return C1872930yjI.LJ(this);
    }

    @Override // X.InterfaceC1871030ygE
    public InterfaceC1872950yjK getShaderIDrawer() {
        return C1872930yjI.LJFF(this);
    }

    public String getSlot() {
        return C1872930yjI.LJI(this);
    }

    @Override // X.InterfaceC1871030ygE
    public NodeViewHolder getViewHolder() {
        return C1872930yjI.LJII(this);
    }

    @Override // android.view.View
    public final void requestLayout() {
        LJJ(false);
        super.requestLayout();
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (this.e) {
            return false;
        }
        return super.performClick();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean performLongClick() {
        if (this.e) {
            return false;
        }
        return super.performLongClick();
    }

    public final void LJIL() {
        float f;
        if (this.b) {
            f = this.a * this.c;
        } else {
            f = this.a;
        }
        setTextSize(1, f);
    }

    public final void LJJ(boolean z) {
        C1872930yjI.LJIIJ(this, z);
    }

    @Override // X.InterfaceC1871030ygE
    public void setClipsToBounds(boolean z) {
        C1872930yjI.LJIIJJI(this, z);
    }

    @Override // X.InterfaceC1871030ygE
    public void setEnableInterceptRequestLayoutFlag(boolean z) {
        C1872930yjI.LJIIL(this, z);
    }

    @Override // android.widget.TextView, X.InterfaceC1871460ygv
    public void setMaxLines(int i) {
        super.setMaxLines(i);
    }

    @Override // X.InterfaceC1871030ygE
    public void setNodeData(StretchNode stretchNode) {
        C1872930yjI.LJIILIIL(this, stretchNode);
    }

    @Override // X.InterfaceC1871030ygE
    public void setShaderIDrawer(InterfaceC1872950yjK interfaceC1872950yjK) {
        C1872930yjI.LJIILJJIL(this, interfaceC1872950yjK);
    }

    @Override // X.InterfaceC1871030ygE
    public void setSlot(String str) {
        C1872930yjI.LJIILL(this, str);
    }

    @Override // android.widget.TextView, X.InterfaceC1871460ygv
    public void setTextColor(int i) {
        super.setTextColor(i);
    }

    @Override // android.widget.TextView, X.InterfaceC1871460ygv
    public void setTypeface(Typeface typeface) {
        super.setTypeface(typeface);
    }

    @Override // X.InterfaceC1871030ygE
    public void setViewHolder(NodeViewHolder nodeViewHolder) {
        C1872930yjI.LJIILLIIL(this, nodeViewHolder);
    }

    @Override // X.InterfaceC1871460ygv
    public final void LJIILJJIL(boolean z) {
        this.b = z;
        LJIL();
    }

    @Override // X.InterfaceC1871460ygv
    public void setFontScale(float f) {
        this.c = f;
        LJIL();
    }

    @Override // X.InterfaceC1871460ygv
    public void setFontSize(float f) {
        this.a = f;
        LJIL();
    }

    @Override // X.InterfaceC1871460ygv
    public void setShaderDrawer(InterfaceC1872950yjK interfaceC1872950yjK) {
        this.d = interfaceC1872950yjK;
        invalidate();
    }

    @Override // android.view.View
    public final void draw(Canvas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        C1872930yjI.LJIIIIZZ(this, c, new ALambdaS921S0100000_37(this, 287));
    }

    @Override // X.InterfaceC1871460ygv
    public void setTextOverFlow(String str) {
        TextUtils.TruncateAt truncateAt;
        if (Intrinsics.areEqual(str, "ellipsis")) {
            truncateAt = TextUtils.TruncateAt.END;
        } else {
            truncateAt = null;
        }
        setEllipsize(truncateAt);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TempoTextView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 16.0f;
        this.b = true;
        this.c = 1.0f;
        setTextColor(ViewCompat.MEASURED_STATE_MASK);
        setFontSize(this.a);
        setGravity(8388627);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Shader shaderLIZJ;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        TextPaint paint = getPaint();
        InterfaceC1872950yjK interfaceC1872950yjK = this.d;
        if (interfaceC1872950yjK != null) {
            shaderLIZJ = interfaceC1872950yjK.LIZJ(getWidth(), getHeight());
        } else {
            shaderLIZJ = null;
        }
        paint.setShader(shaderLIZJ);
        super.onDraw(canvas);
    }

    @Override // X.InterfaceC1871460ygv
    public void setTextAlign(String str) {
        int i = 8388611;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1364013995) {
                if (iHashCode != 3317767) {
                    if (iHashCode == 108511772 && str.equals("right")) {
                        i = 8388613;
                    }
                } else {
                    str.equals("left");
                }
            } else if (str.equals("center")) {
                i = 17;
            }
        }
        setGravity(i);
    }

    @Override // X.InterfaceC1871460ygv
    public void setTextDecoration(String str) {
        if (Intrinsics.areEqual(str, "line-through")) {
            getPaint().setFlags(16);
        } else if (Intrinsics.areEqual(str, "underline")) {
            getPaint().setFlags(8);
        } else {
            getPaint().setFlags(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0056  */
    @Override // X.InterfaceC1871460ygv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setFontWeight(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = "normal"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            r4 = 0
            if (r0 == 0) goto L11
            android.graphics.Typeface r0 = android.graphics.Typeface.defaultFromStyle(r4)
        Ld:
            r5.setTypeface(r0)
            return
        L11:
            java.lang.String r0 = "bold"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            r3 = 1
            if (r0 == 0) goto L1f
            android.graphics.Typeface r0 = android.graphics.Typeface.defaultFromStyle(r3)
            goto Ld
        L1f:
            if (r6 == 0) goto L56
            java.lang.Integer r2 = kotlin.text.StringsKt.toIntOrNull(r6)
            if (r2 == 0) goto L56
            int r0 = r2.intValue()
            int r1 = r0 / 100
            if (r3 > r1) goto L49
            r0 = 10
            if (r1 >= r0) goto L49
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 28
            if (r1 < r0) goto L49
            androidx.collection.RenamedLruCache<java.lang.String, com.bytedance.locallife.tempo2.tree.ProtoTree> r0 = X.C1869840yeJ.LJFF
            int r1 = r2.intValue()
            com.bytedance.locallife.tempo2.view.TempoTextView$setFontWeight$typeface$1 r0 = new com.bytedance.locallife.tempo2.view.TempoTextView$setFontWeight$typeface$1
            r0.<init>()
            android.graphics.Typeface r0 = X.C1870590yfW.LIZ(r1, r0)
            goto Ld
        L49:
            int r1 = r2.intValue()
            r0 = 600(0x258, float:8.41E-43)
            if (r1 < r0) goto L56
            android.graphics.Typeface r0 = android.graphics.Typeface.defaultFromStyle(r3)
            goto Ld
        L56:
            android.graphics.Typeface r0 = android.graphics.Typeface.defaultFromStyle(r4)
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.tempo2.view.TempoTextView.setFontWeight(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            r8 = this;
            if (r9 == 0) goto L16
            java.lang.CharSequence r6 = r8.getText()
            boolean r0 = r6 instanceof android.text.Spanned
            r4 = 1
            r5 = 0
            if (r0 == 0) goto L16
            android.text.Spanned r6 = (android.text.Spanned) r6
            int r3 = r9.getAction()
            if (r3 == 0) goto L25
            if (r3 == r4) goto L25
        L16:
            boolean r4 = super.onTouchEvent(r9)
        L1a:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            if (r0 == 0) goto L91
            boolean r5 = r0.booleanValue()
            goto L72
        L25:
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
            if (r0 != 0) goto L68
            r8.e = r5
            goto L16
        L68:
            r0 = r1[r5]
            if (r3 != r4) goto L1a
            r0.onClick(r8)
            r8.e = r4
            goto L1a
        L72:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L84
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L84
            if (r0 == 0) goto L90
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L84
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L84
            if (r0 == 0) goto L90
            defpackage.v2.LIZJ(r5, r9, r8)     // Catch: java.lang.Exception -> L84
            return r5
        L84:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.lo.tempo2.v.TempoTextView"
            java.lang.String r0 = "com_bytedance_locallife_tempo2_view_TempoTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L90:
            return r5
        L91:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.tempo2.view.TempoTextView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        C1872930yjI.LJIIIZ(this, i, i2, new ALambdaS974S0100000_37(this, 22));
    }

    @Override // X.InterfaceC1871460ygv
    public final void LJIILL(String str, LogMonitor logMonitor) {
        this.f++;
        if (str != null && str.length() != 0) {
            FontManager fontManager = FontManager.LIZ;
            Context context = getContext();
            final int i = this.f;
            FontManager.LIZ(context, str, logMonitor, new InterfaceC838550WoE(i) { // from class: X.0yl2
                public final int LIZ;

                @Override // X.InterfaceC838550WoE
                public final void fail() {
                }

                @Override // X.InterfaceC838550WoE
                public final void LIZ(Typeface typeface) {
                    Intrinsics.checkNotNullParameter(typeface, "typeface");
                    int i2 = this.LIZ;
                    TempoTextView tempoTextView = this.LIZIZ;
                    if (i2 != tempoTextView.f) {
                        return;
                    }
                    tempoTextView.setTypeface(typeface);
                }

                {
                    this.LIZ = i;
                }
            });
            return;
        }
        setTypeface(null);
    }
}
