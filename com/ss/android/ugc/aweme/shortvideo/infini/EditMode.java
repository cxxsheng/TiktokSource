package com.ss.android.ugc.aweme.shortvideo.infini;

import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import com.ss.ugc.android.editor.track.fuctiontrack.TrackPanelSlotType;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class EditMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EditMode[] $VALUES;
    public static final EditMode ALL;
    public static final EditMode EFFECT;
    public static final EditMode MUSIC;
    public static final EditMode MUSIC_SPLIT;
    public static final EditMode SPLIT_EDIT;
    public static final EditMode STICKER;

    @CCG(draftName = "include_type", owner = "zhangdaoyi")
    public final TrackPanelSlotType[] includeType;

    public static EnumEntries<EditMode> getEntries() {
        return $ENTRIES;
    }

    public final TrackPanelSlotType[] getIncludeType() {
        return this.includeType;
    }

    public static EditMode[] values() {
        return (EditMode[]) $VALUES.clone();
    }

    static {
        EditMode editMode = new EditMode("ALL", 0, TrackPanelSlotType.values());
        ALL = editMode;
        TrackPanelSlotType trackPanelSlotType = TrackPanelSlotType.MUSIC;
        EditMode editMode2 = new EditMode("MUSIC", 1, new TrackPanelSlotType[]{trackPanelSlotType});
        MUSIC = editMode2;
        EditMode editMode3 = new EditMode("MUSIC_SPLIT", 2, new TrackPanelSlotType[]{trackPanelSlotType});
        MUSIC_SPLIT = editMode3;
        EditMode editMode4 = new EditMode("STICKER", 3, new TrackPanelSlotType[]{TrackPanelSlotType.TEXT, TrackPanelSlotType.SUBTITLE, TrackPanelSlotType.SUBTITLE_TEXT_TEMPLATE, TrackPanelSlotType.NLE_RENDER_INFO_STICKER});
        STICKER = editMode4;
        EditMode editMode5 = new EditMode("SPLIT_EDIT", 4, new TrackPanelSlotType[0]);
        SPLIT_EDIT = editMode5;
        EditMode editMode6 = new EditMode("EFFECT", 5, new TrackPanelSlotType[]{TrackPanelSlotType.EFFECT});
        EFFECT = editMode6;
        EditMode[] editModeArr = {editMode, editMode2, editMode3, editMode4, editMode5, editMode6};
        $VALUES = editModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(editModeArr);
    }

    public static EditMode valueOf(String str) {
        return (EditMode) Enum.valueOf(EditMode.class, str);
    }

    public EditMode(String str, int i, TrackPanelSlotType[] trackPanelSlotTypeArr) {
        this.includeType = trackPanelSlotTypeArr;
    }
}
