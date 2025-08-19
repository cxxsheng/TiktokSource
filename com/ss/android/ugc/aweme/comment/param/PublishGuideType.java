package com.ss.android.ugc.aweme.comment.param;

import X.C1044530dBA;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class PublishGuideType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PublishGuideType[] $VALUES;
    public static final C1044530dBA Companion;
    public static final PublishGuideType MODEL;
    public static final PublishGuideType NEW;
    public static final PublishGuideType NO;
    public static final PublishGuideType OPERATION;
    public final String value;

    public static EnumEntries<PublishGuideType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static PublishGuideType[] values() {
        return (PublishGuideType[]) $VALUES.clone();
    }

    static {
        PublishGuideType publishGuideType = new PublishGuideType("NO", 0, "0");
        NO = publishGuideType;
        PublishGuideType publishGuideType2 = new PublishGuideType("NEW", 1, ProfileManager.VERSION);
        NEW = publishGuideType2;
        PublishGuideType publishGuideType3 = new PublishGuideType("MODEL", 2, "2");
        MODEL = publishGuideType3;
        PublishGuideType publishGuideType4 = new PublishGuideType("OPERATION", 3, "3");
        OPERATION = publishGuideType4;
        PublishGuideType[] publishGuideTypeArr = {publishGuideType, publishGuideType2, publishGuideType3, publishGuideType4};
        $VALUES = publishGuideTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(publishGuideTypeArr);
        Companion = new C1044530dBA();
    }

    public static PublishGuideType valueOf(String str) {
        return (PublishGuideType) Enum.valueOf(PublishGuideType.class, str);
    }

    public PublishGuideType(String str, int i, String str2) {
        this.value = str2;
    }
}
