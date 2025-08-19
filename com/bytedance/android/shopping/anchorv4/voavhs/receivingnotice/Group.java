package com.bytedance.android.shopping.anchorv4.voavhs.receivingnotice;

import com.bytedance.android.shopping.anchorv4.dto.components.LongContentLabelComponent;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextElement;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class Group implements Serializable {

    @SerializedName("group_name")
    public final TextElement groupName;

    @SerializedName("group_tips")
    public final List<LongContentLabelComponent> groupTips;

    public final Group copy(TextElement textElement, List<? extends LongContentLabelComponent> list) {
        return new Group(textElement, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Group)) {
            return false;
        }
        Group group = (Group) obj;
        return Intrinsics.areEqual(this.groupName, group.groupName) && Intrinsics.areEqual(this.groupTips, group.groupTips);
    }

    public int hashCode() {
        TextElement textElement = this.groupName;
        int iHashCode = (textElement == null ? 0 : textElement.hashCode()) * 31;
        List<LongContentLabelComponent> list = this.groupTips;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Group(groupName=");
        sb.append(this.groupName);
        sb.append(", groupTips=");
        sb.append(this.groupTips);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final TextElement getGroupName() {
        return this.groupName;
    }

    public final List<LongContentLabelComponent> getGroupTips() {
        return this.groupTips;
    }

    public Group() {
        this(null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Group(TextElement textElement, List<? extends LongContentLabelComponent> list) {
        this.groupName = textElement;
        this.groupTips = list;
    }
}
