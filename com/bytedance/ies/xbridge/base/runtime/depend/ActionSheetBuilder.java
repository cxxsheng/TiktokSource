package com.bytedance.ies.xbridge.base.runtime.depend;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ActionSheetBuilder {
    public final List<ActionSheetBuilderAction> actions;
    public final Context context;
    public final String subtitle;
    public final String title;

    public final ActionSheetBuilder copy(Context context, String str, String str2, List<ActionSheetBuilderAction> actions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(actions, "actions");
        return new ActionSheetBuilder(context, str, str2, actions);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActionSheetBuilder)) {
            return false;
        }
        ActionSheetBuilder actionSheetBuilder = (ActionSheetBuilder) obj;
        return Intrinsics.areEqual(this.context, actionSheetBuilder.context) && Intrinsics.areEqual(this.title, actionSheetBuilder.title) && Intrinsics.areEqual(this.subtitle, actionSheetBuilder.subtitle) && Intrinsics.areEqual(this.actions, actionSheetBuilder.actions);
    }

    public int hashCode() {
        int iHashCode = this.context.hashCode() * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subtitle;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.actions.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActionSheetBuilder(context=");
        sb.append(this.context);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", subtitle=");
        sb.append(this.subtitle);
        sb.append(", actions=");
        sb.append(this.actions);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<ActionSheetBuilderAction> getActions() {
        return this.actions;
    }

    public final Context getContext() {
        return this.context;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public ActionSheetBuilder(Context context, String str, String str2, List<ActionSheetBuilderAction> actions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(actions, "actions");
        this.context = context;
        this.title = str;
        this.subtitle = str2;
        this.actions = actions;
    }
}
