package com.ss.android.ugc.aweme.bizmodule.common.tabnotice.topguide;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class GrouponFeedInsertCards {

    @SerializedName("enable_groupon_guide_cards")
    public final Boolean enable;

    @SerializedName("expose_card_conf")
    public final List<ExposeCardConf> exposeCardConf;

    @SerializedName("raw_data")
    public final String grouponFrontCardRawData;

    public final GrouponFeedInsertCards copy(Boolean bool, List<ExposeCardConf> list, String str) {
        return new GrouponFeedInsertCards(bool, list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GrouponFeedInsertCards)) {
            return false;
        }
        GrouponFeedInsertCards grouponFeedInsertCards = (GrouponFeedInsertCards) obj;
        return Intrinsics.areEqual(this.enable, grouponFeedInsertCards.enable) && Intrinsics.areEqual(this.exposeCardConf, grouponFeedInsertCards.exposeCardConf) && Intrinsics.areEqual(this.grouponFrontCardRawData, grouponFeedInsertCards.grouponFrontCardRawData);
    }

    public int hashCode() {
        Boolean bool = this.enable;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        List<ExposeCardConf> list = this.exposeCardConf;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.grouponFrontCardRawData;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrouponFeedInsertCards(enable=");
        sb.append(this.enable);
        sb.append(", exposeCardConf=");
        sb.append(this.exposeCardConf);
        sb.append(", grouponFrontCardRawData=");
        sb.append(this.grouponFrontCardRawData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getEnable() {
        return this.enable;
    }

    public final List<ExposeCardConf> getExposeCardConf() {
        return this.exposeCardConf;
    }

    public final String getGrouponFrontCardRawData() {
        return this.grouponFrontCardRawData;
    }

    public GrouponFeedInsertCards() {
        this(null, null, null);
    }

    public GrouponFeedInsertCards(Boolean bool, List<ExposeCardConf> list, String str) {
        this.enable = bool;
        this.exposeCardConf = list;
        this.grouponFrontCardRawData = str;
    }
}
