package com.ss.android.ugc.aweme.search.vos;

import com.ss.android.ugc.aweme.search.vos.ISearchAsrCore;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class SearchAsrServiceImpl implements ISearchAsrService {
    public static volatile SearchAsrServiceImpl LIZ;

    public static SearchAsrServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (SearchAsrServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SearchAsrServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.vos.ISearchAsrService
    public final ISearchAsrCore buildSearchAsrCore(ISearchAsrCore.AsrConsumer consumer, ISearchAsrCore.AsrProvider provider) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new SearchAsrCoreImpl(consumer, provider);
    }
}
