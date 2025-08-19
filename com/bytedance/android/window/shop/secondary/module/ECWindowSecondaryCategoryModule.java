package com.bytedance.android.window.shop.secondary.module;

import X.C609930NpM;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.window.shop.home.module.ECWindowBaseModule;
import com.bytedance.android.window.shop.home.module.ECWindowFloatCartEntryModule;
import com.bytedance.android.window.shop.home.module.ECWindowFloatGoTopModule;
import com.bytedance.android.window.shop.secondary.presenter.ECWindowCategoryPageHeadPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECWindowSecondaryCategoryModule extends ECWindowBaseModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECWindowSecondaryCategoryModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new ECWindowCategoryPageHeadPresenter());
        qGroupPresenter.add(new C609930NpM());
        return qGroupPresenter;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ECWindowFloatGoTopModule(AFLambdaS311S0000000_14.get$arr$(498)));
        arrayList.add(new ECWindowFloatCartEntryModule(AFLambdaS311S0000000_14.get$arr$(499)));
        return arrayList;
    }

    @Override // com.bytedance.android.window.shop.home.module.ECWindowBaseModule
    public final View LJIIZILJ(ViewGroup viewGroup) {
        return LJIJJLI();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowSecondaryCategoryModule(View rootView) {
        super((Object) null);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
    }
}
