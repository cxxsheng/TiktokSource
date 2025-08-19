package com.ss.android.ugc.aweme.lvideo.theater.dynamic.idl;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LvTheaterSettingData {

    @SerializedName("card_decorations")
    public ListDecoration ListDecoration;

    @SerializedName("card_descriptions")
    public List<CardDescription> cardDescriptions;

    @SerializedName("single_card_ui")
    public List<SingleCardUI> cardUI;

    public final LvTheaterSettingData copy(ListDecoration listDecoration, List<CardDescription> list, List<SingleCardUI> list2) {
        return new LvTheaterSettingData(listDecoration, list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LvTheaterSettingData)) {
            return false;
        }
        LvTheaterSettingData lvTheaterSettingData = (LvTheaterSettingData) obj;
        return Intrinsics.areEqual(this.ListDecoration, lvTheaterSettingData.ListDecoration) && Intrinsics.areEqual(this.cardDescriptions, lvTheaterSettingData.cardDescriptions) && Intrinsics.areEqual(this.cardUI, lvTheaterSettingData.cardUI);
    }

    public int hashCode() {
        ListDecoration listDecoration = this.ListDecoration;
        int iHashCode = (listDecoration == null ? 0 : listDecoration.hashCode()) * 31;
        List<CardDescription> list = this.cardDescriptions;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<SingleCardUI> list2 = this.cardUI;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LvTheaterSettingData(ListDecoration=");
        sb.append(this.ListDecoration);
        sb.append(", cardDescriptions=");
        sb.append(this.cardDescriptions);
        sb.append(", cardUI=");
        sb.append(this.cardUI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<CardDescription> getCardDescriptions() {
        return this.cardDescriptions;
    }

    public final List<SingleCardUI> getCardUI() {
        return this.cardUI;
    }

    public final ListDecoration getListDecoration() {
        return this.ListDecoration;
    }

    public LvTheaterSettingData() {
        this(new ListDecoration(), new ArrayList(), new ArrayList());
    }

    public final void setCardDescriptions(List<CardDescription> list) {
        this.cardDescriptions = list;
    }

    public final void setCardUI(List<SingleCardUI> list) {
        this.cardUI = list;
    }

    public final void setListDecoration(ListDecoration listDecoration) {
        this.ListDecoration = listDecoration;
    }

    public LvTheaterSettingData(ListDecoration listDecoration, List<CardDescription> list, List<SingleCardUI> list2) {
        this.ListDecoration = listDecoration;
        this.cardDescriptions = list;
        this.cardUI = list2;
    }
}
