package com.bytedance.android.shopping.store.home.module.white;

import X.C0NNS;
import X.C0NVM;
import X.C0NZ3;
import X.C598340NSb;
import X.C598970NUm;
import X.C600320NZr;
import X.C601240NbL;
import X.C602250Ncy;
import X.InterfaceC603750NfO;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import com.bytedance.android.shopping.store.home.ECShopFollowBasePresenter;
import com.bytedance.android.shopping.store.home.api.ShopType;
import com.bytedance.android.shopping.store.home.module.ECShopBaseModule;
import com.bytedance.android.shopping.store.home.module.ECShopFloatCartEntryModule;
import com.bytedance.android.shopping.store.home.module.ECShopFloatGoTopAndSlideGroupModule;
import com.bytedance.android.shopping.store.home.module.ECShopFloatLynxModule;
import com.bytedance.android.shopping.store.home.module.ECShopHeaderContainerModule;
import com.bytedance.android.shopping.store.home.module.ECShopTopMarqueeModule;
import com.bytedance.android.shopping.store.home.presenter.ECShopAbilityPresenter;
import com.bytedance.android.shopping.store.home.presenter.ECShopAutoCollapsePresenter;
import com.bytedance.android.shopping.store.home.presenter.ECShopTabKitCompatPresenter;
import com.bytedance.android.shopping.store.home.presenter.white.ECShopTopTabPresenterWhite;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopRootModuleWhite extends ECShopBaseModule {
    public final boolean c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECShopRootModuleWhite";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ECShopBackgroundModuleWhite(this.a, ShopType.WHITE_BRAND.getType()));
        arrayList.add(new ECShopTopBarModuleWhite(this.a));
        if (!this.c) {
            arrayList.add(new ECShopHeaderContainerModule(this.a));
        }
        arrayList.add(new ECShopFloatCartEntryModule(this.a));
        arrayList.add(new ECShopFloatGoTopAndSlideGroupModule(this.a));
        arrayList.add(new ECShopTopMarqueeModule(this.a));
        arrayList.add(new ECShopFloatLynxModule(this.a));
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new C602250Ncy(this.a));
        qGroupPresenter.add(new C600320NZr(this.a));
        qGroupPresenter.add(new ECShopFollowBasePresenter(this.a));
        qGroupPresenter.add(new C0NNS(this.a));
        qGroupPresenter.add(new C598970NUm(this.a));
        qGroupPresenter.add(new C0NVM(this.a));
        qGroupPresenter.add(new ECShopAutoCollapsePresenter(this.a));
        qGroupPresenter.add(new ECShopAbilityPresenter(this.a));
        qGroupPresenter.add(new C601240NbL(this.a));
        ActivityResultCaller activityResultCaller = this.a;
        Intrinsics.checkNotNull(activityResultCaller, "null cannot be cast to non-null type com.bytedance.android.shopping.store.tabkit.ITabKitFragment");
        qGroupPresenter.add(new C598340NSb((InterfaceC603750NfO) activityResultCaller));
        ActivityResultCaller activityResultCaller2 = this.a;
        Intrinsics.checkNotNull(activityResultCaller2, "null cannot be cast to non-null type com.bytedance.android.shopping.store.tabkit.ITabKitFragment");
        qGroupPresenter.add(new ECShopTopTabPresenterWhite((InterfaceC603750NfO) activityResultCaller2));
        qGroupPresenter.add(new ECShopTabKitCompatPresenter((InterfaceC603750NfO) this.a));
        if (this.c) {
            qGroupPresenter.add(new C0NZ3(this.a));
        }
        return qGroupPresenter;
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
    public ECShopRootModuleWhite(View rootView, Fragment fragment, boolean z) {
        super(-1, fragment);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.c = z;
        this.b = rootView;
    }
}
