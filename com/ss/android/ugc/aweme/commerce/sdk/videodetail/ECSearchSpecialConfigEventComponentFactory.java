package com.ss.android.ugc.aweme.commerce.sdk.videodetail;

import X.C1027390cjW;
import X.InterfaceC1659530tB6;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class ECSearchSpecialConfigEventComponentFactory implements IBaseListFragmentComponentFactory {
    public static ECSearchSpecialConfigEventComponentFactory LJJIIJ() {
        return new ECSearchSpecialConfigEventComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.commerce.sdk.videodetail.ECSearchSpecialConfigEventComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ECSearchSpecialConfigEventComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        String strOptString;
        JSONObject jSONObjectLJ;
        JSONObject jSONObjectLJ2;
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("searchId = ");
        sb.append(feedParam.getSearchId());
        sb.append(" searchParamsSearchId = ");
        String searchParams = feedParam.getSearchParams();
        String strOptString2 = null;
        if (searchParams != null && (jSONObjectLJ2 = C1027390cjW.LJ(searchParams)) != null) {
            strOptString = jSONObjectLJ2.optString("search_id");
        } else {
            strOptString = null;
        }
        sb.append(strOptString);
        Logger.d("ECSearchSpecialConfigEventComponentFactory", StringBuilderCache.release(sb));
        if (!C1027390cjW.LIZ(feedParam.getSearchId())) {
            String searchParams2 = feedParam.getSearchParams();
            if (searchParams2 != null && (jSONObjectLJ = C1027390cjW.LJ(searchParams2)) != null) {
                strOptString2 = jSONObjectLJ.optString("search_id");
            }
            if (!C1027390cjW.LIZ(strOptString2)) {
                return false;
            }
            return true;
        }
        return true;
    }
}
