package com.ss.android.ugc.aweme.commercialize.feed.photo.slide.horizon;

import X.C03LI;
import X.C1659900tBh;
import X.C1659950tBm;
import X.C1659990tBq;
import X.C951690alQ;
import X.InterfaceC1659940tBl;
import Y.AObjectS87S0200000_33;
import android.graphics.Rect;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class HorizonAdPhotoDetailPresenter extends BaseCommonHorizonPresenter {
    public FeedItemFragmentVM l;

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS87S0200000_33 f9189m;

    @Override // com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter
    public final void onBind(CommonHorizonModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter
    public final void onUnbind() {
    }

    public final C1659900tBh LJJIJIIJI() {
        CommonHorizonParams params = getParams();
        String str = C1659900tBh.LIZJ;
        String str2 = C1659900tBh.LIZJ;
        InterfaceC1659940tBl interfaceC1659940tBlLIZ = params.LIZ(str2);
        if ((interfaceC1659940tBlLIZ instanceof C1659900tBh) && interfaceC1659940tBlLIZ != null) {
            InterfaceC1659940tBl interfaceC1659940tBlLIZ2 = getParams().LIZ(str2);
            if (!(interfaceC1659940tBlLIZ2 instanceof C1659900tBh)) {
                return null;
            }
            return (C1659900tBh) interfaceC1659940tBlLIZ2;
        }
        C1659900tBh c1659900tBh = new C1659900tBh();
        getParams().LJ(str2, c1659900tBh);
        return c1659900tBh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizonAdPhotoDetailPresenter(CommonHorizonParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.f9189m = new AObjectS87S0200000_33(this, params, 15);
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter
    public final void observeVM(Fragment fragment) {
        FeedItemFragmentVM feedItemFragmentVM;
        MutableLiveData<Rect> mutableLiveData;
        QArchLiveData<Integer> qArchLiveData;
        QContext qContext;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        LifecycleOwner lifecycleOwnerLIZIZ = C1659950tBm.LIZIZ(getParams());
        Fragment feedItemFragment = getParams().getFeedItemFragment();
        C1659990tBq c1659990tBq = null;
        if (feedItemFragment != null && (qContext = getParams().LJJIIZ) != null) {
            feedItemFragmentVM = (FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment);
        } else {
            feedItemFragmentVM = null;
        }
        this.l = feedItemFragmentVM;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ != null) {
            c1659990tBq = (C1659990tBq) viewModelProviderLIZ.get(C1659990tBq.class);
        }
        if (lifecycleOwnerLIZIZ != null) {
            if (c1659990tBq != null && (qArchLiveData = c1659990tBq.g) != null) {
                qArchLiveData.observe(lifecycleOwnerLIZIZ, this.f9189m);
            }
            FeedItemFragmentVM feedItemFragmentVM2 = this.l;
            if (feedItemFragmentVM2 != null && (mutableLiveData = feedItemFragmentVM2.G6) != null) {
                mutableLiveData.observe(lifecycleOwnerLIZIZ, new C03LI(new ALambdaS917S0100000_33(this, 191)));
            }
        }
    }
}
