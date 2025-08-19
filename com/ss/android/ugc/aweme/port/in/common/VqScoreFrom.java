package com.ss.android.ugc.aweme.port.in.common;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class VqScoreFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VqScoreFrom[] $VALUES;
    public static final VqScoreFrom ALBUM_IMPORT;
    public static final VqScoreFrom ALBUM_RECHOSEN;
    public static final VqScoreFrom COMPILE_FILE;
    public static final VqScoreFrom ENTER_EDIT;
    public static final VqScoreFrom HD_SHOT;
    public static final VqScoreFrom LIVE_PHOTO;
    public static final VqScoreFrom MAIN_TRACK_REPLACE;
    public static final VqScoreFrom PIXEL;
    public static final VqScoreFrom SAVE_LOCAL_FILE;
    public static final VqScoreFrom SHOOT;
    public static final VqScoreFrom WITH_PACK;

    public static EnumEntries<VqScoreFrom> getEntries() {
        return $ENTRIES;
    }

    public static VqScoreFrom[] values() {
        return (VqScoreFrom[]) $VALUES.clone();
    }

    static {
        VqScoreFrom vqScoreFrom = new VqScoreFrom("HD_SHOT", 0);
        HD_SHOT = vqScoreFrom;
        VqScoreFrom vqScoreFrom2 = new VqScoreFrom("ENTER_EDIT", 1);
        ENTER_EDIT = vqScoreFrom2;
        VqScoreFrom vqScoreFrom3 = new VqScoreFrom("MAIN_TRACK_REPLACE", 2);
        MAIN_TRACK_REPLACE = vqScoreFrom3;
        VqScoreFrom vqScoreFrom4 = new VqScoreFrom("COMPILE_FILE", 3);
        COMPILE_FILE = vqScoreFrom4;
        VqScoreFrom vqScoreFrom5 = new VqScoreFrom("SAVE_LOCAL_FILE", 4);
        SAVE_LOCAL_FILE = vqScoreFrom5;
        VqScoreFrom vqScoreFrom6 = new VqScoreFrom("ALBUM_IMPORT", 5);
        ALBUM_IMPORT = vqScoreFrom6;
        VqScoreFrom vqScoreFrom7 = new VqScoreFrom("ALBUM_RECHOSEN", 6);
        ALBUM_RECHOSEN = vqScoreFrom7;
        VqScoreFrom vqScoreFrom8 = new VqScoreFrom("LIVE_PHOTO", 7);
        LIVE_PHOTO = vqScoreFrom8;
        VqScoreFrom vqScoreFrom9 = new VqScoreFrom("SHOOT", 8);
        SHOOT = vqScoreFrom9;
        VqScoreFrom vqScoreFrom10 = new VqScoreFrom("PIXEL", 9);
        PIXEL = vqScoreFrom10;
        VqScoreFrom vqScoreFrom11 = new VqScoreFrom("WITH_PACK", 10);
        WITH_PACK = vqScoreFrom11;
        VqScoreFrom[] vqScoreFromArr = {vqScoreFrom, vqScoreFrom2, vqScoreFrom3, vqScoreFrom4, vqScoreFrom5, vqScoreFrom6, vqScoreFrom7, vqScoreFrom8, vqScoreFrom9, vqScoreFrom10, vqScoreFrom11};
        $VALUES = vqScoreFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(vqScoreFromArr);
    }

    public static VqScoreFrom valueOf(String str) {
        return (VqScoreFrom) Enum.valueOf(VqScoreFrom.class, str);
    }

    public VqScoreFrom(String str, int i) {
    }
}
