package com.bytedance.android.window.shop.search.presenter;

import X.C598810NTw;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.android.window.shop.search.fragment.WindowSearchResultListFragment;
import com.bytedance.android.window.shop.search.router.ECWindowSearchParam;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowSearchResultContentPresenter extends QPresenter {
    public final Fragment a;
    public final Lazy b;

    public WindowSearchResultContentPresenter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 835));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        ECWindowSearchParam searchParam = ((C598810NTw) this.b.getValue()).Yk1();
        Intrinsics.checkNotNullParameter(searchParam, "searchParam");
        WindowSearchResultListFragment windowSearchResultListFragment = new WindowSearchResultListFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("store_param", searchParam);
        windowSearchResultListFragment.setArguments(bundle);
        FragmentTransaction fragmentTransactionBeginTransaction = this.a.getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.y77, windowSearchResultListFragment);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }
}
