package com.ixigua.create.publish.video.coverpick.other;

import com.ss.android.ugc.aweme.R;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class CanvasRatioType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CanvasRatioType[] $VALUES;
    public static final CanvasRatioType ORIGIN;
    public final String desc;
    public final float fontSize;
    public final String id;
    public final float ratioFloat;
    public final int resId;

    public static EnumEntries<CanvasRatioType> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final float getFontSize() {
        return this.fontSize;
    }

    public final String getId() {
        return this.id;
    }

    public final float getRatioFloat() {
        return this.ratioFloat;
    }

    public final int getResId() {
        return this.resId;
    }

    public static CanvasRatioType[] values() {
        return (CanvasRatioType[]) $VALUES.clone();
    }

    static {
        CanvasRatioType canvasRatioType = new CanvasRatioType("ORIGIN", 0, 1.0f, 11.0f, "original", "原始", R.drawable.__res_0x7f0874cb);
        ORIGIN = canvasRatioType;
        CanvasRatioType[] canvasRatioTypeArr = {canvasRatioType};
        $VALUES = canvasRatioTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(canvasRatioTypeArr);
    }

    public static CanvasRatioType valueOf(String str) {
        return (CanvasRatioType) Enum.valueOf(CanvasRatioType.class, str);
    }

    public CanvasRatioType(String str, int i, float f, float f2, String str2, String str3, int i2) {
        this.id = str2;
        this.desc = str3;
        this.resId = i2;
        this.ratioFloat = f;
        this.fontSize = f2;
    }
}
