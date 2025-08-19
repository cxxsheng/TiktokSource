package com.bytedance.android.window.shop.holder.presenter;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;

/* loaded from: classes7.dex */
public abstract class ECWindowHolderBasePresenter extends QPresenter {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 584));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 583));

    public final ECWindowViewModel T() {
        return (ECWindowViewModel) this.a.getValue();
    }

    public final LifecycleOwner U() {
        Fragment fragment = (Fragment) this.b.getValue();
        if (fragment == null) {
            return ECQuickUtilKt.lifecycleOwnerSafe(getQContext());
        }
        return fragment;
    }
}
