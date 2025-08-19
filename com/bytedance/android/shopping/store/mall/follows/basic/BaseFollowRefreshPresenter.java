package com.bytedance.android.shopping.store.mall.follows.basic;

import X.C0NI3;
import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.bytedance.android.shopping.store.mall.follows.basic.BaseFollowRefreshPresenter;
import com.bytedance.android.shopping.store.mall.follows.basic.BaseFollowStoreViewModel;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class BaseFollowRefreshPresenter<T extends BaseFollowStoreViewModel> extends QFragmentPresenter {
    public final Class<T> a;
    public final boolean b;
    public final Lazy c;
    public SmartRefreshLayout d;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        this.d = (SmartRefreshLayout) getQuery().find(R.id.rjy).view();
        Context context = getFragment().getContext();
        if (context != null) {
            C0NI3 c0ni3 = new C0NI3(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0ni3, new ViewGroup.LayoutParams(-1, -2));
            SmartRefreshLayout smartRefreshLayout = this.d;
            if (smartRefreshLayout != null) {
                smartRefreshLayout.LIZ(c0ni3);
                smartRefreshLayout.LIZIZ(false);
                smartRefreshLayout.setEnableRefresh(this.b);
                smartRefreshLayout.H0 = new OnRefreshListener(this) { // from class: X.0NKB
                    public final /* synthetic */ BaseFollowRefreshPresenter<BaseFollowStoreViewModel> a;

                    {
                        this.a = this;
                    }

                    @Override // com.scwang.smartrefresh.layout.listener.OnRefreshListener
                    public final void onRefresh(RefreshLayout it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        BaseFollowRefreshPresenter<BaseFollowStoreViewModel> baseFollowRefreshPresenter = this.a;
                        baseFollowRefreshPresenter.LLJJL(true, false);
                        BaseFollowStoreViewModel.el1((BaseFollowStoreViewModel) baseFollowRefreshPresenter.c.getValue(), LoadStatus.Refresh, null, false, new ALambdaS898S0100000_14(baseFollowRefreshPresenter, (BaseFollowRefreshPresenter<BaseFollowStoreViewModel>) 329), 6);
                    }
                };
            }
        }
    }

    public final void LLJJL(boolean z, boolean z2) {
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str2 = ((BaseFollowStoreViewModel) this.c.getValue()).j;
        Pair[] pairArr = new Pair[1];
        if (z) {
            str = "refresh_start";
        } else if (z2) {
            str = "refresh_success";
        } else {
            str = "refresh_failed";
        }
        pairArr[0] = TuplesKt.to("refresh_status", str);
        ECEventCenter.enqueueEvent(new ECEvent(jCurrentTimeMillis, "ec.shop.refresh", str2, MapsKt__MapsKt.mutableMapOf(pairArr), false, false));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseFollowRefreshPresenter(Fragment fragment, Class<T> vmClazz, boolean z) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(vmClazz, "vmClazz");
        this.a = vmClazz;
        this.b = z;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS539S0200000_14(fragment, (Fragment) this, 110));
    }
}
