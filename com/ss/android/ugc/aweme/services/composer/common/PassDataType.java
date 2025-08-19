package com.ss.android.ugc.aweme.services.composer.common;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class PassDataType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PassDataType[] $VALUES;
    public static final PassDataType IM_SHARE = new PassDataType("IM_SHARE", 0);
    public static final PassDataType COMMENT_CAMERA = new PassDataType("COMMENT_CAMERA", 1);
    public static final PassDataType LOCAL_LIFE = new PassDataType("LOCAL_LIFE", 2);
    public static final PassDataType EC_COMMENT_DATA = new PassDataType("EC_COMMENT_DATA", 3);
    public static final PassDataType LIFE_COMMENT_CAMERA = new PassDataType("LIFE_COMMENT_CAMERA", 4);
    public static final PassDataType SOCIAL_CAMERA = new PassDataType("SOCIAL_CAMERA", 5);
    public static final PassDataType AI_SEARCH_PUBLISH_MODEL = new PassDataType("AI_SEARCH_PUBLISH_MODEL", 6);

    public static final /* synthetic */ PassDataType[] $values() {
        return new PassDataType[]{IM_SHARE, COMMENT_CAMERA, LOCAL_LIFE, EC_COMMENT_DATA, LIFE_COMMENT_CAMERA, SOCIAL_CAMERA, AI_SEARCH_PUBLISH_MODEL};
    }

    public static EnumEntries<PassDataType> getEntries() {
        return $ENTRIES;
    }

    public static PassDataType[] values() {
        return (PassDataType[]) $VALUES.clone();
    }

    static {
        PassDataType[] passDataTypeArr$values = $values();
        $VALUES = passDataTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(passDataTypeArr$values);
    }

    public static PassDataType valueOf(String str) {
        return (PassDataType) Enum.valueOf(PassDataType.class, str);
    }

    public PassDataType(String str, int i) {
    }
}
