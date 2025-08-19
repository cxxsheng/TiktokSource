package com.ss.android.ugc.aweme.innerpush.pull;

import bolts.Task;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.innerpush.pull.model.PsortPushResponse;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PsortPushApiHelper {
    public static final PsortPushApiHelper INSTANCE = new PsortPushApiHelper();
    public static final String PSORT_API_HOST;
    public static final Lazy psortPushApi$delegate;

    private final PsortPushApi getPsortPushApi() {
        return (PsortPushApi) psortPushApi$delegate.getValue();
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
        PSORT_API_HOST = StringBuilderCache.release(sb);
        psortPushApi$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(204));
    }

    public final Task<PsortPushResponse> pullMessage(String pushType, String str) {
        Intrinsics.checkNotNullParameter(pushType, "pushType");
        PsortPushApi psortPushApi = getPsortPushApi();
        if (psortPushApi != null) {
            return psortPushApi.pullMessage(pushType, str);
        }
        return null;
    }
}
