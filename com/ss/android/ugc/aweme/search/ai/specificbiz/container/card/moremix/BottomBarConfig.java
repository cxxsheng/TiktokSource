package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.moremix;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class BottomBarConfig implements Serializable {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("folding_content")
    public final String foldContent;

    @SerializedName("icon")
    public final String icon;

    @SerializedName("schema")
    public final String schema;

    public final BottomBarConfig copy(String str, String str2, String str3, String str4) {
        return new BottomBarConfig(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BottomBarConfig)) {
            return false;
        }
        BottomBarConfig bottomBarConfig = (BottomBarConfig) obj;
        return Intrinsics.areEqual(this.content, bottomBarConfig.content) && Intrinsics.areEqual(this.schema, bottomBarConfig.schema) && Intrinsics.areEqual(this.icon, bottomBarConfig.icon) && Intrinsics.areEqual(this.foldContent, bottomBarConfig.foldContent);
    }

    public int hashCode() {
        String str = this.content;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.schema;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.icon;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.foldContent;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomBarConfig(content=");
        sb.append(this.content);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", foldContent=");
        sb.append(this.foldContent);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getContent() {
        return this.content;
    }

    public final String getFoldContent() {
        return this.foldContent;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getSchema() {
        return this.schema;
    }

    public BottomBarConfig() {
        this(null, null, null, null);
    }

    public BottomBarConfig(String str, String str2, String str3, String str4) {
        this.content = str;
        this.schema = str2;
        this.icon = str3;
        this.foldContent = str4;
    }
}
