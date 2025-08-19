package com.ss.android.ugc.aweme.feed.model.coordinator;

import X.C1023860cdp;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.data.processor.FTFeedRequestInsertAidPriority;
import java.util.List;
import kotlin.Pair;

/* loaded from: classes17.dex */
public interface IFTFeedSendRequestProxy {

    public static final class DefaultImpls {
    }

    Pair<String, FTFeedRequestInsertAidPriority> LIZ();

    boolean LJJIJLIJ(int i, C1023860cdp c1023860cdp);

    boolean Q0();

    List<FamiliarFeed> getItems();

    boolean hasMore();
}
