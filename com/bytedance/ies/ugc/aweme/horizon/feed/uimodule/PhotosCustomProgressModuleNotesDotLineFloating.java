package com.bytedance.ies.ugc.aweme.horizon.feed.uimodule;

import X.C1657060t77;
import X.C1664950tJq;
import android.view.View;
import com.bytedance.ies.ugc.aweme.slides.uimodule.FamiliarFeedModule;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.AFLambdaS434S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PhotosCustomProgressModuleNotesDotLineFloating extends FamiliarFeedModule {
    public final C1657060t77 a;

    @Override // com.bytedance.ies.ugc.aweme.slides.uimodule.FamiliarFeedModule
    public final int LJIIZILJ() {
        return R.layout.__res_0x7f0d3528;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PhotosCustomProgressModuleNotesDotLineFloating";
    }

    @Override // com.bytedance.ies.ugc.aweme.slides.uimodule.FamiliarFeedModule
    public final QIPresenter LJIJ() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotosCustomProgressModuleNotesDotLineFloating(View holderRootView) {
        super(R.id.yk4, null);
        Intrinsics.checkNotNullParameter(holderRootView, "holderRootView");
        this.a = new C1657060t77(holderRootView, AFLambdaS434S0000000_21.get$arr$(1));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel == null || !(qModel instanceof VideoItemParams) || !C1664950tJq.LIZIZ((VideoItemParams) qModel)) {
            return 8;
        }
        return 0;
    }
}
