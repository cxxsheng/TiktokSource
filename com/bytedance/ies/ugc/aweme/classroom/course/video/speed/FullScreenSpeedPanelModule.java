package com.bytedance.ies.ugc.aweme.classroom.course.video.speed;

import com.bytedance.ies.ugc.aweme.classroom.course.video.base.BaseFullscreenPanelModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes14.dex */
public final class FullScreenSpeedPanelModule extends BaseFullscreenPanelModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FullScreenSpeedPanelModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new FullScreenSpeedPanelPresenter();
    }
}
