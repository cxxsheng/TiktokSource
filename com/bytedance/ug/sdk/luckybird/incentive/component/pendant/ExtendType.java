package com.bytedance.ug.sdk.luckybird.incentive.component.pendant;

import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ExtendType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ExtendType[] $VALUES;
    public static final ExtendType BUBBLE;
    public static final ExtendType GUIDE;
    public static final ExtendType NORMAL;
    public static final ExtendType PERMANENT;
    public final String type;

    public static EnumEntries<ExtendType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static ExtendType[] values() {
        return (ExtendType[]) $VALUES.clone();
    }

    static {
        ExtendType extendType = new ExtendType("NORMAL", 0, LiveAudienceAvatarConfig.DEFAULT);
        NORMAL = extendType;
        ExtendType extendType2 = new ExtendType("GUIDE", 1, "guide");
        GUIDE = extendType2;
        ExtendType extendType3 = new ExtendType("BUBBLE", 2, "bubble");
        BUBBLE = extendType3;
        ExtendType extendType4 = new ExtendType("PERMANENT", 3, "permanent");
        PERMANENT = extendType4;
        ExtendType[] extendTypeArr = {extendType, extendType2, extendType3, extendType4};
        $VALUES = extendTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(extendTypeArr);
    }

    public static ExtendType valueOf(String str) {
        return (ExtendType) Enum.valueOf(ExtendType.class, str);
    }

    public ExtendType(String str, int i, String str2) {
        this.type = str2;
    }
}
