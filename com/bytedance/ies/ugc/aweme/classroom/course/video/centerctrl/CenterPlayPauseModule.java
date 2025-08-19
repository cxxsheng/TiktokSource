package com.bytedance.ies.ugc.aweme.classroom.course.video.centerctrl;

import X.C842110Wty;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CenterPlayPauseModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CenterPlayPauseModule";
    }

    public CenterPlayPauseModule() {
        super(R.id.hub);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C842110Wty();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
        duxImageView.setId(R.id.dty);
        SceneContextHookUtil.setViewInvokePoint(duxImageView, "com.bytedance.ies.ugc.aweme.classroom.course.video.centerctrl.CenterPlayPauseModule.onCreateView()");
        duxImageView.setVisibility(8);
        return duxImageView;
    }
}
