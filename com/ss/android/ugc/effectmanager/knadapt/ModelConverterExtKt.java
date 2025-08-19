package com.ss.android.ugc.effectmanager.knadapt;

import com.ss.android.ugc.effectmanager.DownloadableModelConfig;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.model.algorithm.FetchModelType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ModelConverterExtKt {

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[FetchModelType.values().length];
            iArr[FetchModelType.ORIGIN.ordinal()] = 1;
            iArr[FetchModelType.ZIP.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[com.ss.android.ugc.effectmanager.FetchModelType.values().length];
            iArr2[com.ss.android.ugc.effectmanager.FetchModelType.ORIGIN.ordinal()] = 1;
            iArr2[com.ss.android.ugc.effectmanager.FetchModelType.ZIP.ordinal()] = 2;
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[DownloadableModelConfig.ModelFileEnv.values().length];
            iArr3[DownloadableModelConfig.ModelFileEnv.TEST.ordinal()] = 1;
            iArr3[DownloadableModelConfig.ModelFileEnv.ONLINE.ordinal()] = 2;
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    public static final FetchModelType toKNFetchModelType(com.ss.android.ugc.effectmanager.FetchModelType fetchModelType) {
        Intrinsics.checkNotNullParameter(fetchModelType, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$1[fetchModelType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return FetchModelType.ZIP;
            }
            throw new NoWhenBranchMatchedException();
        }
        return FetchModelType.ORIGIN;
    }

    public static final EffectConfig.ModelFileEnv toKNModel(DownloadableModelConfig.ModelFileEnv modelFileEnv) {
        Intrinsics.checkNotNullParameter(modelFileEnv, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$2[modelFileEnv.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return EffectConfig.ModelFileEnv.ONLINE;
            }
            throw new NoWhenBranchMatchedException();
        }
        return EffectConfig.ModelFileEnv.TEST;
    }

    public static final com.ss.android.ugc.effectmanager.FetchModelType toOldFetchModelType(FetchModelType fetchModelType) {
        Intrinsics.checkNotNullParameter(fetchModelType, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$0[fetchModelType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return com.ss.android.ugc.effectmanager.FetchModelType.ZIP;
            }
            throw new NoWhenBranchMatchedException();
        }
        return com.ss.android.ugc.effectmanager.FetchModelType.ORIGIN;
    }
}
