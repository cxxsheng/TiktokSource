package com.ss.android.ugc.aweme.plugin.v2.service;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes.dex */
public final class PluginDownloadConfig {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ExperimentValue {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ExperimentValue[] $VALUES;
        public static final ExperimentValue COMPARE_GROUP;
        public static final ExperimentValue EXPERIMENT_GROUP_1;
        public static final ExperimentValue EXPERIMENT_GROUP_2;
        public final int downloadTimeoutForDegrade;
        public final boolean isEnableDownloaderOpt;
        public final boolean isEnableMiraOpt;
        public final boolean isEnableBusinessOpt = false;
        public final int threadCount = 2;
        public final boolean openFetchConfigOpt = false;
        public final boolean openLiveUserGroup1Opt = false;
        public final boolean openLiveUserGroup2Opt = false;
        public final boolean openDiskCacheOpt = false;

        public static EnumEntries<ExperimentValue> getEntries() {
            return $ENTRIES;
        }

        public final int getDownloadTimeoutForDegrade() {
            return this.downloadTimeoutForDegrade;
        }

        public final boolean getOpenDiskCacheOpt() {
            return this.openDiskCacheOpt;
        }

        public final boolean getOpenFetchConfigOpt() {
            return this.openFetchConfigOpt;
        }

        public final boolean getOpenLiveUserGroup1Opt() {
            return this.openLiveUserGroup1Opt;
        }

        public final boolean getOpenLiveUserGroup2Opt() {
            return this.openLiveUserGroup2Opt;
        }

        public final int getThreadCount() {
            return this.threadCount;
        }

        public final boolean isEnableBusinessOpt() {
            return this.isEnableBusinessOpt;
        }

        public final boolean isEnableDownloaderOpt() {
            return this.isEnableDownloaderOpt;
        }

        public final boolean isEnableMiraOpt() {
            return this.isEnableMiraOpt;
        }

        public static ExperimentValue[] values() {
            return (ExperimentValue[]) $VALUES.clone();
        }

        static {
            ExperimentValue experimentValue = new ExperimentValue("COMPARE_GROUP", 0, false, false, 0);
            COMPARE_GROUP = experimentValue;
            ExperimentValue experimentValue2 = new ExperimentValue("EXPERIMENT_GROUP_1", 1, true, true, 30);
            EXPERIMENT_GROUP_1 = experimentValue2;
            ExperimentValue experimentValue3 = new ExperimentValue("EXPERIMENT_GROUP_2", 2, true, true, 60);
            EXPERIMENT_GROUP_2 = experimentValue3;
            ExperimentValue[] experimentValueArr = {experimentValue, experimentValue2, experimentValue3};
            $VALUES = experimentValueArr;
            $ENTRIES = EnumEntriesKt.enumEntries(experimentValueArr);
        }

        public static ExperimentValue valueOf(String str) {
            return (ExperimentValue) Enum.valueOf(ExperimentValue.class, str);
        }

        public ExperimentValue(String str, int i, boolean z, boolean z2, int i2) {
            this.isEnableMiraOpt = z;
            this.isEnableDownloaderOpt = z2;
            this.downloadTimeoutForDegrade = i2;
        }
    }
}
