package com.ss.android.ugc.aweme.o.oplayer.modules.live;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.o.oplayer.client.live.DLiveAbility;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.o.oplayer.internal.DBaseViewAbility;
import com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class OLiveModule extends QUIModule {
    public final int a;
    public final DClientConfig b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "OLiveModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new OBasePlayerPresenter() { // from class: X.0toS
            @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onUnBind() {
                this.a = null;
            }

            @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                DBaseViewAbility dBaseViewAbility;
                super.onBind(qModel);
                if (!(qModel instanceof C0Y56)) {
                    return;
                }
                InterfaceC1684230tow interfaceC1684230tow = this.a;
                InterfaceC1684020tob live = null;
                if (interfaceC1684230tow != null) {
                    live = interfaceC1684230tow.getLive();
                }
                if ((live instanceof DLiveAbility) && (dBaseViewAbility = (DBaseViewAbility) live) != null) {
                    View view = getView();
                    Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.FrameLayout");
                    dBaseViewAbility.LJLLJ(view);
                }
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OLiveModule(DClientConfig config) {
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
