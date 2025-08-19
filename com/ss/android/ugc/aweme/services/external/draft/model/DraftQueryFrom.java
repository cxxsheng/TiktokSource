package com.ss.android.ugc.aweme.services.external.draft.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class DraftQueryFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DraftQueryFrom[] $VALUES;
    public static final DraftQueryFrom DRAFT_BOX = new DraftQueryFrom("DRAFT_BOX", 0);
    public static final DraftQueryFrom DRAFT_BOX_SIZE = new DraftQueryFrom("DRAFT_BOX_SIZE", 1);
    public static final DraftQueryFrom POI_DELETE_IMAGE = new DraftQueryFrom("POI_DELETE_IMAGE", 2);
    public static final DraftQueryFrom POI_UPDATE_IMAGE = new DraftQueryFrom("POI_UPDATE_IMAGE", 3);
    public static final DraftQueryFrom AI_CREATION_QUEUE = new DraftQueryFrom("AI_CREATION_QUEUE", 4);
    public static final DraftQueryFrom PUBLISH_CANCEL = new DraftQueryFrom("PUBLISH_CANCEL", 5);
    public static final DraftQueryFrom PUBLISH_ERROR = new DraftQueryFrom("PUBLISH_ERROR", 6);
    public static final DraftQueryFrom SOCIAL_TEXT = new DraftQueryFrom("SOCIAL_TEXT", 7);

    public static final /* synthetic */ DraftQueryFrom[] $values() {
        return new DraftQueryFrom[]{DRAFT_BOX, DRAFT_BOX_SIZE, POI_DELETE_IMAGE, POI_UPDATE_IMAGE, AI_CREATION_QUEUE, PUBLISH_CANCEL, PUBLISH_ERROR, SOCIAL_TEXT};
    }

    public static EnumEntries<DraftQueryFrom> getEntries() {
        return $ENTRIES;
    }

    public static DraftQueryFrom[] values() {
        return (DraftQueryFrom[]) $VALUES.clone();
    }

    static {
        DraftQueryFrom[] draftQueryFromArr$values = $values();
        $VALUES = draftQueryFromArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(draftQueryFromArr$values);
    }

    public static DraftQueryFrom valueOf(String str) {
        return (DraftQueryFrom) Enum.valueOf(DraftQueryFrom.class, str);
    }

    public DraftQueryFrom(String str, int i) {
    }
}
