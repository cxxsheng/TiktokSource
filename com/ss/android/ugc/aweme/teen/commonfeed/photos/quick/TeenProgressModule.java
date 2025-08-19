package com.ss.android.ugc.aweme.teen.commonfeed.photos.quick;

import X.C1308580k33;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;

/* loaded from: classes22.dex */
public final class TeenProgressModule extends TeenPhotosBaseModule {
    public final TeenProgressPresenter b;

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.photos.quick.TeenPhotosBaseModule
    public final int LJIIZILJ() {
        return R.layout.__res_0x7f0d366b;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "TeenProgressModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.b;
    }

    public TeenProgressModule() {
        super(R.id.z89);
        this.b = new TeenProgressPresenter();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        C1308580k33 c1308580k33;
        Aweme aweme;
        List<ImageUrlStruct> list;
        if ((qModel instanceof C1308580k33) && (c1308580k33 = (C1308580k33) qModel) != null && (aweme = c1308580k33.a) != null && (list = aweme.images) != null && list.size() > 1) {
            return 0;
        }
        return 8;
    }
}
