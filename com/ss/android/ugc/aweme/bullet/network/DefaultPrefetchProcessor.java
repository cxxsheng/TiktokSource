package com.ss.android.ugc.aweme.bullet.network;

import X.C465640I7r;
import com.bytedance.ies.bullet.prefetchv2.INetworkExecutor;
import com.bytedance.ies.bullet.prefetchv2.PrefetchProcessor;

/* loaded from: classes26.dex */
public final class DefaultPrefetchProcessor extends PrefetchProcessor {
    @Override // com.bytedance.ies.bullet.prefetchv2.PrefetchProcessor
    public final INetworkExecutor provideNetworkExecutor() {
        return C465640I7r.LIZ;
    }
}
