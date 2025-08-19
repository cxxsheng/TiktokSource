package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.dataplatform.ExperimentManager;
import com.bytedance.dataplatform.client.ClientDataSource;
import com.bytedance.dataplatform.client.ClientGroup;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("cache_duplicates_request_shunt")
/* loaded from: classes.dex */
public final class FeedCacheDuplicatesRequestShuntExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedCacheDuplicatesRequestShuntExp$vid$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.experiment.FeedCacheDuplicatesRequestShuntExp$vid$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = FeedCacheDuplicatesRequestShuntExp.LIZ;
            return c385001UvLJ.LJFF("cache_duplicates_request_shunt", "com/ss/android/ugc/aweme/experiment/FeedCacheDuplicatesRequestShuntExp", "", "default");
        }
    });

    public static void LIZ() {
        Class cls = Integer.TYPE;
        String[] strArr = {"cache_duplicates_request_shunt_vid"};
        ClientGroup[] clientGroupArr = new ClientGroup[1];
        String str = "";
        String string = Keva.getRepo("cache_duplicates_request_shunt").getString("vid", "");
        Lazy lazy = LIZ;
        if (Intrinsics.areEqual(string, lazy.getValue())) {
            Intrinsics.checkNotNull(string);
            str = string;
        } else if (Intrinsics.areEqual(lazy.getValue(), "")) {
            Keva.getRepo("cache_duplicates_request_shunt").clear();
        }
        clientGroupArr[0] = new ClientGroup(str, 1.0d, 0);
        ExperimentManager.getExperimentValue("cache_duplicates_request_shunt_vid", cls, 0, false, true, new ClientDataSource("com.ss.android.ugc.aweme.feed.experiment.FeedCacheDuplicatesRequestShuntExp", 0.0d, "launch", strArr, clientGroupArr));
    }
}
