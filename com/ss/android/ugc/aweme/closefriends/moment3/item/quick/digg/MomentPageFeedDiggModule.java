package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.digg;

import X.C21607119aU;
import androidx.core.util.Pair;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedDiggModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes13.dex */
public final class MomentPageFeedDiggModule extends FeedDiggModule {
    public final int e;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "MomentPageFeedDiggModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedDiggModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C21607119aU() { // from class: X.0mU3
            public final C1400610mRU P = new C1400610mRU();

            @Override // X.C21607119aU, X.C1348700l5l
            public final void LJJIJLIJ(Fragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                super.LJJIJLIJ(fragment);
            }

            @Override // X.C21607119aU, X.C0W3M
            public final void onItemDiggSuccess(Pair<String, Integer> pair) throws JSONException {
                MutableLiveData<C1402170mU0> mutableLiveData;
                super.onItemDiggSuccess(pair);
                C1402160mTz c1402160mTzLIZ = C1402150mTy.LIZ(this.g.fragment.getActivity());
                if (c1402160mTzLIZ != null && (mutableLiveData = c1402160mTzLIZ.a) != null) {
                    mutableLiveData.setValue(new C1402170mU0(0, "closeInteractLike", true, false));
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter, X.C1348700l5l, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
            public final void mustBind(QModel qModel, QUIManager qUIManager) {
                VideoItemParams videoItemParams;
                super.mustBind(qModel, qUIManager);
                C1400610mRU c1400610mRU = this.P;
                boolean z = this.d;
                if (qModel instanceof VideoItemParams) {
                    videoItemParams = (VideoItemParams) qModel;
                } else {
                    videoItemParams = null;
                }
                c1400610mRU.LIZ(videoItemParams, z);
            }

            @Override // X.C21607119aU
            public final void LJJLIL(String aid, Aweme aweme, int i) {
                Intrinsics.checkNotNullParameter(aid, "aid");
                super.LJJLIL(aid, aweme, i);
            }
        };
    }

    public MomentPageFeedDiggModule() {
        super(R.id.igt, 4);
        this.e = 4;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedDiggModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        VideoItemParams videoItemParams;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
            if (videoItemParams.LJJJLZIJ()) {
                return 8;
            }
            if ((!AggregatedPlayerRefactorExperiment.LJ(videoItemParams) && videoItemParams.LJJJLIIL()) || ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                return 8;
            }
            return 0;
        }
        return this.e;
    }
}
