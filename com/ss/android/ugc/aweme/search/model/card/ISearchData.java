package com.ss.android.ugc.aweme.search.model.card;

import X.AbstractC881080Yad;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.PopularRecommendData;
import com.ss.android.ugc.aweme.discover.model.suggest.PopularRecommendShowStatus;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.model.SearchCardTypeId;
import java.util.Map;

/* loaded from: classes15.dex */
public interface ISearchData extends IChannelLogData {
    String getAlaSrc();

    String getCardIdInOut();

    AbstractC881080Yad getCardStatusContext();

    SearchCardTypeId getCardTypeId();

    int getDocType();

    HostData getHostData();

    JsonObject getImpressionJsonObject();

    int getLayoutType();

    LogPbBean getLogPbBean();

    boolean getNeedDoubleColumnUpperDivider();

    PopularRecommendData getPopularRecommendData();

    PopularRecommendShowStatus getPopularRecommendShowStatus();

    String getSchemaCompat(boolean z);

    @Override // com.ss.android.ugc.aweme.search.model.card.IChannelLogData
    /* synthetic */ Map<String, String> getServerLogData();

    SearchCardUiInfo getUIInfo();

    boolean isFullSpan();

    void setCardIdInOut(String str);

    void setFullSpan(boolean z);

    void setLayoutType(int i);

    void setLogPbBean(LogPbBean logPbBean);

    void setNeedDoubleColumnUpperDivider(boolean z);

    void setParentLayoutInfo(Map<String, String> map);

    void setPopularRecommendData(PopularRecommendData popularRecommendData);

    void setPopularRecommendShowStatus(PopularRecommendShowStatus popularRecommendShowStatus);
}
