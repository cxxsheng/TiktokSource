package com.bytedance.android.window.shop.holder.presenter;

import X.C345000DXr;
import X.C608250Nme;
import X.C608260Nmf;
import Y.ACListenerS51S0100000_14;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.arch.viewmodel.BaseViewModel;
import com.bytedance.android.window.shop.home.ECWindowParam;
import com.bytedance.android.window.shop.home.tab.WindowTabEventReporter;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowProductStoreEntryPresenter extends QPresenter {
    public C608260Nmf d;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 612));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 616));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 613));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 615));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 614));

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.bytedance.android.window.shop.repository.tab.entity.WindowStoreEntranceVO");
        C608260Nmf c608260Nmf = (C608260Nmf) qModel;
        this.f.getValue();
        View view = (View) this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(view, "<get-navigator>(...)");
        C345000DXr.LIZJ(view, true);
        Integer num = c608260Nmf.k;
        if (num != null) {
            ((TextView) this.a.getValue()).setText(getQContext().context().getString(R.string.__res_0x7f112922, Integer.valueOf(num.intValue())));
        }
        String str = c608260Nmf.j;
        if (str != null) {
            ((TextView) this.b.getValue()).setText(str);
        }
        this.d = c608260Nmf;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.c.getValue(), new ACListenerS51S0100000_14(this, 30));
    }

    public final void T(WindowTabEventReporter.EventType type) {
        String str;
        BaseViewModel reporter = (BaseViewModel) this.e.getValue();
        ECWindowParam shopParam = ((ECWindowViewModel) this.e.getValue()).i;
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        Intrinsics.checkNotNullParameter(shopParam, "shopParam");
        Intrinsics.checkNotNullParameter(type, "type");
        Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI"), TuplesKt.to("entrance_location", "store_page_bottom"), TuplesKt.to("store_type", shopParam.getStoreSourcePage()), TuplesKt.to("store_source_method", shopParam.getStoreSourceMethod()), TuplesKt.to("store_group_type", shopParam.getStoreGroupType()), TuplesKt.to("store_type", "shop"), TuplesKt.to("author_id", shopParam.getAuthorId()));
        int i = C608250Nme.LIZ[type.ordinal()];
        if (i != 1) {
            if (i == 2) {
                str = "click_store_entrance";
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            str = "show_store_entrance";
        }
        reporter.doEventAction(str, mapMapOf, new Pair[0]);
    }
}
