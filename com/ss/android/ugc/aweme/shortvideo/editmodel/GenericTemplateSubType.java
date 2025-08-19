package com.ss.android.ugc.aweme.shortvideo.editmodel;

import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class GenericTemplateSubType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GenericTemplateSubType[] $VALUES;
    public static final GenericTemplateSubType AiMatting;
    public static final GenericTemplateSubType Multi;
    public static final GenericTemplateSubType MusicBeat;
    public static final GenericTemplateSubType Normal;

    @SerializedName("sub_type")
    public final int type;

    public static EnumEntries<GenericTemplateSubType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static GenericTemplateSubType[] values() {
        return (GenericTemplateSubType[]) $VALUES.clone();
    }

    static {
        GenericTemplateSubType genericTemplateSubType = new GenericTemplateSubType("Normal", 0, 0);
        Normal = genericTemplateSubType;
        GenericTemplateSubType genericTemplateSubType2 = new GenericTemplateSubType("MusicBeat", 1, 1);
        MusicBeat = genericTemplateSubType2;
        GenericTemplateSubType genericTemplateSubType3 = new GenericTemplateSubType("AiMatting", 2, 2);
        AiMatting = genericTemplateSubType3;
        GenericTemplateSubType genericTemplateSubType4 = new GenericTemplateSubType("Multi", 3, 3);
        Multi = genericTemplateSubType4;
        GenericTemplateSubType[] genericTemplateSubTypeArr = {genericTemplateSubType, genericTemplateSubType2, genericTemplateSubType3, genericTemplateSubType4};
        $VALUES = genericTemplateSubTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(genericTemplateSubTypeArr);
    }

    public static GenericTemplateSubType valueOf(String str) {
        return (GenericTemplateSubType) Enum.valueOf(GenericTemplateSubType.class, str);
    }

    public GenericTemplateSubType(String str, int i, int i2) {
        this.type = i2;
    }
}
