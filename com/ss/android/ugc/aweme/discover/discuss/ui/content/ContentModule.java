package com.ss.android.ugc.aweme.discover.discuss.ui.content;

import X.C873760Y9j;
import X.C873800Y9n;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.discuss.ui.base.BaseModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ContentModule extends BaseModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ContentModule";
    }

    public ContentModule() {
        super(0);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new C873760Y9j());
        DescPresenter descPresenter = new DescPresenter();
        descPresenter.b = new ALambdaS905S0100000_21(descPresenter, 47);
        qGroupPresenter2.add(descPresenter);
        C873800Y9n c873800Y9n = new C873800Y9n();
        c873800Y9n.b = new ALambdaS905S0100000_21(c873800Y9n, 48);
        qGroupPresenter2.add(c873800Y9n);
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d3137);
    }
}
