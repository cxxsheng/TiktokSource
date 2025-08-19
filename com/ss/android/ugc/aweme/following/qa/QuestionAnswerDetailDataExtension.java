package com.ss.android.ugc.aweme.following.qa;

import X.AbstractC1681100tjt;
import X.C03J3;
import X.C1681150tjy;
import X.InterfaceC2264641Ddj;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.List;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class QuestionAnswerDetailDataExtension extends DetailFeedDataExtension<FeedParam, QuestionAnswerDetailViewModel> {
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
        QuestionAnswerDetailViewModel injectData = getInjectData();
        if (injectData == null || !injectData.h) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void loadMore() {
        QuestionAnswerDetailViewModel injectData = getInjectData();
        if (injectData != null) {
            injectData.al1(null, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        MutableLiveData<List<Aweme>> mutableLiveDataYk1;
        QuestionAnswerDetailViewModel injectData = getInjectData();
        if (injectData != null && (mutableLiveDataYk1 = injectData.Yk1()) != null) {
            return mutableLiveDataYk1.getValue();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean isLoadingMore() {
        AbstractC1681100tjt value;
        MutableLiveData<AbstractC1681100tjt> mutableLiveDataZk1;
        QuestionAnswerDetailViewModel injectData = getInjectData();
        if (injectData != null && (mutableLiveDataZk1 = injectData.Zk1()) != null) {
            value = mutableLiveDataZk1.getValue();
        } else {
            value = null;
        }
        return Intrinsics.areEqual(value, C1681150tjy.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean onInit(InterfaceC2264641Ddj view) {
        MutableLiveData<List<Aweme>> mutableLiveDataYk1;
        List<Aweme> value;
        MutableLiveData<List<Aweme>> mutableLiveDataYk12;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onInit(view);
        QuestionAnswerDetailViewModel injectData = getInjectData();
        if (injectData != null && (mutableLiveDataYk12 = injectData.Yk1()) != null) {
            mutableLiveDataYk12.observe(view.getFragment(), new C03J3(new ALambdaS917S0100000_33(this, 311)));
        }
        QuestionAnswerDetailViewModel injectData2 = getInjectData();
        if (injectData2 == null || (mutableLiveDataYk1 = injectData2.Yk1()) == null || (value = mutableLiveDataYk1.getValue()) == null || !(!value.isEmpty())) {
            return false;
        }
        return true;
    }
}
