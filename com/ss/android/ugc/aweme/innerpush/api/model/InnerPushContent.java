package com.ss.android.ugc.aweme.innerpush.api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class InnerPushContent extends BannerInfo {
    public final String avatarUrl;
    public final String businessType;
    public final CharSequence description;
    public final String extraStr;
    public final Integer imageId;
    public final boolean isAssemble;
    public final InnerPushMessage message;
    public final String pushType;
    public final String schema;
    public final String title;

    public final InnerPushContent copy(String str, CharSequence charSequence, String str2, String str3, String str4, boolean z, String str5, String str6, Integer num, InnerPushMessage innerPushMessage) {
        return new InnerPushContent(str, charSequence, str2, str3, str4, z, str5, str6, num, innerPushMessage);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InnerPushContent)) {
            return false;
        }
        InnerPushContent innerPushContent = (InnerPushContent) obj;
        return Intrinsics.areEqual(this.title, innerPushContent.title) && Intrinsics.areEqual(this.description, innerPushContent.description) && Intrinsics.areEqual(this.avatarUrl, innerPushContent.avatarUrl) && Intrinsics.areEqual(this.schema, innerPushContent.schema) && Intrinsics.areEqual(this.businessType, innerPushContent.businessType) && this.isAssemble == innerPushContent.isAssemble && Intrinsics.areEqual(this.extraStr, innerPushContent.extraStr) && Intrinsics.areEqual(this.pushType, innerPushContent.pushType) && Intrinsics.areEqual(this.imageId, innerPushContent.imageId) && Intrinsics.areEqual(this.message, innerPushContent.message);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        CharSequence charSequence = this.description;
        int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        String str2 = this.avatarUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.schema;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.businessType;
        int iHashCode5 = (((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.isAssemble ? 1231 : 1237)) * 31;
        String str5 = this.extraStr;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.pushType;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.imageId;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        InnerPushMessage innerPushMessage = this.message;
        return iHashCode8 + (innerPushMessage != null ? innerPushMessage.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InnerPushContent(title=");
        sb.append(this.title);
        sb.append(", description=");
        sb.append((Object) this.description);
        sb.append(", avatarUrl=");
        sb.append(this.avatarUrl);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", businessType=");
        sb.append(this.businessType);
        sb.append(", isAssemble=");
        sb.append(this.isAssemble);
        sb.append(", extraStr=");
        sb.append(this.extraStr);
        sb.append(", pushType=");
        sb.append(this.pushType);
        sb.append(", imageId=");
        sb.append(this.imageId);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final String getBusinessType() {
        return this.businessType;
    }

    public final CharSequence getDescription() {
        return this.description;
    }

    public final String getExtraStr() {
        return this.extraStr;
    }

    public final Integer getImageId() {
        return this.imageId;
    }

    public final InnerPushMessage getMessage() {
        return this.message;
    }

    public final String getPushType() {
        return this.pushType;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean isAssemble() {
        return this.isAssemble;
    }

    public InnerPushContent() {
        this(null, null, null, null, null, false, null, null, null, null);
    }

    public InnerPushContent(String str, CharSequence charSequence, String str2, String str3, String str4, boolean z, String str5, String str6, Integer num, InnerPushMessage innerPushMessage) {
        this.title = str;
        this.description = charSequence;
        this.avatarUrl = str2;
        this.schema = str3;
        this.businessType = str4;
        this.isAssemble = z;
        this.extraStr = str5;
        this.pushType = str6;
        this.imageId = num;
        this.message = innerPushMessage;
    }
}
