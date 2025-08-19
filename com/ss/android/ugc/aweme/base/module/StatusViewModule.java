package com.ss.android.ugc.aweme.base.module;

import Y.ACListenerS62S0100000_25;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class StatusViewModule extends QUIModule {
    public final Fragment a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "StatusViewModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        final Fragment fragment = this.a;
        return new QFragmentPresenter(fragment) { // from class: X.0i0j
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment);
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
            public final void onBind(QModel qModel) {
                DmtStatusView dmtStatusView = (DmtStatusView) getQuery().find(R.id.zla).view();
                DmtStatusView.Builder builder = new DmtStatusView.Builder(dmtStatusView.getContext());
                builder.LJIIIZ(new DmtLoadingLayout(dmtStatusView.getContext()));
                DmtDefaultView dmtDefaultView = new DmtDefaultView(dmtStatusView.getContext(), null);
                DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(dmtDefaultView.getContext());
                builder2.title(R.string.__res_0x7f11b48d);
                builder2.desc(R.string.__res_0x7f11b489);
                builder2.LIZLLL(R.drawable.__res_0x7f0840bf);
                builder2.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS62S0100000_25(this, 11));
                builder2.needLimitedRefreshWhenFestival();
                dmtDefaultView.setStatus(builder2.build());
                builder.setErrorView(dmtDefaultView);
                DmtDefaultView dmtDefaultView2 = new DmtDefaultView(dmtStatusView.getContext(), null);
                DmtDefaultStatus.Builder builder3 = new DmtDefaultStatus.Builder(dmtDefaultView2.getContext());
                builder3.desc(R.string.__res_0x7f112b49);
                dmtDefaultView2.setStatus(builder3.build());
                builder.setEmptyView(dmtDefaultView2);
                dmtStatusView.setBuilder(builder);
                dmtStatusView.onColorModeChange(1);
                dmtStatusView.setUseScreenHeight(dmtStatusView.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f07070c));
                dmtStatusView.setForceDarkTheme(Boolean.TRUE);
                getQContext().vmOfFragment(AbstractC1161500gDp.class).getClass();
                throw null;
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatusViewModule(Fragment fragment) {
        super(R.id.ixq);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2616, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
