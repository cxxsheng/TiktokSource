package com.ss.android.ugc.aweme.ai.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class LayerId {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LayerId[] $VALUES;
    public static final LayerId FeedLayer;
    public static final LayerId SuspensionLayer;
    public final String value;

    public static EnumEntries<LayerId> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static LayerId[] values() {
        return (LayerId[]) $VALUES.clone();
    }

    static {
        LayerId layerId = new LayerId("FeedLayer", 0, "feed_layer");
        FeedLayer = layerId;
        LayerId layerId2 = new LayerId("SuspensionLayer", 1, "suspension_layer");
        SuspensionLayer = layerId2;
        LayerId[] layerIdArr = {layerId, layerId2};
        $VALUES = layerIdArr;
        $ENTRIES = EnumEntriesKt.enumEntries(layerIdArr);
    }

    public static LayerId valueOf(String str) {
        return (LayerId) Enum.valueOf(LayerId.class, str);
    }

    public LayerId(String str, int i, String str2) {
        this.value = str2;
    }
}
