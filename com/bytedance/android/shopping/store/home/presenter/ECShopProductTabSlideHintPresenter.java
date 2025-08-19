package com.bytedance.android.shopping.store.home.presenter;

import X.C0NMO;
import X.C598120NRf;
import Y.AObjectS152S0100000_14;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;

/* loaded from: classes7.dex */
public final class ECShopProductTabSlideHintPresenter extends ECShopBasePresenter {
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f7231t;
    public TextView u;
    public TextView v;
    public boolean w;
    public boolean x;

    public final void M0() {
        C598120NRf c598120NRf;
        String string;
        Integer value = d0().P2.getValue();
        Integer value2 = d0().T2.getValue();
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("slide_hint_debug");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("viewNums:");
        sb.append(value);
        sb.append(",totalNums:");
        sb.append(value2);
        sb.append(",limitNumerator:");
        sb.append(((Number) this.s.getValue()).intValue());
        sb.append(",limitDenominator:");
        sb.append(((Number) this.f7231t.getValue()).intValue());
        sb.append(",canShowSlideHint:");
        sb.append(this.w);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        if (value == null || value2 == null || value.intValue() < ((Number) this.s.getValue()).intValue() || value2.intValue() < ((Number) this.f7231t.getValue()).intValue() || !this.w || ((c598120NRf = d0().W) != null && (!c598120NRf.LJIIIIZZ()))) {
            getView().setVisibility(8);
            d0().G3.setValue(0);
            return;
        }
        getView().setVisibility(0);
        d0().G3.setValue(1);
        TextView textView = this.u;
        String string2 = "999+";
        if (textView != null) {
            if (value.intValue() > 999) {
                string = "999+";
            } else {
                string = value.toString();
            }
            textView.setText(string);
        }
        TextView textView2 = this.v;
        if (textView2 != null) {
            if (value2.intValue() <= 999) {
                string2 = value2.toString();
            }
            textView2.setText(string2);
        }
        if (!this.x) {
            this.x = true;
            d0().doEventAction("show_shop_float_pendant", TuplesKt.to("type", "slide_progress"), TuplesKt.to("product_view_num", String.valueOf(((Number) this.s.getValue()).intValue())), TuplesKt.to("product_total_num", value2.toString()));
        }
    }

    public ECShopProductTabSlideHintPresenter(Fragment fragment) {
        super(fragment);
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(404));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 395));
        this.f7231t = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 394));
        this.w = true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        this.u = (TextView) C0NMO.LIZ(getQuery().find(R.id.g6b));
        this.v = (TextView) C0NMO.LIZ(getQuery().find(R.id.g5__res_0x7f0a320e));
        d0().P2.LIZIZ(i0(), new AObjectS152S0100000_14(this, 52), false);
        d0().T2.LIZIZ(i0(), new AObjectS152S0100000_14(this, 53), false);
        d0().o3.LIZIZ(i0(), new AObjectS152S0100000_14(this, 54), false);
    }
}
