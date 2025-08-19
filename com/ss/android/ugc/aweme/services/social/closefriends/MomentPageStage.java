package com.ss.android.ugc.aweme.services.social.closefriends;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class MomentPageStage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MomentPageStage[] $VALUES;
    public static final MomentPageStage SHOOT = new MomentPageStage("SHOOT", 0);
    public static final MomentPageStage RECORDING = new MomentPageStage("RECORDING", 1);
    public static final MomentPageStage PUBLISH = new MomentPageStage("PUBLISH", 2);
    public static final MomentPageStage CONSUME = new MomentPageStage("CONSUME", 3);
    public static final MomentPageStage EDIT_TEXT_STICKER = new MomentPageStage("EDIT_TEXT_STICKER", 4);
    public static final MomentPageStage ALBUM = new MomentPageStage("ALBUM", 5);
    public static final MomentPageStage NOTES_PUBLISH = new MomentPageStage("NOTES_PUBLISH", 6);

    public static final /* synthetic */ MomentPageStage[] $values() {
        return new MomentPageStage[]{SHOOT, RECORDING, PUBLISH, CONSUME, EDIT_TEXT_STICKER, ALBUM, NOTES_PUBLISH};
    }

    public static EnumEntries<MomentPageStage> getEntries() {
        return $ENTRIES;
    }

    public static MomentPageStage[] values() {
        return (MomentPageStage[]) $VALUES.clone();
    }

    static {
        MomentPageStage[] momentPageStageArr$values = $values();
        $VALUES = momentPageStageArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(momentPageStageArr$values);
    }

    public static MomentPageStage valueOf(String str) {
        return (MomentPageStage) Enum.valueOf(MomentPageStage.class, str);
    }

    public MomentPageStage(String str, int i) {
    }
}
