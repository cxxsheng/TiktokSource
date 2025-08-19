package com.ss.android.ugc.aweme.account.ui.theme.legou;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class LegouLoginNewStyleConfig {

    @SerializedName("login_btn_bg_url")
    public final String btnBgUrl;

    @SerializedName("login_btn_lottie_url")
    public String btnLottieUrl;

    @SerializedName("login_btn_text")
    public final Map<String, String> btnText;

    @SerializedName("head_url")
    public final String headUrl;

    @SerializedName("head_url_big")
    public String headUrlBig;

    @SerializedName("theme_ids")
    public List<ThemeIdConfig> themeIds;

    public final LegouLoginNewStyleConfig copy(String str, String str2, String str3, String str4, Map<String, String> map, List<ThemeIdConfig> list) {
        return new LegouLoginNewStyleConfig(str, str2, str3, str4, map, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LegouLoginNewStyleConfig)) {
            return false;
        }
        LegouLoginNewStyleConfig legouLoginNewStyleConfig = (LegouLoginNewStyleConfig) obj;
        return Intrinsics.areEqual(this.headUrl, legouLoginNewStyleConfig.headUrl) && Intrinsics.areEqual(this.headUrlBig, legouLoginNewStyleConfig.headUrlBig) && Intrinsics.areEqual(this.btnBgUrl, legouLoginNewStyleConfig.btnBgUrl) && Intrinsics.areEqual(this.btnLottieUrl, legouLoginNewStyleConfig.btnLottieUrl) && Intrinsics.areEqual(this.btnText, legouLoginNewStyleConfig.btnText) && Intrinsics.areEqual(this.themeIds, legouLoginNewStyleConfig.themeIds);
    }

    public int hashCode() {
        String str = this.headUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.headUrlBig;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.btnBgUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.btnLottieUrl;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Map<String, String> map = this.btnText;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        List<ThemeIdConfig> list = this.themeIds;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LegouLoginNewStyleConfig(headUrl=");
        sb.append(this.headUrl);
        sb.append(", headUrlBig=");
        sb.append(this.headUrlBig);
        sb.append(", btnBgUrl=");
        sb.append(this.btnBgUrl);
        sb.append(", btnLottieUrl=");
        sb.append(this.btnLottieUrl);
        sb.append(", btnText=");
        sb.append(this.btnText);
        sb.append(", themeIds=");
        sb.append(this.themeIds);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBtnBgUrl() {
        return this.btnBgUrl;
    }

    public final String getBtnLottieUrl() {
        return this.btnLottieUrl;
    }

    public final Map<String, String> getBtnText() {
        return this.btnText;
    }

    public final String getHeadUrl() {
        return this.headUrl;
    }

    public final String getHeadUrlBig() {
        return this.headUrlBig;
    }

    public final List<ThemeIdConfig> getThemeIds() {
        return this.themeIds;
    }

    public LegouLoginNewStyleConfig() {
        this(null, null, null, null, null, null);
    }

    public final void setBtnLottieUrl(String str) {
        this.btnLottieUrl = str;
    }

    public final void setHeadUrlBig(String str) {
        this.headUrlBig = str;
    }

    public final void setThemeIds(List<ThemeIdConfig> list) {
        this.themeIds = list;
    }

    public LegouLoginNewStyleConfig(String str, String str2, String str3, String str4, Map<String, String> map, List<ThemeIdConfig> list) {
        this.headUrl = str;
        this.headUrlBig = str2;
        this.btnBgUrl = str3;
        this.btnLottieUrl = str4;
        this.btnText = map;
        this.themeIds = list;
    }
}
