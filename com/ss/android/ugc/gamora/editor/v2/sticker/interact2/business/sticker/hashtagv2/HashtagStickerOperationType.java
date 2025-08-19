package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class HashtagStickerOperationType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HashtagStickerOperationType[] $VALUES;
    public static final HashtagStickerOperationType ADD;
    public static final HashtagStickerOperationType CANCEL_OPERATION;
    public static final HashtagStickerOperationType DEFAULT;
    public static final HashtagStickerOperationType REMOVE;
    public static final HashtagStickerOperationType UPDATE;
    public final int type;

    public static EnumEntries<HashtagStickerOperationType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static HashtagStickerOperationType[] values() {
        return (HashtagStickerOperationType[]) $VALUES.clone();
    }

    static {
        HashtagStickerOperationType hashtagStickerOperationType = new HashtagStickerOperationType("DEFAULT", 0, 0);
        DEFAULT = hashtagStickerOperationType;
        HashtagStickerOperationType hashtagStickerOperationType2 = new HashtagStickerOperationType("UPDATE", 1, 1);
        UPDATE = hashtagStickerOperationType2;
        HashtagStickerOperationType hashtagStickerOperationType3 = new HashtagStickerOperationType("REMOVE", 2, 2);
        REMOVE = hashtagStickerOperationType3;
        HashtagStickerOperationType hashtagStickerOperationType4 = new HashtagStickerOperationType("CANCEL_OPERATION", 3, 3);
        CANCEL_OPERATION = hashtagStickerOperationType4;
        HashtagStickerOperationType hashtagStickerOperationType5 = new HashtagStickerOperationType("ADD", 4, 4);
        ADD = hashtagStickerOperationType5;
        HashtagStickerOperationType[] hashtagStickerOperationTypeArr = {hashtagStickerOperationType, hashtagStickerOperationType2, hashtagStickerOperationType3, hashtagStickerOperationType4, hashtagStickerOperationType5};
        $VALUES = hashtagStickerOperationTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(hashtagStickerOperationTypeArr);
    }

    public static HashtagStickerOperationType valueOf(String str) {
        return (HashtagStickerOperationType) Enum.valueOf(HashtagStickerOperationType.class, str);
    }

    public HashtagStickerOperationType(String str, int i, int i2) {
        this.type = i2;
    }
}
