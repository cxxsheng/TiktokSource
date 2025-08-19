package com.ss.android.ugc.aweme.goldbooster_api;

import X.C1138310fcQ;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes19.dex */
public interface ICoinAwardExitService {
    void LIZ();

    boolean LIZIZ();

    boolean LIZJ();

    void LIZLLL(C1138310fcQ c1138310fcQ, UpdateStrategy updateStrategy);

    String LJ();

    boolean LJFF();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class UpdateStrategy {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ UpdateStrategy[] $VALUES;
        public static final UpdateStrategy ALL;
        public static final UpdateStrategy DISK;
        public static final UpdateStrategy MEMORY;

        public static EnumEntries<UpdateStrategy> getEntries() {
            return $ENTRIES;
        }

        public static UpdateStrategy[] values() {
            return (UpdateStrategy[]) $VALUES.clone();
        }

        static {
            UpdateStrategy updateStrategy = new UpdateStrategy("MEMORY", 0);
            MEMORY = updateStrategy;
            UpdateStrategy updateStrategy2 = new UpdateStrategy("DISK", 1);
            DISK = updateStrategy2;
            UpdateStrategy updateStrategy3 = new UpdateStrategy("ALL", 2);
            ALL = updateStrategy3;
            UpdateStrategy[] updateStrategyArr = {updateStrategy, updateStrategy2, updateStrategy3};
            $VALUES = updateStrategyArr;
            $ENTRIES = EnumEntriesKt.enumEntries(updateStrategyArr);
        }

        public static UpdateStrategy valueOf(String str) {
            return (UpdateStrategy) Enum.valueOf(UpdateStrategy.class, str);
        }

        public UpdateStrategy(String str, int i) {
        }
    }
}
