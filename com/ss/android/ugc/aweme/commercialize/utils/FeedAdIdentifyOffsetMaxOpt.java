package com.ss.android.ugc.aweme.commercialize.utils;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("feed_ad_identify_offset_max")
/* loaded from: classes.dex */
public final class FeedAdIdentifyOffsetMaxOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedAdIdentifyOffsetMaxOpt$count$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.commercialize.utils.FeedAdIdentifyOffsetMaxOpt$count$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = FeedAdIdentifyOffsetMaxOpt.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(5, "feed_ad_identify_offset_max", "com/ss/android/ugc/aweme/commercialize/utils/FeedAdIdentifyOffsetMaxOpt", "default"));
        }
    });
}
