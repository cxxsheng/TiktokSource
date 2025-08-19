package com.ss.android.ugc.aweme.live_ad.miniapp_api.model;

import X.C399930FfQ;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class ReviewStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReviewStatus[] $VALUES;
    public static final C399930FfQ Companion;
    public static final ReviewStatus REVIEW_PASS;
    public static final ReviewStatus REVIEW_REJECT;
    public static final ReviewStatus REVIEW_UNKNOWN;
    public final Integer TYPE;

    public static EnumEntries<ReviewStatus> getEntries() {
        return $ENTRIES;
    }

    public final Integer getTYPE() {
        return this.TYPE;
    }

    public static ReviewStatus[] values() {
        return (ReviewStatus[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0FfQ] */
    static {
        ReviewStatus reviewStatus = new ReviewStatus(0, 1, "REVIEW_PASS");
        REVIEW_PASS = reviewStatus;
        ReviewStatus reviewStatus2 = new ReviewStatus(1, 2, "REVIEW_REJECT");
        REVIEW_REJECT = reviewStatus2;
        ReviewStatus reviewStatus3 = new ReviewStatus(2, 0, "REVIEW_UNKNOWN");
        REVIEW_UNKNOWN = reviewStatus3;
        ReviewStatus[] reviewStatusArr = {reviewStatus, reviewStatus2, reviewStatus3};
        $VALUES = reviewStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(reviewStatusArr);
        Companion = new Object() { // from class: X.0FfQ
        };
    }

    public static ReviewStatus valueOf(String str) {
        return (ReviewStatus) Enum.valueOf(ReviewStatus.class, str);
    }

    public ReviewStatus(int i, Integer num, String str) {
        this.TYPE = num;
    }
}
