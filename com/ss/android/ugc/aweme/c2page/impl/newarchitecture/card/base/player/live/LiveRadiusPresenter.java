package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.player.live;

import X.AbstractC2204171B8i;
import X.InterfaceC2204151B8g;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.widget.RadiusLayout;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LiveRadiusPresenter extends AbstractC2204171B8i implements InterfaceC2204151B8g {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 198));

    @Override // X.InterfaceC2204151B8g
    public final View LJIJJLI() {
        return null;
    }

    @Override // X.InterfaceC2204151B8g
    public final boolean LJJIII() {
        return true;
    }

    @Override // X.InterfaceC2204151B8g
    public final void LJJZZI(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // X.InterfaceC2204151B8g
    public final void LJJZZIII(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) {
        RadiusLayout radiusLayout;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCardViewCreated(itemView);
        Integer[] numArr = getCardConfig().LIZIZ.LJIIIIZZ.get(getCardContext().j);
        if (numArr == null && (numArr = getCardConfig().LIZIZ.LJIIIIZZ.get("all")) == null) {
            numArr = new Integer[0];
        }
        if (numArr.length == 4 && (radiusLayout = (RadiusLayout) this.a.getValue()) != null) {
            radiusLayout.LJIIIIZZ(TypedValue.applyDimension(1, numArr[0].floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, numArr[1].floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, numArr[2].floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, numArr[3].floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
    }
}
