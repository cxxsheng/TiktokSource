package com.ss.android.ugc.aweme.feed.plato.business.experience.ab;

import X.C03TT;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.bean.SingleFeedSequenceConfigData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@SettingsKey("single_column_feed_sequence_list_config")
/* loaded from: classes12.dex */
public final class SingleColumnFeedSequenceListConfig {

    @Group(isDefault = true)
    public static final SingleFeedSequenceConfigData[] LIZ = new SingleFeedSequenceConfigData[0];
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(421));

    public static List LIZ() {
        ArrayList arrayList = new ArrayList();
        for (SingleFeedSequenceConfigData singleFeedSequenceConfigData : (SingleFeedSequenceConfigData[]) LIZIZ.getValue()) {
            C03TT c03ttLIZIZ = singleFeedSequenceConfigData.LIZIZ();
            if (c03ttLIZIZ != null) {
                arrayList.add(c03ttLIZIZ);
            }
        }
        return arrayList;
    }
}
