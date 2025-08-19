package com.ss.android.ugc.aweme.teen.commonfeed.more.ui;

import X.C2272808od;
import X.C2377609Df;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.teen.base.quick.container.TeenModule;
import com.ss.android.ugc.aweme.teen.commonfeed.more.ui.TeenClickMoreFragment;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class TeenClickMoreModule extends TeenModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "TeenClickMoreModule";
    }

    public TeenClickMoreModule() {
        super(null);
    }

    @Override // com.ss.android.ugc.aweme.teen.base.quick.container.TeenModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new C2272808od());
        qGroupPresenter.add(new C2377609Df() { // from class: X.08oi
            @Override // com.ss.android.ugc.aweme.kiwi.presenter.lifecycle.QLifecyclePresenter
            public final void onCreate(LifecycleOwner lifecycleOwner) {
                TeenClickMoreFragment teenClickMoreFragment;
                View view;
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Fragment fragment = QPresenterKt.getFragment(this);
                if ((fragment instanceof TeenClickMoreFragment) && (teenClickMoreFragment = (TeenClickMoreFragment) fragment) != null && (view = teenClickMoreFragment.getView()) != null) {
                    C2203208dP.LIZ(view, C2203208dP.LIZJ(new ALambdaS477S0200000_4(teenClickMoreFragment, this, 113)));
                }
            }
        });
        return qGroupPresenter;
    }
}
