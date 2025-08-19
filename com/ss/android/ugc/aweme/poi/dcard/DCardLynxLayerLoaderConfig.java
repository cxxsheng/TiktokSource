package com.ss.android.ugc.aweme.poi.dcard;

import X.C1011450cJo;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes17.dex */
public final class DCardLynxLayerLoaderConfig {
    public String LIZ;
    public Map<String, Object> LIZLLL;
    public C1011450cJo LIZIZ = new C1011450cJo();
    public final LoadMode LIZJ = LoadMode.IMMEDIATE;
    public final boolean LJ = true;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class LoadMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LoadMode[] $VALUES;
        public static final LoadMode IMMEDIATE;

        public static EnumEntries<LoadMode> getEntries() {
            return $ENTRIES;
        }

        public static LoadMode[] values() {
            return (LoadMode[]) $VALUES.clone();
        }

        static {
            LoadMode loadMode = new LoadMode();
            IMMEDIATE = loadMode;
            LoadMode[] loadModeArr = {loadMode};
            $VALUES = loadModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(loadModeArr);
        }

        public static LoadMode valueOf(String str) {
            return (LoadMode) Enum.valueOf(LoadMode.class, str);
        }
    }
}
