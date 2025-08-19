package com.bytedance.ug.sdk.luckydog.api.ab;

/* loaded from: classes37.dex */
public enum ABSchemeType {
    DOG("dog"),
    OLD_DOG("oldDog"),
    FLOWER("flower");

    public final String mSchemeId;

    public static String getSchemeId(ABSchemeType aBSchemeType) {
        if (aBSchemeType == null) {
            return "";
        }
        return aBSchemeType.mSchemeId;
    }

    public static ABSchemeType getSchemeType(String str) {
        for (ABSchemeType aBSchemeType : values()) {
            if (aBSchemeType.mSchemeId.equals(str)) {
                return aBSchemeType;
            }
        }
        return null;
    }

    ABSchemeType(String str) {
        this.mSchemeId = str;
    }
}
