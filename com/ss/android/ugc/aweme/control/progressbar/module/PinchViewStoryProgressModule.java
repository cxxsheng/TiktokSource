package com.ss.android.ugc.aweme.control.progressbar.module;

import X.C14L0;
import X.C1657880t8R;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.aggregation.story.module.FamiliarLayoutServiceImpl;
import com.ss.android.ugc.aweme.control.progressbar.presenter.BaseStoryProgressPresenter;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PinchViewStoryProgressModule extends StoryProgressModule {
    public final C1657880t8R c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PinchViewStoryProgressModule";
    }

    @Override // com.ss.android.ugc.aweme.control.progressbar.module.StoryProgressModule
    public final BaseStoryProgressPresenter LJIIZILJ() {
        return this.c;
    }

    public PinchViewStoryProgressModule() {
        this(-1, false);
    }

    @Override // com.ss.android.ugc.aweme.control.progressbar.module.StoryProgressModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        Fragment fragment;
        FragmentActivity activity;
        FeedPinchService feedPinchService;
        IPinchViewModel pinchViewModel;
        if (qModel != null && (qModel instanceof VideoItemParams)) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            if (!videoItemParams.LJJJLL() && !videoItemParams.LJJJLIIL() && (fragment = videoItemParams.fragment) != null && (activity = fragment.getActivity()) != null && (pinchViewModel = (feedPinchService = FeedPinchService.INSTANCE).getPinchViewModel(activity, videoItemParams.getEventType())) != null && pinchViewModel.Eg1() && feedPinchService.showStoryProgressStyleInPinchView(videoItemParams.getAweme())) {
                return 0;
            }
        }
        return 8;
    }

    public PinchViewStoryProgressModule(int i, boolean z) {
        super(i, z);
        this.c = new C1657880t8R();
    }

    @Override // com.ss.android.ugc.aweme.control.progressbar.module.StoryProgressModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C14L0.LIZ(context, FamiliarLayoutServiceImpl.LJ().LIZJ());
    }
}
