package com.ss.android.ugc.aweme.plugin.v2.service;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes.dex */
public final class PluginSoLoadConfig {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ExperimentValue {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ExperimentValue[] $VALUES;
        public static final ExperimentValue COMPARE_GROUP;
        public static final ExperimentValue EXPERIMENT_GROUP;
        public final boolean isEnableSoLoadOpt;

        public static EnumEntries<ExperimentValue> getEntries() {
            return $ENTRIES;
        }

        public final boolean isEnableSoLoadOpt() {
            return this.isEnableSoLoadOpt;
        }

        public static ExperimentValue[] values() {
            return (ExperimentValue[]) $VALUES.clone();
        }

        static {
            ExperimentValue experimentValue = new ExperimentValue("COMPARE_GROUP", 0, false);
            COMPARE_GROUP = experimentValue;
            ExperimentValue experimentValue2 = new ExperimentValue("EXPERIMENT_GROUP", 1, true);
            EXPERIMENT_GROUP = experimentValue2;
            ExperimentValue[] experimentValueArr = {experimentValue, experimentValue2};
            $VALUES = experimentValueArr;
            $ENTRIES = EnumEntriesKt.enumEntries(experimentValueArr);
        }

        public static ExperimentValue valueOf(String str) {
            return (ExperimentValue) Enum.valueOf(ExperimentValue.class, str);
        }

        public ExperimentValue(String str, int i, boolean z) {
            this.isEnableSoLoadOpt = z;
        }
    }
}
