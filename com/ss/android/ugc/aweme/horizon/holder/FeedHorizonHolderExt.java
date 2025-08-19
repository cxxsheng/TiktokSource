package com.ss.android.ugc.aweme.horizon.holder;

import X.AbstractC1663530tHY;
import X.AbstractC1663820tI1;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.horizon.holder.lynx.HorizonLynxViewHolder;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;

/* loaded from: classes28.dex */
public interface FeedHorizonHolderExt extends IFeedExt {
    void LIZ(AbstractC1663530tHY abstractC1663530tHY);

    HorizonLynxViewHolder LIZIZ(ViewGroup viewGroup, CommonHorizonParams commonHorizonParams);

    boolean isMeetCondition(CommonHorizonStruct commonHorizonStruct, int i, CommonHorizonParams commonHorizonParams);

    AbstractC1663820tI1 onCreatePreloader(CommonHorizonStruct commonHorizonStruct, CommonHorizonParams commonHorizonParams);
}
