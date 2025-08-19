package com.ss.android.ugc.aweme.lvideo.theater.newui.module;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.exp.LvTheaterDynamicABExp;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.module.LVTheaterDynamicPageListModule;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.presenter.PageLoadDynamicUIPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.PageLoadUIPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.VideoTaskPresenter;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LVTheaterPageRootModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LVTheaterPageRootModule";
    }

    public LVTheaterPageRootModule() {
        super(-1, null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            qGroupPresenter2.add(new VideoTaskPresenter(fragment));
            if (LvTheaterDynamicABExp.LIZ()) {
                qGroupPresenter2.add(new PageLoadDynamicUIPresenter(fragment));
            } else {
                qGroupPresenter2.add(new PageLoadUIPresenter(fragment));
                return qGroupPresenter2;
            }
        }
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        QUIModule lVTheaterPageListModule;
        QUIModule[] qUIModuleArr = new QUIModule[4];
        qUIModuleArr[0] = new LVTheaterPageSkinModule();
        qUIModuleArr[1] = new LVTheaterPageBannerBgMaskModule();
        qUIModuleArr[2] = new LVTheaterPageTitleBarModule();
        if (LvTheaterDynamicABExp.LIZ()) {
            lVTheaterPageListModule = new LVTheaterDynamicPageListModule();
        } else {
            lVTheaterPageListModule = new LVTheaterPageListModule();
        }
        qUIModuleArr[3] = lVTheaterPageListModule;
        return CollectionsKt__CollectionsKt.listOf((Object[]) qUIModuleArr);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2381, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
