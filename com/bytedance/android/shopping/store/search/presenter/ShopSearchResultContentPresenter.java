package com.bytedance.android.shopping.store.search.presenter;

import X.C598790NTu;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.android.shopping.store.search.fragment.ShopSearchResultListFragment;
import com.bytedance.android.shopping.store.search.router.ECShopSearchParam;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ShopSearchResultContentPresenter extends QPresenter {
    public final Fragment a;
    public final Lazy b;

    public ShopSearchResultContentPresenter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        ECShopSearchParam searchParam = ((C598790NTu) this.b.getValue()).Yk1();
        Intrinsics.checkNotNullParameter(searchParam, "searchParam");
        ShopSearchResultListFragment shopSearchResultListFragment = new ShopSearchResultListFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("store_param", searchParam);
        shopSearchResultListFragment.setArguments(bundle);
        FragmentTransaction fragmentTransactionBeginTransaction = this.a.getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.y77, shopSearchResultListFragment);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }
}
