package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ClickAction implements Serializable {

    @SerializedName("action_content")
    public final String actionContent;

    @SerializedName("action_type")
    public final String actionType;

    public final ClickAction copy(String str, String str2) {
        return new ClickAction(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClickAction)) {
            return false;
        }
        ClickAction clickAction = (ClickAction) obj;
        return Intrinsics.areEqual(this.actionType, clickAction.actionType) && Intrinsics.areEqual(this.actionContent, clickAction.actionContent);
    }

    public int hashCode() {
        String str = this.actionType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.actionContent;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClickAction(actionType=");
        sb.append(this.actionType);
        sb.append(", actionContent=");
        sb.append(this.actionContent);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getActionContent() {
        return this.actionContent;
    }

    public final String getActionType() {
        return this.actionType;
    }

    public ClickAction() {
        this("", "");
    }

    public ClickAction(String str, String str2) {
        this.actionType = str;
        this.actionContent = str2;
    }
}
