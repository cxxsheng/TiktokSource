package com.bytedance.android.shopping.store.shopfeed.presenter;

import X.C0NLQ;
import X.C0NMG;
import X.C0NMH;
import X.C0NMI;
import X.C0NMO;
import X.C613810Nvc;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.bytedance.android.ec.store.status.LazyStatusView;
import com.bytedance.android.shopping.store.shopfeed.ShopFeedParam;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class BaseShopFeedStatusPresenter extends QPresenter {
    public final Fragment a;
    public final Lazy b;
    public FrameLayout c;
    public final Lazy d;

    public final LazyStatusView U() {
        return (LazyStatusView) this.d.getValue();
    }

    public final C613810Nvc V() {
        return (C613810Nvc) this.b.getValue();
    }

    public View T(LazyStatusView root) {
        Intrinsics.checkNotNullParameter(root, "root");
        return PluginResourcesKt.inflate(getQContext().context(), R.layout.__res_0x7f0d0e49, root, false);
    }

    public BaseShopFeedStatusPresenter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 519));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 518));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        FrameLayout frameLayout = (FrameLayout) C0NMO.LIZ(getQuery().find(R.id.x8n));
        Integer tabType = null;
        if (frameLayout != null) {
            frameLayout.addView(U());
        } else {
            frameLayout = null;
        }
        this.c = frameLayout;
        U().setCreators(MapsKt__MapsKt.mapOf(TuplesKt.to(C0NMH.LIZ, new C0NLQ(6, new ALambdaS845S0100000_14(this, 515), null)), TuplesKt.to(C0NMG.LIZ, new C0NLQ(6, new ALambdaS845S0100000_14(this, 516), null)), TuplesKt.to(C0NMI.LIZ, new C0NLQ(6, new ALambdaS845S0100000_14(this, 517), null))));
        ShopFeedParam shopFeedParam = V().c;
        if (shopFeedParam != null) {
            tabType = shopFeedParam.getTabType();
        }
        final Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("tab_type", tabType));
        V().e.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new Observer() { // from class: X.0NMJ
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                long jLongValue;
                LoadStatus loadStatus = (LoadStatus) obj;
                Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
                long jCurrentTimeMillis = System.currentTimeMillis();
                Long l = this.a.V().d;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                long j = jCurrentTimeMillis - jLongValue;
                int i = C596660NLp.LIZ[loadStatus.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                FrameLayout frameLayout2 = this.a.c;
                                if (frameLayout2 != null) {
                                    frameLayout2.setVisibility(8);
                                }
                                this.a.V().doAnyEventAction("shop_feed_show_first_lynx_card", mapMapOf, TuplesKt.to("status", "undefined"), TuplesKt.to("cost_time", Long.valueOf(j)));
                                return;
                            }
                            FrameLayout frameLayout3 = this.a.c;
                            if (frameLayout3 != null) {
                                frameLayout3.setVisibility(0);
                            }
                            this.a.U().LIZIZ(C0NMG.LIZ);
                            this.a.V().doAnyEventAction("shop_feed_show_first_lynx_card", mapMapOf, TuplesKt.to("status", "empty"), TuplesKt.to("cost_time", Long.valueOf(j)));
                            return;
                        }
                        FrameLayout frameLayout4 = this.a.c;
                        if (frameLayout4 != null) {
                            frameLayout4.setVisibility(0);
                        }
                        this.a.U().LIZIZ(C0NMH.LIZ);
                        this.a.V().doAnyEventAction("shop_feed_show_first_lynx_card", mapMapOf, TuplesKt.to("status", "error"), TuplesKt.to("cost_time", Long.valueOf(j)));
                        return;
                    }
                    FrameLayout frameLayout5 = this.a.c;
                    if (frameLayout5 != null) {
                        frameLayout5.setVisibility(8);
                    }
                    this.a.V().doAnyEventAction("shop_feed_show_first_lynx_card", mapMapOf, TuplesKt.to("status", "success"), TuplesKt.to("cost_time", Long.valueOf(j)));
                    return;
                }
                FrameLayout frameLayout6 = this.a.c;
                if (frameLayout6 != null) {
                    frameLayout6.setVisibility(0);
                }
                this.a.U().LIZIZ(C0NMI.LIZ);
            }
        });
    }
}
