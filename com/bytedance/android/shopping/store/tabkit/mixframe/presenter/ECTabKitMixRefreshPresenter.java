package com.bytedance.android.shopping.store.tabkit.mixframe.presenter;

import X.C0DU9;
import X.C0NI3;
import X.C357840Dtj;
import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.legacy.StatusBarUtils;
import com.bytedance.android.shopping.store.tabkit.mixframe.MixFrameViewModel;
import com.bytedance.android.shopping.store.tabkit.mixframe.presenter.ECTabKitMixRefreshPresenter;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECTabKitMixRefreshPresenter extends QFragmentPresenter {
    public final Lazy a;
    public SmartRefreshLayout b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECTabKitMixRefreshPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS539S0200000_14(this, fragment, 118));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        this.b = (SmartRefreshLayout) getQuery().find(R.id.rjy).view();
        int statusBarHeight = StatusBarUtils.getStatusBarHeight(getFragment().getContext()) + C357840Dtj.LIZIZ(44);
        SmartRefreshLayout smartRefreshLayout = this.b;
        if (smartRefreshLayout != null) {
            C0DU9.LJ(smartRefreshLayout, false, 0, statusBarHeight, 0, 0);
        }
        Context context = getFragment().getContext();
        if (context != null) {
            C0NI3 c0ni3 = new C0NI3(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0ni3, new ViewGroup.LayoutParams(-1, -2));
            SmartRefreshLayout smartRefreshLayout2 = this.b;
            if (smartRefreshLayout2 != null) {
                smartRefreshLayout2.LIZ(c0ni3);
                smartRefreshLayout2.LIZIZ(false);
                smartRefreshLayout2.setEnableRefresh(true);
                smartRefreshLayout2.H0 = new OnRefreshListener() { // from class: X.0NKZ
                    @Override // com.scwang.smartrefresh.layout.listener.OnRefreshListener
                    public final void onRefresh(RefreshLayout it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        ECTabKitMixRefreshPresenter eCTabKitMixRefreshPresenter = this.a;
                        ((MixFrameViewModel) eCTabKitMixRefreshPresenter.a.getValue()).g = true;
                        ((MixFrameViewModel) eCTabKitMixRefreshPresenter.a.getValue()).h = 0L;
                        ((MixFrameViewModel) eCTabKitMixRefreshPresenter.a.getValue()).al1(new ALambdaS898S0100000_14(eCTabKitMixRefreshPresenter, 391), true);
                    }
                };
            }
        }
    }
}
