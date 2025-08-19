package com.bytedance.codecx.video;

/* loaded from: classes48.dex */
public enum FilterType {
    Origin(9),
    Bilinear(10),
    Bicubic(11),
    BOX(12);

    public final int value;

    public int toInt() {
        return this.value;
    }

    public static FilterType fromValue(int i) {
        switch (i) {
            case 10:
                return Bilinear;
            case 11:
                return Bicubic;
            case 12:
                return BOX;
            default:
                return Origin;
        }
    }

    FilterType(int i) {
        this.value = i;
    }
}
