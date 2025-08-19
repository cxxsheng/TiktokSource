package com.ss.android.ugc.aweme.search.visualsearch.container.quick.module;

import X.C2252408lL;
import X.C901003Xh;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class VisualCardBottomModule extends QUIModule {
    public final List<QUIModule> a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "VisualCardBottomModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new C2252408lL());
        return qGroupPresenter;
    }

    public VisualCardBottomModule() {
        super(R.id.c4n);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new VisualCardAvatarModule());
        arrayList.add(new VisualCardAuthorNameModule());
        arrayList.add(new VisualCardDiggModule());
        this.a = arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d30c7, viewGroup, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setPadding((int) C901003Xh.LIZ(8.0f), (int) C901003Xh.LIZ(8.0f), (int) C901003Xh.LIZ(8.0f), 0);
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        return new View(context);
    }
}
