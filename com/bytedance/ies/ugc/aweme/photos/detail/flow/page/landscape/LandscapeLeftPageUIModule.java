package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.landscape;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.ies.ugc.aweme.category.component.common.ResIdUIModule;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes18.dex */
public final class LandscapeLeftPageUIModule extends ResIdUIModule {
    @Override // com.bytedance.ies.ugc.aweme.category.component.common.ResIdUIModule
    public final int LJIIZILJ() {
        return R.layout.__res_0x7f0d27ec;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeLeftPageUIModule";
    }

    public LandscapeLeftPageUIModule() {
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -1);
        layoutParams.topToTop = 0;
        layoutParams.bottomToBottom = 0;
        layoutParams.startToStart = 0;
        super(layoutParams, 1);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new LandscapePhotosGalleryPresenter());
        qGroupPresenter2.add(new LandscapeDoubleDiggPresenter());
        qGroupPresenter2.add(new LandscapeTopBackPresenter());
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (PhotosService.LIZIZ.LJJIIZI()) {
            return 0;
        }
        return 4;
    }
}
