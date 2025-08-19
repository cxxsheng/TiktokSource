package com.ss.ugc.aweme.effect;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class GenericTemplateType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GenericTemplateType[] $VALUES;

    @SerializedName(ProfileManager.VERSION)
    public static final GenericTemplateType GenericEffect;

    @SerializedName("3")
    public static final GenericTemplateType GenericTemplate;
    public final int value;

    public static EnumEntries<GenericTemplateType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static GenericTemplateType[] values() {
        return (GenericTemplateType[]) $VALUES.clone();
    }

    static {
        GenericTemplateType genericTemplateType = new GenericTemplateType("GenericEffect", 0, 1);
        GenericEffect = genericTemplateType;
        GenericTemplateType genericTemplateType2 = new GenericTemplateType("GenericTemplate", 1, 3);
        GenericTemplate = genericTemplateType2;
        GenericTemplateType[] genericTemplateTypeArr = {genericTemplateType, genericTemplateType2};
        $VALUES = genericTemplateTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(genericTemplateTypeArr);
    }

    public static GenericTemplateType valueOf(String str) {
        return (GenericTemplateType) Enum.valueOf(GenericTemplateType.class, str);
    }

    public GenericTemplateType(String str, int i, int i2) {
        this.value = i2;
    }
}
