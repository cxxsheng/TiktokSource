package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.error;

import X.C1207240hPb;
import X.C1208610hRo;
import X.C1208660hRt;
import X.C1208670hRu;
import X.InterfaceC1208760hS3;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.error.AiErrorComponentModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.BaseAiCardModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AiErrorRootModule extends BaseAiCardModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "AiErrorRootModule";
    }

    public AiErrorRootModule() {
        super(0, 3);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new AiErrorPresenter());
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return CollectionsKt__CollectionsJVMKt.listOf(new AiErrorComponentModule(new C1208670hRu(new InterfaceC1208760hS3<C1207240hPb<AiCardClientDataHolder>, C1208610hRo>() { // from class: X.0hRU
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1208760hS3
            public final Object LIZ(Object obj) {
                Integer numValueOf;
                final C1207240hPb sourceModel = (C1207240hPb) obj;
                Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
                AiCardClientDataHolder aiCardClientDataHolder = (AiCardClientDataHolder) sourceModel.c;
                if (aiCardClientDataHolder != null) {
                    numValueOf = Integer.valueOf(aiCardClientDataHolder.a);
                } else {
                    numValueOf = null;
                }
                return new C1208610hRo(numValueOf, "网络错误，请检查后重试", sourceModel.k, new InterfaceC1209260hSr() { // from class: X.0hRd
                    @Override // X.InterfaceC1209260hSr
                    public final boolean needShow() {
                        return true;
                    }

                    @Override // X.InterfaceC1209260hSr
                    public final boolean LIZ() {
                        C1207240hPb<AiCardClientDataHolder> c1207240hPb = sourceModel;
                        InterfaceC1207480hPz interfaceC1207480hPz = c1207240hPb.g;
                        if (interfaceC1207480hPz != null && interfaceC1207480hPz.LJIILJJIL(c1207240hPb.c, true)) {
                            return true;
                        }
                        return false;
                    }
                });
            }
        }), new C1208660hRt(0), -1));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2f0e, viewGroup, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ViewGroup.LayoutParams(-1, -2));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "apply(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
