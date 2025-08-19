package com.ss.android.ugc.aweme.discover.commodity.debug;

import com.ss.android.ugc.aweme.search.api.business.commodity.ISearchDRDebugService;

/* loaded from: classes12.dex */
public final class SearchDRDebugServiceImpl implements ISearchDRDebugService {
    public static volatile SearchDRDebugServiceImpl LIZ;

    public static SearchDRDebugServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (SearchDRDebugServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SearchDRDebugServiceImpl();
                }
            }
        }
        return LIZ;
    }
}
