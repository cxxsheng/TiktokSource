package com.ss.android.ugc.aweme.discover.commodity;

import android.net.Uri;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.ss.android.ugc.aweme.discover.model.ISearchCommodityLynxParam;
import java.util.Map;

/* loaded from: classes15.dex */
public interface ISearchCommodityAdapter {

    public static final class DefaultImpls {
        public static int getPageType(ISearchCommodityAdapter iSearchCommodityAdapter) {
            return 1;
        }
    }

    void LJJIIZ(Uri uri, AnnieXLynxView annieXLynxView);

    void LLLFZ(int i);

    ISearchCommodityLynxParam getCommodityLynxParam();

    Map<String, Object> getCurrentState();

    int getPageType();
}
