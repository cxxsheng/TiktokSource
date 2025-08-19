package com.bytedance.android.shopping.anchorv4.voavhs.receivingnotice;

import com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4Tab implements Serializable {

    @SerializedName("groups")
    public final List<Group> groups;

    @SerializedName("tab_name")
    public final TextWithOneIconElement tabName;

    public final AnchorV4Tab copy(TextWithOneIconElement textWithOneIconElement, List<Group> list) {
        return new AnchorV4Tab(textWithOneIconElement, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV4Tab)) {
            return false;
        }
        AnchorV4Tab anchorV4Tab = (AnchorV4Tab) obj;
        return Intrinsics.areEqual(this.tabName, anchorV4Tab.tabName) && Intrinsics.areEqual(this.groups, anchorV4Tab.groups);
    }

    public int hashCode() {
        TextWithOneIconElement textWithOneIconElement = this.tabName;
        int iHashCode = (textWithOneIconElement == null ? 0 : textWithOneIconElement.hashCode()) * 31;
        List<Group> list = this.groups;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4Tab(tabName=");
        sb.append(this.tabName);
        sb.append(", groups=");
        sb.append(this.groups);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Group> getGroups() {
        return this.groups;
    }

    public final TextWithOneIconElement getTabName() {
        return this.tabName;
    }

    public AnchorV4Tab() {
        this(null, null);
    }

    public AnchorV4Tab(TextWithOneIconElement textWithOneIconElement, List<Group> list) {
        this.tabName = textWithOneIconElement;
        this.groups = list;
    }
}
