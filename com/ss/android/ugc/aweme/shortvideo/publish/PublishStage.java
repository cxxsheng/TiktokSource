package com.ss.android.ugc.aweme.shortvideo.publish;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class PublishStage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PublishStage[] $VALUES;
    public static final PublishStage COMPILE_SUCCESS;
    public final String stage = "compile_success";

    public static EnumEntries<PublishStage> getEntries() {
        return $ENTRIES;
    }

    public final String getStage() {
        return this.stage;
    }

    public static PublishStage[] values() {
        return (PublishStage[]) $VALUES.clone();
    }

    static {
        PublishStage publishStage = new PublishStage();
        COMPILE_SUCCESS = publishStage;
        PublishStage[] publishStageArr = {publishStage};
        $VALUES = publishStageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(publishStageArr);
    }

    public static PublishStage valueOf(String str) {
        return (PublishStage) Enum.valueOf(PublishStage.class, str);
    }
}
