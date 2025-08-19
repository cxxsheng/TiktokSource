package com.bytedance.ies.ugc.aweme.dito.data;

import X.C1909520zgJ;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoEvent implements Serializable {
    public static final C1909520zgJ Companion = new Object() { // from class: X.0zgJ
    };
    public static final long serialVersionUID = 0;

    @SerializedName("actions")
    public final List<DitoActionModel> actions;

    @SerializedName("name")
    public final String name;

    public final DitoEvent copy(String str, List<DitoActionModel> list) {
        return new DitoEvent(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DitoEvent)) {
            return false;
        }
        DitoEvent ditoEvent = (DitoEvent) obj;
        return Intrinsics.areEqual(this.name, ditoEvent.name) && Intrinsics.areEqual(this.actions, ditoEvent.actions);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<DitoActionModel> list = this.actions;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DitoEvent(name=");
        sb.append(this.name);
        sb.append(", actions=");
        sb.append(this.actions);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<DitoActionModel> getActions() {
        return this.actions;
    }

    public final String getName() {
        return this.name;
    }

    public DitoEvent() {
        this(null, null);
    }

    public DitoEvent(String str, List<DitoActionModel> list) {
        this.name = str;
        this.actions = list;
    }
}
