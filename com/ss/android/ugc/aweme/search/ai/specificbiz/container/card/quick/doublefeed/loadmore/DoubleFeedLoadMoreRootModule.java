package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.doublefeed.loadmore;

import X.C1207240hPb;
import X.C1208670hRu;
import X.C1208780hS5;
import X.C1208790hS6;
import X.C1209010hSS;
import X.C939003ez;
import X.InterfaceC1208760hS3;
import X.InterfaceC937303ei;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.BaseAiCardModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.doublefeed.loadmore.presenter.AiDoubleFeedLoadMoreMobPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.doublefeed.loadmore.presenter.AiDoubleFeedLoadMorePresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DoubleFeedLoadMoreRootModule extends BaseAiCardModule {
    public final AiContainerScene a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DoubleFeedLoadMoreRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new AiDoubleFeedLoadMorePresenter());
        qGroupPresenter2.add(new AiDoubleFeedLoadMoreMobPresenter());
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        int i;
        C1208670hRu c1208670hRu = new C1208670hRu(new InterfaceC1208760hS3<C1207240hPb<C1208790hS6>, C1209010hSS>() { // from class: X.0hS0
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1208760hS3
            public final Object LIZ(Object obj) {
                C1207240hPb sourceModel = (C1207240hPb) obj;
                Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
                return new C1209010hSS((C1208790hS6) sourceModel.c);
            }
        });
        int i2 = C939003ez.LIZ[this.a.ordinal()];
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            i = R.layout.__res_0x7f0d2fa9;
        } else {
            i = R.layout.__res_0x7f0d2fa8;
        }
        return CollectionsKt__CollectionsJVMKt.listOf(new AiDoubleFeedLoadMoreComponentModule(c1208670hRu, new C1208780hS5(i)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoubleFeedLoadMoreRootModule(AiContainerScene aiContainerScene, InterfaceC937303ei interfaceC937303ei) {
        super(0, 3);
        Intrinsics.checkNotNullParameter(aiContainerScene, "aiContainerScene");
        this.a = aiContainerScene;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2f0e, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
