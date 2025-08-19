package com.ss.android.ugc.aweme.inspire.detail.extension;

import X.C0M2Q;
import X.C816120Vt9;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailUIConfig;
import com.ss.android.ugc.aweme.feed.adapter.FeedTypeConfig;
import com.ss.android.ugc.aweme.feed.adapter.FeedTypeConfigKt;
import com.ss.android.ugc.aweme.inspire.detail.RecordInspireDetailBottomUIModule;
import com.ss.android.ugc.aweme.inspire.detail.RecordInspireDetailTopUIModule;
import com.ss.android.ugc.aweme.inspire.detail.model.RecordInspireDetailFeedParam;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS897S0100000_13;

/* loaded from: classes6.dex */
public final class RecordInspireDetailUIExtension extends DetailFeedUIExtension<RecordInspireDetailFeedParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public DetailUIConfig uiConfig() {
        return C0M2Q.LIZ(AFLambdaS367S0000000_13.get$arr$(169));
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public List<FeedTypeConfig> buildCommonTypeConfigList() {
        return CollectionsKt__CollectionsKt.mutableListOf(new FeedTypeConfig(38, AFLambdaS377S0000000_19.get$arr$(389), FeedTypeConfigKt.LIZ, new ALambdaS897S0100000_13(new C816120Vt9(), 550), "RecordInspireDetail"));
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public QUIModule bottomUIModule(int i) {
        return new RecordInspireDetailBottomUIModule(i, getDetailFeedContext());
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public QUIModule topUIModule(int i) {
        return new RecordInspireDetailTopUIModule(i, getDetailFeedContext());
    }
}
