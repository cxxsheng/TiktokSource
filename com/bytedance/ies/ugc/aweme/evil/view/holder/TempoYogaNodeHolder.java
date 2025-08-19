package com.bytedance.ies.ugc.aweme.evil.view.holder;

import X.AbstractC1868520ycB;
import X.AbstractC1870930yg4;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.evil.node.EvilStretchNode;
import com.bytedance.ies.ugc.aweme.evil.yoga.AndroidView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class TempoYogaNodeHolder extends AbstractC1870930yg4 {
    public final Lazy<AndroidView> LJIIJ;
    public boolean LJIIJJI;

    @Override // com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder
    public final View LJIL() {
        if (this.LJIIJJI) {
            return this.LJIIJ.getValue();
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TempoYogaNodeHolder(Context context, AbstractC1868520ycB widget) {
        super(context, widget);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(context, 138));
    }

    @Override // com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder
    public final void LJIIL(NodeHolder childViewHolder, EvilStretchNode stretchNode) {
        Intrinsics.checkNotNullParameter(childViewHolder, "childViewHolder");
        Intrinsics.checkNotNullParameter(stretchNode, "stretchNode");
        super.LJIIL(childViewHolder, stretchNode);
        View viewLJIL = childViewHolder.LJIL();
        if (viewLJIL != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJIL, new ViewGroup.LayoutParams(-2, -2));
        }
    }

    public static void LJJIIJ(NodeHolder nodeHolder, List list) {
        if ((nodeHolder instanceof TempoYogaNodeHolder) && !((TempoYogaNodeHolder) nodeHolder).LJIIJJI) {
            Iterator it = ((ArrayList) nodeHolder.LJI).iterator();
            while (it.hasNext()) {
                NodeHolder nodeHolder2 = (NodeHolder) it.next();
                LJJIIJ(nodeHolder2, list);
                ((ArrayList) list).add(nodeHolder2);
            }
            return;
        }
        ((ArrayList) list).add(nodeHolder);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01dc  */
    @Override // X.AbstractC1870930yg4, com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(X.C1868540ycD r6, com.bytedance.ies.ugc.aweme.evil.node.EvilStretchNode r7, com.bytedance.ies.ugc.aweme.evil.Card r8) {
        /*
            Method dump skipped, instructions count: 792
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.evil.view.holder.TempoYogaNodeHolder.LJIILJJIL(X.0ycD, com.bytedance.ies.ugc.aweme.evil.node.EvilStretchNode, com.bytedance.ies.ugc.aweme.evil.Card):void");
    }
}
