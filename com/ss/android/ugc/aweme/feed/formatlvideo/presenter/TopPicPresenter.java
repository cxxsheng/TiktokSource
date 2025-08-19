package com.ss.android.ugc.aweme.feed.formatlvideo.presenter;

import X.C1348700l5l;
import Y.AObserverS238S0100000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;

/* loaded from: classes45.dex */
public final class TopPicPresenter extends C1348700l5l {
    public VideoItemParams u;
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 244));

    @Override // X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        if (fragment != null) {
            ((FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment)).getDoAdaptation().observe(fragment, new AObserverS238S0100000_4(this, 40));
        }
    }

    @Override // X.C1348700l5l
    public final void LJJIL(View view, VideoItemParams videoItemParams) {
        if (videoItemParams != null) {
            this.u = videoItemParams;
        }
        getQuery().LJJ(new ALambdaS835S0100000_4(this, 245));
        getQuery().LJJ(new ALambdaS835S0100000_4(this, 246));
    }
}
