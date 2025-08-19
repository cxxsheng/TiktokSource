package com.bytedance.android.window.shop.secondary.presenter;

import Y.AObjectS152S0100000_14;
import android.net.Uri;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECWindowCategoryPageHeadPresenter extends QPresenter implements ByteXGenericLifecycleObserver {
    public ECWindowViewModel c;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 839));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 843));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 840));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 842));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 841));

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        TextView textView;
        String queryParameter;
        this.c = (ECWindowViewModel) getQContext().vmOfActivity(ECWindowViewModel.class);
        View view = (View) this.f.getValue();
        ECWindowViewModel eCWindowViewModel = null;
        if (view != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hcw)) != null) {
            ECWindowViewModel eCWindowViewModel2 = this.c;
            if (eCWindowViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                eCWindowViewModel2 = null;
            }
            Uri uri = eCWindowViewModel2.h.LIZJ;
            if (uri == null || (queryParameter = uri.getQueryParameter("category_name")) == null) {
                queryParameter = "";
            }
            textView.setText(queryParameter);
        }
        ECWindowViewModel eCWindowViewModel3 = this.c;
        if (eCWindowViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            eCWindowViewModel = eCWindowViewModel3;
        }
        eCWindowViewModel.h.LJI.LIZIZ(getQContext().lifecycleOwner(), new AObjectS152S0100000_14(this, 359), false);
    }
}
