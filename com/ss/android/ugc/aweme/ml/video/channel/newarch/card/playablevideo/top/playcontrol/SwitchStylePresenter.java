package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.playcontrol;

import X.AbstractC2204171B8i;
import X.C1685110tqM;
import X.C1686130ts0;
import X.C1686140ts1;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.event.StyleType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes28.dex */
public final class SwitchStylePresenter extends AbstractC2204171B8i {
    public View d;
    public boolean f;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 673));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 672));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 671));
    public StyleType e = StyleType.NORMAL;

    public final void LIZ() {
        View rootView = getRootView();
        if (rootView != null) {
            rootView.setVisibility(0);
        }
        View view = (View) this.a.getValue();
        if (view != null) {
            view.setAlpha(1.0f);
        }
        View view2 = (View) this.b.getValue();
        if (view2 != null) {
            view2.setAlpha(1.0f);
        }
        View view3 = (View) this.c.getValue();
        if (view3 != null) {
            view3.setAlpha(1.0f);
        }
        View view4 = this.d;
        if (view4 != null) {
            view4.setAlpha(1.0f);
        }
        this.e = StyleType.NORMAL;
    }

    public final void LIZIZ() {
        View rootView = getRootView();
        if (rootView != null) {
            rootView.setVisibility(0);
        }
        View view = (View) this.a.getValue();
        if (view != null) {
            view.setAlpha(0.5f);
        }
        View view2 = (View) this.b.getValue();
        if (view2 != null) {
            view2.setAlpha(0.5f);
        }
        View view3 = (View) this.c.getValue();
        if (view3 != null) {
            view3.setAlpha(0.5f);
        }
        View view4 = this.d;
        if (view4 != null) {
            view4.setAlpha(0.0f);
        }
        this.e = StyleType.WEAKEN;
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCardViewCreated(itemView);
        getCardContext().LJIIIZ(Reflection.getOrCreateKotlinClass(C1686130ts0.class), new ALambdaS917S0100000_33(this, 454));
        getCardContext().LJIIIZ(Reflection.getOrCreateKotlinClass(C1686140ts1.class), new ALambdaS917S0100000_33(this, 455));
        getCardContext().LJIIIZ(Reflection.getOrCreateKotlinClass(C1685110tqM.class), new ALambdaS917S0100000_33(this, 456));
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tk5);
    }
}
