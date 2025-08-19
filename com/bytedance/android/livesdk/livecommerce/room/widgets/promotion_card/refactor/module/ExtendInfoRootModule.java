package com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.module;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.presenter.ExtendInfoRootPresenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes7.dex */
public final class ExtendInfoRootModule extends BaseUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ExtendInfoRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new ExtendInfoRootPresenter();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        if (this.b == null) {
            return null;
        }
        BaseUIModule[] baseUIModuleArr = new BaseUIModule[2];
        ExtendSmallCardUIModule extendSmallCardUIModule = new ExtendSmallCardUIModule();
        View view = this.a;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.psn);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        extendSmallCardUIModule.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        baseUIModuleArr[0] = extendSmallCardUIModule;
        ExtendContentUIModule extendContentUIModule = new ExtendContentUIModule();
        View view2 = this.a;
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.iy5);
        }
        extendContentUIModule.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        baseUIModuleArr[1] = extendContentUIModule;
        return CollectionsKt__CollectionsKt.listOf((Object[]) baseUIModuleArr);
    }
}
