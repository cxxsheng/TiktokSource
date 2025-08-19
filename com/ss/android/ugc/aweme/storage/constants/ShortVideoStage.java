package com.ss.android.ugc.aweme.storage.constants;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class ShortVideoStage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShortVideoStage[] $VALUES;
    public static final ShortVideoStage PUBLISH;
    public static final ShortVideoStage SHOOT;
    public static final ShortVideoStage VIDEOCUT;
    public static final ShortVideoStage VIDEOEDIT;
    public final int stage;

    public static EnumEntries<ShortVideoStage> getEntries() {
        return $ENTRIES;
    }

    public final int getStage() {
        return this.stage;
    }

    public static ShortVideoStage[] values() {
        return (ShortVideoStage[]) $VALUES.clone();
    }

    static {
        ShortVideoStage shortVideoStage = new ShortVideoStage("SHOOT", 0, 0);
        SHOOT = shortVideoStage;
        ShortVideoStage shortVideoStage2 = new ShortVideoStage("VIDEOEDIT", 1, 1);
        VIDEOEDIT = shortVideoStage2;
        ShortVideoStage shortVideoStage3 = new ShortVideoStage("VIDEOCUT", 2, 2);
        VIDEOCUT = shortVideoStage3;
        ShortVideoStage shortVideoStage4 = new ShortVideoStage("PUBLISH", 3, 3);
        PUBLISH = shortVideoStage4;
        ShortVideoStage[] shortVideoStageArr = {shortVideoStage, shortVideoStage2, shortVideoStage3, shortVideoStage4};
        $VALUES = shortVideoStageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shortVideoStageArr);
    }

    public static ShortVideoStage valueOf(String str) {
        return (ShortVideoStage) Enum.valueOf(ShortVideoStage.class, str);
    }

    public ShortVideoStage(String str, int i, int i2) {
        this.stage = i2;
    }
}
