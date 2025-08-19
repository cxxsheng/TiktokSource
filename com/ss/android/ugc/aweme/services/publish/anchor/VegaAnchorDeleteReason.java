package com.ss.android.ugc.aweme.services.publish.anchor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class VegaAnchorDeleteReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VegaAnchorDeleteReason[] $VALUES;
    public final String value;
    public static final VegaAnchorDeleteReason BY_USER = new VegaAnchorDeleteReason("BY_USER", 0, "active");
    public static final VegaAnchorDeleteReason PERMISSION = new VegaAnchorDeleteReason("PERMISSION", 1, "permission");
    public static final VegaAnchorDeleteReason RES_REPLACE = new VegaAnchorDeleteReason("RES_REPLACE", 2, "res_replace");
    public static final VegaAnchorDeleteReason OTHER_EDIT_MODE = new VegaAnchorDeleteReason("OTHER_EDIT_MODE", 3, "other_edit_mode");
    public static final VegaAnchorDeleteReason USE_EFFECT = new VegaAnchorDeleteReason("USE_EFFECT", 4, "use_effect");
    public static final VegaAnchorDeleteReason METADATA = new VegaAnchorDeleteReason("METADATA", 5, "metadata");
    public static final VegaAnchorDeleteReason PRIORITY = new VegaAnchorDeleteReason("PRIORITY", 6, "priority");
    public static final VegaAnchorDeleteReason MORE_TIME = new VegaAnchorDeleteReason("MORE_TIME", 7, "more_time");
    public static final VegaAnchorDeleteReason OTHER = new VegaAnchorDeleteReason("OTHER", 8, "passive");

    public static final /* synthetic */ VegaAnchorDeleteReason[] $values() {
        return new VegaAnchorDeleteReason[]{BY_USER, PERMISSION, RES_REPLACE, OTHER_EDIT_MODE, USE_EFFECT, METADATA, PRIORITY, MORE_TIME, OTHER};
    }

    public static EnumEntries<VegaAnchorDeleteReason> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static VegaAnchorDeleteReason[] values() {
        return (VegaAnchorDeleteReason[]) $VALUES.clone();
    }

    static {
        VegaAnchorDeleteReason[] vegaAnchorDeleteReasonArr$values = $values();
        $VALUES = vegaAnchorDeleteReasonArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(vegaAnchorDeleteReasonArr$values);
    }

    public static VegaAnchorDeleteReason valueOf(String str) {
        return (VegaAnchorDeleteReason) Enum.valueOf(VegaAnchorDeleteReason.class, str);
    }

    public VegaAnchorDeleteReason(String str, int i, String str2) {
        this.value = str2;
    }
}
