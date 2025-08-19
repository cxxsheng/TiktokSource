package com.bytedance.locallife.tempo2.view.holder;

import X.AbstractC1870310yf4;
import X.C1869320ydT;
import X.C1870620yfZ;
import X.C1873780ykf;
import android.content.Context;
import android.view.View;
import com.bytedance.locallife.tempo2.TempoTemplateCard;
import com.bytedance.locallife.tempo2.annotation.CallFromDsl;
import com.bytedance.locallife.tempo2.node.StretchNode;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class NodeSwiperViewHolder extends NodeViewHolder {
    public final C1873780ykf LJIILJJIL;
    public final C1870620yfZ LJIILL;
    public final Function0<Unit> LJIILLIIL;

    @Override // com.bytedance.locallife.tempo2.view.holder.NodeHolder
    public final void LIZ(NodeHolder childViewHolder) {
        Intrinsics.checkNotNullParameter(childViewHolder, "childViewHolder");
    }

    @Override // com.bytedance.locallife.tempo2.view.holder.NodeHolder
    public final void LIZIZ(NodeHolder childViewHolder) {
        Intrinsics.checkNotNullParameter(childViewHolder, "childViewHolder");
    }

    @Override // com.bytedance.locallife.tempo2.view.holder.NodeViewHolder, com.bytedance.locallife.tempo2.view.holder.NodeHolder
    public final void LJII(NodeHolder childViewHolder) {
        Intrinsics.checkNotNullParameter(childViewHolder, "childViewHolder");
    }

    @Override // com.bytedance.locallife.tempo2.view.holder.NodeHolder
    public final View LJIILL() {
        return this.LJIILJJIL;
    }

    @CallFromDsl(methodName = "currentIndex")
    public final int currentIndex() {
        return this.LJIILL.LLLLL(this.LJIILJJIL.getViewPageCurrentIndex());
    }

    @CallFromDsl(methodName = "scrollTo")
    public final void scrollTo(List<? extends Object> args) {
        int iIntValue;
        boolean zBooleanValue;
        Boolean bool;
        Number number;
        Intrinsics.checkNotNullParameter(args, "args");
        Object orNull = CollectionsKt___CollectionsKt.getOrNull(args, 0);
        if ((orNull instanceof Number) && (number = (Number) orNull) != null) {
            iIntValue = number.intValue();
        } else {
            iIntValue = 0;
        }
        Object orNull2 = CollectionsKt___CollectionsKt.getOrNull(args, 0);
        if ((orNull2 instanceof Boolean) && (bool = (Boolean) orNull2) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        this.LJIILJJIL.getViewPager2().setCurrentItem(iIntValue, zBooleanValue);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NodeSwiperViewHolder(Context context, AbstractC1870310yf4 widget) {
        super(context, widget);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.LJIILJJIL = new C1873780ykf(context);
        this.LJIILL = new C1870620yfZ(this);
        this.LJIILLIIL = new ALambdaS868S0100000_37(this, 260);
    }

    @Override // com.bytedance.locallife.tempo2.view.holder.NodeViewHolder, com.bytedance.locallife.tempo2.view.holder.NodeHolder
    public final void LJIIJJI(C1869320ydT loadConfig, StretchNode node, TempoTemplateCard tempoTemplateCard) {
        Intrinsics.checkNotNullParameter(loadConfig, "loadConfig");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(tempoTemplateCard, "tempoTemplateCard");
        super.LJIIJJI(loadConfig, node, tempoTemplateCard);
        this.LJIILL.b = tempoTemplateCard;
        if (!Intrinsics.areEqual(this.LJIILJJIL.getViewPager2().getAdapter(), this.LJIILL) || loadConfig.LJIILIIL == TempoTemplateCard.RefreshFrom.LOAD) {
            this.LJIILJJIL.getViewPager2().setAdapter(this.LJIILL);
        }
    }
}
