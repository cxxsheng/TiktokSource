package com.ss.android.ugc.aweme.search.vos;

import com.ss.android.ugc.aweme.search.vos.ISearchAsrCore;
import kotlin.jvm.internal.ALambdaS884S0100000_53;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.ALambdaS989S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class SearchAsrCoreImpl implements ISearchAsrCore {
    public final ISearchAsrCore.AsrConsumer LIZ;
    public final ISearchAsrCore.AsrProvider LIZIZ;

    @Override // com.ss.android.ugc.aweme.search.vos.ISearchAsrCore
    public final void destroyHandle(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.search.vos.ISearchAsrCore
    public final void safeProcess(byte[] buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
    }

    public SearchAsrCoreImpl(ISearchAsrCore.AsrConsumer consumer, ISearchAsrCore.AsrProvider provider) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ = consumer;
        this.LIZIZ = provider;
        new ALambdaS937S0100000_53(this, 100);
        new ALambdaS989S0100000_53(this, 189);
        new ALambdaS884S0100000_53(this, 63);
        new ALambdaS884S0100000_53(this, 62);
        new ALambdaS937S0100000_53(this, 99);
        new ALambdaS884S0100000_53(this, 66);
        new ALambdaS884S0100000_53(this, 64);
        new ALambdaS884S0100000_53(this, 65);
    }
}
