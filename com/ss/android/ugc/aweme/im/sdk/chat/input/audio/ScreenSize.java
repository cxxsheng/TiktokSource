package com.ss.android.ugc.aweme.im.sdk.chat.input.audio;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes49.dex */
public abstract class ScreenSize {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ScreenSize[] $VALUES;
    public static final ScreenSize DEFAULT;
    public static final ScreenSize LARGE;
    public static final ScreenSize MEDIA;
    public static final ScreenSize SMALL;

    public ScreenSize() {
        throw null;
    }

    public static EnumEntries<ScreenSize> getEntries() {
        return $ENTRIES;
    }

    public abstract int getWaveSize(int i);

    public static ScreenSize[] values() {
        return (ScreenSize[]) $VALUES.clone();
    }

    static {
        ScreenSize screenSize = new ScreenSize("DEFAULT", 0) { // from class: com.ss.android.ugc.aweme.im.sdk.chat.input.audio.ScreenSize.DEFAULT
            @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.audio.ScreenSize
            public int getWaveSize(int i) {
                if (i <= 10) {
                    return i + 4;
                }
                if (i <= 20) {
                    return ((i - 10) / 2) + 14;
                }
                if (i <= 60) {
                    return ((i - 20) / 8) + 19;
                }
                return 22;
            }
        };
        DEFAULT = screenSize;
        ScreenSize screenSize2 = new ScreenSize("SMALL", 1) { // from class: com.ss.android.ugc.aweme.im.sdk.chat.input.audio.ScreenSize.SMALL
            @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.audio.ScreenSize
            public int getWaveSize(int i) {
                if (i <= 5) {
                    return i + 3;
                }
                if (i <= 10) {
                    return ((i - 5) / 2) + 8;
                }
                if (i <= 20) {
                    return ((i - 10) / 10) + 10;
                }
                if (i <= 40) {
                    return ((i - 20) / 20) + 11;
                }
                return 12;
            }
        };
        SMALL = screenSize2;
        ScreenSize screenSize3 = new ScreenSize("MEDIA", 2) { // from class: com.ss.android.ugc.aweme.im.sdk.chat.input.audio.ScreenSize.MEDIA
            @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.audio.ScreenSize
            public int getWaveSize(int i) {
                if (i <= 5) {
                    return i + 3;
                }
                if (i <= 10) {
                    return ((i - 5) / 2) + 8;
                }
                if (i <= 20) {
                    return ((i - 10) / 5) + 10;
                }
                if (i <= 40) {
                    return ((i - 20) / 10) + 12;
                }
                return 14;
            }
        };
        MEDIA = screenSize3;
        ScreenSize screenSize4 = new ScreenSize("LARGE", 3) { // from class: com.ss.android.ugc.aweme.im.sdk.chat.input.audio.ScreenSize.LARGE
            @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.audio.ScreenSize
            public int getWaveSize(int i) {
                if (i <= 5) {
                    return i + 4;
                }
                if (i <= 10) {
                    return ((i - 5) / 2) + 9;
                }
                if (i <= 20) {
                    return ((i - 10) / 5) + 11;
                }
                if (i <= 40) {
                    return ((i - 20) / 10) + 13;
                }
                return 15;
            }
        };
        LARGE = screenSize4;
        ScreenSize[] screenSizeArr = {screenSize, screenSize2, screenSize3, screenSize4};
        $VALUES = screenSizeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(screenSizeArr);
    }

    public static ScreenSize valueOf(String str) {
        return (ScreenSize) Enum.valueOf(ScreenSize.class, str);
    }

    public ScreenSize(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
    }
}
