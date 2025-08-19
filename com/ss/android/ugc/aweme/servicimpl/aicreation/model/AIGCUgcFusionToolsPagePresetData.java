package com.ss.android.ugc.aweme.servicimpl.aicreation.model;

import X.InterfaceC419650GQu;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationRetryContext;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIGCUgcFusionToolsPagePresetData {
    public static final /* synthetic */ int LJIIIZ = 0;
    public final DataType LIZ;
    public final AiPortraitModelListResponse LIZIZ;
    public final AICreationRetryContext LIZJ;
    public final Effect LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final InterfaceC419650GQu LJI;
    public final AigcMediaEnum LJII;
    public final AIGCUgcFusionToolsData LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AIGCUgcFusionToolsPagePresetData)) {
            return false;
        }
        AIGCUgcFusionToolsPagePresetData aIGCUgcFusionToolsPagePresetData = (AIGCUgcFusionToolsPagePresetData) obj;
        return this.LIZ == aIGCUgcFusionToolsPagePresetData.LIZ && Intrinsics.areEqual(this.LIZIZ, aIGCUgcFusionToolsPagePresetData.LIZIZ) && Intrinsics.areEqual(this.LIZJ, aIGCUgcFusionToolsPagePresetData.LIZJ) && Intrinsics.areEqual(this.LIZLLL, aIGCUgcFusionToolsPagePresetData.LIZLLL) && Intrinsics.areEqual(this.LJ, aIGCUgcFusionToolsPagePresetData.LJ) && Intrinsics.areEqual(this.LJFF, aIGCUgcFusionToolsPagePresetData.LJFF) && Intrinsics.areEqual(this.LJI, aIGCUgcFusionToolsPagePresetData.LJI) && this.LJII == aIGCUgcFusionToolsPagePresetData.LJII && Intrinsics.areEqual(this.LJIIIIZZ, aIGCUgcFusionToolsPagePresetData.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        AiPortraitModelListResponse aiPortraitModelListResponse = this.LIZIZ;
        int iHashCode2 = (iHashCode + (aiPortraitModelListResponse == null ? 0 : aiPortraitModelListResponse.hashCode())) * 31;
        AICreationRetryContext aICreationRetryContext = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (aICreationRetryContext == null ? 0 : aICreationRetryContext.hashCode())) * 31;
        Effect effect = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (effect == null ? 0 : effect.hashCode())) * 31;
        String str = this.LJ;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        InterfaceC419650GQu interfaceC419650GQu = this.LJI;
        int iHashCode7 = (iHashCode6 + (interfaceC419650GQu == null ? 0 : interfaceC419650GQu.hashCode())) * 31;
        AigcMediaEnum aigcMediaEnum = this.LJII;
        int iHashCode8 = (iHashCode7 + (aigcMediaEnum == null ? 0 : aigcMediaEnum.hashCode())) * 31;
        AIGCUgcFusionToolsData aIGCUgcFusionToolsData = this.LJIIIIZZ;
        return iHashCode8 + (aIGCUgcFusionToolsData != null ? aIGCUgcFusionToolsData.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCUgcFusionToolsPagePresetData(dataType=");
        sb.append(this.LIZ);
        sb.append(", multiModelResp=");
        sb.append(this.LIZIZ);
        sb.append(", loraRetryContext=");
        sb.append(this.LIZJ);
        sb.append(", presetEffect=");
        sb.append(this.LIZLLL);
        sb.append(", presetEffectId=");
        sb.append(this.LJ);
        sb.append(", presetModelId=");
        sb.append(this.LJFF);
        sb.append(", presetCreateObject=");
        sb.append(this.LJI);
        sb.append(", presetResourceType=");
        sb.append(this.LJII);
        sb.append(", presetFusionToolsData=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DataType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DataType[] $VALUES;
        public static final DataType EMPTY;
        public static final DataType OTHER;
        public static final DataType SHOOT_SAME;

        public static EnumEntries<DataType> getEntries() {
            return $ENTRIES;
        }

        public static DataType[] values() {
            return (DataType[]) $VALUES.clone();
        }

        static {
            DataType dataType = new DataType("SHOOT_SAME", 0);
            SHOOT_SAME = dataType;
            DataType dataType2 = new DataType("EMPTY", 1);
            EMPTY = dataType2;
            DataType dataType3 = new DataType("OTHER", 2);
            OTHER = dataType3;
            DataType[] dataTypeArr = {dataType, dataType2, dataType3};
            $VALUES = dataTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dataTypeArr);
        }

        public static DataType valueOf(String str) {
            return (DataType) Enum.valueOf(DataType.class, str);
        }

        public DataType(String str, int i) {
        }
    }

    public static AIGCUgcFusionToolsPagePresetData LIZ(AIGCUgcFusionToolsPagePresetData aIGCUgcFusionToolsPagePresetData, InterfaceC419650GQu interfaceC419650GQu, AIGCUgcFusionToolsData aIGCUgcFusionToolsData, int i) {
        DataType dataType;
        AiPortraitModelListResponse aiPortraitModelListResponse;
        AICreationRetryContext aICreationRetryContext;
        Effect effect;
        String str;
        String str2;
        AIGCUgcFusionToolsData aIGCUgcFusionToolsData2 = aIGCUgcFusionToolsData;
        InterfaceC419650GQu interfaceC419650GQu2 = interfaceC419650GQu;
        AigcMediaEnum aigcMediaEnum = null;
        if ((i & 1) != 0) {
            dataType = aIGCUgcFusionToolsPagePresetData.LIZ;
        } else {
            dataType = null;
        }
        if ((i & 2) != 0) {
            aiPortraitModelListResponse = aIGCUgcFusionToolsPagePresetData.LIZIZ;
        } else {
            aiPortraitModelListResponse = null;
        }
        if ((i & 4) != 0) {
            aICreationRetryContext = aIGCUgcFusionToolsPagePresetData.LIZJ;
        } else {
            aICreationRetryContext = null;
        }
        if ((i & 8) != 0) {
            effect = aIGCUgcFusionToolsPagePresetData.LIZLLL;
        } else {
            effect = null;
        }
        if ((i & 16) != 0) {
            str = aIGCUgcFusionToolsPagePresetData.LJ;
        } else {
            str = null;
        }
        if ((i & 32) != 0) {
            str2 = aIGCUgcFusionToolsPagePresetData.LJFF;
        } else {
            str2 = null;
        }
        if ((i & 64) != 0) {
            interfaceC419650GQu2 = aIGCUgcFusionToolsPagePresetData.LJI;
        }
        if ((i & 128) != 0) {
            aigcMediaEnum = aIGCUgcFusionToolsPagePresetData.LJII;
        }
        if ((i & 256) != 0) {
            aIGCUgcFusionToolsData2 = aIGCUgcFusionToolsPagePresetData.LJIIIIZZ;
        }
        aIGCUgcFusionToolsPagePresetData.getClass();
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        return new AIGCUgcFusionToolsPagePresetData(dataType, aiPortraitModelListResponse, aICreationRetryContext, effect, str, str2, interfaceC419650GQu2, aigcMediaEnum, aIGCUgcFusionToolsData2);
    }

    public AIGCUgcFusionToolsPagePresetData(DataType dataType, AiPortraitModelListResponse aiPortraitModelListResponse, AICreationRetryContext aICreationRetryContext, Effect effect, String str, String str2, InterfaceC419650GQu interfaceC419650GQu, AigcMediaEnum aigcMediaEnum, AIGCUgcFusionToolsData aIGCUgcFusionToolsData) {
        this.LIZ = dataType;
        this.LIZIZ = aiPortraitModelListResponse;
        this.LIZJ = aICreationRetryContext;
        this.LIZLLL = effect;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = interfaceC419650GQu;
        this.LJII = aigcMediaEnum;
        this.LJIIIIZZ = aIGCUgcFusionToolsData;
    }

    public /* synthetic */ AIGCUgcFusionToolsPagePresetData(DataType dataType, AiPortraitModelListResponse aiPortraitModelListResponse, AICreationRetryContext aICreationRetryContext, Effect effect, String str, String str2, InterfaceC419650GQu interfaceC419650GQu, AigcMediaEnum aigcMediaEnum, AIGCUgcFusionToolsData aIGCUgcFusionToolsData, int i) {
        this(dataType, (i & 2) != 0 ? null : aiPortraitModelListResponse, (i & 4) != 0 ? null : aICreationRetryContext, (i & 8) != 0 ? null : effect, (i & 16) != 0 ? null : str, (i & 32) != 0 ? null : str2, (i & 64) != 0 ? null : interfaceC419650GQu, (i & 128) != 0 ? null : aigcMediaEnum, (i & 256) == 0 ? aIGCUgcFusionToolsData : null);
    }
}
