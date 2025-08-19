package com.ss.android.ugc.aweme.feed.plato.business.experience.ab;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("feed_check_uid_opt_toast")
/* loaded from: classes.dex */
public final class FeedCheckUidOptToast {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedCheckUidOptToast$toast$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.ab.FeedCheckUidOptToast$toast$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = FeedCheckUidOptToast.LIZ;
            String strLJFF = c385001UvLJ.LJFF("feed_check_uid_opt_toast", "com/ss/android/ugc/aweme/feed/plato/business/experience/ab/FeedCheckUidOptToast", "", "default");
            if (strLJFF == null) {
                Lazy lazy2 = FeedCheckUidOptToast.LIZ;
                return "";
            }
            return strLJFF;
        }
    });
}
