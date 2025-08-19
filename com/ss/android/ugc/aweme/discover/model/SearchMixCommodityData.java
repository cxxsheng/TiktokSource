package com.ss.android.ugc.aweme.discover.model;

import X.C709902j8;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes15.dex */
public class SearchMixCommodityData implements Serializable {
    public static final Aweme FAKE_AWEME = new Aweme();
    public List<Aweme> commodityAwemeList;

    @SerializedName("dark_icon")
    public String darkIcon;

    @SerializedName("doc_id")
    public String docId;
    public int docType;
    public boolean hasMoreCommodity;

    @SerializedName("light_icon")
    public String lightIcon;

    @SerializedName("new_goods_item")
    public List<SearchAggregateCommodity> newCommodityList;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;
    public LinkedHashMap<String, List<SearchCommodityAwemeExtra>> extraList = new LinkedHashMap<>();
    public int mLoadCommodityState = 0;

    public int getLoadCommodityState() {
        return this.mLoadCommodityState;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.docId, this.title, this.newCommodityList, Boolean.valueOf(this.hasMoreCommodity), Integer.valueOf(this.docType)});
    }

    public List<Aweme> getCommodityAwemeList() {
        if (this.newCommodityList == null) {
            return null;
        }
        if (this.commodityAwemeList == null) {
            this.commodityAwemeList = new ArrayList();
            for (int i = 0; i < this.newCommodityList.size(); i++) {
                SearchAggregateCommodity searchAggregateCommodity = this.newCommodityList.get(i);
                int iIntValue = searchAggregateCommodity.getResultType().intValue();
                if ((iIntValue == 2 || iIntValue == 6 || iIntValue == 41) && searchAggregateCommodity.getAweme() != null) {
                    this.commodityAwemeList.add(searchAggregateCommodity.getAweme());
                } else {
                    this.commodityAwemeList.add(FAKE_AWEME);
                }
            }
        }
        return this.commodityAwemeList;
    }

    public void setLoadCommodityState(int i) {
        this.mLoadCommodityState = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SearchMixCommodityData searchMixCommodityData = (SearchMixCommodityData) obj;
        if (this.hasMoreCommodity == searchMixCommodityData.hasMoreCommodity && this.docType == searchMixCommodityData.docType && C709902j8.LIZ(this.docId, searchMixCommodityData.docId) && C709902j8.LIZ(this.title, searchMixCommodityData.title) && C709902j8.LIZ(this.newCommodityList, searchMixCommodityData.newCommodityList)) {
            return true;
        }
        return false;
    }
}
