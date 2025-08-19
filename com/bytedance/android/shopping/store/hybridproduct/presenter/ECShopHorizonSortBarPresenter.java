package com.bytedance.android.shopping.store.hybridproduct.presenter;

import X.C0NR3;
import X.C0NRF;
import X.C337620D5h;
import Y.AObjectS152S0100000_14;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.shopping.store.hybridproduct.ECShopHybridProductViewModel;
import com.bytedance.android.shopping.store.tabkit.ExtensionsKt;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopHorizonSortBarPresenter extends QFragmentPresenter implements View.OnClickListener {
    public final ECStoreViewModel a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public boolean g;
    public C0NRF h;
    public boolean i;
    public boolean j;
    public String k;
    public boolean l;

    public final TextView LLJLIL() {
        return (TextView) this.e.getValue();
    }

    public final ECShopHybridProductViewModel LLJLILLLLZIIL() {
        return (ECShopHybridProductViewModel) this.b.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        LLJLILLLLZIIL().y.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 229), false);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LLJL(this, view);
        } else {
            OperateMonitor.onClick(view, ECShopHorizonSortBarPresenter.class.getName());
            LLJL(this, view);
        }
    }

    public final void LLJJL(C0NR3 c0nr3) {
        if (c0nr3.LIZJ() != null) {
            ExtensionsKt.LJ(ImageHelper.INSTANCE, (GenericDraweeView) this.d.getValue(), c0nr3.LIZJ());
            ((ImageView) this.d.getValue()).setVisibility(0);
        } else {
            ((ImageView) this.d.getValue()).setVisibility(8);
        }
        if (C337620D5h.LIZJ(c0nr3.LJ())) {
            LLJLIL().setText(c0nr3.LJ());
            ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
            String strLJFF = c0nr3.LJFF();
            eCColorUtils.getClass();
            Integer numLIZIZ = ECColorUtils.LIZIZ(strLJFF);
            if (numLIZIZ != null) {
                LLJLIL().setTextColor(numLIZIZ.intValue());
            }
            LLJLIL().setVisibility(0);
            return;
        }
        LLJLIL().setVisibility(8);
    }

    public final void LLJZ(String str, Map<String, ? extends Object> map) {
        ECShopHybridProductViewModel eCShopHybridProductViewModelLLJLILLLLZIIL = LLJLILLLLZIIL();
        PageFinder pageFinderVia = PageFinder.via(getFragment());
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        eCShopHybridProductViewModelLLJLILLLLZIIL.doAnyEventActionWithBtm("a1.b6269.c2429.d0", pageFinderVia, str, map, TuplesKt.to("module_name", "shop_filter"));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECShopHorizonSortBarPresenter(Fragment fragment, ECStoreViewModel storeViewModel) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(storeViewModel, "storeViewModel");
        this.a = storeViewModel;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 455));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 454));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 452));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 55));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 453));
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LLJL(com.bytedance.android.shopping.store.hybridproduct.presenter.ECShopHorizonSortBarPresenter r14, android.view.View r15) {
        /*
            Method dump skipped, instructions count: 749
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.hybridproduct.presenter.ECShopHorizonSortBarPresenter.LLJL(com.bytedance.android.shopping.store.hybridproduct.presenter.ECShopHorizonSortBarPresenter, android.view.View):void");
    }

    public final void LLJLLL(String str, String str2, String str3) {
        LLJLILLLLZIIL().doEventAction("click_ecommerce_store_sort", TuplesKt.to("tab_name", "products"), TuplesKt.to("order_type", str), TuplesKt.to("click_type", str2), TuplesKt.to("order_ascending", str3));
    }
}
