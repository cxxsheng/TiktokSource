package com.ss.android.ugc.aweme.feed.formatlvideo.paid.presenter;

import X.C1348700l5l;
import Y.AObserverS238S0100000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.commerce.base.viewmodel.ViewModelLazy;
import com.ss.android.ugc.aweme.feed.formatlvideo.paid.viewmodel.PaidLVideoVideoModel;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes45.dex */
public final class PaidEntranceBtnPresenter extends C1348700l5l {
    public final boolean u;
    public PaidLVideoVideoModel v;

    public PaidEntranceBtnPresenter(boolean z) {
        this.u = z;
    }

    @Override // X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.v = (PaidLVideoVideoModel) new ViewModelLazy(Reflection.getOrCreateKotlinClass(PaidLVideoVideoModel.class), new ALambdaS845S0100000_14(new ALambdaS835S0100000_4(fragment, 222), (Function0<Unit>) 914), AFLambdaS300S0000000_4.get$arr$(379)).getValue();
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
            qLiveData.observe(fragment, new AObserverS238S0100000_4(this, 25));
        }
    }

    @Override // X.C1348700l5l
    public final void LJJIL(View view, VideoItemParams videoItemParams) {
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS529S0200000_4(videoItemParams, this, 42));
    }
}
