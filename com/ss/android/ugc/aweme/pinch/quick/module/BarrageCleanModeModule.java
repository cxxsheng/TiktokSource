package com.ss.android.ugc.aweme.pinch.quick.module;

import X.AbstractC825070WIc;
import X.C0WQL;
import Y.AObjectS158S0100000_20;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class BarrageCleanModeModule extends QUIModule {
    public final C0WQL a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "BarrageCleanModeModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0WQL] */
    public BarrageCleanModeModule(final View view) {
        super(-1);
        this.a = new AbstractC825070WIc(view) { // from class: X.0WQL
            public final ViewGroup r;
            public ViewGroup s;

            {
                ViewGroup viewGroup;
                if (view != null) {
                    viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iex);
                } else {
                    viewGroup = null;
                }
                this.r = viewGroup;
            }

            @Override // X.C818380Vwn
            public final void initView(View rootView) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                this.s = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.dum);
            }

            @Override // X.C818380Vwn, X.C818150VwQ
            public final void observeVM(Fragment fragment) {
                QLiveData<String> qLiveData;
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                super.observeVM(fragment);
                FeedItemFragmentVM feedItemFragmentVM = this.e;
                if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.p) != null) {
                    qLiveData.observe(fragment, new AObjectS158S0100000_20(this, 72));
                }
            }

            @Override // X.C818380Vwn
            public final void bind(VideoItemParams videoItemParams) {
                View view2;
                int[] iArr = new int[2];
                ViewGroup viewGroup = this.r;
                if (viewGroup != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewGroup, iArr);
                }
                int[] iArr2 = new int[2];
                ViewGroup viewGroup2 = this.s;
                if (viewGroup2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewGroup2, iArr2);
                }
                ViewGroup viewGroup3 = this.r;
                if (viewGroup3 != null && (view2 = (View) CollectionsKt___CollectionsKt.firstOrNull(new C02W0(viewGroup3))) != null) {
                    V(view2, this.s);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d109b, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
