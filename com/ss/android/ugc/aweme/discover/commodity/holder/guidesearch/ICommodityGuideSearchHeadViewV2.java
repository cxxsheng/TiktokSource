package com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWordsV2;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;

/* loaded from: classes20.dex */
public interface ICommodityGuideSearchHeadViewV2 {
    void bindData(GuideSearchWordsV2 guideSearchWordsV2, String str, String str2, String str3, CommonListener commonListener);

    int getViewHeight();

    int getViewVisibility();

    void setAttachFragment(Fragment fragment);

    void setIsPreChunkData(Boolean bool);

    void setSearchResultParam(SearchResultParam searchResultParam);

    void setViewPagerVisibility(int i);

    void setViewVisibility(int i);
}
