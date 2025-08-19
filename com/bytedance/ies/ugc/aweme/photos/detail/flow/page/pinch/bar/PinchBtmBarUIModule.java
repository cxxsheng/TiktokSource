package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.pinch.bar;

import com.bytedance.ies.ugc.aweme.photos.detail.flow.utils.ResIdPreloadUIModule;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import defpackage.VisionSearchFlowDetailBlackSceneExp;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* loaded from: classes18.dex */
public final class PinchBtmBarUIModule extends ResIdPreloadUIModule {
    public final String b;

    @Override // com.bytedance.ies.ugc.aweme.category.component.common.ResIdUIModule
    public final int LJIIZILJ() {
        return R.layout.__res_0x7f0d27f1;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PinchBtmBarUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        List<String> list = VisionSearchFlowDetailBlackSceneExp.LIZ;
        if (!CollectionsKt___CollectionsKt.contains((List) VisionSearchFlowDetailBlackSceneExp.LIZIZ.getValue(), this.b)) {
            qGroupPresenter.add(new PinchVisualSearchPresenter());
        }
        qGroupPresenter.add(new PinchBtmBarPresenter());
        return qGroupPresenter;
    }

    public PinchBtmBarUIModule(String str) {
        super(R.id.tes, 2);
        this.b = str;
    }
}
