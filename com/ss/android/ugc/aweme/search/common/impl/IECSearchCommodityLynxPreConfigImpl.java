package com.ss.android.ugc.aweme.search.common.impl;

import X.C1174310gYU;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.api.IECSearchCommodityLynxPreConfig;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* loaded from: classes20.dex */
public final class IECSearchCommodityLynxPreConfigImpl implements IECSearchCommodityLynxPreConfig {
    public static volatile IECSearchCommodityLynxPreConfigImpl LIZ;

    public static IECSearchCommodityLynxPreConfigImpl LIZ() {
        if (LIZ == null) {
            synchronized (IECSearchCommodityLynxPreConfigImpl.class) {
                if (LIZ == null) {
                    LIZ = new IECSearchCommodityLynxPreConfigImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.api.IECSearchCommodityLynxPreConfig
    public final int getECSearchPageType() {
        ECSearchParam eCSearchParam = (ECSearchParam) CollectionsKt___CollectionsKt.lastOrNull((List) C1174310gYU.LIZ);
        if (eCSearchParam != null) {
            return eCSearchParam.getPageType();
        }
        return 1;
    }
}
