package com.ss.android.ugc.aweme.search.component.ui.event;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class Type {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Type[] $VALUES;

    @SerializedName("image")
    public static final Type Image;

    @SerializedName("text")
    public static final Type Text;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public static final Type Video;

    @SerializedName("voice")
    public static final Type Voice;

    public static EnumEntries<Type> getEntries() {
        return $ENTRIES;
    }

    public static Type[] values() {
        return (Type[]) $VALUES.clone();
    }

    static {
        Type type = new Type("Text", 0);
        Text = type;
        Type type2 = new Type("Voice", 1);
        Voice = type2;
        Type type3 = new Type("Image", 2);
        Image = type3;
        Type type4 = new Type("Video", 3);
        Video = type4;
        Type[] typeArr = {type, type2, type3, type4};
        $VALUES = typeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
    }

    public static Type valueOf(String str) {
        return (Type) Enum.valueOf(Type.class, str);
    }

    public Type(String str, int i) {
    }
}
