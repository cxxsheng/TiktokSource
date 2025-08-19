package com.ss.android.ugc.aweme.innerpush.api.banner;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public final class AvatarResType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AvatarResType[] $VALUES;
    public static final AvatarResType STATIC = new AvatarResType("STATIC", 0);
    public static final AvatarResType GIF = new AvatarResType("GIF", 1);
    public static final AvatarResType LOTTIE = new AvatarResType("LOTTIE", 2);

    public static final /* synthetic */ AvatarResType[] $values() {
        return new AvatarResType[]{STATIC, GIF, LOTTIE};
    }

    public static EnumEntries<AvatarResType> getEntries() {
        return $ENTRIES;
    }

    public static AvatarResType[] values() {
        return (AvatarResType[]) $VALUES.clone();
    }

    static {
        AvatarResType[] avatarResTypeArr$values = $values();
        $VALUES = avatarResTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(avatarResTypeArr$values);
    }

    public static AvatarResType valueOf(String str) {
        return (AvatarResType) Enum.valueOf(AvatarResType.class, str);
    }

    public AvatarResType(String str, int i) {
    }
}
