package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.rs;

import X.C1008303qA;
import X.C1008403qB;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.BaseAiCardModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AiRSItemModule extends BaseAiCardModule {
    public final C1008403qB a;
    public final C1008303qA b;
    public final int c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "AiRSItemModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new RSItemPresenter(this.a, this.b, this.c);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2f16, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiRSItemModule(C1008403qB data, C1008303qA c1008303qA, int i) {
        super(0, 3);
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = data;
        this.b = c1008303qA;
        this.c = i;
    }
}
