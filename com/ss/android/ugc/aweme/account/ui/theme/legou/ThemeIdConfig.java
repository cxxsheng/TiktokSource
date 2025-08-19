package com.ss.android.ugc.aweme.account.ui.theme.legou;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ThemeIdConfig {

    @SerializedName("login_btn_bg_url")
    public String btnBgUrl;

    @SerializedName("theme_id")
    public String themeId;

    public final ThemeIdConfig copy(String str, String str2) {
        return new ThemeIdConfig(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThemeIdConfig)) {
            return false;
        }
        ThemeIdConfig themeIdConfig = (ThemeIdConfig) obj;
        return Intrinsics.areEqual(this.themeId, themeIdConfig.themeId) && Intrinsics.areEqual(this.btnBgUrl, themeIdConfig.btnBgUrl);
    }

    public int hashCode() {
        String str = this.themeId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.btnBgUrl;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThemeIdConfig(themeId=");
        sb.append(this.themeId);
        sb.append(", btnBgUrl=");
        sb.append(this.btnBgUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBtnBgUrl() {
        return this.btnBgUrl;
    }

    public final String getThemeId() {
        return this.themeId;
    }

    public ThemeIdConfig() {
        this(null, null);
    }

    public final void setBtnBgUrl(String str) {
        this.btnBgUrl = str;
    }

    public final void setThemeId(String str) {
        this.themeId = str;
    }

    public ThemeIdConfig(String str, String str2) {
        this.themeId = str;
        this.btnBgUrl = str2;
    }
}
