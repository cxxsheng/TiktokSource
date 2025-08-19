package com.ss.android.ugc.aweme.miniluna.idl.media;

import X.C2199771AwO;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class MediaResType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MediaResType[] $VALUES;
    public static final C2199771AwO Companion;
    public static final MediaResType FULL;
    public static final MediaResType PREVIEW;
    public final int value;

    public static EnumEntries<MediaResType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static MediaResType[] values() {
        return (MediaResType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1AwO] */
    static {
        MediaResType mediaResType = new MediaResType("FULL", 0, 1);
        FULL = mediaResType;
        MediaResType mediaResType2 = new MediaResType("PREVIEW", 1, 2);
        PREVIEW = mediaResType2;
        MediaResType[] mediaResTypeArr = {mediaResType, mediaResType2};
        $VALUES = mediaResTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mediaResTypeArr);
        Companion = new Object() { // from class: X.1AwO
        };
    }

    public static MediaResType valueOf(String str) {
        return (MediaResType) Enum.valueOf(MediaResType.class, str);
    }

    public MediaResType(String str, int i, int i2) {
        this.value = i2;
    }
}
