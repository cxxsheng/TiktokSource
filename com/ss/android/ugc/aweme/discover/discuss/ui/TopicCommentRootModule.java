package com.ss.android.ugc.aweme.discover.discuss.ui;

import X.C873770Y9k;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.discuss.ui.base.BaseModule;
import com.ss.android.ugc.aweme.discover.discuss.ui.content.ContentModule;
import com.ss.android.ugc.aweme.discover.discuss.ui.footer.FooterModule;
import com.ss.android.ugc.aweme.discover.discuss.ui.header.HeaderModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class TopicCommentRootModule extends BaseModule {
    public final View a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "TopicCommentRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C873770Y9k(this.a);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new HeaderModule());
        arrayList.add(new ContentModule());
        arrayList.add(new FooterModule());
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopicCommentRootModule(View rootView) {
        super(0);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id._02k_res_0x7f0aaff8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
