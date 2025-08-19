package com.bytedance.android.xr.xrsdk_api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class FeatureMask {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeatureMask[] $VALUES;
    public static final FeatureMask EnableAudio;
    public static final FeatureMask EnableBeauty;
    public static final FeatureMask EnableEffect;
    public static final FeatureMask EnableEffectPlay;
    public static final FeatureMask EnableMute;
    public static final FeatureMask EnableOpenCloseCameraDuringChat;
    public static final FeatureMask EnablePreJoinRoom;
    public static final FeatureMask EnableRecord;
    public static final FeatureMask EnableReverse;
    public static final FeatureMask NotUsed;
    public final long value;

    public static EnumEntries<FeatureMask> getEntries() {
        return $ENTRIES;
    }

    public final long getValue() {
        return this.value;
    }

    public static FeatureMask[] values() {
        return (FeatureMask[]) $VALUES.clone();
    }

    static {
        FeatureMask featureMask = new FeatureMask("NotUsed", 0, 0L);
        NotUsed = featureMask;
        FeatureMask featureMask2 = new FeatureMask("EnableAudio", 1, 1L);
        EnableAudio = featureMask2;
        FeatureMask featureMask3 = new FeatureMask("EnableRecord", 2, 2L);
        EnableRecord = featureMask3;
        FeatureMask featureMask4 = new FeatureMask("EnableEffect", 3, 4L);
        EnableEffect = featureMask4;
        FeatureMask featureMask5 = new FeatureMask("EnableBeauty", 4, 8L);
        EnableBeauty = featureMask5;
        FeatureMask featureMask6 = new FeatureMask("EnableReverse", 5, 16L);
        EnableReverse = featureMask6;
        FeatureMask featureMask7 = new FeatureMask("EnableMute", 6, 32L);
        EnableMute = featureMask7;
        FeatureMask featureMask8 = new FeatureMask("EnablePreJoinRoom", 7, 64L);
        EnablePreJoinRoom = featureMask8;
        FeatureMask featureMask9 = new FeatureMask("EnableOpenCloseCameraDuringChat", 8, 128L);
        EnableOpenCloseCameraDuringChat = featureMask9;
        FeatureMask featureMask10 = new FeatureMask("EnableEffectPlay", 9, 256L);
        EnableEffectPlay = featureMask10;
        FeatureMask[] featureMaskArr = {featureMask, featureMask2, featureMask3, featureMask4, featureMask5, featureMask6, featureMask7, featureMask8, featureMask9, featureMask10};
        $VALUES = featureMaskArr;
        $ENTRIES = EnumEntriesKt.enumEntries(featureMaskArr);
    }

    public static FeatureMask valueOf(String str) {
        return (FeatureMask) Enum.valueOf(FeatureMask.class, str);
    }

    public FeatureMask(String str, int i, long j) {
        this.value = j;
    }
}
