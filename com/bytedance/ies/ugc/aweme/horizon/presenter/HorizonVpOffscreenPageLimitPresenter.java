package com.bytedance.ies.ugc.aweme.horizon.presenter;

import X.C1656730t6a;
import X.C1659950tBm;
import X.C1659960tBn;
import X.C1659970tBo;
import Y.AObjectS170S0100000_33;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.horizon.base.model.BizModelData;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.view.HandyViewPager;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotoFirstLaunchOptAB2;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.HorizonEnterFrom;
import com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes28.dex */
public final class HorizonVpOffscreenPageLimitPresenter extends BaseCommonHorizonPresenter {
    public IPinchViewModel l;

    /* renamed from: m, reason: collision with root package name */
    public int f7706m;
    public final Lazy n;

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter
    public final void onUnbind() {
        HandyViewPager handyViewPager = (HandyViewPager) this.n.getValue();
        if (handyViewPager != null) {
            int offscreenPageLimit = handyViewPager.getOffscreenPageLimit();
            int i = this.f7706m;
            if (offscreenPageLimit > i && C1659970tBo.LIZIZ) {
                handyViewPager.setOffscreenPageLimitNoPopulate(i);
            }
            this.f7706m = 1;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizonVpOffscreenPageLimitPresenter(CommonHorizonParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.f7706m = 1;
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(params, 66));
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter
    public final void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        int i = C1659970tBo.LIZ;
        if (C1659970tBo.LIZIZ) {
            FragmentActivity fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(getActivity());
            if (fragmentActivityTryAsFragmentActivity != null) {
                this.l = FeedPinchService.INSTANCE.getPinchViewModel(fragmentActivityTryAsFragmentActivity, getParams().getEventType());
            }
            IPinchViewModel iPinchViewModel = this.l;
            if (iPinchViewModel != null) {
                iPinchViewModel.ta0(C1659950tBm.LIZIZ(getParams()), new AObjectS170S0100000_33(this, 19));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter
    public final void onBind(CommonHorizonModel model) {
        int size;
        List<HorizonStruct> listLIZJ;
        C1656730t6a c1656730t6a;
        VideoItemParams videoItemParams;
        Intrinsics.checkNotNullParameter(model, "model");
        HandyViewPager handyViewPager = (HandyViewPager) this.n.getValue();
        if (handyViewPager != null) {
            if (PhotoFirstLaunchOptAB2.LIZ().getOffscreenPageLimit() && getParams().LIZIZ().LJJJ == HorizonEnterFrom.FEED && (Intrinsics.areEqual(getParams().getEventType(), "homepage_hot") || Intrinsics.areEqual(getParams().getEventType(), "general_search"))) {
                CommonHorizonModel commonHorizonModel = getParams().LJIJ;
                BizModelData bizModelDataLIZ = null;
                if (commonHorizonModel != null) {
                    bizModelDataLIZ = commonHorizonModel.LIZ(C1656730t6a.LIZIZ);
                }
                if ((bizModelDataLIZ instanceof C1656730t6a) && (c1656730t6a = (C1656730t6a) bizModelDataLIZ) != null && (videoItemParams = c1656730t6a.LIZ) != null && videoItemParams.selectPosition < 2) {
                    handyViewPager.setOffscreenPageLimitNoPopulate(1);
                    return;
                }
            }
            if (C1659960tBn.LIZIZ) {
                int i = C1659960tBn.LIZ;
                CommonHorizonModel commonHorizonModel2 = getCommonHorizonModel();
                if (commonHorizonModel2 != null && (listLIZJ = commonHorizonModel2.LIZJ()) != null) {
                    size = listLIZJ.size();
                } else {
                    size = 1;
                }
                int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost(i, size - 1), 1);
                this.f7706m = iCoerceAtLeast;
                handyViewPager.setOffscreenPageLimitNoPopulate(iCoerceAtLeast);
            }
        }
    }
}
