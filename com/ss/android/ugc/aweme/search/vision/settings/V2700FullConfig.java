package com.ss.android.ugc.aweme.search.vision.settings;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* loaded from: classes20.dex */
public final class V2700FullConfig {

    @SerializedName("opt_release_enable")
    public int enable = 1;

    @SerializedName("forbidden_channel_list")
    public ArrayList<String> forbiddenChannelList;

    @SerializedName("passed_entrance_list")
    public ArrayList<String> passedEntranceList;

    public final int getEnable() {
        return this.enable;
    }

    public final ArrayList<String> getForbiddenChannelList() {
        return this.forbiddenChannelList;
    }

    public final ArrayList<String> getPassedEntranceList() {
        return this.passedEntranceList;
    }

    public V2700FullConfig() {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("ecom_search_similar_product");
        this.forbiddenChannelList = arrayList;
        ArrayList<String> arrayList2 = new ArrayList<>();
        arrayList2.add("ecom_photo_search_out_sale_have_notice");
        arrayList2.add("ecom_photo_search_out_sale_no_notice");
        arrayList2.add("ecom_photo_search_goods_limit_single_sku");
        arrayList2.add("ecom_photo_search_goods_limit_multi_sku");
        this.passedEntranceList = arrayList2;
    }

    public final void setEnable(int i) {
        this.enable = i;
    }

    public final void setForbiddenChannelList(ArrayList<String> arrayList) {
        this.forbiddenChannelList = arrayList;
    }

    public final void setPassedEntranceList(ArrayList<String> arrayList) {
        this.passedEntranceList = arrayList;
    }
}
