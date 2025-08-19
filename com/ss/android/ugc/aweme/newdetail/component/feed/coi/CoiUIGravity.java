package com.ss.android.ugc.aweme.newdetail.component.feed.coi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class CoiUIGravity {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CoiUIGravity[] $VALUES;
    public static final CoiUIGravity GRAVITY_BOTTOM;
    public final String gravity = "bottom";

    public static EnumEntries<CoiUIGravity> getEntries() {
        return $ENTRIES;
    }

    public final String getGravity() {
        return this.gravity;
    }

    public static CoiUIGravity[] values() {
        return (CoiUIGravity[]) $VALUES.clone();
    }

    static {
        CoiUIGravity coiUIGravity = new CoiUIGravity();
        GRAVITY_BOTTOM = coiUIGravity;
        CoiUIGravity[] coiUIGravityArr = {coiUIGravity};
        $VALUES = coiUIGravityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(coiUIGravityArr);
    }

    public static CoiUIGravity valueOf(String str) {
        return (CoiUIGravity) Enum.valueOf(CoiUIGravity.class, str);
    }
}
