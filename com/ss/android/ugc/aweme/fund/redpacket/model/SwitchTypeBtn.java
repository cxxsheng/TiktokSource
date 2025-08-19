package com.ss.android.ugc.aweme.fund.redpacket.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SwitchTypeBtn implements Serializable {

    @SerializedName("icon")
    public final String icon;

    public final SwitchTypeBtn copy(String str) {
        return new SwitchTypeBtn(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SwitchTypeBtn) && Intrinsics.areEqual(this.icon, ((SwitchTypeBtn) obj).icon);
    }

    public int hashCode() {
        String str = this.icon;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SwitchTypeBtn(icon=");
        sb.append(this.icon);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getIcon() {
        return this.icon;
    }

    public SwitchTypeBtn() {
        this(null);
    }

    public SwitchTypeBtn(String str) {
        this.icon = str;
    }
}
