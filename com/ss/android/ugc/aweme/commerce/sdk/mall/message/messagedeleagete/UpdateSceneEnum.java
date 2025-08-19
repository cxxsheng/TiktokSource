package com.ss.android.ugc.aweme.commerce.sdk.mall.message.messagedeleagete;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class UpdateSceneEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UpdateSceneEnum[] $VALUES;
    public static final UpdateSceneEnum BACKLOG;
    public static final UpdateSceneEnum USING;

    public static EnumEntries<UpdateSceneEnum> getEntries() {
        return $ENTRIES;
    }

    public static UpdateSceneEnum[] values() {
        return (UpdateSceneEnum[]) $VALUES.clone();
    }

    static {
        UpdateSceneEnum updateSceneEnum = new UpdateSceneEnum("BACKLOG", 0);
        BACKLOG = updateSceneEnum;
        UpdateSceneEnum updateSceneEnum2 = new UpdateSceneEnum("USING", 1);
        USING = updateSceneEnum2;
        UpdateSceneEnum[] updateSceneEnumArr = {updateSceneEnum, updateSceneEnum2};
        $VALUES = updateSceneEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(updateSceneEnumArr);
    }

    public static UpdateSceneEnum valueOf(String str) {
        return (UpdateSceneEnum) Enum.valueOf(UpdateSceneEnum.class, str);
    }

    public UpdateSceneEnum(String str, int i) {
    }
}
