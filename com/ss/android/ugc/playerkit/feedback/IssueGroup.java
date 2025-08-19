package com.ss.android.ugc.playerkit.feedback;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class IssueGroup implements Serializable {
    public final String groupID;
    public final int groupNameID;
    public final int itemsID;

    public final IssueGroup copy(int i, int i2, String str) {
        return new IssueGroup(i, i2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IssueGroup)) {
            return false;
        }
        IssueGroup issueGroup = (IssueGroup) obj;
        return this.groupNameID == issueGroup.groupNameID && this.itemsID == issueGroup.itemsID && Intrinsics.areEqual(this.groupID, issueGroup.groupID);
    }

    public int hashCode() {
        int i = ((this.groupNameID * 31) + this.itemsID) * 31;
        String str = this.groupID;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IssueGroup(groupNameID=");
        sb.append(this.groupNameID);
        sb.append(", itemsID=");
        sb.append(this.itemsID);
        sb.append(", groupID=");
        sb.append(this.groupID);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getGroupID() {
        return this.groupID;
    }

    public final int getGroupNameID() {
        return this.groupNameID;
    }

    public final int getItemsID() {
        return this.itemsID;
    }

    public IssueGroup(int i, int i2, String str) {
        this.groupNameID = i;
        this.itemsID = i2;
        this.groupID = str;
    }
}
