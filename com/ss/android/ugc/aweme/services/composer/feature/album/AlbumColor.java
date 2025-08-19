package com.ss.android.ugc.aweme.services.composer.feature.album;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class AlbumColor {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AlbumColor[] $VALUES;
    public final int value;

    @SerializedName("0")
    public static final AlbumColor WHITE = new AlbumColor("WHITE", 0, 0);

    @SerializedName(ProfileManager.VERSION)
    public static final AlbumColor BLACK = new AlbumColor("BLACK", 1, 1);

    public static final /* synthetic */ AlbumColor[] $values() {
        return new AlbumColor[]{WHITE, BLACK};
    }

    public static EnumEntries<AlbumColor> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AlbumColor[] values() {
        return (AlbumColor[]) $VALUES.clone();
    }

    static {
        AlbumColor[] albumColorArr$values = $values();
        $VALUES = albumColorArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(albumColorArr$values);
    }

    public static AlbumColor valueOf(String str) {
        return (AlbumColor) Enum.valueOf(AlbumColor.class, str);
    }

    public AlbumColor(String str, int i, int i2) {
        this.value = i2;
    }
}
