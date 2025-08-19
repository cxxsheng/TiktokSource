package com.ss.android.ugc.aweme.o.oplayer.modules.render;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class ORenderViewModule extends QUIModule {
    public final int a;
    public final DClientConfig b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ORenderViewModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        List list = (List) ((LinkedHashMap) this.b.LIZLLL).get(ORenderViewModule.class);
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        DClientConfig dClientConfig = this.b;
        qGroupPresenter2.add(new ORenderViewPresenter(dClientConfig.LJIIIZ, dClientConfig.LJIILJJIL, dClientConfig));
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                qGroupPresenter2.add((QIPresenter) it.next());
            }
        }
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return this.b.LJIILJJIL.LIZLLL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ORenderViewModule(DClientConfig config) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = R.id.sm7;
        this.b = config;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(context, "context");
        if (viewGroup == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, this.a)) == null) {
            return new FrameLayout(context);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
