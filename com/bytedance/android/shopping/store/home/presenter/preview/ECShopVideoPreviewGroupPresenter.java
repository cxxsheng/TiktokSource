package com.bytedance.android.shopping.store.home.presenter.preview;

import X.C601580Nbt;
import X.C601590Nbu;
import X.InterfaceC601210NbI;
import X.InterfaceC601630Nby;
import Y.AObjectS152S0100000_14;
import androidx.fragment.app.Fragment;
import com.bytedance.android.shopping.store.home.frame.presenter.AbsShopGroupPresenter;
import com.bytedance.android.shopping.store.repository.vo.ShopHeaderVideoVO;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopVideoPreviewGroupPresenter extends AbsShopGroupPresenter<ShopHeaderVideoVO> {
    public final Lazy f;
    public final Lazy g;

    @Override // com.bytedance.android.shopping.store.home.frame.presenter.AbsShopGroupPresenter
    public final InterfaceC601630Nby LLJL() {
        return (C601590Nbu) this.g.getValue();
    }

    @Override // com.bytedance.android.shopping.store.home.frame.presenter.AbsShopGroupPresenter
    public final InterfaceC601210NbI LLJLILLLLZIIL() {
        return (C601580Nbt) this.f.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECShopVideoPreviewGroupPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNull(fragment);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 423));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 422));
    }

    @Override // com.bytedance.android.shopping.store.home.frame.presenter.AbsShopGroupPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        super.onBind(qModel);
        LLJLIL().w.LIZIZ(getFragment(), new AObjectS152S0100000_14(this, 146), false);
        LLJLIL().C1.LIZIZ(getFragment(), new AObjectS152S0100000_14(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO), false);
    }
}
