package com.ss.android.ugc.aweme.port.in.edit;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class DataDiff$Stage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DataDiff$Stage[] $VALUES;
    public static final DataDiff$Stage ADVANCE_AUTO_SUBTITLE;
    public static final DataDiff$Stage ADVANCE_EDITOR_ENTER;
    public static final DataDiff$Stage AIGC_UPDATE;
    public static final DataDiff$Stage COVER_COMPILE_OPT;
    public static final DataDiff$Stage COVER_DIAGNOSIS;
    public static final DataDiff$Stage COVER_EDIT;
    public static final DataDiff$Stage COVER_PREVIEW;
    public static final DataDiff$Stage INIT;
    public static final DataDiff$Stage LATEST_STEP_INTO_PUBLISH_PAGE;
    public static final DataDiff$Stage NLE_ONLY_AUDIO;
    public static final DataDiff$Stage PRE_PUBLISH_START;
    public static final DataDiff$Stage SHARE_PANEL_COMPILE;
    public final int stage;

    public static EnumEntries<DataDiff$Stage> getEntries() {
        return $ENTRIES;
    }

    public final int getStage() {
        return this.stage;
    }

    public static DataDiff$Stage[] values() {
        return (DataDiff$Stage[]) $VALUES.clone();
    }

    static {
        DataDiff$Stage dataDiff$Stage = new DataDiff$Stage("INIT", 0, 0);
        INIT = dataDiff$Stage;
        DataDiff$Stage dataDiff$Stage2 = new DataDiff$Stage("LATEST_STEP_INTO_PUBLISH_PAGE", 1, 1);
        LATEST_STEP_INTO_PUBLISH_PAGE = dataDiff$Stage2;
        DataDiff$Stage dataDiff$Stage3 = new DataDiff$Stage("PRE_PUBLISH_START", 2, 2);
        PRE_PUBLISH_START = dataDiff$Stage3;
        DataDiff$Stage dataDiff$Stage4 = new DataDiff$Stage("SHARE_PANEL_COMPILE", 3, 3);
        SHARE_PANEL_COMPILE = dataDiff$Stage4;
        DataDiff$Stage dataDiff$Stage5 = new DataDiff$Stage("COVER_EDIT", 4, 4);
        COVER_EDIT = dataDiff$Stage5;
        DataDiff$Stage dataDiff$Stage6 = new DataDiff$Stage("COVER_PREVIEW", 5, 5);
        COVER_PREVIEW = dataDiff$Stage6;
        DataDiff$Stage dataDiff$Stage7 = new DataDiff$Stage("COVER_COMPILE_OPT", 6, 6);
        COVER_COMPILE_OPT = dataDiff$Stage7;
        DataDiff$Stage dataDiff$Stage8 = new DataDiff$Stage("ADVANCE_AUTO_SUBTITLE", 7, 7);
        ADVANCE_AUTO_SUBTITLE = dataDiff$Stage8;
        DataDiff$Stage dataDiff$Stage9 = new DataDiff$Stage("NLE_ONLY_AUDIO", 8, 8);
        NLE_ONLY_AUDIO = dataDiff$Stage9;
        DataDiff$Stage dataDiff$Stage10 = new DataDiff$Stage("ADVANCE_EDITOR_ENTER", 9, 9);
        ADVANCE_EDITOR_ENTER = dataDiff$Stage10;
        DataDiff$Stage dataDiff$Stage11 = new DataDiff$Stage("AIGC_UPDATE", 10, 10);
        AIGC_UPDATE = dataDiff$Stage11;
        DataDiff$Stage dataDiff$Stage12 = new DataDiff$Stage("COVER_DIAGNOSIS", 11, 11);
        COVER_DIAGNOSIS = dataDiff$Stage12;
        DataDiff$Stage[] dataDiff$StageArr = {dataDiff$Stage, dataDiff$Stage2, dataDiff$Stage3, dataDiff$Stage4, dataDiff$Stage5, dataDiff$Stage6, dataDiff$Stage7, dataDiff$Stage8, dataDiff$Stage9, dataDiff$Stage10, dataDiff$Stage11, dataDiff$Stage12};
        $VALUES = dataDiff$StageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dataDiff$StageArr);
    }

    public static DataDiff$Stage valueOf(String str) {
        return (DataDiff$Stage) Enum.valueOf(DataDiff$Stage.class, str);
    }

    public DataDiff$Stage(String str, int i, int i2) {
        this.stage = i2;
    }
}
