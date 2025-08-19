package com.ss.android.ugc.aweme.comment.commentlist;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class CanDismissRecommendGifTouchArea {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CanDismissRecommendGifTouchArea[] $VALUES;
    public static final CanDismissRecommendGifTouchArea CANNOT_DISMISS;
    public static final CanDismissRecommendGifTouchArea CAN_DISMISS;

    public static EnumEntries<CanDismissRecommendGifTouchArea> getEntries() {
        return $ENTRIES;
    }

    public static CanDismissRecommendGifTouchArea[] values() {
        return (CanDismissRecommendGifTouchArea[]) $VALUES.clone();
    }

    static {
        CanDismissRecommendGifTouchArea canDismissRecommendGifTouchArea = new CanDismissRecommendGifTouchArea("CANNOT_DISMISS", 0);
        CANNOT_DISMISS = canDismissRecommendGifTouchArea;
        CanDismissRecommendGifTouchArea canDismissRecommendGifTouchArea2 = new CanDismissRecommendGifTouchArea("CAN_DISMISS", 1);
        CAN_DISMISS = canDismissRecommendGifTouchArea2;
        CanDismissRecommendGifTouchArea[] canDismissRecommendGifTouchAreaArr = {canDismissRecommendGifTouchArea, canDismissRecommendGifTouchArea2};
        $VALUES = canDismissRecommendGifTouchAreaArr;
        $ENTRIES = EnumEntriesKt.enumEntries(canDismissRecommendGifTouchAreaArr);
    }

    public static CanDismissRecommendGifTouchArea valueOf(String str) {
        return (CanDismissRecommendGifTouchArea) Enum.valueOf(CanDismissRecommendGifTouchArea.class, str);
    }

    public CanDismissRecommendGifTouchArea(String str, int i) {
    }
}
