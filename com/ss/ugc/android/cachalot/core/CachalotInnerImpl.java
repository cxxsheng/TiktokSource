package com.ss.ugc.android.cachalot.core;

import X.InterfaceC898080Z4x;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.search.cachalot.CachalotEventServiceImpl;
import com.ss.ugc.android.cachalot.api.ICachalotInner;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper;
import com.ss.ugc.android.cachalot.core.monitor.CachalotEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class CachalotInnerImpl implements ICachalotInner {
    public static volatile CachalotInnerImpl LIZIZ;

    public static CachalotInnerImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (CachalotInnerImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CachalotInnerImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.api.ICachalotInner
    public final Gson getGson() {
        CachalotEvent.IService iServiceLJ = CachalotEventServiceImpl.LJ();
        if (iServiceLJ != null) {
            return iServiceLJ.gson();
        }
        return null;
    }

    @Override // com.ss.ugc.android.cachalot.api.ICachalotInner
    public final InterfaceC898080Z4x LIZ(FeedModel feedModel) {
        Intrinsics.checkNotNullParameter(feedModel, "feedModel");
        return new FlatFeedModelToListHelper(feedModel);
    }
}
