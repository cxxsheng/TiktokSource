package com.ss.android.ugc.aweme.live.goodsshelves.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class CardTabInfo implements Serializable {

    @SerializedName("card_list")
    public final List<String> cardList;

    @SerializedName("tab_extra_map")
    public final TabExtraText tabExtraText;

    @SerializedName("tab_id")
    public final int tabId;

    @SerializedName("tab_name")
    public final String tabName;

    @SerializedName("tab_name_en")
    public final String tabNameEn;

    public final CardTabInfo copy(int i, String str, List<String> list, TabExtraText tabExtraText, String str2) {
        return new CardTabInfo(i, str, list, tabExtraText, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CardTabInfo)) {
            return false;
        }
        CardTabInfo cardTabInfo = (CardTabInfo) obj;
        return this.tabId == cardTabInfo.tabId && Intrinsics.areEqual(this.tabName, cardTabInfo.tabName) && Intrinsics.areEqual(this.cardList, cardTabInfo.cardList) && Intrinsics.areEqual(this.tabExtraText, cardTabInfo.tabExtraText) && Intrinsics.areEqual(this.tabNameEn, cardTabInfo.tabNameEn);
    }

    public int hashCode() {
        int i = this.tabId * 31;
        String str = this.tabName;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.cardList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        TabExtraText tabExtraText = this.tabExtraText;
        int iHashCode3 = (iHashCode2 + (tabExtraText == null ? 0 : tabExtraText.hashCode())) * 31;
        String str2 = this.tabNameEn;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardTabInfo(tabId=");
        sb.append(this.tabId);
        sb.append(", tabName=");
        sb.append(this.tabName);
        sb.append(", cardList=");
        sb.append(this.cardList);
        sb.append(", tabExtraText=");
        sb.append(this.tabExtraText);
        sb.append(", tabNameEn=");
        sb.append(this.tabNameEn);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getCardList() {
        return this.cardList;
    }

    public final TabExtraText getTabExtraText() {
        return this.tabExtraText;
    }

    public final int getTabId() {
        return this.tabId;
    }

    public final String getTabName() {
        return this.tabName;
    }

    public final String getTabNameEn() {
        return this.tabNameEn;
    }

    public CardTabInfo() {
        this(1, null, null, null, null);
    }

    public CardTabInfo(int i, String str, List<String> list, TabExtraText tabExtraText, String str2) {
        this.tabId = i;
        this.tabName = str;
        this.cardList = list;
        this.tabExtraText = tabExtraText;
        this.tabNameEn = str2;
    }
}
