package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.layer;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.ies.ugc.aweme.category.component.common.ResIdUIModule;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes18.dex */
public final class PhotosFLayerUIModule extends ResIdUIModule {
    @Override // com.bytedance.ies.ugc.aweme.category.component.common.ResIdUIModule
    public final int LJIIZILJ() {
        return R.layout.__res_0x7f0d27e6;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PhotosFLayerUIModule";
    }

    public PhotosFLayerUIModule() {
        super((ConstraintLayout.LayoutParams) null, 3);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new DoubleDiggPresenter();
    }
}
