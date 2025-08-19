package com.ss.android.ugc.aweme.services.camera;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class MomentCameraFacing {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MomentCameraFacing[] $VALUES;
    public final boolean isBack;
    public static final MomentCameraFacing FRONT = new MomentCameraFacing("FRONT", 0, false);
    public static final MomentCameraFacing BACK = new MomentCameraFacing("BACK", 1, true);
    public static final MomentCameraFacing BACK_WIDE = new MomentCameraFacing("BACK_WIDE", 2, true);

    public static final /* synthetic */ MomentCameraFacing[] $values() {
        return new MomentCameraFacing[]{FRONT, BACK, BACK_WIDE};
    }

    public static EnumEntries<MomentCameraFacing> getEntries() {
        return $ENTRIES;
    }

    public final boolean isBack() {
        return this.isBack;
    }

    /* renamed from: switch, reason: not valid java name */
    public final MomentCameraFacing m955switch() {
        MomentCameraFacing momentCameraFacing = FRONT;
        if (this == momentCameraFacing) {
            return BACK;
        }
        return momentCameraFacing;
    }

    public static MomentCameraFacing[] values() {
        return (MomentCameraFacing[]) $VALUES.clone();
    }

    static {
        MomentCameraFacing[] momentCameraFacingArr$values = $values();
        $VALUES = momentCameraFacingArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(momentCameraFacingArr$values);
    }

    public static MomentCameraFacing valueOf(String str) {
        return (MomentCameraFacing) Enum.valueOf(MomentCameraFacing.class, str);
    }

    public MomentCameraFacing(String str, int i, boolean z) {
        this.isBack = z;
    }
}
