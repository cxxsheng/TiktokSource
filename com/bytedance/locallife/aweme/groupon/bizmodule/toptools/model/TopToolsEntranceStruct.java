package com.bytedance.locallife.aweme.groupon.bizmodule.toptools.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class TopToolsEntranceStruct {
    public boolean fromSetting;

    @SerializedName("item_list")
    public final List<EntranceStruct> itemList;

    public final TopToolsEntranceStruct copy(List<EntranceStruct> list) {
        return new TopToolsEntranceStruct(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TopToolsEntranceStruct) && Intrinsics.areEqual(this.itemList, ((TopToolsEntranceStruct) obj).itemList);
    }

    public int hashCode() {
        List<EntranceStruct> list = this.itemList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TopToolsEntranceStruct(itemList=");
        sb.append(this.itemList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getFromSetting() {
        return this.fromSetting;
    }

    public final List<EntranceStruct> getItemList() {
        return this.itemList;
    }

    public TopToolsEntranceStruct() {
        this(CollectionsKt__CollectionsKt.emptyList());
    }

    public final void setFromSetting(boolean z) {
        this.fromSetting = z;
    }

    public TopToolsEntranceStruct(List<EntranceStruct> list) {
        this.itemList = list;
    }
}
