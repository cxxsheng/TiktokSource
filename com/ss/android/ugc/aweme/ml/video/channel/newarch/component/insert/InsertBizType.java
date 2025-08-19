package com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class InsertBizType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InsertBizType[] $VALUES;
    public static final InsertBizType NEW_USER_DID_INSERT;
    public static final InsertBizType PUBLISH_VIDEO_INSERT;
    public static final InsertBizType UG_INNER_BACK_INSERT;
    public final int priority;
    public final String type;

    public static EnumEntries<InsertBizType> getEntries() {
        return $ENTRIES;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final String getType() {
        return this.type;
    }

    public static InsertBizType[] values() {
        return (InsertBizType[]) $VALUES.clone();
    }

    static {
        InsertBizType insertBizType = new InsertBizType("UG_INNER_BACK_INSERT", 0, "ug_inner_back_insert", 2);
        UG_INNER_BACK_INSERT = insertBizType;
        InsertBizType insertBizType2 = new InsertBizType("PUBLISH_VIDEO_INSERT", 1, "publish_video_insert", 1);
        PUBLISH_VIDEO_INSERT = insertBizType2;
        InsertBizType insertBizType3 = new InsertBizType("NEW_USER_DID_INSERT", 2, "new_user_did_insert", 0);
        NEW_USER_DID_INSERT = insertBizType3;
        InsertBizType[] insertBizTypeArr = {insertBizType, insertBizType2, insertBizType3};
        $VALUES = insertBizTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(insertBizTypeArr);
    }

    public static InsertBizType valueOf(String str) {
        return (InsertBizType) Enum.valueOf(InsertBizType.class, str);
    }

    public InsertBizType(String str, int i, String str2, int i2) {
        this.type = str2;
        this.priority = i2;
    }
}
