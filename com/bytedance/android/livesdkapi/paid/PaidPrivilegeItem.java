package com.bytedance.android.livesdkapi.paid;

import X.C1751206mh;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes34.dex */
public final class PaidPrivilegeItem implements Serializable {
    public static final C1751206mh Companion = new Object() { // from class: X.06mh
    };
    public int clickVideoIndex;
    public Map<String, String> extraLogMap;
    public String hybridSchema;
    public boolean needBanRecord4Paid;
    public boolean needHistoryStart;
    public Integer type;
    public List<SimpleVideoItem> videoList;
    public String title = "";
    public String description = "";

    public final int getClickVideoIndex() {
        return this.clickVideoIndex;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Map<String, String> getExtraLogMap() {
        return this.extraLogMap;
    }

    public final String getHybridSchema() {
        return this.hybridSchema;
    }

    public final boolean getNeedBanRecord4Paid() {
        return this.needBanRecord4Paid;
    }

    public final boolean getNeedHistoryStart() {
        return this.needHistoryStart;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getType() {
        return this.type;
    }

    public final List<SimpleVideoItem> getVideoList() {
        return this.videoList;
    }

    public final void setClickVideoIndex(int i) {
        this.clickVideoIndex = i;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setExtraLogMap(Map<String, String> map) {
        this.extraLogMap = map;
    }

    public final void setHybridSchema(String str) {
        this.hybridSchema = str;
    }

    public final void setNeedBanRecord4Paid(boolean z) {
        this.needBanRecord4Paid = z;
    }

    public final void setNeedHistoryStart(boolean z) {
        this.needHistoryStart = z;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public final void setVideoList(List<SimpleVideoItem> list) {
        this.videoList = list;
    }
}
