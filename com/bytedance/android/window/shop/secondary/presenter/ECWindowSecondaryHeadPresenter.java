package com.bytedance.android.window.shop.secondary.presenter;

import Y.AObjectS152S0100000_14;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECWindowSecondaryHeadPresenter extends QPresenter implements ByteXGenericLifecycleObserver {
    public SimpleDraweeView a;
    public SimpleDraweeView b;
    public TextView c;
    public View d;
    public ECWindowViewModel e;
    public View f;
    public View g;
    public View h;
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 844));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 143));

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        this.j.getValue();
        this.e = (ECWindowViewModel) getQContext().vmOfActivity(ECWindowViewModel.class);
        this.a = (SimpleDraweeView) getQuery().find(R.id.hco).view();
        this.b = (SimpleDraweeView) getQuery().find(R.id.hcn).view();
        this.c = (TextView) getQuery().find(R.id.hcr).view();
        this.h = getQuery().find(R.id.hcs).view();
        this.d = getQuery().find(R.id.hcq).view();
        this.f = getQuery().find(R.id.hcm).view();
        View view = getQuery().find(R.id.hcv).view();
        this.g = view;
        ECWindowViewModel eCWindowViewModel = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headSkeleton");
            view = null;
        }
        view.setBackgroundResource(R.drawable.__res_0x7f081b6f);
        ECWindowViewModel eCWindowViewModel2 = this.e;
        if (eCWindowViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            eCWindowViewModel = eCWindowViewModel2;
        }
        eCWindowViewModel.h.LJI.LIZIZ(getQContext().lifecycleOwner(), new AObjectS152S0100000_14(this, 360), false);
    }
}
