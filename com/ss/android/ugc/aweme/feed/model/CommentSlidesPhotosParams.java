package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class CommentSlidesPhotosParams {
    public final Aweme aweme;
    public final String enterMethod;
    public final Integer eventType;
    public final String isTitleFold;
    public final Integer openFromType;
    public final Integer slidesPhotoPosition;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommentSlidesPhotosParams)) {
            return false;
        }
        CommentSlidesPhotosParams commentSlidesPhotosParams = (CommentSlidesPhotosParams) obj;
        return Intrinsics.areEqual(this.aweme, commentSlidesPhotosParams.aweme) && Intrinsics.areEqual(this.eventType, commentSlidesPhotosParams.eventType) && Intrinsics.areEqual(this.openFromType, commentSlidesPhotosParams.openFromType) && Intrinsics.areEqual(this.slidesPhotoPosition, commentSlidesPhotosParams.slidesPhotoPosition) && Intrinsics.areEqual(this.enterMethod, commentSlidesPhotosParams.enterMethod) && Intrinsics.areEqual(this.isTitleFold, commentSlidesPhotosParams.isTitleFold);
    }

    public final int hashCode() {
        Aweme aweme = this.aweme;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        Integer num = this.eventType;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.openFromType;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.slidesPhotoPosition;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str = this.enterMethod;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.isTitleFold;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentSlidesPhotosParams(aweme=");
        sb.append(this.aweme);
        sb.append(", eventType=");
        sb.append(this.eventType);
        sb.append(", openFromType=");
        sb.append(this.openFromType);
        sb.append(", slidesPhotoPosition=");
        sb.append(this.slidesPhotoPosition);
        sb.append(", enterMethod=");
        sb.append(this.enterMethod);
        sb.append(", isTitleFold=");
        sb.append(this.isTitleFold);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Aweme LIZ() {
        return this.aweme;
    }

    public final String LIZIZ() {
        return this.enterMethod;
    }

    public final Integer LIZJ() {
        return this.eventType;
    }

    public final Integer LIZLLL() {
        return this.openFromType;
    }

    public CommentSlidesPhotosParams() {
        this(null, null, 0, 0, "", "");
    }

    public CommentSlidesPhotosParams(Aweme aweme, Integer num, Integer num2, Integer num3, String str, String str2) {
        this.aweme = aweme;
        this.eventType = num;
        this.openFromType = num2;
        this.slidesPhotoPosition = num3;
        this.enterMethod = str;
        this.isTitleFold = str2;
    }
}
