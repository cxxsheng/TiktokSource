package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class GSAttachedText implements Serializable {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("content_color")
    public final String contentColor;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("title_color")
    public final String titleColor;

    public final GSAttachedText copy(String str, String str2, String str3, String str4) {
        return new GSAttachedText(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GSAttachedText)) {
            return false;
        }
        GSAttachedText gSAttachedText = (GSAttachedText) obj;
        return Intrinsics.areEqual(this.title, gSAttachedText.title) && Intrinsics.areEqual(this.titleColor, gSAttachedText.titleColor) && Intrinsics.areEqual(this.content, gSAttachedText.content) && Intrinsics.areEqual(this.contentColor, gSAttachedText.contentColor);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.titleColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.content;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.contentColor;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GSAttachedText(title=");
        sb.append(this.title);
        sb.append(", titleColor=");
        sb.append(this.titleColor);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", contentColor=");
        sb.append(this.contentColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getContent() {
        return this.content;
    }

    public final String getContentColor() {
        return this.contentColor;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTitleColor() {
        return this.titleColor;
    }

    public GSAttachedText() {
        this(null, null, null, null);
    }

    public GSAttachedText(String str, String str2, String str3, String str4) {
        this.title = str;
        this.titleColor = str2;
        this.content = str3;
        this.contentColor = str4;
    }
}
