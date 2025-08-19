package com.bytedance.android.livesdkapi.imagerecognition;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class ImageRecognitionEntry {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ImageRecognitionEntry[] $VALUES;
    public static final ImageRecognitionEntry ClearScreen;
    public static final Companion Companion;
    public static final ImageRecognitionEntry LongPressPanel;
    public final String desc;

    public static EnumEntries<ImageRecognitionEntry> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public static ImageRecognitionEntry[] values() {
        return (ImageRecognitionEntry[]) $VALUES.clone();
    }

    static {
        ImageRecognitionEntry imageRecognitionEntry = new ImageRecognitionEntry("LongPressPanel", 0, "long_press");
        LongPressPanel = imageRecognitionEntry;
        ImageRecognitionEntry imageRecognitionEntry2 = new ImageRecognitionEntry("ClearScreen", 1, "screen_clear");
        ClearScreen = imageRecognitionEntry2;
        ImageRecognitionEntry[] imageRecognitionEntryArr = {imageRecognitionEntry, imageRecognitionEntry2};
        $VALUES = imageRecognitionEntryArr;
        $ENTRIES = EnumEntriesKt.enumEntries(imageRecognitionEntryArr);
        Companion = new Companion();
    }

    public static ImageRecognitionEntry valueOf(String str) {
        return (ImageRecognitionEntry) Enum.valueOf(ImageRecognitionEntry.class, str);
    }

    public static final class Companion {
        public final ImageRecognitionEntry from(String desc) {
            Intrinsics.checkNotNullParameter(desc, "desc");
            for (ImageRecognitionEntry imageRecognitionEntry : ImageRecognitionEntry.values()) {
                if (Intrinsics.areEqual(imageRecognitionEntry.getDesc(), desc)) {
                    return imageRecognitionEntry;
                }
            }
            return null;
        }
    }

    public ImageRecognitionEntry(String str, int i, String str2) {
        this.desc = str2;
    }
}
