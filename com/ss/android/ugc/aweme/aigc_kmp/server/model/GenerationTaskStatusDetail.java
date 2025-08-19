package com.ss.android.ugc.aweme.aigc_kmp.server.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class GenerationTaskStatusDetail implements Serializable {

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("sub_title")
    public final String subTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final GenerationTaskStatusDetail copy(int i, String str, String str2) {
        return new GenerationTaskStatusDetail(i, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GenerationTaskStatusDetail)) {
            return false;
        }
        GenerationTaskStatusDetail generationTaskStatusDetail = (GenerationTaskStatusDetail) obj;
        return this.statusCode == generationTaskStatusDetail.statusCode && Intrinsics.areEqual(this.title, generationTaskStatusDetail.title) && Intrinsics.areEqual(this.subTitle, generationTaskStatusDetail.subTitle);
    }

    public int hashCode() {
        int i = this.statusCode * 31;
        String str = this.title;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subTitle;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenerationTaskStatusDetail(statusCode=");
        sb.append(this.statusCode);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", subTitle=");
        sb.append(this.subTitle);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getStatusCodeImpl() {
        return this.statusCode;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getSubTitleImpl() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTitleImpl() {
        return this.title;
    }

    public GenerationTaskStatusDetail() {
        this(-1, null, null);
    }

    public final Integer getStatusCode() {
        return Integer.valueOf(this.statusCode);
    }

    public GenerationTaskStatusDetail(int i, String str, String str2) {
        this.statusCode = i;
        this.title = str;
        this.subTitle = str2;
    }
}
