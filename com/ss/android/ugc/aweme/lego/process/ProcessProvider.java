package com.ss.android.ugc.aweme.lego.process;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes13.dex */
public interface ProcessProvider {
    int processId();

    ProcessType processType();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ProcessType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ProcessType[] $VALUES;
        public static final ProcessType NORMAL = new ProcessType("NORMAL", 0);
        public static final ProcessType WILD = new ProcessType("WILD", 1);
        public static final ProcessType PRISON = new ProcessType("PRISON", 2);

        public static final /* synthetic */ ProcessType[] $values() {
            return new ProcessType[]{NORMAL, WILD, PRISON};
        }

        public static EnumEntries<ProcessType> getEntries() {
            return $ENTRIES;
        }

        public static ProcessType[] values() {
            return (ProcessType[]) $VALUES.clone();
        }

        static {
            ProcessType[] processTypeArr$values = $values();
            $VALUES = processTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(processTypeArr$values);
        }

        public static ProcessType valueOf(String str) {
            return (ProcessType) Enum.valueOf(ProcessType.class, str);
        }

        public ProcessType(String str, int i) {
        }
    }
}
