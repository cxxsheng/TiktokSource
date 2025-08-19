package com.ss.android.ugc.aweme.im.business.chat.feature.input;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class AnchorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnchorType[] $VALUES;
    public static final AnchorType CameraChannel;
    public static final AnchorType EmojiChannel;
    public static final AnchorType MoreView;
    public static final AnchorType SendChannel;

    public static EnumEntries<AnchorType> getEntries() {
        return $ENTRIES;
    }

    public static AnchorType[] values() {
        return (AnchorType[]) $VALUES.clone();
    }

    static {
        AnchorType anchorType = new AnchorType("MoreView", 0);
        MoreView = anchorType;
        AnchorType anchorType2 = new AnchorType("EmojiChannel", 1);
        EmojiChannel = anchorType2;
        AnchorType anchorType3 = new AnchorType("CameraChannel", 2);
        CameraChannel = anchorType3;
        AnchorType anchorType4 = new AnchorType("SendChannel", 3);
        SendChannel = anchorType4;
        AnchorType[] anchorTypeArr = {anchorType, anchorType2, anchorType3, anchorType4};
        $VALUES = anchorTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(anchorTypeArr);
    }

    public static AnchorType valueOf(String str) {
        return (AnchorType) Enum.valueOf(AnchorType.class, str);
    }

    public AnchorType(String str, int i) {
    }
}
