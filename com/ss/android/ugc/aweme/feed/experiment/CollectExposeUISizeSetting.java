package com.ss.android.ugc.aweme.feed.experiment;

import X.C471170ISy;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@SettingsKey("collect_expose_screen_size_settings")
/* loaded from: classes4.dex */
public final class CollectExposeUISizeSetting {

    @Group
    public static final C471170ISy LIZ = new C471170ISy(640, 880);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class ScreenSize {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ScreenSize[] $VALUES;
        public static final ScreenSize LARGE;
        public static final ScreenSize MID;
        public static final ScreenSize SMALL;

        public static EnumEntries<ScreenSize> getEntries() {
            return $ENTRIES;
        }

        public static ScreenSize[] values() {
            return (ScreenSize[]) $VALUES.clone();
        }

        static {
            ScreenSize screenSize = new ScreenSize("SMALL", 0);
            SMALL = screenSize;
            ScreenSize screenSize2 = new ScreenSize("MID", 1);
            MID = screenSize2;
            ScreenSize screenSize3 = new ScreenSize("LARGE", 2);
            LARGE = screenSize3;
            ScreenSize[] screenSizeArr = {screenSize, screenSize2, screenSize3};
            $VALUES = screenSizeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(screenSizeArr);
        }

        public static ScreenSize valueOf(String str) {
            return (ScreenSize) Enum.valueOf(ScreenSize.class, str);
        }

        public ScreenSize(String str, int i) {
        }
    }
}
