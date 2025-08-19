package com.ss.android.ugc.aweme.enterprise.messagecard.model.customerserivce;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class Action implements Serializable {

    @SerializedName("action_type")
    public final String actionType;

    @SerializedName("api")
    public final String api;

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
        return Intrinsics.areEqual(this.actionType, action.actionType) && Intrinsics.areEqual(this.api, action.api);
    }

    public int hashCode() {
        String str = this.actionType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.api;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Action(actionType=");
        sb.append(this.actionType);
        sb.append(", api=");
        sb.append(this.api);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getActionType() {
        return this.actionType;
    }

    public final String getApi() {
        return this.api;
    }

    public Action() {
        this(null, null);
    }

    public Action(String str, String str2) {
        this.actionType = str;
        this.api = str2;
    }
}
