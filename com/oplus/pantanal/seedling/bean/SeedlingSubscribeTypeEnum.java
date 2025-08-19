package com.oplus.pantanal.seedling.bean;

import kotlin.jvm.JvmStatic;

/* loaded from: classes43.dex */
public enum SeedlingSubscribeTypeEnum {
    Unknown(-1, "未知订阅"),
    User(1, "用户订阅"),
    Recommend(2, "智慧大脑推荐");

    public static final Companion Companion = new Companion();
    public final String desc;
    public final int typeCode;

    public static final class Companion {
        @JvmStatic
        public final SeedlingSubscribeTypeEnum create(int i) {
            SeedlingSubscribeTypeEnum seedlingSubscribeTypeEnum = SeedlingSubscribeTypeEnum.User;
            if (i == seedlingSubscribeTypeEnum.getTypeCode()) {
                return seedlingSubscribeTypeEnum;
            }
            SeedlingSubscribeTypeEnum seedlingSubscribeTypeEnum2 = SeedlingSubscribeTypeEnum.Recommend;
            return i != seedlingSubscribeTypeEnum2.getTypeCode() ? SeedlingSubscribeTypeEnum.Unknown : seedlingSubscribeTypeEnum2;
        }
    }

    SeedlingSubscribeTypeEnum(int i, String str) {
        this.typeCode = i;
        this.desc = str;
    }

    @JvmStatic
    public static final SeedlingSubscribeTypeEnum create(int i) {
        return Companion.create(i);
    }

    public final String getDesc() {
        return this.desc;
    }

    public final int getTypeCode() {
        return this.typeCode;
    }

    public final boolean isSupportSubscribeType() {
        return Unknown != this;
    }
}
