package com.bytedance.ies.ugc.aweme.learning.presenter;

import X.AbstractC845890X0e;
import X.C1AHP;
import X.C506550Jn0;
import X.C845860X0b;
import X.C845870X0c;
import X.InterfaceC831440Wcl;
import Y.ASListenerS11S0100000_20;
import android.animation.Animator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class LearningContainerPresenter extends AbstractC845890X0e {
    public View b;
    public RecyclerView c;
    public InterfaceC831440Wcl d;
    public boolean f;
    public int h;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS851S0100000_20(this, 207));
    public final C845860X0b g = new C845870X0c() { // from class: X.0X0b
        public DelegateAnimatorListener _d_p;

        @Override // X.C845870X0c, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            ((C1AHP) this.a.e.getValue()).k.set(false);
        }
    };

    @Override // X.C10FX
    public final void W() {
        View view = getQuery().view();
        this.b = view;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerView");
            view = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.omc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.C10FX
    public final void X() {
        ((C1AHP) this.e.getValue()).j.observe(getFragment(), new C506550Jn0(new ALambdaS904S0100000_20(this, 88)));
        RecyclerView recyclerView = this.c;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.addOnScrollListener(new ASListenerS11S0100000_20(this, 5));
    }
}
