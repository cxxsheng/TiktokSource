package com.bytedance.android.livesdk.livecommerce.network.response;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class ECPublicBottomScreenDataType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ECPublicBottomScreenDataType[] $VALUES;
    public static final ECPublicBottomScreenDataType NONE;
    public static final ECPublicBottomScreenDataType PRODUCT;
    public final int type;

    public static EnumEntries<ECPublicBottomScreenDataType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static ECPublicBottomScreenDataType[] values() {
        return (ECPublicBottomScreenDataType[]) $VALUES.clone();
    }

    static {
        ECPublicBottomScreenDataType eCPublicBottomScreenDataType = new ECPublicBottomScreenDataType("NONE", 0, 0);
        NONE = eCPublicBottomScreenDataType;
        ECPublicBottomScreenDataType eCPublicBottomScreenDataType2 = new ECPublicBottomScreenDataType("PRODUCT", 1, 1);
        PRODUCT = eCPublicBottomScreenDataType2;
        ECPublicBottomScreenDataType[] eCPublicBottomScreenDataTypeArr = {eCPublicBottomScreenDataType, eCPublicBottomScreenDataType2};
        $VALUES = eCPublicBottomScreenDataTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eCPublicBottomScreenDataTypeArr);
    }

    public static ECPublicBottomScreenDataType valueOf(String str) {
        return (ECPublicBottomScreenDataType) Enum.valueOf(ECPublicBottomScreenDataType.class, str);
    }

    public ECPublicBottomScreenDataType(String str, int i, int i2) {
        this.type = i2;
    }
}
