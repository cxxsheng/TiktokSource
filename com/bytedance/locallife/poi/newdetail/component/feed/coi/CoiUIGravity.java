package com.bytedance.locallife.poi.newdetail.component.feed.coi;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class CoiUIGravity {
    public static final /* synthetic */ CoiUIGravity[] $VALUES;
    public static final CoiUIGravity GRAVITY_BOTTOM;
    public final String gravity = "bottom";

    public static CoiUIGravity valueOf(String str) {
        return (CoiUIGravity) Enum.valueOf(CoiUIGravity.class, str);
    }

    public static CoiUIGravity[] values() {
        return (CoiUIGravity[]) $VALUES.clone();
    }

    public final String getGravity() {
        return this.gravity;
    }

    static {
        CoiUIGravity coiUIGravity = new CoiUIGravity();
        GRAVITY_BOTTOM = coiUIGravity;
        $VALUES = new CoiUIGravity[]{coiUIGravity};
    }
}
