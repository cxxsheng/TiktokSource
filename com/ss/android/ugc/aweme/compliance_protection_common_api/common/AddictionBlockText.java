package com.ss.android.ugc.aweme.compliance_protection_common_api.common;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class AddictionBlockText implements Serializable {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String blockContent;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String blockTitle;

    @SerializedName("imageUrl")
    public final String imageUrl;

    public final AddictionBlockText copy(String str, String str2, String str3) {
        return new AddictionBlockText(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AddictionBlockText)) {
            return false;
        }
        AddictionBlockText addictionBlockText = (AddictionBlockText) obj;
        return Intrinsics.areEqual(this.blockTitle, addictionBlockText.blockTitle) && Intrinsics.areEqual(this.blockContent, addictionBlockText.blockContent) && Intrinsics.areEqual(this.imageUrl, addictionBlockText.imageUrl);
    }

    public int hashCode() {
        String str = this.blockTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.blockContent;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.imageUrl;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AddictionBlockText(blockTitle=");
        sb.append(this.blockTitle);
        sb.append(", blockContent=");
        sb.append(this.blockContent);
        sb.append(", imageUrl=");
        sb.append(this.imageUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBlockContent() {
        return this.blockContent;
    }

    public final String getBlockTitle() {
        return this.blockTitle;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public AddictionBlockText() {
        this("", "", "");
    }

    public AddictionBlockText(String str, String str2, String str3) {
        this.blockTitle = str;
        this.blockContent = str2;
        this.imageUrl = str3;
    }
}
