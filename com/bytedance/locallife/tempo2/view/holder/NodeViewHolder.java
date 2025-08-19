package com.bytedance.locallife.tempo2.view.holder;

import X.AbstractC1870310yf4;
import X.C1869320ydT;
import X.C1869390yda;
import X.C1870540yfR;
import X.C1870980yg9;
import X.InterfaceC1871030ygE;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.locallife.tempo2.TempoTemplateCard;
import com.bytedance.locallife.tempo2.TempoView;
import com.bytedance.locallife.tempo2.node.StretchNode;
import com.bytedance.locallife.tempo2.view.ExtKt;
import com.bytedance.locallife.tempo2.view.text.TempoTextViewV2;
import com.facebook.yoga.YogaEdge;
import com.facebook.yoga.YogaNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes32.dex */
public abstract class NodeViewHolder extends NodeHolder {
    public C1870540yfR LJIJI(int i, int i2) {
        return null;
    }

    @Override // com.bytedance.locallife.tempo2.view.holder.NodeHolder
    public void LJ() {
        View viewLJIILL = LJIILL();
        if (viewLJIILL != null) {
            viewLJIILL.setVisibility(8);
        }
    }

    public final C1870980yg9 LJIIZILJ() {
        YogaNode yogaNode;
        float layoutY;
        NodeHolder nodeHolder = this.LJIIJJI;
        if (nodeHolder != null) {
            yogaNode = nodeHolder.LJI;
        } else {
            yogaNode = null;
        }
        YogaNode yogaNode2 = this.LJI;
        if (yogaNode2 == null) {
            return null;
        }
        float layoutX = 0.0f;
        if (yogaNode != null) {
            layoutY = 0.0f;
            for (YogaNode owner = yogaNode2.getOwner(); !Intrinsics.areEqual(owner, yogaNode) && owner != null; owner = owner.getOwner()) {
                layoutX += owner.getLayoutX();
                layoutY += owner.getLayoutY();
            }
        } else {
            layoutX = 0.0f;
            layoutY = 0.0f;
        }
        return new C1870980yg9(yogaNode2.getLayoutWidth(), yogaNode2.getLayoutHeight(), yogaNode2.getLayoutX(), yogaNode2.getLayoutY(), layoutX, layoutY, yogaNode2.getLayoutPadding(YogaEdge.LEFT), yogaNode2.getLayoutPadding(YogaEdge.RIGHT), yogaNode2.getLayoutPadding(YogaEdge.TOP), yogaNode2.getLayoutPadding(YogaEdge.BOTTOM));
    }

    public final void LJIJ() {
        C1870980yg9 c1870980yg9LJIIZILJ;
        View viewLJIILL;
        ThreadLocal<Boolean> threadLocal;
        ThreadLocal<Boolean> threadLocal2;
        synchronized (this.LJIIL) {
            Iterator it = ((ArrayList) this.LJIIL).iterator();
            while (it.hasNext()) {
                NodeHolder nodeHolder = (NodeHolder) it.next();
                if ((nodeHolder instanceof NodeViewHolder) && (c1870980yg9LJIIZILJ = ((NodeViewHolder) nodeHolder).LJIIZILJ()) != null && (viewLJIILL = nodeHolder.LJIILL()) != null) {
                    int iLJIJJLI = LJIJJLI(c1870980yg9LJIIZILJ.LJ + c1870980yg9LJIIZILJ.LIZJ);
                    int iLJIJJLI2 = LJIJJLI(c1870980yg9LJIIZILJ.LJFF + c1870980yg9LJIIZILJ.LIZLLL);
                    viewLJIILL.layout(iLJIJJLI, iLJIJJLI2, LJIJJLI(c1870980yg9LJIIZILJ.LIZ) + iLJIJJLI, LJIJJLI(c1870980yg9LJIIZILJ.LIZIZ) + iLJIJJLI2);
                    C1869320ydT c1869320ydT = this.LJFF;
                    if (c1869320ydT != null && (threadLocal2 = c1869320ydT.LJIILJJIL) != null) {
                        threadLocal2.set(Boolean.TRUE);
                    }
                    C1869390yda.LIZ("ViewHolderLog", AFLambdaS335S0000000_37.get$arr$(293));
                    if (!(viewLJIILL instanceof TempoTextViewV2)) {
                        viewLJIILL.setPadding((int) c1870980yg9LJIIZILJ.LJI, (int) c1870980yg9LJIIZILJ.LJIIIIZZ, (int) c1870980yg9LJIIZILJ.LJII, (int) c1870980yg9LJIIZILJ.LJIIIZ);
                    }
                    C1869390yda.LIZ("ViewHolderLog", AFLambdaS335S0000000_37.get$arr$(294));
                    C1869320ydT c1869320ydT2 = this.LJFF;
                    if (c1869320ydT2 != null && (threadLocal = c1869320ydT2.LJIILJJIL) != null) {
                        threadLocal.set(Boolean.FALSE);
                    }
                }
            }
        }
    }

