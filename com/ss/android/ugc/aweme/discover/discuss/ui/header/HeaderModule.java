package com.ss.android.ugc.aweme.discover.discuss.ui.header;

import X.C863870Xny;
import X.C863900Xo1;
import X.C873750Y9i;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.discuss.ui.base.BaseModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class HeaderModule extends BaseModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "HeaderModule";
    }

    public HeaderModule() {
        super(0);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        C873750Y9i c873750Y9i = new C873750Y9i();
        c873750Y9i.b = new ALambdaS494S0200000_21(c873750Y9i, this, 19);
        qGroupPresenter2.add(c873750Y9i);
        qGroupPresenter2.add(new C863870Xny());
        qGroupPresenter2.add(new C863900Xo1());
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d31f1);
    }
}
