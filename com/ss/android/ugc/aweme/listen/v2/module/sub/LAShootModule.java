package com.ss.android.ugc.aweme.listen.v2.module.sub;

import X.C1348220l4z;
import X.C1348550l5W;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.listen.v2.module.root.RootType;
import com.ss.android.ugc.aweme.listen.v2.presenter.compilation.LACompilationShootPresenter;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class LAShootModule extends QUIModule {
    public final Fragment a;
    public final RootType b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LAShootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        int i = C1348550l5W.LIZ[this.b.ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3) {
                qGroupPresenter.add(R.id.n5e, new LACompilationShootPresenter(this.a));
                return qGroupPresenter;
            }
            throw new NoWhenBranchMatchedException();
        }
        qGroupPresenter.add(R.id.n5e, new C1348220l4z(this.a));
        return qGroupPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LAShootModule(Fragment fragment, RootType rootType) {
        super(R.id.n5d);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(rootType, "rootType");
        this.a = fragment;
        this.b = rootType;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d21d1, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
