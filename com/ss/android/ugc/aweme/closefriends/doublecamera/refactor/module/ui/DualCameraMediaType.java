package com.ss.android.ugc.aweme.closefriends.doublecamera.refactor.module.ui;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DualCameraMediaType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DualCameraMediaType[] $VALUES;
    public static final DualCameraMediaType Photo;
    public final String value = UGCMonitor.TYPE_PHOTO;

    public static EnumEntries<DualCameraMediaType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static DualCameraMediaType[] values() {
        return (DualCameraMediaType[]) $VALUES.clone();
    }

    static {
        DualCameraMediaType dualCameraMediaType = new DualCameraMediaType();
        Photo = dualCameraMediaType;
        DualCameraMediaType[] dualCameraMediaTypeArr = {dualCameraMediaType};
        $VALUES = dualCameraMediaTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dualCameraMediaTypeArr);
    }

    public static DualCameraMediaType valueOf(String str) {
        return (DualCameraMediaType) Enum.valueOf(DualCameraMediaType.class, str);
    }
}
