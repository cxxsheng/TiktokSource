package com.ss.android.ugc.aweme.longvideo.presenter;

import X.C03JI;
import X.C2145808Mb;
import X.C2337008yz;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter;
import com.ss.android.ugc.aweme.o.oseekbar.viewmodel.OSeekbarTrackEvent;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LongVideoCleanModeSeekBarPresenter extends AbsLVFeedPresenter {
    @Override // com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter
    public final void bind(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
    }

    @Override // com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        super.observeVM(fragment);
        if (fragment != null) {
            C2145808Mb.LIZ(fragment).d.observe(fragment, new C03JI(new ALambdaS477S0200000_4(fragment, this, 85)));
        }
    }

    public final void V(C2337008yz c2337008yz, Class<? extends QUIModule> cls) {
        if (c2337008yz.LIZ == OSeekbarTrackEvent.START_TOUCH) {
            getQContext().getUiManager().setVisibility(cls, 0);
        } else {
            getQContext().getUiManager().setVisibility(cls, 8);
        }
    }
}
