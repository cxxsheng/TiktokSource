package com.oplus.pantanal.seedling.bean;

import kotlin.jvm.JvmStatic;

/* loaded from: classes43.dex */
public enum SeedlingCardSizeEnum {
    Unknown(-1, "未知的，无效的卡片尺寸"),
    TwoXTwo(1, "2x2"),
    TwoXFour(2, "2x4"),
    FourXFour(3, "4x4"),
    OneXTwo(5, "1x2"),
    WidgetOneXOne(6, "widget_1x1"),
    NXN(1000, "自适应尺寸");

    public static final Companion Companion = new Companion();
    public final String desc;
    public final int sizeCode;

    public static final class Companion {
        @JvmStatic
        public final SeedlingCardSizeEnum create(int i) {
            SeedlingCardSizeEnum seedlingCardSizeEnum = SeedlingCardSizeEnum.TwoXTwo;
            if (i == seedlingCardSizeEnum.getSizeCode()) {
                return seedlingCardSizeEnum;
            }
            SeedlingCardSizeEnum seedlingCardSizeEnum2 = SeedlingCardSizeEnum.TwoXFour;
            if (i == seedlingCardSizeEnum2.getSizeCode()) {
                return seedlingCardSizeEnum2;
            }
            SeedlingCardSizeEnum seedlingCardSizeEnum3 = SeedlingCardSizeEnum.FourXFour;
            if (i == seedlingCardSizeEnum3.getSizeCode()) {
                return seedlingCardSizeEnum3;
            }
            SeedlingCardSizeEnum seedlingCardSizeEnum4 = SeedlingCardSizeEnum.OneXTwo;
            if (i == seedlingCardSizeEnum4.getSizeCode()) {
                return seedlingCardSizeEnum4;
            }
            SeedlingCardSizeEnum seedlingCardSizeEnum5 = SeedlingCardSizeEnum.WidgetOneXOne;
            if (i == seedlingCardSizeEnum5.getSizeCode()) {
                return seedlingCardSizeEnum5;
            }
            SeedlingCardSizeEnum seedlingCardSizeEnum6 = SeedlingCardSizeEnum.NXN;
            return i != seedlingCardSizeEnum6.getSizeCode() ? SeedlingCardSizeEnum.Unknown : seedlingCardSizeEnum6;
        }
    }

    SeedlingCardSizeEnum(int i, String str) {
        this.sizeCode = i;
        this.desc = str;
    }

    @JvmStatic
    public static final SeedlingCardSizeEnum create(int i) {
        return Companion.create(i);
    }

    public final String getDesc() {
        return this.desc;
    }

    public final int getSizeCode() {
        return this.sizeCode;
    }

    public final boolean isSupportSize() {
        return Unknown != this;
    }
}
