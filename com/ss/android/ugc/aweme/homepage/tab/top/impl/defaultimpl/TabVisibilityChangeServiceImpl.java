package com.ss.android.ugc.aweme.homepage.tab.top.impl.defaultimpl;

import X.C0XTY;
import com.ss.android.ugc.aweme.api.tab.ability.ITabVisibilityChangeService;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class TabVisibilityChangeServiceImpl implements ITabVisibilityChangeService {
    public static volatile TabVisibilityChangeServiceImpl LIZIZ;
    public final Map<String, List<C0XTY>> LIZ = new LinkedHashMap();

    public static TabVisibilityChangeServiceImpl LIZJ() {
        if (LIZIZ == null) {
            synchronized (TabVisibilityChangeServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new TabVisibilityChangeServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITabVisibilityChangeService
    public final Map<String, List<C0XTY>> LIZ() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITabVisibilityChangeService
    public final void LIZIZ(C0XTY listener, String tabId) {
        List list;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (((LinkedHashMap) this.LIZ).get(tabId) == null) {
            this.LIZ.put(tabId, new ArrayList());
        }
        List list2 = (List) ((LinkedHashMap) this.LIZ).get(tabId);
        if (list2 != null && !list2.contains(listener) && (list = (List) ((LinkedHashMap) this.LIZ).get(tabId)) != null) {
            list.add(listener);
        }
    }
}