    public static int LJIJJLI(float f) {
        if (Float.isNaN(f)) {
            return 0;
        }
        return MathKt__MathJVMKt.roundToInt(f);
    }

    @Override // com.bytedance.locallife.tempo2.view.holder.NodeHolder
    public void LJII(NodeHolder childViewHolder) {
        Intrinsics.checkNotNullParameter(childViewHolder, "childViewHolder");
        View viewLJIILL = LJIILL();
        if (viewLJIILL instanceof ViewGroup) {
            ExtKt.LIZLLL(childViewHolder.LJIILL(), (ViewGroup) viewLJIILL);
        }
    }

    public final void LJIILLIIL(boolean z) {
        AtomicBoolean needYogaLayout$tempo2_core_release;
        ThreadLocal<Boolean> threadLocal;
        YogaNode yogaNode = this.LJI;
        if (yogaNode != null && yogaNode.isMeasureDefined()) {
            C1869320ydT c1869320ydT = this.LJFF;
            if (c1869320ydT != null && (threadLocal = c1869320ydT.LJIILJJIL) != null && !(!Intrinsics.areEqual(threadLocal.get(), Boolean.TRUE)) && !z) {
                C1869390yda.LIZ("ViewHolderLog", AFLambdaS335S0000000_37.get$arr$(292));
                return;
            }
            TempoView tempoView = this.LJIILIIL;
            if (tempoView != null && (needYogaLayout$tempo2_core_release = tempoView.getNeedYogaLayout$tempo2_core_release()) != null) {
                needYogaLayout$tempo2_core_release.set(true);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NodeViewHolder(Context context, AbstractC1870310yf4 widgetBuilder) {
        super(context, widgetBuilder);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widgetBuilder, "widgetBuilder");
    }

    public final C1870540yfR LJIJJ(int i, int i2) {
        C1870540yfR c1870540yfR;
        C1870980yg9 c1870980yg9LJIIZILJ;
        C1870980yg9 c1870980yg9LJIIZILJ2 = LJIIZILJ();
        if (c1870980yg9LJIIZILJ2 != null) {
            synchronized (this.LJIIL) {
                Iterator it = ((ArrayList) this.LJIIL).iterator();
                while (it.hasNext()) {
                    NodeHolder nodeHolder = (NodeHolder) it.next();
                    if ((nodeHolder instanceof NodeViewHolder) && (c1870980yg9LJIIZILJ = ((NodeViewHolder) nodeHolder).LJIIZILJ()) != null) {
                        View viewLJIILL = nodeHolder.LJIILL();
                        if (viewLJIILL instanceof TempoTextViewV2) {
                            viewLJIILL.setPadding((int) c1870980yg9LJIIZILJ.LJI, (int) c1870980yg9LJIIZILJ.LJIIIIZZ, (int) c1870980yg9LJIIZILJ.LJII, (int) c1870980yg9LJIIZILJ.LJIIIZ);
                        } else if (viewLJIILL != null) {
                        }
                        viewLJIILL.measure(View.MeasureSpec.makeMeasureSpec(LJIJJLI(c1870980yg9LJIIZILJ.LIZ), 1073741824), View.MeasureSpec.makeMeasureSpec(LJIJJLI(c1870980yg9LJIIZILJ.LIZIZ), 1073741824));
                    }
                }
                c1870540yfR = new C1870540yfR(LJIJJLI(c1870980yg9LJIIZILJ2.LIZ), LJIJJLI(c1870980yg9LJIIZILJ2.LIZIZ));
            }
            return c1870540yfR;
        }
        return new C1870540yfR(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.locallife.tempo2.view.holder.NodeHolder
    public void LJIIJJI(C1869320ydT loadConfig, StretchNode node, TempoTemplateCard tempoTemplateCard) {
        Intrinsics.checkNotNullParameter(loadConfig, "loadConfig");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(tempoTemplateCard, "tempoTemplateCard");
        super.LJIIJJI(loadConfig, node, tempoTemplateCard);
        View viewLJIILL = LJIILL();
        if (viewLJIILL != 0) {
            viewLJIILL.setVisibility(0);
            if (viewLJIILL instanceof InterfaceC1871030ygE) {
                InterfaceC1871030ygE interfaceC1871030ygE = (InterfaceC1871030ygE) viewLJIILL;
                interfaceC1871030ygE.setNodeData(node);
                interfaceC1871030ygE.setViewHolder(this);
                interfaceC1871030ygE.setEnableInterceptRequestLayoutFlag(false);
            }
        }
    }
}
