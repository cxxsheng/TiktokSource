package com.ss.android.ugc.aweme.sticker.flash.detail;

import X.AbstractC1335630kkg;
import X.C03M6;
import X.C1335660kkj;
import X.C1335680kkl;
import X.C1335690kkm;
import X.InterfaceC2264641Ddj;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobDetailResponse;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobItem;
import java.util.List;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class FlashMobDetailDataExtension extends DetailFeedDataExtension<FeedParam, FlashMobDetailViewModel> {
    public AbstractC1335630kkg moreState = C1335660kkj.LIZ;

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isLoadingLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isRefreshing() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void loadLatest() {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void refresh() {
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        return Intrinsics.areEqual(this.moreState, C1335660kkj.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void loadMore() {
        FlashMobDetailViewModel injectData = getInjectData();
        if (injectData != null) {
            injectData.bl1(null, false, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        List<FlashMobItem> value;
        MutableLiveData<List<FlashMobItem>> mutableLiveDataYk1;
        C1335690kkm c1335690kkm = FlashMobDetailResponse.Companion;
        FlashMobDetailViewModel injectData = getInjectData();
        if (injectData != null && (mutableLiveDataYk1 = injectData.Yk1()) != null) {
            value = mutableLiveDataYk1.getValue();
        } else {
            value = null;
        }
        c1335690kkm.getClass();
        return C1335690kkm.LIZ(value);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isLoadingMore() {
        AbstractC1335630kkg value;
        MutableLiveData<AbstractC1335630kkg> mutableLiveDataAl1;
        FlashMobDetailViewModel injectData = getInjectData();
        if (injectData != null && (mutableLiveDataAl1 = injectData.al1()) != null) {
            value = mutableLiveDataAl1.getValue();
        } else {
            value = null;
        }
        return Intrinsics.areEqual(value, C1335680kkl.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean onInit(InterfaceC2264641Ddj view) {
        MutableLiveData<List<FlashMobItem>> mutableLiveDataYk1;
        List<FlashMobItem> value;
        MutableLiveData<List<FlashMobItem>> mutableLiveDataYk12;
        MutableLiveData<AbstractC1335630kkg> mutableLiveDataAl1;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onInit(view);
        FlashMobDetailViewModel injectData = getInjectData();
        if (injectData != null && (mutableLiveDataAl1 = injectData.al1()) != null) {
            mutableLiveDataAl1.observe(view.getFragment(), new C03M6(new ALambdaS912S0100000_28(this, 364)));
        }
        FlashMobDetailViewModel injectData2 = getInjectData();
        if (injectData2 != null && (mutableLiveDataYk12 = injectData2.Yk1()) != null) {
            mutableLiveDataYk12.observe(view.getFragment(), new C03M6(new ALambdaS912S0100000_28(this, 365)));
        }
        FlashMobDetailViewModel injectData3 = getInjectData();
        if (injectData3 == null || (mutableLiveDataYk1 = injectData3.Yk1()) == null || (value = mutableLiveDataYk1.getValue()) == null || !(!value.isEmpty())) {
            return false;
        }
        return true;
    }
}
