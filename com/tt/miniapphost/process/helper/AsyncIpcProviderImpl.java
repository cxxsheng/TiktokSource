package com.tt.miniapphost.process.helper;

import android.os.Bundle;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import kotlin.jvm.internal.ALambdaS10S0111000_11;

/* loaded from: classes4.dex */
public final class AsyncIpcProviderImpl implements AsyncIpcProvider {
    @Override // com.tt.miniapphost.process.helper.AsyncIpcProvider
    public void asyncChildToHostIpcHandler(int i, boolean z, Bundle bundle) {
        BdpPool.runOnMain(new ALambdaS10S0111000_11(i, bundle, z, 0));
    }

    @Override // com.tt.miniapphost.process.helper.AsyncIpcProvider
    public void asyncHostToChildIpcHandler(int i, boolean z, Bundle bundle) {
        BdpPool.runOnMain(new ALambdaS10S0111000_11(i, bundle, z, 1));
    }
}
