package com.ss.android.ugc.aweme.impl;

import com.ss.android.ugc.aweme.commercialize.service.CommercializeFeedServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.interfaces.ICommercializeOptService;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class CommercializeOptImpl implements ICommercializeOptService {
    public static volatile CommercializeOptImpl LIZ;

    public static CommercializeOptImpl LIZ() {
        if (LIZ == null) {
            synchronized (CommercializeOptImpl.class) {
                if (LIZ == null) {
                    LIZ = new CommercializeOptImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.interfaces.ICommercializeOptService
    public final JSONObject getAdFpsMonitorInfo(Aweme aweme) {
        return CommercializeFeedServiceImpl.LJJJJZI().LJJIJIL(aweme);
    }
}
