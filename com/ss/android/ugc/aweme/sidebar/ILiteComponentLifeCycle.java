package com.ss.android.ugc.aweme.sidebar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes14.dex */
public interface ILiteComponentLifeCycle {
    void LJII();

    void LJIIIZ();

    void LJIIJJI();

    void LJIILIIL();

    void LJIJ();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ModuleVisibleChangeType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ModuleVisibleChangeType[] $VALUES;
        public static final ModuleVisibleChangeType Hide;
        public static final ModuleVisibleChangeType REFRESH;
        public static final ModuleVisibleChangeType Show;

        public static EnumEntries<ModuleVisibleChangeType> getEntries() {
            return $ENTRIES;
        }

        public static ModuleVisibleChangeType[] values() {
            return (ModuleVisibleChangeType[]) $VALUES.clone();
        }

        static {
            ModuleVisibleChangeType moduleVisibleChangeType = new ModuleVisibleChangeType("Show", 0);
            Show = moduleVisibleChangeType;
            ModuleVisibleChangeType moduleVisibleChangeType2 = new ModuleVisibleChangeType("Hide", 1);
            Hide = moduleVisibleChangeType2;
            ModuleVisibleChangeType moduleVisibleChangeType3 = new ModuleVisibleChangeType("REFRESH", 2);
            REFRESH = moduleVisibleChangeType3;
            ModuleVisibleChangeType[] moduleVisibleChangeTypeArr = {moduleVisibleChangeType, moduleVisibleChangeType2, moduleVisibleChangeType3};
            $VALUES = moduleVisibleChangeTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(moduleVisibleChangeTypeArr);
        }

        public static ModuleVisibleChangeType valueOf(String str) {
            return (ModuleVisibleChangeType) Enum.valueOf(ModuleVisibleChangeType.class, str);
        }

        public ModuleVisibleChangeType(String str, int i) {
        }
    }
}
