package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ButtonInfo implements Serializable {

    @SerializedName("action")
    public final int action;

    @SerializedName("text")
    public final String text;

    @SerializedName("url")
    public final String url;

    public final ButtonInfo copy(String str, int i, String str2) {
        return new ButtonInfo(str, i, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ButtonInfo)) {
            return false;
        }
        ButtonInfo buttonInfo = (ButtonInfo) obj;
        return Intrinsics.areEqual(this.text, buttonInfo.text) && this.action == buttonInfo.action && Intrinsics.areEqual(this.url, buttonInfo.url);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.action) * 31;
        String str2 = this.url;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ButtonInfo(text=");
        sb.append(this.text);
        sb.append(", action=");
        sb.append(this.action);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getAction() {
        return this.action;
    }

    public final String getText() {
        return this.text;
    }

    public final String getUrl() {
        return this.url;
    }

    public ButtonInfo() {
        this(null, 0, null);
    }

    public ButtonInfo(String str) {
        this(str, 0, null);
    }

    public ButtonInfo(String str, int i) {
        this(str, i, null);
    }

    public ButtonInfo(String str, int i, String str2) {
        this.text = str;
        this.action = i;
        this.url = str2;
    }
}
