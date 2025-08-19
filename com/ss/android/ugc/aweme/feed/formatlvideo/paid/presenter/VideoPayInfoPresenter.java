package com.ss.android.ugc.aweme.feed.formatlvideo.paid.presenter;

import X.C1348700l5l;
import Y.AObjectS144S0100000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class VideoPayInfoPresenter extends C1348700l5l {
    public FeedItemFragmentVM u;
    public final AObjectS144S0100000_4 v = new AObjectS144S0100000_4(this, 41);

    @Override // X.C1348700l5l
    public final void LJJIZ() {
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS835S0100000_4(this, 235));
    }

    @Override // X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.u = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
    }

    @Override // X.C1348700l5l
    public final void LJJIL(View view, VideoItemParams model) {
        Intrinsics.checkNotNullParameter(model, "model");
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS529S0200000_4(model, this, 45));
    }
}
