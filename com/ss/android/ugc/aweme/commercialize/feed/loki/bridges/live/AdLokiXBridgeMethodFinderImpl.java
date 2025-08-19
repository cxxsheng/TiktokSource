package com.ss.android.ugc.aweme.commercialize.feed.loki.bridges.live;

import com.ss.android.ugc.aweme.commercialize.feed.loki.bridges.LokiXBridgeMethodFinderImpl;
import com.ss.android.ugc.aweme.live.IAdLokiXBridgeMethodFinderService;

/* loaded from: classes40.dex */
public final class AdLokiXBridgeMethodFinderImpl implements IAdLokiXBridgeMethodFinderService {
    public static volatile AdLokiXBridgeMethodFinderImpl LIZ;

    public static AdLokiXBridgeMethodFinderImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (AdLokiXBridgeMethodFinderImpl.class) {
                if (LIZ == null) {
                    LIZ = new AdLokiXBridgeMethodFinderImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.live.IAdLokiXBridgeMethodFinderService
    public final LokiXBridgeMethodFinderImpl LIZ() {
        return new LokiXBridgeMethodFinderImpl();
    }
}
