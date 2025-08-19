package com.ss.android.ugc.aweme.feed.struct;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class GeckoActionsStruct {

    @SerializedName("action_list")
    public List<GeckoActionStruct> actions;

    public final GeckoActionsStruct copy(List<GeckoActionStruct> list) {
        return new GeckoActionsStruct(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GeckoActionsStruct) && Intrinsics.areEqual(this.actions, ((GeckoActionsStruct) obj).actions);
    }

    public int hashCode() {
        List<GeckoActionStruct> list = this.actions;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeckoActionsStruct(actions=");
        sb.append(this.actions);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<GeckoActionStruct> getActions() {
        return this.actions;
    }

    public GeckoActionsStruct() {
        this(null);
    }

    public final void setActions(List<GeckoActionStruct> list) {
        this.actions = list;
    }

    public GeckoActionsStruct(List<GeckoActionStruct> list) {
        this.actions = list;
    }
}
