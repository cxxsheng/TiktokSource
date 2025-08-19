package com.bytedance.locallife.tempo2.view.holder;

import X.C1869320ydT;
import X.C1870540yfR;
import X.C1871390ygo;
import X.C1871700yhJ;
import X.C1871710yhK;
import X.C1871720yhL;
import X.C1872330yiK;
import X.InterfaceC1871460ygv;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import com.bytedance.locallife.tempo2.TempoTemplateCard;
import com.bytedance.locallife.tempo2.TempoView;
import com.bytedance.locallife.tempo2.node.StretchNode;
import com.bytedance.locallife.tempo2.view.TempoTextView;
import com.bytedance.locallife.tempo2.view.text.TempoTextViewV2;
import com.bytedance.locallife.tempo2.widget.span.CustomTypefaceSpan;
import com.bytedance.locallife.tempo2.yoga.TempoTextBaselineFunction;
import com.facebook.yoga.YogaNode;
import kotlin.jvm.internal.ALambdaS974S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public final class NodeTextHolder extends NodeViewHolder {
    public final String LJIILJJIL;
    public final int LJIILL;
    public final InterfaceC1871460ygv LJIILLIIL;
    public SpannableStringBuilder LJIIZILJ;
    public boolean LJIJ;
    public C1871710yhK LJIJI;

    @Override // com.bytedance.locallife.tempo2.view.holder.NodeHolder
    public final View LJIILL() {
        Object obj = this.LJIILLIIL;
        if (obj instanceof View) {
            return (View) obj;
        }
        return null;
    }

    @Override // com.bytedance.locallife.tempo2.view.holder.NodeHolder
    public final void LIZLLL() {
        SpannableStringBuilder spannableStringBuilder = this.LJIIZILJ;
        if (spannableStringBuilder != null) {
            this.LJIILLIIL.setText(spannableStringBuilder);
            this.LJIILLIIL.setHasClickSpan(this.LJIJ);
            SpannableStringBuilder spannableStringBuilder2 = this.LJIIZILJ;
            if (spannableStringBuilder2 != null) {
                spannableStringBuilder2.clear();
            }
            this.LJIJ = false;
        }
    }

    @Override // com.bytedance.locallife.tempo2.view.holder.NodeViewHolder, com.bytedance.locallife.tempo2.view.holder.NodeHolder
    public final void LJII(NodeHolder childViewHolder) {
        C1872330yiK c1872330yiK;
        C1872330yiK c1872330yiK2;
        Intrinsics.checkNotNullParameter(childViewHolder, "childViewHolder");
        SpannableStringBuilder spannableStringBuilder = this.LJIIZILJ;
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder();
        }
        this.LJIIZILJ = spannableStringBuilder;
        Object objLJIILJJIL = childViewHolder.LJIILJJIL();
        if (objLJIILJJIL != null) {
            boolean z = objLJIILJJIL instanceof C1871720yhL;
            if (z && (c1872330yiK2 = ((C1871720yhL) objLJIILJJIL).LIZ) != null) {
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append(" ");
                LJIL(c1872330yiK2, spannableStringBuilder, length, length + 1);
            }
            if (objLJIILJJIL instanceof C1871700yhJ) {
                C1871700yhJ c1871700yhJ = (C1871700yhJ) objLJIILJJIL;
                if (!StringsKt__StringsKt.isBlank(c1871700yhJ.LIZJ)) {
                    C1871710yhK c1871710yhK = this.LJIJI;
                    if (c1871710yhK != null) {
                        c1871710yhK.LIZJ.n = c1871700yhJ;
                        this.LJIJI = null;
                    }
                    int length2 = spannableStringBuilder.length();
                    int length3 = c1871700yhJ.LIZJ.length() + length2;
                    spannableStringBuilder.append((CharSequence) c1871700yhJ.LIZJ);
                    LJIL(c1871700yhJ.LJ, spannableStringBuilder, length2, length3);
                    LJIL(c1871700yhJ.LJFF, spannableStringBuilder, length2, length3);
                    LJIL(c1871700yhJ.LJI, spannableStringBuilder, length2, length3);
                    LJIL(c1871700yhJ.LJII, spannableStringBuilder, length2, length3);
                    LJIL(c1871700yhJ.LJIIIIZZ, spannableStringBuilder, length2, length3);
                    LJIL(c1871700yhJ.LJIIIZ, spannableStringBuilder, length2, length3);
                    CustomTypefaceSpan customTypefaceSpan = c1871700yhJ.LJIIJJI;
                    if (customTypefaceSpan != null) {
                        customTypefaceSpan.LIZIZ(this.LJIILLIIL);
                    }
                    LJIL(c1871700yhJ.LJIIJJI, spannableStringBuilder, length2, length3);
                    if (c1871700yhJ.LJIIJ != null) {
                        Object obj = this.LJIILLIIL;
                        if ((obj instanceof TempoTextView) && obj != null) {
                            ((TextView) obj).setHighlightColor(0);
                        }
                        LJIL(c1871700yhJ.LJIIJ, spannableStringBuilder, length2, length3);
                    }
                }
            } else if (objLJIILJJIL instanceof C1871710yhK) {
                C1871710yhK c1871710yhK2 = (C1871710yhK) objLJIILJJIL;
                this.LJIJI = c1871710yhK2;
                int length4 = spannableStringBuilder.length();
                int i = length4 + 1;
                spannableStringBuilder.append(" ");
                LJIL(c1871710yhK2.LIZJ, spannableStringBuilder, length4, i);
                c1871710yhK2.LIZJ.f8070m = this.LJIILLIIL;
                LJIL(c1871710yhK2.LIZLLL, spannableStringBuilder, length4, i);
            }
            if (z && (c1872330yiK = ((C1871720yhL) objLJIILJJIL).LIZIZ) != null) {
                int length5 = spannableStringBuilder.length();
                spannableStringBuilder.append(" ");
                LJIL(c1872330yiK, spannableStringBuilder, length5, spannableStringBuilder.length());
            }
        }
    }

    @Override // com.bytedance.locallife.tempo2.view.holder.NodeHolder
    public final void LIZJ(C1869320ydT loadConfig, TempoView tempoView) {
        Intrinsics.checkNotNullParameter(loadConfig, "loadConfig");
        super.LIZJ(loadConfig, tempoView);
        this.LJIILLIIL.setFontScale(loadConfig.LJ);
    }

    @Override // com.bytedance.locallife.tempo2.view.holder.NodeViewHolder
    public final C1870540yfR LJIJI(int i, int i2) {
        this.LJIILLIIL.measure(i, i2);
        return new C1870540yfR(this.LJIILLIIL.getMeasureWidth(), this.LJIILLIIL.getMeasureHeight());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NodeTextHolder(Context context, C1871390ygo widget) {
        TempoTextView tempoTextView;
        super(context, widget);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.LJIILJJIL = "NodeTextHolder";
        this.LJIILL = 600;
        if (widget.LJI.LIZ) {
            TempoTextViewV2 tempoTextViewV2 = new TempoTextViewV2(context);
            tempoTextViewV2.setExceptionListener(new ALambdaS974S0100000_37(this, 25));
            tempoTextView = tempoTextViewV2;
        } else {
            tempoTextView = new TempoTextView(context);
        }
        this.LJIILLIIL = tempoTextView;
    }

    @Override // com.bytedance.locallife.tempo2.view.holder.NodeViewHolder, com.bytedance.locallife.tempo2.view.holder.NodeHolder
    public final void LJIIJJI(C1869320ydT loadConfig, StretchNode node, TempoTemplateCard tempoTemplateCard) {
        Intrinsics.checkNotNullParameter(loadConfig, "loadConfig");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(tempoTemplateCard, "tempoTemplateCard");
        super.LJIIJJI(loadConfig, node, tempoTemplateCard);
        YogaNode yogaNode = this.LJI;
        if (yogaNode != null) {
            yogaNode.setBaselineFunction(new TempoTextBaselineFunction());
        }
        this.LJIJI = null;
    }

    public final void LJIL(Object obj, SpannableStringBuilder spannableStringBuilder, int i, int i2) {
        if (obj != null) {
            if (obj instanceof ClickableSpan) {
                this.LJIJ = true;
            }
            spannableStringBuilder.setSpan(obj, i, i2, 33);
        }
    }
}
