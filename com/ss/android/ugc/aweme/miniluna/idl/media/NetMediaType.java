package com.ss.android.ugc.aweme.miniluna.idl.media;

import X.C2188471AeA;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class NetMediaType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NetMediaType[] $VALUES;
    public static final C2188471AeA Companion;

    @SerializedName("server_value")
    public final String serverValue;
    public static final NetMediaType TRACK = new NetMediaType("TRACK", 0, "track");
    public static final NetMediaType UGC_CLIP = new NetMediaType("UGC_CLIP", 1, "ugc_clip");
    public static final NetMediaType MV = new NetMediaType("MV", 2, "mv");
    public static final NetMediaType UGC_VIDEO = new NetMediaType("UGC_VIDEO", 3, "ugc_video");

    public static final /* synthetic */ NetMediaType[] $values() {
        return new NetMediaType[]{TRACK, UGC_CLIP, MV, UGC_VIDEO};
    }

    public static EnumEntries<NetMediaType> getEntries() {
        return $ENTRIES;
    }

    public final String getServerValue() {
        return this.serverValue;
    }

    public static NetMediaType[] values() {
        return (NetMediaType[]) $VALUES.clone();
    }

    static {
        NetMediaType[] netMediaTypeArr$values = $values();
        $VALUES = netMediaTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(netMediaTypeArr$values);
        Companion = new C2188471AeA();
    }

    public static NetMediaType valueOf(String str) {
        return (NetMediaType) Enum.valueOf(NetMediaType.class, str);
    }

    public NetMediaType(String str, int i, String str2) {
        this.serverValue = str2;
    }
}
