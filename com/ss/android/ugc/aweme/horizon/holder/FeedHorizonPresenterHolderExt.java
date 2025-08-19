package com.ss.android.ugc.aweme.horizon.holder;

import X.AbstractC1663820tI1;
import X.C1662890tGW;
import X.C1663630tHi;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;

/* loaded from: classes28.dex */
public interface FeedHorizonPresenterHolderExt extends IFeedExt {
    String getHolderTag(C1663630tHi c1663630tHi);

    boolean isMeetCondition(CommonHorizonStruct commonHorizonStruct, int i, CommonHorizonParams commonHorizonParams);

    int layoutId();

    AbstractC1663820tI1 onCreatePreloader(CommonHorizonStruct commonHorizonStruct, CommonHorizonParams commonHorizonParams);

    void onViewCreated(C1663630tHi c1663630tHi, C1662890tGW c1662890tGW, CommonHorizonParams commonHorizonParams);
}
