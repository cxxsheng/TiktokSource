package com.bytedance.ies.ugc.aweme.horizon.feed.uimodule;

import X.C1656920t6t;
import X.C1664950tJq;
import android.view.ViewGroup;
import com.bytedance.ies.ugc.aweme.slides.uimodule.FamiliarFeedModule;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.AFLambdaS434S0000000_21;

/* loaded from: classes28.dex */
public final class PhotosCustomProgressModuleNotesDotLine extends FamiliarFeedModule {
    public final C1656920t6t a;

    @Override // com.bytedance.ies.ugc.aweme.slides.uimodule.FamiliarFeedModule
    public final int LJIIZILJ() {
        return R.layout.__res_0x7f0d3527;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PhotosCustomProgressModuleNotesDotLine";
    }

    @Override // com.bytedance.ies.ugc.aweme.slides.uimodule.FamiliarFeedModule
    public final QIPresenter LJIJ() {
        return this.a;
    }

    public PhotosCustomProgressModuleNotesDotLine(ViewGroup.LayoutParams layoutParams) {
        super(R.id.ykn, layoutParams);
        this.a = new C1656920t6t(AFLambdaS434S0000000_21.get$arr$(0));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel == null || !(qModel instanceof VideoItemParams) || !C1664950tJq.LIZIZ((VideoItemParams) qModel)) {
            return 8;
        }
        return 0;
    }
}
