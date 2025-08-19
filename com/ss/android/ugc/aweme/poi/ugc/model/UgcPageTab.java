package com.ss.android.ugc.aweme.poi.ugc.model;

import X.C2176608Xx;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class UgcPageTab implements Serializable {
    public static final C2176608Xx Companion = new Object() { // from class: X.08Xx
    };
    public static final long serialVersionUID = 1;

    @SerializedName("module_type")
    public String moduleType;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final UgcPageTab copy(String str, String str2) {
        return new UgcPageTab(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UgcPageTab)) {
            return false;
        }
        UgcPageTab ugcPageTab = (UgcPageTab) obj;
        return Intrinsics.areEqual(this.title, ugcPageTab.title) && Intrinsics.areEqual(this.moduleType, ugcPageTab.moduleType);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.moduleType;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UgcPageTab(title=");
        sb.append(this.title);
        sb.append(", moduleType=");
        sb.append(this.moduleType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getModuleType() {
        return this.moduleType;
    }

    public final String getTitle() {
        return this.title;
    }

    public UgcPageTab() {
        this("", "");
    }

    public final void setModuleType(String str) {
        this.moduleType = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public UgcPageTab(String str, String str2) {
        this.title = str;
        this.moduleType = str2;
    }
}
