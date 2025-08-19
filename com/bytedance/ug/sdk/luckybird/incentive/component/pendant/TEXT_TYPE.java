package com.bytedance.ug.sdk.luckybird.incentive.component.pendant;

import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class TEXT_TYPE {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TEXT_TYPE[] $VALUES;
    public static final TEXT_TYPE COUNT_DOWN;
    public static final TEXT_TYPE NORMAL;
    public final String type;

    public static EnumEntries<TEXT_TYPE> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static TEXT_TYPE[] values() {
        return (TEXT_TYPE[]) $VALUES.clone();
    }

    static {
        TEXT_TYPE text_type = new TEXT_TYPE("NORMAL", 0, LiveAudienceAvatarConfig.DEFAULT);
        NORMAL = text_type;
        TEXT_TYPE text_type2 = new TEXT_TYPE("COUNT_DOWN", 1, "count_down");
        COUNT_DOWN = text_type2;
        TEXT_TYPE[] text_typeArr = {text_type, text_type2};
        $VALUES = text_typeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(text_typeArr);
    }

    public static TEXT_TYPE valueOf(String str) {
        return (TEXT_TYPE) Enum.valueOf(TEXT_TYPE.class, str);
    }

    public TEXT_TYPE(String str, int i, String str2) {
        this.type = str2;
    }
}
