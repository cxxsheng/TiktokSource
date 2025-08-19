package com.ss.android.ugc.aweme.widget.genericbtn.school;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class FeedSchoolBottomBtnType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedSchoolBottomBtnType[] $VALUES;
    public static final FeedSchoolBottomBtnType JOIN_SCHOOL;
    public static final FeedSchoolBottomBtnType SHOOT_SCHOOL;
    public final String key;

    public static EnumEntries<FeedSchoolBottomBtnType> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public static FeedSchoolBottomBtnType[] values() {
        return (FeedSchoolBottomBtnType[]) $VALUES.clone();
    }

    static {
        FeedSchoolBottomBtnType feedSchoolBottomBtnType = new FeedSchoolBottomBtnType("JOIN_SCHOOL", 0, "enter_school_circle");
        JOIN_SCHOOL = feedSchoolBottomBtnType;
        FeedSchoolBottomBtnType feedSchoolBottomBtnType2 = new FeedSchoolBottomBtnType("SHOOT_SCHOOL", 1, "post_school_circle");
        SHOOT_SCHOOL = feedSchoolBottomBtnType2;
        FeedSchoolBottomBtnType[] feedSchoolBottomBtnTypeArr = {feedSchoolBottomBtnType, feedSchoolBottomBtnType2};
        $VALUES = feedSchoolBottomBtnTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedSchoolBottomBtnTypeArr);
    }

    public static FeedSchoolBottomBtnType valueOf(String str) {
        return (FeedSchoolBottomBtnType) Enum.valueOf(FeedSchoolBottomBtnType.class, str);
    }

    public FeedSchoolBottomBtnType(String str, int i, String str2) {
        this.key = str2;
    }
}
