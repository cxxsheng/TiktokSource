package com.ss.android.ugc.aweme.minilunaplayer.views.cover;

import X.C2199931Awe;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class NetCardEntityType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NetCardEntityType[] $VALUES;
    public static final NetCardEntityType COMMUNITY;
    public static final NetCardEntityType COVER;
    public static final C2199931Awe Companion;
    public static final NetCardEntityType PLAYLIST;
    public final String value;

    public static EnumEntries<NetCardEntityType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static NetCardEntityType[] values() {
        return (NetCardEntityType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1Awe] */
    static {
        NetCardEntityType netCardEntityType = new NetCardEntityType("COVER", 0, "cover");
        COVER = netCardEntityType;
        NetCardEntityType netCardEntityType2 = new NetCardEntityType("COMMUNITY", 1, "community");
        COMMUNITY = netCardEntityType2;
        NetCardEntityType netCardEntityType3 = new NetCardEntityType("PLAYLIST", 2, "playlist");
        PLAYLIST = netCardEntityType3;
        NetCardEntityType[] netCardEntityTypeArr = {netCardEntityType, netCardEntityType2, netCardEntityType3};
        $VALUES = netCardEntityTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(netCardEntityTypeArr);
        Companion = new Object() { // from class: X.1Awe
        };
    }

    public static NetCardEntityType valueOf(String str) {
        return (NetCardEntityType) Enum.valueOf(NetCardEntityType.class, str);
    }

    public static final class NetCardEntityTypeAdapter extends TypeAdapter<NetCardEntityType> {
        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public final NetCardEntityType com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(JsonReader jsonReader) {
            JsonToken jsonTokenPeek;
            if (jsonReader != null && (jsonTokenPeek = jsonReader.peek()) != null) {
                if (jsonTokenPeek == JsonToken.NULL) {
                    jsonReader.nextNull();
                } else {
                    String strNextString = jsonReader.nextString();
                    NetCardEntityType.Companion.getClass();
                    for (NetCardEntityType netCardEntityType : NetCardEntityType.values()) {
                        if (Intrinsics.areEqual(netCardEntityType.getValue(), strNextString)) {
                            return netCardEntityType;
                        }
                    }
                }
            }
            return null;
        }

        @Override // com.google.gson.TypeAdapter
        public final void write(JsonWriter jsonWriter, NetCardEntityType netCardEntityType) {
            NetCardEntityType netCardEntityType2 = netCardEntityType;
            if (netCardEntityType2 == null) {
                if (jsonWriter != null) {
                    jsonWriter.nullValue();
                }
            } else {
                if (jsonWriter == null) {
                    return;
                }
                jsonWriter.value(netCardEntityType2.getValue());
            }
        }
    }

    public NetCardEntityType(String str, int i, String str2) {
        this.value = str2;
    }
}
