package com.ss.android.ugc.aweme.shortvideo.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class SlidesClipInfoKt {
    public static final boolean isLivePhotoType(SlidesClipInfo slidesClipInfo) {
        Intrinsics.checkNotNullParameter(slidesClipInfo, "<this>");
        Integer clipType = slidesClipInfo.getClipType();
        if (clipType != null && clipType.intValue() == 3) {
            return true;
        }
        return false;
    }

    public static final boolean isVideoType(SlidesClipInfo slidesClipInfo) {
        Intrinsics.checkNotNullParameter(slidesClipInfo, "<this>");
        Integer clipType = slidesClipInfo.getClipType();
        if (clipType != null && clipType.intValue() == 4) {
            return true;
        }
        return false;
    }

    public static final boolean isImageType(SlidesClipInfo slidesClipInfo) {
        Integer clipType;
        Integer clipType2;
        Intrinsics.checkNotNullParameter(slidesClipInfo, "<this>");
        Integer clipType3 = slidesClipInfo.getClipType();
        if ((clipType3 != null && clipType3.intValue() == 2) || (((clipType = slidesClipInfo.getClipType()) != null && clipType.intValue() == 1) || ((clipType2 = slidesClipInfo.getClipType()) != null && clipType2.intValue() == 3))) {
            return true;
        }
        return false;
    }
}
