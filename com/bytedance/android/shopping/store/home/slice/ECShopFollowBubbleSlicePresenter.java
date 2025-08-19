package com.bytedance.android.shopping.store.home.slice;

import Y.AObjectS152S0100000_14;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter;
import com.bytedance.android.shopping.store.home.view.FollowGiftBubbleView;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;

/* loaded from: classes7.dex */
public final class ECShopFollowBubbleSlicePresenter extends ECShopBasePresenter {
    public final Lazy r;
    public final Lazy s;

    public final FollowGiftBubbleView M0() {
        return (FollowGiftBubbleView) this.r.getValue();
    }

    public ECShopFollowBubbleSlicePresenter(Fragment fragment) {
        super(fragment);
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 428));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 429));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        d0().f7284J.LIZIZ(i0(), new AObjectS152S0100000_14(this, 205), false);
        d0().y1.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 206), false);
    }
}
