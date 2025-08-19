package com.ss.android.ugc.aweme.teen.commonfeed.photos.quick;

import X.C1311320k7T;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes22.dex */
public final class TeenPhotosModule extends TeenPhotosBaseModule {
    public final C1311320k7T b;

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.photos.quick.TeenPhotosBaseModule
    public final int LJIIZILJ() {
        return R.layout.__res_0x7f0d3669;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "TeenPhotosModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.b;
    }

    public TeenPhotosModule() {
        super(R.id.z87);
        this.b = new C1311320k7T();
    }
}
