package com.bytedance.android.shopping.store.home.module;

import X.C0NNO;
import X.C0NZ2;
import X.C598950NUk;
import X.C598970NUm;
import X.C600310NZq;
import X.C601220NbJ;
import X.C601240NbL;
import X.C601390Nba;
import X.C602260Ncz;
import X.InterfaceC603750NfO;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import com.bytedance.android.shopping.store.home.ECShopFollowBasePresenter;
import com.bytedance.android.shopping.store.home.presenter.ECShopAbilityPresenter;
import com.bytedance.android.shopping.store.home.presenter.ECShopAnimationPresenter;
import com.bytedance.android.shopping.store.home.presenter.ECShopAutoCollapsePresenter;
import com.bytedance.android.shopping.store.home.presenter.ECShopFloatLiveIndicatorModule;
import com.bytedance.android.shopping.store.home.presenter.ECShopTabKitCompatPresenter;
import com.bytedance.android.shopping.store.live.ECShopLiveTabPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import defpackage.ECShopBackgroundModuleV2;
import defpackage.ECShopTopBarModuleV2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopRootModule extends ECShopBaseModule {
    public final boolean c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECShopRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new C602260Ncz(this.a));
        qGroupPresenter.add(new ECShopFollowBasePresenter(this.a));
        qGroupPresenter.add(new C600310NZq(this.a));
        qGroupPresenter.add(new C598950NUk(this.a));
        qGroupPresenter.add(new C0NNO(this.a));
        qGroupPresenter.add(new C598970NUm(this.a));
        qGroupPresenter.add(new ECShopAutoCollapsePresenter(this.a));
        qGroupPresenter.add(new ECShopAbilityPresenter(this.a));
        ActivityResultCaller activityResultCaller = this.a;
        Intrinsics.checkNotNull(activityResultCaller, "null cannot be cast to non-null type com.bytedance.android.shopping.store.tabkit.ITabKitFragment");
        qGroupPresenter.add(new C601390Nba((InterfaceC603750NfO) activityResultCaller));
        qGroupPresenter.add(new ECShopTabKitCompatPresenter((InterfaceC603750NfO) this.a));
        qGroupPresenter.add(new C601240NbL(this.a));
        if (this.c) {
            qGroupPresenter.add(new C0NZ2(this.a));
        } else {
            qGroupPresenter.add(new ECShopLiveTabPresenter(this.a));
        }
        qGroupPresenter.add(new C601220NbJ(this.a));
        qGroupPresenter.add(new ECShopAnimationPresenter(this.a));
        return qGroupPresenter;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ECShopBackgroundModuleV2(this.a));
        arrayList.add(new ECShopBackgroundModuleBrand(this.a));
        if (this.c) {
            arrayList.add(new ECShopInfoBackgroundModule(this.a));
        }
        arrayList.add(new ECShopTopBarModuleV2(this.a));
        arrayList.add(new ECShopInfoGroupModule(this.a));
        if (!this.c) {
            arrayList.add(new ECShopHeaderLiveModule(this.a));
            arrayList.add(new ECShopHeaderVideoModule(this.a));
        }
        arrayList.add(new ECShopFloatCartEntryModule(this.a));
        arrayList.add(new ECShopFloatGoTopAndSlideGroupModule(this.a));
        arrayList.add(new ECShopTopMarqueeModule(this.a));
        arrayList.add(new ECShopFloatLiveIndicatorModule(this.a));
        arrayList.add(new ECShopFloatLynxModule(this.a));
        return arrayList;
    }

    @Override // com.bytedance.android.shopping.store.home.module.ECShopBaseModule
    public final View LJIIZILJ(ViewGroup viewGroup) {
        View view = this.b;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            return null;
        }
        return view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECShopRootModule(View rootView, Fragment fragment, boolean z) {
        super(-1, fragment);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.c = z;
        this.b = rootView;
    }
}
