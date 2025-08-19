package com.bytedance.ies.ugc.aweme.evil.view.holder;

import X.AbstractC1868520ycB;
import X.AbstractC1870930yg4;
import X.C1868540ycD;
import X.C1870650yfc;
import X.C1873720ykZ;
import android.content.Context;
import android.view.View;
import com.bytedance.ies.ugc.aweme.evil.Card;
import com.bytedance.ies.ugc.aweme.evil.annotation.CallFromDsl;
import com.bytedance.ies.ugc.aweme.evil.node.EvilStretchNode;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class NodeSwiperViewHolder extends AbstractC1870930yg4 {
    public final C1873720ykZ LJIIJ;
    public final C1870650yfc LJIIJJI;
    public final Function0<Unit> LJIIL;

    @Override // com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder
    public final void LIZ(NodeHolder childViewHolder) {
        Intrinsics.checkNotNullParameter(childViewHolder, "childViewHolder");
    }

    @Override // com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder
    public final void LIZIZ(NodeHolder childViewHolder) {
        Intrinsics.checkNotNullParameter(childViewHolder, "childViewHolder");
    }

    @Override // X.AbstractC1870930yg4, com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder
    public final void LJIIIZ(NodeHolder childViewHolder) {
        Intrinsics.checkNotNullParameter(childViewHolder, "childViewHolder");
    }

    @Override // com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder
    public final View LJIL() {
        return this.LJIIJ;
    }

    @CallFromDsl(methodName = "currentIndex")
    public final int currentIndex() {
        return this.LJIIJJI.LLLLL(this.LJIIJ.getViewPageCurrentIndex());
    }

    @CallFromDsl(methodName = "scrollTo")
    public final void scrollTo(List<? extends Object> args) {
        int iIntValue;
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(args, "args");
        Object orNull = CollectionsKt___CollectionsKt.getOrNull(args, 0);
        Object obj = null;
        if (!(orNull instanceof Number)) {
            orNull = null;
        }
        Number number = (Number) orNull;
        if (number != null) {
            iIntValue = number.intValue();
        } else {
            iIntValue = 0;
        }
        Object orNull2 = CollectionsKt___CollectionsKt.getOrNull(args, 0);
        if (orNull2 instanceof Boolean) {
            obj = orNull2;
        }
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        this.LJIIJ.getViewPager2().setCurrentItem(iIntValue, zBooleanValue);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NodeSwiperViewHolder(Context context, AbstractC1868520ycB widget) {
        super(context, widget);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.LJIIJ = new C1873720ykZ(context);
        this.LJIIJJI = new C1870650yfc(this);
        this.LJIIL = new ALambdaS868S0100000_37(this, 137);
    }

    @Override // X.AbstractC1870930yg4, com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder
    public final void LJIILJJIL(C1868540ycD loadConfig, EvilStretchNode node, Card card) {
        Intrinsics.checkNotNullParameter(loadConfig, "loadConfig");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(card, "card");
        super.LJIILJJIL(loadConfig, node, card);
        this.LJIIJJI.a = card;
        if ((!Intrinsics.areEqual(this.LJIIJ.getViewPager2().getAdapter(), this.LJIIJJI)) || loadConfig.LIZIZ == Card.RefreshFrom.LOAD) {
            this.LJIIJ.getViewPager2().setAdapter(this.LJIIJJI);
        }
    }
}
