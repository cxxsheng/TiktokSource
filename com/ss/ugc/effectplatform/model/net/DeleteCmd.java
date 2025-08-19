package com.ss.ugc.effectplatform.model.net;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class DeleteCmd implements Serializable {
    public List<String> busi_key_list;
    public List<String> resource_key_list;

    public final DeleteCmd copy(List<String> list, List<String> list2) {
        return new DeleteCmd(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeleteCmd)) {
            return false;
        }
        DeleteCmd deleteCmd = (DeleteCmd) obj;
        return Intrinsics.areEqual(this.busi_key_list, deleteCmd.busi_key_list) && Intrinsics.areEqual(this.resource_key_list, deleteCmd.resource_key_list);
    }

    public int hashCode() {
        List<String> list = this.busi_key_list;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.resource_key_list;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeleteCmd(busi_key_list=");
        sb.append(this.busi_key_list);
        sb.append(", resource_key_list=");
        sb.append(this.resource_key_list);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getBusi_key_list() {
        return this.busi_key_list;
    }

    public final List<String> getResource_key_list() {
        return this.resource_key_list;
    }

    public DeleteCmd() {
        this(null, null);
    }

    public final void setBusi_key_list(List<String> list) {
        this.busi_key_list = list;
    }

    public final void setResource_key_list(List<String> list) {
        this.resource_key_list = list;
    }

    public DeleteCmd(List<String> list, List<String> list2) {
        this.busi_key_list = list;
        this.resource_key_list = list2;
    }
}
