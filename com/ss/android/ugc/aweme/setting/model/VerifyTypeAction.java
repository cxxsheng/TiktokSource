package com.ss.android.ugc.aweme.setting.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class VerifyTypeAction {

    @SerializedName("action_type")
    public final int actionType;
    public final String link;

    @SerializedName("toast_key")
    public final String toastKey;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VerifyTypeAction)) {
            return false;
        }
        VerifyTypeAction verifyTypeAction = (VerifyTypeAction) obj;
        return this.actionType == verifyTypeAction.actionType && Intrinsics.areEqual(this.toastKey, verifyTypeAction.toastKey) && Intrinsics.areEqual(this.link, verifyTypeAction.link);
    }

    public final int hashCode() {
        int i = this.actionType * 31;
        String str = this.toastKey;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.link;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VerifyTypeAction(actionType=");
        sb.append(this.actionType);
        sb.append(", toastKey=");
        sb.append(this.toastKey);
        sb.append(", link=");
        sb.append(this.link);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public VerifyTypeAction(int i, String str, String str2) {
        this.actionType = i;
        this.toastKey = str;
        this.link = str2;
    }
}
