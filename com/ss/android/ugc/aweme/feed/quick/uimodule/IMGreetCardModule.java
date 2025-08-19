package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.InterfaceC1675940tbZ;
import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.AbsACTContentModule;
import com.ss.android.ugc.aweme.feed.quick.presenter.IMGreetCardPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class IMGreetCardModule extends AbsACTContentModule {
    public final Function1<Context, View> c;
    public IMGreetCardPresenter d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "IMGreetCardModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        IMGreetCardPresenter iMGreetCardPresenter = new IMGreetCardPresenter();
        this.d = iMGreetCardPresenter;
        return iMGreetCardPresenter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public IMGreetCardModule(Function1<? super Context, ? extends View> pagerViewProvider) {
        Intrinsics.checkNotNullParameter(pagerViewProvider, "pagerViewProvider");
        this.c = pagerViewProvider;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.quick.AbsACTContentModule
    public final View LJIIZILJ(Context context) {
        InterfaceC1675940tbZ interfaceC1675940tbZ;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInvoke = this.c.invoke(context);
        IMGreetCardPresenter iMGreetCardPresenter = this.d;
        if (iMGreetCardPresenter != null) {
            if (viewInvoke instanceof InterfaceC1675940tbZ) {
                interfaceC1675940tbZ = (InterfaceC1675940tbZ) viewInvoke;
            } else {
                interfaceC1675940tbZ = null;
            }
            iMGreetCardPresenter.c = interfaceC1675940tbZ;
        }
        return viewInvoke;
    }
}
