package com.ss.android.ugc.aweme.live.livehostimpl;

import android.view.View;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.android.livehostapi.business.IBcmSearchTrack;
import com.ss.android.ugc.aweme.search.common.impl.SearchBcmServiceDelegate;
import com.ss.android.ugc.aweme.search.ecommerce.api.SearchBcmService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class BcmSearchTracker implements IBcmSearchTrack {
    @Override // com.bytedance.android.livehostapi.business.IBcmSearchTrack
    public String getPageId(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return BtmSDK.INSTANCE.getPageId(PageFinder.via(view));
    }

    @Override // com.bytedance.android.livehostapi.business.IBcmSearchTrack
    public Map<String, Object> appendSearchParams(String pageId, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        EcomBcmTracker.appendEventParams(PageFinder.via(pageId), map);
        return map;
    }

    @Override // com.bytedance.android.livehostapi.business.IBcmSearchTrack
    public void appendSearchParams(View view, String str, String str2, String str3) {
        if (view == null || str3 == null) {
            return;
        }
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("search_params", str3);
        if (str != null) {
            bcmParams.put("enter_from_merge", str);
        }
        if (str2 != null) {
            bcmParams.put("enter_method", str2);
        }
        SearchBcmService searchBcmServiceLIZJ = SearchBcmServiceDelegate.LIZJ();
        if (searchBcmServiceLIZJ != null) {
            searchBcmServiceLIZJ.appendStandardBcmParams(bcmParams, str3);
        }
        PageFinder pageFinderVia = PageFinder.via(view);
        EcomBcmTracker.LIZJ.getClass();
        EcomBcmTracker.LIZ().setPageParams(pageFinderVia, bcmParams);
    }
}
