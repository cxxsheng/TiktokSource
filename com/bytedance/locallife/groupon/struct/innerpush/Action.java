package com.bytedance.locallife.groupon.struct.innerpush;

import X.C319230CWo;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class Action {
    public static final C319230CWo Companion = new Object() { // from class: X.0CWo
    };

    @SerializedName("data")
    public final String data;

    @SerializedName("type")
    public final String type;

    public final Action copy(String str, String str2) {
        return new Action(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Action)) {
            return false;
        }
        Action action = (Action) obj;
        return Intrinsics.areEqual(this.type, action.type) && Intrinsics.areEqual(this.data, action.data);
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.data;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Action(type=");
        sb.append(this.type);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getData() {
        return this.data;
    }

    public final String getType() {
        return this.type;
    }

    public Action() {
        this(null, null);
    }

    public Action(String str, String str2) {
        this.type = str;
        this.data = str2;
    }
}
