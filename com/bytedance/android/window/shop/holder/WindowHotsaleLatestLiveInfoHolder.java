package com.bytedance.android.window.shop.holder;

import X.C0NOH;
import X.C0NOU;
import X.C596250NKa;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.bytedance.android.window.shop.home.ECWindowParam;
import com.bytedance.android.window.shop.home.tab.WindowTabEventReporter;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public final class WindowHotsaleLatestLiveInfoHolder extends C0NOU<C0NOH> {
    @Override // X.C0NL6
    public final boolean o2() {
        return true;
    }

    @Override // X.C0NOU
    public final QIPresenter q2(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return new ShopWindowHotsaleLatestLiveInfoPresenter(fragment);
    }

    @Override // X.C0NL6
    public final Rect m2(int i) {
        int iLIZ;
        if (i == 0) {
            iLIZ = C596250NKa.LIZ(8);
        } else {
            iLIZ = 0;
        }
        return new Rect(C596250NKa.LIZ(12), iLIZ, C596250NKa.LIZ(12), C596250NKa.LIZ(8));
    }

    public static final class ShopWindowHotsaleLatestLiveInfoPresenter extends QFragmentPresenter {
        public final Lazy a;
        public final Lazy b;
        public final Lazy c;
        public final Lazy d;
        public final Lazy e;
        public boolean f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShopWindowHotsaleLatestLiveInfoPresenter(Fragment fragment) {
            super(fragment);
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 559));
            this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 557));
            this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 561));
            this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 558));
            this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 560));
        }

        @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
        public final void onBind(QModel qModel) {
            Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.bytedance.android.window.shop.repository.tab.entity.hotsale.WindowLiveHotLatestLiveInfoVO");
            C0NOH c0noh = (C0NOH) qModel;
            if (!this.f) {
                this.f = true;
                ECWindowViewModel reporter = (ECWindowViewModel) this.e.getValue();
                ECWindowParam shopParam = ((ECWindowViewModel) this.e.getValue()).i;
                int i = c0noh.f1836m;
                Intrinsics.checkNotNullParameter(reporter, "reporter");
                Intrinsics.checkNotNullParameter(shopParam, "shopParam");
                WindowTabEventReporter.LJFF(reporter, shopParam, Integer.valueOf(i), "live_top_list_show");
            }
            ((TextView) this.a.getValue()).setText(c0noh.j);
            ((TextView) this.b.getValue()).setText(c0noh.k);
            if (!StringsKt__StringsKt.isBlank(c0noh.l)) {
                ((TextView) this.c.getValue()).setText(c0noh.l);
                ((View) this.d.getValue()).setVisibility(0);
            } else {
                ((TextView) this.c.getValue()).setText("");
                ((View) this.d.getValue()).setVisibility(8);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [android.graphics.drawable.Drawable] */
    public WindowHotsaleLatestLiveInfoHolder(Fragment fragment) throws Resources.NotFoundException {
        GradientDrawable drawable;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
        Context contextRequireContext = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        super(fragment, IAsyncInflater.DefaultImpls.getView$default(companion.get(contextRequireContext), R.layout.__res_0x7f0d0e59, null, false, 4, null));
        if (Build.VERSION.SDK_INT > 23) {
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            drawable = PluginResourcesKt.pluginResources(context).getDrawable(R.drawable.__res_0x7f081aa9);
        } else {
            GradientDrawable gradientDrawable = new GradientDrawable();
            float dpFloat = DimensUtilKt.getDpFloat(4);
            gradientDrawable.setCornerRadii(new float[]{dpFloat, dpFloat, dpFloat, dpFloat, 0.0f, 0.0f, 0.0f, 0.0f});
            drawable = gradientDrawable;
        }
        this.itemView.setBackground(drawable);
    }
}
