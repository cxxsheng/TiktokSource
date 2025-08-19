package com.ss.android.ugc.aweme.search.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAwemeExtra;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes15.dex */
public class SearchWeakLiveAladdin implements Serializable {

    @SerializedName("lives")
    public List<Aweme> awemeList = new ArrayList();

    @SerializedName("doc_id")
    public String docId = "";

    @SerializedName("is_more")
    public boolean hasMore = false;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title = "";
    public HashMap<String, List<SearchCommodityAwemeExtra>> commodityMap = new LinkedHashMap();
}
