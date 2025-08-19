package com.ss.android.ugc.aweme.tools.infini.generictemplate.panel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class HideMusicBeatFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HideMusicBeatFrom[] $VALUES;
    public static final HideMusicBeatFrom ApplyFailed;
    public static final HideMusicBeatFrom ApplySuccess;
    public static final HideMusicBeatFrom Cancel;
    public static final HideMusicBeatFrom ChooseTemplate;
    public static final HideMusicBeatFrom ConditionFailed;
    public static final HideMusicBeatFrom DestroyPage;
    public static final HideMusicBeatFrom MusicBeatDone;
    public static final HideMusicBeatFrom MusicLoadFailed;

    public static EnumEntries<HideMusicBeatFrom> getEntries() {
        return $ENTRIES;
    }

    public static HideMusicBeatFrom[] values() {
        return (HideMusicBeatFrom[]) $VALUES.clone();
    }

    static {
        HideMusicBeatFrom hideMusicBeatFrom = new HideMusicBeatFrom("ApplySuccess", 0);
        ApplySuccess = hideMusicBeatFrom;
        HideMusicBeatFrom hideMusicBeatFrom2 = new HideMusicBeatFrom("ApplyFailed", 1);
        ApplyFailed = hideMusicBeatFrom2;
        HideMusicBeatFrom hideMusicBeatFrom3 = new HideMusicBeatFrom("ConditionFailed", 2);
        ConditionFailed = hideMusicBeatFrom3;
        HideMusicBeatFrom hideMusicBeatFrom4 = new HideMusicBeatFrom("MusicBeatDone", 3);
        MusicBeatDone = hideMusicBeatFrom4;
        HideMusicBeatFrom hideMusicBeatFrom5 = new HideMusicBeatFrom("MusicLoadFailed", 4);
        MusicLoadFailed = hideMusicBeatFrom5;
        HideMusicBeatFrom hideMusicBeatFrom6 = new HideMusicBeatFrom("Cancel", 5);
        Cancel = hideMusicBeatFrom6;
        HideMusicBeatFrom hideMusicBeatFrom7 = new HideMusicBeatFrom("DestroyPage", 6);
        DestroyPage = hideMusicBeatFrom7;
        HideMusicBeatFrom hideMusicBeatFrom8 = new HideMusicBeatFrom("ChooseTemplate", 7);
        ChooseTemplate = hideMusicBeatFrom8;
        HideMusicBeatFrom[] hideMusicBeatFromArr = {hideMusicBeatFrom, hideMusicBeatFrom2, hideMusicBeatFrom3, hideMusicBeatFrom4, hideMusicBeatFrom5, hideMusicBeatFrom6, hideMusicBeatFrom7, hideMusicBeatFrom8};
        $VALUES = hideMusicBeatFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(hideMusicBeatFromArr);
    }

    public static HideMusicBeatFrom valueOf(String str) {
        return (HideMusicBeatFrom) Enum.valueOf(HideMusicBeatFrom.class, str);
    }

    public HideMusicBeatFrom(String str, int i) {
    }
}
