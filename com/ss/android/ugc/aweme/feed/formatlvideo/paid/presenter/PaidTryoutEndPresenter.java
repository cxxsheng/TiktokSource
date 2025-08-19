package com.ss.android.ugc.aweme.feed.formatlvideo.paid.presenter;

import X.C03MT;
import X.C09EO;
import X.C1025120cfr;
import X.C1348700l5l;
import X.C1695730u7U;
import Y.AObjectS144S0100000_4;
import Y.AObserverS238S0100000_4;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.commerce.base.viewmodel.ViewModelLazy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.formatlvideo.paid.viewmodel.PaidLVideoVideoModel;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonService;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes45.dex */
public final class PaidTryoutEndPresenter extends C1348700l5l {
    public PaidLVideoVideoModel u;
    public FeedItemFragmentVM v;
    public final AObjectS144S0100000_4 w = new AObjectS144S0100000_4(this, 40);

    @Override // X.C1348700l5l
    public final void LJJIZ() {
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS835S0100000_4(this, 232));
    }

    @Override // X.C1348700l5l
    public final void LJJJ(VideoItemParams videoItemParams) {
        IPadCommonService iPadCommonServiceLIZJ = PadCommonServiceImpl.LIZJ();
        if (iPadCommonServiceLIZJ != null) {
            iPadCommonServiceLIZJ.executeOperationInDifferentMode(new ALambdaS835S0100000_4(this, 233), new ALambdaS835S0100000_4(this, 234));
        }
    }

    @Override // X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        QLiveData<Boolean> qLiveData2;
        MutableLiveData<C09EO> mutableLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.u = (PaidLVideoVideoModel) new ViewModelLazy(Reflection.getOrCreateKotlinClass(PaidLVideoVideoModel.class), new ALambdaS845S0100000_14(new ALambdaS835S0100000_4(fragment, 231), (Function0<Unit>) 916), AFLambdaS300S0000000_4.get$arr$(381)).getValue();
        this.v = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        PaidLVideoVideoModel paidLVideoVideoModel = this.u;
        if (paidLVideoVideoModel != null && (mutableLiveData = paidLVideoVideoModel.d) != null) {
            mutableLiveData.observe(fragment, new C03MT(new ALambdaS888S0100000_4(this, 206)));
        }
        PaidLVideoVideoModel paidLVideoVideoModel2 = this.u;
        if (paidLVideoVideoModel2 != null && (qLiveData2 = paidLVideoVideoModel2.f) != null) {
            qLiveData2.observe(fragment, new AObserverS238S0100000_4(this, 32));
        }
        FeedItemFragmentVM feedItemFragmentVM = this.v;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
            qLiveData.observe(fragment, new AObserverS238S0100000_4(this, 33));
        }
    }

    public final void LJJJIL(C09EO c09eo) {
        String str;
        QLiveData<Float> qLiveData;
        QLiveData<Float> qLiveData2;
        if (c09eo != null) {
            str = c09eo.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, C1695730u7U.LJIIZILJ(this.g.getAweme()))) {
            getQuery().LJIIJ(R.id.wek).LJJIJLIJ(0);
            getQuery().LJIIJ(R.id._08l_res_0x7f0ab0e9).LJIIL();
            FeedItemFragmentVM feedItemFragmentVM = this.v;
            if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.u2) != null) {
                qLiveData2.removeObserver(this.w);
                return;
            }
            return;
        }
        getQuery().LJIIJ(R.id.wek).LJIIL();
        getQuery().LJIIJ(R.id._08l_res_0x7f0ab0e9).LJJIJLIJ(0);
        FeedItemFragmentVM feedItemFragmentVM2 = this.v;
        if (feedItemFragmentVM2 == null || (qLiveData = feedItemFragmentVM2.u2) == null) {
            return;
        }
        C1025120cfr feedItemFragment = this.g.feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
        qLiveData.observe(feedItemFragment, this.w);
    }
}
