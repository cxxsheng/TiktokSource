package com.ss.android.ugc.aweme.searcharticle.detail.uimodule;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ArticleStatusBarUIModule extends BaseQUIModule {
    @Override // com.ss.android.ugc.aweme.searcharticle.detail.uimodule.BaseQUIModule
    public final int LJIIZILJ() {
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ArticleStatusBarUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    public ArticleStatusBarUIModule() {
        super(R.id.a4_);
    }

    @Override // com.ss.android.ugc.aweme.searcharticle.detail.uimodule.BaseQUIModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = new View(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(-1, StatusBarUtils.getStatusBarHeight(context)));
        return view;
    }
}
