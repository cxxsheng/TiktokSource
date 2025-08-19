package com.ss.ugc.aweme.music;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class MusicApplyType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MusicApplyType[] $VALUES;

    @SerializedName(ProfileManager.VERSION)
    public static final MusicApplyType MUSIC_APPLY_TYPE_BUBBLE;

    @SerializedName("0")
    public static final MusicApplyType MUSIC_APPLY_TYPE_DEFAULT;
    public final int value;

    public static EnumEntries<MusicApplyType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static MusicApplyType[] values() {
        return (MusicApplyType[]) $VALUES.clone();
    }

    static {
        MusicApplyType musicApplyType = new MusicApplyType("MUSIC_APPLY_TYPE_DEFAULT", 0, 0);
        MUSIC_APPLY_TYPE_DEFAULT = musicApplyType;
        MusicApplyType musicApplyType2 = new MusicApplyType("MUSIC_APPLY_TYPE_BUBBLE", 1, 1);
        MUSIC_APPLY_TYPE_BUBBLE = musicApplyType2;
        MusicApplyType[] musicApplyTypeArr = {musicApplyType, musicApplyType2};
        $VALUES = musicApplyTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(musicApplyTypeArr);
    }

    public static MusicApplyType valueOf(String str) {
        return (MusicApplyType) Enum.valueOf(MusicApplyType.class, str);
    }

    public MusicApplyType(String str, int i, int i2) {
        this.value = i2;
    }
}
