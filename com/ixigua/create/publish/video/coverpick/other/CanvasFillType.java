package com.ixigua.create.publish.video.coverpick.other;

import com.ss.android.ugc.aweme.R;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class CanvasFillType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CanvasFillType[] $VALUES;
    public static final CanvasFillType AUTO_RESIZE;
    public final String id = "canvas";
    public final String desc = "自适应";
    public final int resId = R.drawable.__res_0x7f0874ca;

    public static EnumEntries<CanvasFillType> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getId() {
        return this.id;
    }

    public final int getResId() {
        return this.resId;
    }

    public static CanvasFillType[] values() {
        return (CanvasFillType[]) $VALUES.clone();
    }

    static {
        CanvasFillType canvasFillType = new CanvasFillType();
        AUTO_RESIZE = canvasFillType;
        CanvasFillType[] canvasFillTypeArr = {canvasFillType};
        $VALUES = canvasFillTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(canvasFillTypeArr);
    }

    public static CanvasFillType valueOf(String str) {
        return (CanvasFillType) Enum.valueOf(CanvasFillType.class, str);
    }
}
