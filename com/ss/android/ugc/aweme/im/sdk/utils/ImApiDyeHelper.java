package com.ss.android.ugc.aweme.im.sdk.utils;

import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class ImApiDyeHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(final boolean z) {
        Object second = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.im.sdk.utils.ImApiDyeHelper$getDyeTag$provider$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return !z ? 1 : 0;
            }
        }).second;
        Intrinsics.checkNotNullExpressionValue(second, "second");
        return (String) second;
    }
}
