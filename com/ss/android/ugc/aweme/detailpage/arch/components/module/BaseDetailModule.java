package com.ss.android.ugc.aweme.detailpage.arch.components.module;

import X.AbstractC2239808jJ;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public abstract class BaseDetailModule extends QUIModule {
    public final Lazy a;

    public BaseDetailModule() {
        this(0);
    }

    public AbstractC2239808jJ LJIJ() {
        return null;
    }

    public int LJIJJLI() {
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return LJIIZILJ();
    }

    public final AbstractC2239808jJ LJIIZILJ() {
        return (AbstractC2239808jJ) this.a.getValue();
    }

    public /* synthetic */ BaseDetailModule(int i) {
        this(-1, null);
    }

    public BaseDetailModule(int i, ViewGroup.LayoutParams layoutParams) {
        super(i, layoutParams);
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 47));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LJIJJLI() != -1) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), LJIJJLI(), viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        return new View(context);
    }
}
