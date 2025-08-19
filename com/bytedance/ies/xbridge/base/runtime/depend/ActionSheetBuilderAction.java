package com.bytedance.ies.xbridge.base.runtime.depend;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ActionSheetBuilderAction {
    public final String subtitle;
    public final String title;
    public final String type;

    public final ActionSheetBuilderAction copy(String str, String str2, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new ActionSheetBuilderAction(str, str2, type);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActionSheetBuilderAction)) {
            return false;
        }
        ActionSheetBuilderAction actionSheetBuilderAction = (ActionSheetBuilderAction) obj;
        return Intrinsics.areEqual(this.title, actionSheetBuilderAction.title) && Intrinsics.areEqual(this.subtitle, actionSheetBuilderAction.subtitle) && Intrinsics.areEqual(this.type, actionSheetBuilderAction.type);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.type.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActionSheetBuilderAction(title=");
        sb.append(this.title);
        sb.append(", subtitle=");
        sb.append(this.subtitle);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    public ActionSheetBuilderAction(String str, String str2, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.title = str;
        this.subtitle = str2;
        this.type = type;
    }
}
