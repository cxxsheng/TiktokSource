package com.bytedance.android.shopping.store.home.slice;

import Y.AObjectS147S0100000_7;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.store.common.uiext.ExtensionsKt;
import com.bytedance.android.shopping.store.home.module.ECShopBaseModule;
import com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.ttm.player.MediaPlayer;

/* loaded from: classes7.dex */
public final class ECShopSliceProfileModule extends ECShopBaseModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECShopSliceProfileModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        final Fragment fragment = this.a;
        qGroupPresenter.add(new ECShopBasePresenter(fragment) { // from class: X.0E4a
            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                getView().addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0E4Z
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        int height = getView().getHeight();
                        Integer value = d0().x2.getValue();
                        if (value == null) {
                            value = 0;
                        }
                        if (!(value instanceof Integer) || height != value.intValue()) {
                            d0().x2.setValue(Integer.valueOf(getView().getHeight() - ExtensionsKt.LIZ(12)));
                        }
                    }
                });
                d0().n.LIZIZ(i0(), new AObjectS147S0100000_7(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO), false);
            }
        });
        qGroupPresenter.add(new ECShopSliceProfilePresenter(this.a));
        qGroupPresenter.add(new ECShopFollowBubbleSlicePresenter(this.a));
        return qGroupPresenter;
    }

    public ECShopSliceProfileModule(Fragment fragment) {
        super(R.id.g94, fragment);
    }

    @Override // com.bytedance.android.shopping.store.home.module.ECShopBaseModule
    public final View LJIIZILJ(ViewGroup viewGroup) {
        FrameLayout frameLayout = new FrameLayout(getUiManager().getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -2));
        return frameLayout;
    }
}
