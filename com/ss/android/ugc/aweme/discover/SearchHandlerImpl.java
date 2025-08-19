package com.ss.android.ugc.aweme.discover;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.search.ISearchHandler;

/* loaded from: classes12.dex */
public final class SearchHandlerImpl implements ISearchHandler {
    public static SearchHandlerImpl LIZIZ() {
        return new SearchHandlerImpl();
    }

    public static ISearchHandler LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchHandler.class, false);
        if (serviceFromMap != null) {
            return (ISearchHandler) serviceFromMap;
        }
        return new SearchHandlerImpl();
    }
}
