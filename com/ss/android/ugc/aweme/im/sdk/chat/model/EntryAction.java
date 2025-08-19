package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class EntryAction {

    @SerializedName("add")
    public final List<String> addId;

    @SerializedName("del")
    public final List<String> delId;

    @SerializedName("modify")
    public final List<String> modifyId;

    public final EntryAction copy(List<String> list, List<String> list2, List<String> list3) {
        return new EntryAction(list, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EntryAction)) {
            return false;
        }
        EntryAction entryAction = (EntryAction) obj;
        return Intrinsics.areEqual(this.addId, entryAction.addId) && Intrinsics.areEqual(this.modifyId, entryAction.modifyId) && Intrinsics.areEqual(this.delId, entryAction.delId);
    }

    public int hashCode() {
        List<String> list = this.addId;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.modifyId;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.delId;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EntryAction(addId=");
        sb.append(this.addId);
        sb.append(", modifyId=");
        sb.append(this.modifyId);
        sb.append(", delId=");
        sb.append(this.delId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getAddId() {
        return this.addId;
    }

    public final List<String> getDelId() {
        return this.delId;
    }

    public final List<String> getModifyId() {
        return this.modifyId;
    }

    public EntryAction() {
        this(null, null, null);
    }

    public EntryAction(List<String> list, List<String> list2, List<String> list3) {
        this.addId = list;
        this.modifyId = list2;
        this.delId = list3;
    }
}
