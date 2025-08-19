package com.ss.android.ugc.aweme.ability;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public final class UploadReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UploadReason[] $VALUES;
    public static final UploadReason ENTER_PROFILE_NOT_BY_SLIDE;
    public static final UploadReason LEFT_SLIDE_TO_THRESHOLD;
    public static final UploadReason LOG_LIST_FILLED;
    public static final UploadReason SCREEN_RECORD;
    public static final UploadReason SCREEN_SHOT;
    public final boolean isStrict;
    public final String value;

    public static EnumEntries<UploadReason> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public final boolean isStrict() {
        return this.isStrict;
    }

    public static UploadReason[] values() {
        return (UploadReason[]) $VALUES.clone();
    }

    static {
        UploadReason uploadReason = new UploadReason("LEFT_SLIDE_TO_THRESHOLD", 0, "left_slide_to_threshold", false);
        LEFT_SLIDE_TO_THRESHOLD = uploadReason;
        UploadReason uploadReason2 = new UploadReason("ENTER_PROFILE_NOT_BY_SLIDE", 1, "enter_profile_not_by_slide", false);
        ENTER_PROFILE_NOT_BY_SLIDE = uploadReason2;
        UploadReason uploadReason3 = new UploadReason("SCREEN_SHOT", 2, "screen_shot", false);
        SCREEN_SHOT = uploadReason3;
        UploadReason uploadReason4 = new UploadReason("SCREEN_RECORD", 3, "screen_record", false);
        SCREEN_RECORD = uploadReason4;
        UploadReason uploadReason5 = new UploadReason("LOG_LIST_FILLED", 4, "log_list_filled", true);
        LOG_LIST_FILLED = uploadReason5;
        UploadReason[] uploadReasonArr = {uploadReason, uploadReason2, uploadReason3, uploadReason4, uploadReason5};
        $VALUES = uploadReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(uploadReasonArr);
    }

    public static UploadReason valueOf(String str) {
        return (UploadReason) Enum.valueOf(UploadReason.class, str);
    }

    public UploadReason(String str, int i, String str2, boolean z) {
        this.value = str2;
        this.isStrict = z;
    }
}
