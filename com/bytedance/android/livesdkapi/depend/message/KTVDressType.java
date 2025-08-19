package com.bytedance.android.livesdkapi.depend.message;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class KTVDressType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ KTVDressType[] $VALUES;
    public static final KTVDressType KTV_DRESS_TYPE_MIDI_SKIN;
    public static final KTVDressType KTV_DRESS_TYPE_TAG;
    public static final KTVDressType KTV_DRESS_TYPE_UNKNOWN;
    public final int value;

    public static EnumEntries<KTVDressType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static KTVDressType[] values() {
        return (KTVDressType[]) $VALUES.clone();
    }

    static {
        KTVDressType kTVDressType = new KTVDressType("KTV_DRESS_TYPE_UNKNOWN", 0, 0);
        KTV_DRESS_TYPE_UNKNOWN = kTVDressType;
        KTVDressType kTVDressType2 = new KTVDressType("KTV_DRESS_TYPE_TAG", 1, 1);
        KTV_DRESS_TYPE_TAG = kTVDressType2;
        KTVDressType kTVDressType3 = new KTVDressType("KTV_DRESS_TYPE_MIDI_SKIN", 2, 2);
        KTV_DRESS_TYPE_MIDI_SKIN = kTVDressType3;
        KTVDressType[] kTVDressTypeArr = {kTVDressType, kTVDressType2, kTVDressType3};
        $VALUES = kTVDressTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(kTVDressTypeArr);
    }

    public static KTVDressType valueOf(String str) {
        return (KTVDressType) Enum.valueOf(KTVDressType.class, str);
    }

    public KTVDressType(String str, int i, int i2) {
        this.value = i2;
    }
}
