package com.ss.android.ugc.gamora.editor.next.task;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class NextStepTaskType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NextStepTaskType[] $VALUES;
    public static final NextStepTaskType AUDIO_FADEOUT;
    public static final NextStepTaskType COVER_EXTRACT;
    public static final NextStepTaskType COVER_RECOMMEND;
    public static final NextStepTaskType INFINI_AIGC_PROP_EXPORT;
    public static final NextStepTaskType INFINI_CHANGE_MODE;
    public static final NextStepTaskType INFINI_EXPAND_SIZE;
    public static final NextStepTaskType INFINI_FILL_METADATA_FROM_IMPORT_MEDIA;
    public static final NextStepTaskType INFINI_JUMP_PUBLISH;
    public static final NextStepTaskType INFINI_MATERIALS_CHECK;
    public static final NextStepTaskType INFINI_ORIGIN_RESOURCE_EXPORT;
    public static final NextStepTaskType INFINI_PROJECT_STORE;
    public static final NextStepTaskType INFINI_PUBLISH_COVER;
    public static final NextStepTaskType INFINI_STICK_COMPILE;
    public static final NextStepTaskType NEXT_EXECUTE;
    public static final NextStepTaskType PREPARE;
    public static final NextStepTaskType STICK_COMPILE;
    public final String taskName;

    public static EnumEntries<NextStepTaskType> getEntries() {
        return $ENTRIES;
    }

    public final String getTaskName() {
        return this.taskName;
    }

    public static NextStepTaskType[] values() {
        return (NextStepTaskType[]) $VALUES.clone();
    }

    static {
        NextStepTaskType nextStepTaskType = new NextStepTaskType("PREPARE", 0, "prepare");
        PREPARE = nextStepTaskType;
        NextStepTaskType nextStepTaskType2 = new NextStepTaskType("STICK_COMPILE", 1, "stick_compile");
        STICK_COMPILE = nextStepTaskType2;
        NextStepTaskType nextStepTaskType3 = new NextStepTaskType("COVER_EXTRACT", 2, "cover_extract");
        COVER_EXTRACT = nextStepTaskType3;
        NextStepTaskType nextStepTaskType4 = new NextStepTaskType("COVER_RECOMMEND", 3, "cover_recommend");
        COVER_RECOMMEND = nextStepTaskType4;
        NextStepTaskType nextStepTaskType5 = new NextStepTaskType("AUDIO_FADEOUT", 4, "audio_fadeout");
        AUDIO_FADEOUT = nextStepTaskType5;
        NextStepTaskType nextStepTaskType6 = new NextStepTaskType("NEXT_EXECUTE", 5, "next_execute");
        NEXT_EXECUTE = nextStepTaskType6;
        NextStepTaskType nextStepTaskType7 = new NextStepTaskType("INFINI_STICK_COMPILE", 6, "infini_stick_compile");
        INFINI_STICK_COMPILE = nextStepTaskType7;
        NextStepTaskType nextStepTaskType8 = new NextStepTaskType("INFINI_PROJECT_STORE", 7, "infini_project_store");
        INFINI_PROJECT_STORE = nextStepTaskType8;
        NextStepTaskType nextStepTaskType9 = new NextStepTaskType("INFINI_JUMP_PUBLISH", 8, "infini_jump_publish");
        INFINI_JUMP_PUBLISH = nextStepTaskType9;
        NextStepTaskType nextStepTaskType10 = new NextStepTaskType("INFINI_CHANGE_MODE", 9, "infini_change_mode");
        INFINI_CHANGE_MODE = nextStepTaskType10;
        NextStepTaskType nextStepTaskType11 = new NextStepTaskType("INFINI_EXPAND_SIZE", 10, "infini_expand_size");
        INFINI_EXPAND_SIZE = nextStepTaskType11;
        NextStepTaskType nextStepTaskType12 = new NextStepTaskType("INFINI_PUBLISH_COVER", 11, "infini_publish_cover");
        INFINI_PUBLISH_COVER = nextStepTaskType12;
        NextStepTaskType nextStepTaskType13 = new NextStepTaskType("INFINI_ORIGIN_RESOURCE_EXPORT", 12, "infini_origin_resource_export");
        INFINI_ORIGIN_RESOURCE_EXPORT = nextStepTaskType13;
        NextStepTaskType nextStepTaskType14 = new NextStepTaskType("INFINI_MATERIALS_CHECK", 13, "infini_materials_check");
        INFINI_MATERIALS_CHECK = nextStepTaskType14;
        NextStepTaskType nextStepTaskType15 = new NextStepTaskType("INFINI_AIGC_PROP_EXPORT", 14, "infini_aigc_prop_export");
        INFINI_AIGC_PROP_EXPORT = nextStepTaskType15;
        NextStepTaskType nextStepTaskType16 = new NextStepTaskType("INFINI_FILL_METADATA_FROM_IMPORT_MEDIA", 15, "infini_fill_metadata_from_import_media");
        INFINI_FILL_METADATA_FROM_IMPORT_MEDIA = nextStepTaskType16;
        NextStepTaskType[] nextStepTaskTypeArr = {nextStepTaskType, nextStepTaskType2, nextStepTaskType3, nextStepTaskType4, nextStepTaskType5, nextStepTaskType6, nextStepTaskType7, nextStepTaskType8, nextStepTaskType9, nextStepTaskType10, nextStepTaskType11, nextStepTaskType12, nextStepTaskType13, nextStepTaskType14, nextStepTaskType15, nextStepTaskType16};
        $VALUES = nextStepTaskTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nextStepTaskTypeArr);
    }

    public static NextStepTaskType valueOf(String str) {
        return (NextStepTaskType) Enum.valueOf(NextStepTaskType.class, str);
    }

    public NextStepTaskType(String str, int i, String str2) {
        this.taskName = str2;
    }
}
