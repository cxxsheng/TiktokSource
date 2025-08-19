package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("feed_interested_provider")
/* loaded from: classes.dex */
public final class FeedInterestedProvider {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedInterestedProvider$InterestedProviders$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.experiment.FeedInterestedProvider$InterestedProviders$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "feed_interested_provider", 31744, "tlb;personal_item;sati_stand_by;personal_id;aweme_strcuts;hottest_item;hottest_id;file;hottest_structs");
        }
    });
}
