package com.bytedance.android.window.shop.holder.presenter;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public abstract class ECWindowHolderBaseFragmentPresenter extends QFragmentPresenter {
    public View a;
    public final Lazy b;
    public final Lazy c;

    public final ECWindowViewModel LLJJL() {
        return (ECWindowViewModel) this.b.getValue();
    }

    public View LLJLIL() {
        View view = this.a;
        if (view == null) {
            return getView();
        }
        return view;
    }

    public final LifecycleOwner LLJL() {
        Fragment fragment = (Fragment) this.c.getValue();
        if (fragment == null) {
            return ECQuickUtilKt.lifecycleOwnerSafe(getQContext());
        }
        return fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowHolderBaseFragmentPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 582));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 581));
    }
}
