package com.ss.android.ugc.aweme.im.sdk.notification.legacy;

import X.C1109610es8;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.NoticePushMessage;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class NearbyUgcActInfo extends BannerInfo {
    public static final C1109610es8 Companion = new Object() { // from class: X.0es8
    };
    public final String coverUrl;
    public final String schema;
    public final String subTitle;
    public final String title;

    public final NearbyUgcActInfo copy(String str, String str2, String str3, String str4) {
        return new NearbyUgcActInfo(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyUgcActInfo)) {
            return false;
        }
        NearbyUgcActInfo nearbyUgcActInfo = (NearbyUgcActInfo) obj;
        return Intrinsics.areEqual(this.title, nearbyUgcActInfo.title) && Intrinsics.areEqual(this.subTitle, nearbyUgcActInfo.subTitle) && Intrinsics.areEqual(this.coverUrl, nearbyUgcActInfo.coverUrl) && Intrinsics.areEqual(this.schema, nearbyUgcActInfo.schema);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.coverUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.schema;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyUgcActInfo(title=");
        sb.append(this.title);
        sb.append(", subTitle=");
        sb.append(this.subTitle);
        sb.append(", coverUrl=");
        sb.append(this.coverUrl);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    @JvmStatic
    public static final NearbyUgcActInfo from(NoticePushMessage message) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        return new NearbyUgcActInfo(message.getTitle(), message.getContent(), message.getImageUrl(), message.getOpenUrl());
    }

    public NearbyUgcActInfo(String str, String str2, String str3, String str4) {
        this.title = str;
        this.subTitle = str2;
        this.coverUrl = str3;
        this.schema = str4;
    }
}
