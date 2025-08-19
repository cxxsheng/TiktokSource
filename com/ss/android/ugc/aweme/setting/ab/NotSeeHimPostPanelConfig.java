package com.ss.android.ugc.aweme.setting.ab;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class NotSeeHimPostPanelConfig {

    @SerializedName("negative_text")
    public final String negativeBtnText;

    @SerializedName("positive_text")
    public final String positiveBtnText;

    @SerializedName("subtitle")
    public final String subTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final NotSeeHimPostPanelConfig copy(String str, String str2, String str3, String str4) {
        return new NotSeeHimPostPanelConfig(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NotSeeHimPostPanelConfig)) {
            return false;
        }
        NotSeeHimPostPanelConfig notSeeHimPostPanelConfig = (NotSeeHimPostPanelConfig) obj;
        return Intrinsics.areEqual(this.title, notSeeHimPostPanelConfig.title) && Intrinsics.areEqual(this.subTitle, notSeeHimPostPanelConfig.subTitle) && Intrinsics.areEqual(this.negativeBtnText, notSeeHimPostPanelConfig.negativeBtnText) && Intrinsics.areEqual(this.positiveBtnText, notSeeHimPostPanelConfig.positiveBtnText);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.negativeBtnText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.positiveBtnText;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NotSeeHimPostPanelConfig(title=");
        sb.append(this.title);
        sb.append(", subTitle=");
        sb.append(this.subTitle);
        sb.append(", negativeBtnText=");
        sb.append(this.negativeBtnText);
        sb.append(", positiveBtnText=");
        sb.append(this.positiveBtnText);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getNegativeBtnText() {
        return this.negativeBtnText;
    }

    public final String getPositiveBtnText() {
        return this.positiveBtnText;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public NotSeeHimPostPanelConfig() {
        this(null, null, null, null);
    }

    public NotSeeHimPostPanelConfig(String str, String str2, String str3, String str4) {
        this.title = str;
        this.subTitle = str2;
        this.negativeBtnText = str3;
        this.positiveBtnText = str4;
    }
}
