package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class BizSceneEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BizSceneEnum[] $VALUES;
    public static final BizSceneEnum EC_ADD_COMMENT;
    public static final BizSceneEnum EC_INSTANT_ADD_COMMENT;
    public static final BizSceneEnum EC_WRITE_COMMENT;
    public final String scene;

    public static EnumEntries<BizSceneEnum> getEntries() {
        return $ENTRIES;
    }

    public final String getScene() {
        return this.scene;
    }

    public static BizSceneEnum[] values() {
        return (BizSceneEnum[]) $VALUES.clone();
    }

    static {
        BizSceneEnum bizSceneEnum = new BizSceneEnum("EC_WRITE_COMMENT", 0, "ec_write_comment");
        EC_WRITE_COMMENT = bizSceneEnum;
        BizSceneEnum bizSceneEnum2 = new BizSceneEnum("EC_ADD_COMMENT", 1, "ec_add_comment");
        EC_ADD_COMMENT = bizSceneEnum2;
        BizSceneEnum bizSceneEnum3 = new BizSceneEnum("EC_INSTANT_ADD_COMMENT", 2, "ec_instant_write_comment");
        EC_INSTANT_ADD_COMMENT = bizSceneEnum3;
        BizSceneEnum[] bizSceneEnumArr = {bizSceneEnum, bizSceneEnum2, bizSceneEnum3};
        $VALUES = bizSceneEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bizSceneEnumArr);
    }

    public static BizSceneEnum valueOf(String str) {
        return (BizSceneEnum) Enum.valueOf(BizSceneEnum.class, str);
    }

    public BizSceneEnum(String str, int i, String str2) {
        this.scene = str2;
    }
}
