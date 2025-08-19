package com.bytedance.android.shopping.anchorv4.dto;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class QuestionnaireEntrance implements Serializable {

    @SerializedName("height")
    public final Integer height;

    @SerializedName("lynx_url")
    public final String lynxUrl;

    @SerializedName("width")
    public final Integer width;

    public final QuestionnaireEntrance copy(String str, Integer num, Integer num2) {
        return new QuestionnaireEntrance(str, num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QuestionnaireEntrance)) {
            return false;
        }
        QuestionnaireEntrance questionnaireEntrance = (QuestionnaireEntrance) obj;
        return Intrinsics.areEqual(this.lynxUrl, questionnaireEntrance.lynxUrl) && Intrinsics.areEqual(this.height, questionnaireEntrance.height) && Intrinsics.areEqual(this.width, questionnaireEntrance.width);
    }

    public int hashCode() {
        String str = this.lynxUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.height;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.width;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QuestionnaireEntrance(lynxUrl=");
        sb.append(this.lynxUrl);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final String getLynxUrl() {
        return this.lynxUrl;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public QuestionnaireEntrance() {
        this(null, null, null);
    }

    public QuestionnaireEntrance(String str, Integer num, Integer num2) {
        this.lynxUrl = str;
        this.height = num;
        this.width = num2;
    }
}
