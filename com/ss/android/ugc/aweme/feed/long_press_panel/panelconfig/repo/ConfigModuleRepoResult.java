package com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.repo;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api.LPPModuleStruct;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ConfigModuleRepoResult {
    public static final ConfigModuleRepoResult LIZLLL = new ConfigModuleRepoResult(ResultType.FAILURE, null, DataVersion.V0);
    public final ResultType LIZ;
    public final List<LPPModuleStruct> LIZIZ;
    public final DataVersion LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConfigModuleRepoResult)) {
            return false;
        }
        ConfigModuleRepoResult configModuleRepoResult = (ConfigModuleRepoResult) obj;
        return this.LIZ == configModuleRepoResult.LIZ && Intrinsics.areEqual(this.LIZIZ, configModuleRepoResult.LIZIZ) && this.LIZJ == configModuleRepoResult.LIZJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        List<LPPModuleStruct> list = this.LIZIZ;
        return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConfigModuleRepoResult(resultType=");
        sb.append(this.LIZ);
        sb.append(", modules=");
        sb.append(this.LIZIZ);
        sb.append(", dataVersion=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DataVersion {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DataVersion[] $VALUES;
        public static final DataVersion V0;
        public static final DataVersion V1;
        public static final DataVersion V2;

        public static EnumEntries<DataVersion> getEntries() {
            return $ENTRIES;
        }

        public static DataVersion[] values() {
            return (DataVersion[]) $VALUES.clone();
        }

        static {
            DataVersion dataVersion = new DataVersion("V0", 0);
            V0 = dataVersion;
            DataVersion dataVersion2 = new DataVersion("V1", 1);
            V1 = dataVersion2;
            DataVersion dataVersion3 = new DataVersion("V2", 2);
            V2 = dataVersion3;
            DataVersion[] dataVersionArr = {dataVersion, dataVersion2, dataVersion3};
            $VALUES = dataVersionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dataVersionArr);
        }

        public static DataVersion valueOf(String str) {
            return (DataVersion) Enum.valueOf(DataVersion.class, str);
        }

        public DataVersion(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ResultType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ResultType[] $VALUES;
        public static final ResultType CACHE_LOCAL;
        public static final ResultType CACHE_PRELOAD;
        public static final ResultType DEFAULT_LOCAL;
        public static final ResultType FAILURE;
        public static final ResultType LATEST;

        public static EnumEntries<ResultType> getEntries() {
            return $ENTRIES;
        }

        public static ResultType[] values() {
            return (ResultType[]) $VALUES.clone();
        }

        static {
            ResultType resultType = new ResultType("LATEST", 0);
            LATEST = resultType;
            ResultType resultType2 = new ResultType("CACHE_PRELOAD", 1);
            CACHE_PRELOAD = resultType2;
            ResultType resultType3 = new ResultType("CACHE_LOCAL", 2);
            CACHE_LOCAL = resultType3;
            ResultType resultType4 = new ResultType("FAILURE", 3);
            FAILURE = resultType4;
            ResultType resultType5 = new ResultType("DEFAULT_LOCAL", 4);
            DEFAULT_LOCAL = resultType5;
            ResultType[] resultTypeArr = {resultType, resultType2, resultType3, resultType4, resultType5};
            $VALUES = resultTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(resultTypeArr);
        }

        public static ResultType valueOf(String str) {
            return (ResultType) Enum.valueOf(ResultType.class, str);
        }

        public ResultType(String str, int i) {
        }
    }

    public /* synthetic */ ConfigModuleRepoResult(ResultType resultType, List list) {
        this(resultType, list, DataVersion.V1);
    }

    public ConfigModuleRepoResult(ResultType resultType, List<LPPModuleStruct> list, DataVersion dataVersion) {
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        Intrinsics.checkNotNullParameter(dataVersion, "dataVersion");
        this.LIZ = resultType;
        this.LIZIZ = list;
        this.LIZJ = dataVersion;
    }
}
