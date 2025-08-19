package com.bytedance.ies.ugc.aweme.photos.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class PhotoPreloadAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PhotoPreloadAction[] $VALUES;
    public static final PhotoPreloadAction DEFAULT;
    public static final PhotoPreloadAction FORCE_LOAD;
    public static final PhotoPreloadAction MAIN_MEMORY;
    public static final PhotoPreloadAction ONLY_DISK;
    public static final PhotoPreloadAction PREFETCH_CACHE;

    public static EnumEntries<PhotoPreloadAction> getEntries() {
        return $ENTRIES;
    }

    public static PhotoPreloadAction[] values() {
        return (PhotoPreloadAction[]) $VALUES.clone();
    }

    static {
        PhotoPreloadAction photoPreloadAction = new PhotoPreloadAction("DEFAULT", 0);
        DEFAULT = photoPreloadAction;
        PhotoPreloadAction photoPreloadAction2 = new PhotoPreloadAction("ONLY_DISK", 1);
        ONLY_DISK = photoPreloadAction2;
        PhotoPreloadAction photoPreloadAction3 = new PhotoPreloadAction("FORCE_LOAD", 2);
        FORCE_LOAD = photoPreloadAction3;
        PhotoPreloadAction photoPreloadAction4 = new PhotoPreloadAction("MAIN_MEMORY", 3);
        MAIN_MEMORY = photoPreloadAction4;
        PhotoPreloadAction photoPreloadAction5 = new PhotoPreloadAction("PREFETCH_CACHE", 4);
        PREFETCH_CACHE = photoPreloadAction5;
        PhotoPreloadAction[] photoPreloadActionArr = {photoPreloadAction, photoPreloadAction2, photoPreloadAction3, photoPreloadAction4, photoPreloadAction5};
        $VALUES = photoPreloadActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(photoPreloadActionArr);
    }

    public static PhotoPreloadAction valueOf(String str) {
        return (PhotoPreloadAction) Enum.valueOf(PhotoPreloadAction.class, str);
    }

    public PhotoPreloadAction(String str, int i) {
    }
}
