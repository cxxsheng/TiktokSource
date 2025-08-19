package com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class KeyWordReplyStatusEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ KeyWordReplyStatusEnum[] $VALUES;
    public static final KeyWordReplyStatusEnum Pass;
    public static final KeyWordReplyStatusEnum Reviewing;
    public static final KeyWordReplyStatusEnum UnPass;
    public final int value;

    public static EnumEntries<KeyWordReplyStatusEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static KeyWordReplyStatusEnum[] values() {
        return (KeyWordReplyStatusEnum[]) $VALUES.clone();
    }

    static {
        KeyWordReplyStatusEnum keyWordReplyStatusEnum = new KeyWordReplyStatusEnum("Pass", 0, 0);
        Pass = keyWordReplyStatusEnum;
        KeyWordReplyStatusEnum keyWordReplyStatusEnum2 = new KeyWordReplyStatusEnum("Reviewing", 1, 1);
        Reviewing = keyWordReplyStatusEnum2;
        KeyWordReplyStatusEnum keyWordReplyStatusEnum3 = new KeyWordReplyStatusEnum("UnPass", 2, 2);
        UnPass = keyWordReplyStatusEnum3;
        KeyWordReplyStatusEnum[] keyWordReplyStatusEnumArr = {keyWordReplyStatusEnum, keyWordReplyStatusEnum2, keyWordReplyStatusEnum3};
        $VALUES = keyWordReplyStatusEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(keyWordReplyStatusEnumArr);
    }

    public static KeyWordReplyStatusEnum valueOf(String str) {
        return (KeyWordReplyStatusEnum) Enum.valueOf(KeyWordReplyStatusEnum.class, str);
    }

    public KeyWordReplyStatusEnum(String str, int i, int i2) {
        this.value = i2;
    }
}
