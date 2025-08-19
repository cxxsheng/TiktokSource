package com.bytedance.android.window.shop.home.module;

import X.C610920Nqx;
import X.C611930Nsa;
import X.C611950Nsc;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.window.shop.home.presenter.ECWindowCroppedStyleAnimationPresenter;
import com.bytedance.android.window.shop.home.presenter.ECWindowCroppedStyleBackGroundPresenter;
import com.bytedance.android.window.shop.home.presenter.ECWindowCroppedStyleRootPresenter;
import com.bytedance.android.window.shop.home.presenter.ECWindowCroppedStyleRootPresenterV2;
import com.bytedance.android.window.shop.home.presenter.ECWindowDialogFloatLivePresenter;
import com.bytedance.android.window.shop.home.presenter.ECWindowDialogStyleRootPresenter;
import com.bytedance.android.window.shop.home.presenter.ECWindowDialogStyledBackgroundPresenter;
import com.bytedance.android.window.shop.home.presenter.ECWindowRootPresenter;
import com.bytedance.android.window.shop.home.presenter.ECWindowTopInfoBarPresenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECWindowRootModule extends ECWindowBaseModule {
    public final boolean b;
    public final boolean c;
    public final Function0<Integer> d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECWindowRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        if (this.b) {
            qGroupPresenter.add(new ECWindowDialogFloatLivePresenter());
            if (this.c) {
                qGroupPresenter.add(new ECWindowCroppedStyleRootPresenterV2());
                qGroupPresenter.add(new ECWindowCroppedStyleAnimationPresenter());
                qGroupPresenter.add(new ECWindowCroppedStyleBackGroundPresenter());
            } else {
                qGroupPresenter.add(new ECWindowDialogStyledBackgroundPresenter());
                qGroupPresenter.add(new ECWindowCroppedStyleRootPresenter());
            }
            qGroupPresenter.add(new ECWindowDialogStyleRootPresenter());
        } else {
            qGroupPresenter.add(new C611930Nsa());
            qGroupPresenter.add(new C611950Nsc());
            qGroupPresenter.add(new ECWindowRootPresenter());
        }
        qGroupPresenter.add(new ECWindowTopInfoBarPresenter());
        qGroupPresenter.add(new C610920Nqx());
        return qGroupPresenter;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        if (this.b) {
            arrayList.add(new ECWindowHeadInfoModule());
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIJJLI(), R.id.g3f);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            arrayList.add(new ECWindowSubTabsModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById));
            arrayList.add(new ECWindowTransparentPlaceHolderModule());
            arrayList.add(new ECWindowFloatGoTopModule(this.d));
            arrayList.add(new ECWindowFloatCartEntryModule(this.d));
            arrayList.add(new ECWindowFloatLayerModule());
            arrayList.add(new ECWindowLastSubModule(0));
            return arrayList;
        }
        arrayList.add(new ECWindowHeadInfoModule());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIJJLI(), R.id.g3f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        arrayList.add(new ECWindowSubTabsModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2));
        arrayList.add(new ECWindowHeaderLiveModule(this.d));
        arrayList.add(new ECWindowFloatGoTopModule(this.d));
        arrayList.add(new ECWindowFloatCartEntryModule(this.d));
        arrayList.add(new ECWindowFloatLayerModule());
        arrayList.add(new ECWindowLastSubModule(0));
        return arrayList;
    }

    @Override // com.bytedance.android.window.shop.home.module.ECWindowBaseModule
    public final View LJIIZILJ(ViewGroup viewGroup) {
        return LJIJJLI();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowRootModule(View rootView, Function0 getViewHeight, boolean z, boolean z2) {
        super((Object) null);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(getViewHeight, "getViewHeight");
        this.b = z;
        this.c = z2;
        this.d = getViewHeight;
        this.a = rootView;
    }
}
