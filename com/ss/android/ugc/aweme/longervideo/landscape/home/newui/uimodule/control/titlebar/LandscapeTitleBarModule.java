package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.titlebar;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.common.LandscapeVisibilityQUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeLayoutUIOpt;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.cocreator.CoCreatorInfoModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.cocreator.JxCoCreatorInfoModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.titlebar.DanmakuTitleCountModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.titlebar.PhoneInfoModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.titlebar.UserInfoModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LandscapeTitleBarModule extends LandscapeVisibilityQUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeTitleBarModule";
    }

    public LandscapeTitleBarModule() {
        super(R.id.p79, 2);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        return new LandscapeTitleBarPresenter(fragment);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        QUIModule coCreatorInfoModule;
        QUIModule[] qUIModuleArr = new QUIModule[8];
        qUIModuleArr[0] = new PhoneInfoModule();
        qUIModuleArr[1] = new LandscapeArrowBackModule();
        qUIModuleArr[2] = new LandscapePaymentTagModule();
        qUIModuleArr[3] = new LandscapeTitleFunctionModule();
        qUIModuleArr[4] = new VideoDescModule2();
        qUIModuleArr[5] = new UserInfoModule();
        if (LandscapeLayoutUIOpt.LIZLLL()) {
            coCreatorInfoModule = new JxCoCreatorInfoModule();
        } else {
            coCreatorInfoModule = new CoCreatorInfoModule();
        }
        qUIModuleArr[6] = coCreatorInfoModule;
        qUIModuleArr[7] = new DanmakuTitleCountModule();
        return CollectionsKt__CollectionsKt.listOf((Object[]) qUIModuleArr);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (LandscapeLayoutUIOpt.LIZJ()) {
            i = R.layout.__res_0x7f0d233c;
        } else {
            i = R.layout.__res_0x7f0d233b;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
