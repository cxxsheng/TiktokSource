package com.bytedance.android.shopping.api.video;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class CodecType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CodecType[] $VALUES;
    public static final CodecType CODEC_TYPE_264;
    public static final CodecType CODEC_TYPE_265;
    public static final CodecType CODEC_TYPE_266;
    public static final CodecType CODEC_TYPE_AV1;

    public static EnumEntries<CodecType> getEntries() {
        return $ENTRIES;
    }

    public static CodecType[] values() {
        return (CodecType[]) $VALUES.clone();
    }

    static {
        CodecType codecType = new CodecType("CODEC_TYPE_264", 0);
        CODEC_TYPE_264 = codecType;
        CodecType codecType2 = new CodecType("CODEC_TYPE_265", 1);
        CODEC_TYPE_265 = codecType2;
        CodecType codecType3 = new CodecType("CODEC_TYPE_266", 2);
        CODEC_TYPE_266 = codecType3;
        CodecType codecType4 = new CodecType("CODEC_TYPE_AV1", 3);
        CODEC_TYPE_AV1 = codecType4;
        CodecType[] codecTypeArr = {codecType, codecType2, codecType3, codecType4};
        $VALUES = codecTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(codecTypeArr);
    }

    public static CodecType valueOf(String str) {
        return (CodecType) Enum.valueOf(CodecType.class, str);
    }

    public CodecType(String str, int i) {
    }
}
