package com.ss.android.ugc.aweme.location;

import com.bytedance.bdlocation.log.Logger;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes41.dex */
public final class LocationInitServiceDefaultImpl implements ILocationInitService {
    @Override // com.ss.android.ugc.aweme.location.ILocationInitService
    public final String LIZ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocationInitServiceDefaultImpl.initLocation invoked, syncInit: ");
        sb.append(z);
        Logger.e(StringBuilderCache.release(sb), new RuntimeException());
        return "error_default_impl";
    }
}
