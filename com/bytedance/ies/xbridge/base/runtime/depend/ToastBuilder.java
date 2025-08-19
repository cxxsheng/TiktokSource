package com.bytedance.ies.xbridge.base.runtime.depend;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ToastBuilder {
    public final Context context;
    public final String customIcon;
    public final Integer duration;
    public final String icon;
    public final String message;
    public final String type;

    public final ToastBuilder copy(Context context, String str, String str2, Integer num, String str3, String str4) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ToastBuilder(context, str, str2, num, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ToastBuilder)) {
            return false;
        }
        ToastBuilder toastBuilder = (ToastBuilder) obj;
        return Intrinsics.areEqual(this.context, toastBuilder.context) && Intrinsics.areEqual(this.message, toastBuilder.message) && Intrinsics.areEqual(this.type, toastBuilder.type) && Intrinsics.areEqual(this.duration, toastBuilder.duration) && Intrinsics.areEqual(this.icon, toastBuilder.icon) && Intrinsics.areEqual(this.customIcon, toastBuilder.customIcon);
    }

    public int hashCode() {
        int iHashCode = this.context.hashCode() * 31;
        String str = this.message;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.type;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.duration;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.icon;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.customIcon;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ToastBuilder(context=");
        sb.append(this.context);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", customIcon=");
        sb.append(this.customIcon);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Context getContext() {
        return this.context;
    }

    public final String getCustomIcon() {
        return this.customIcon;
    }

    public final Integer getDuration() {
        return this.duration;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getType() {
        return this.type;
    }

    public ToastBuilder(Context context, String str, String str2, Integer num, String str3, String str4) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.message = str;
        this.type = str2;
        this.duration = num;
        this.icon = str3;
        this.customIcon = str4;
    }
}
