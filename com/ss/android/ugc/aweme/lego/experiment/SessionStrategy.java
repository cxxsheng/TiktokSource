package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* loaded from: classes17.dex */
public final class SessionStrategy {

    @SerializedName(alternate = {"il"}, value = "items")
    public List<SessionStrategyItem> items;

    @SerializedName(alternate = {"t"}, value = "type")
    public int type;

    public final List<SessionStrategyItem> getItems() {
        return this.items;
    }

    public final int getType() {
        return this.type;
    }

    public String toString() {
        String strJoinToString$default;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SessionStrategy{type=");
        sb.append(this.type);
        sb.append(", items=[");
        List<SessionStrategyItem> list = this.items;
        if (list == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, null, 63, null)) == null) {
            strJoinToString$default = "";
        }
        sb.append(strJoinToString$default);
        sb.append("]}");
        return StringBuilderCache.release(sb);
    }

    public final String[] joinToStringArray() {
        ArrayList arrayList = new ArrayList();
        List<SessionStrategyItem> list = this.items;
        if (list != null) {
            for (SessionStrategyItem sessionStrategyItem : list) {
                if (sessionStrategyItem.getMinLevel() < 0) {
                    arrayList.add("0");
                } else {
                    arrayList.add(String.valueOf(sessionStrategyItem.getMinLevel()));
                }
                if (sessionStrategyItem.getMaxLevel() < 0) {
                    arrayList.add("0");
                } else {
                    arrayList.add(String.valueOf(sessionStrategyItem.getMaxLevel()));
                }
                arrayList.add(String.valueOf(sessionStrategyItem.getScheduleType()));
                arrayList.add(String.valueOf(sessionStrategyItem.getResourceType()));
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public final void setItems(List<SessionStrategyItem> list) {
        this.items = list;
    }

    public final void setType(int i) {
        this.type = i;
    }
}
