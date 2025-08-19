package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class Config implements Serializable {

    @SerializedName("dark_icon_url")
    public String darkIconUrl;

    @SerializedName("default_text")
    public String defaultText;

    @SerializedName("icon_url")
    public String iconUrl;

    @SerializedName("target_text")
    public String targetText;

    public final Config copy(String defaultText, String targetText, String str, String str2) {
        Intrinsics.checkNotNullParameter(defaultText, "defaultText");
        Intrinsics.checkNotNullParameter(targetText, "targetText");
        return new Config(defaultText, targetText, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Config)) {
            return false;
        }
        Config config = (Config) obj;
        return Intrinsics.areEqual(this.defaultText, config.defaultText) && Intrinsics.areEqual(this.targetText, config.targetText) && Intrinsics.areEqual(this.iconUrl, config.iconUrl) && Intrinsics.areEqual(this.darkIconUrl, config.darkIconUrl);
    }

    public int hashCode() {
        int iHashCode = ((this.defaultText.hashCode() * 31) + this.targetText.hashCode()) * 31;
        String str = this.iconUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.darkIconUrl;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(defaultText=");
        sb.append(this.defaultText);
        sb.append(", targetText=");
        sb.append(this.targetText);
        sb.append(", iconUrl=");
        sb.append(this.iconUrl);
        sb.append(", darkIconUrl=");
        sb.append(this.darkIconUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDarkIconUrl() {
        return this.darkIconUrl;
    }

    public final String getDefaultText() {
        return this.defaultText;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getTargetText() {
        return this.targetText;
    }

    public Config() {
        this("", "", null, null);
    }

    public final void setDarkIconUrl(String str) {
        this.darkIconUrl = str;
    }

    public final void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public final void setDefaultText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.defaultText = str;
    }

    public final void setTargetText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.targetText = str;
    }

    public Config(String defaultText, String targetText, String str, String str2) {
        Intrinsics.checkNotNullParameter(defaultText, "defaultText");
        Intrinsics.checkNotNullParameter(targetText, "targetText");
        this.defaultText = defaultText;
        this.targetText = targetText;
        this.iconUrl = str;
        this.darkIconUrl = str2;
    }
}
