package com.bytedance.creationkit.domainservice.extractor;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class FeatureExtractorConfig {
    public final Map<String, String> commonMobMap;
    public final boolean ignoreExtractError;
    public final ILAAfterEffectExtractorConfig ilaAfterEffectExtractorConfig;
    public final ILAC1500ExtractorConfig ilaC1500ExtractorConfig;
    public final ILAC3300ExtExtractorConfig ilaC3300ExtExtractorConfig;
    public final ILAC3300ExtractorConfig ilaC3300ExtractorConfig;
    public final ILAClip12830MExtractorConfig ilaClip12830MExtractorConfig;
    public final ILAClip128ExtractorConfig ilaClip128ExtractorConfig;
    public final ILAFaceExtractorConfig ilaFaceExtractorConfig;
    public final ILAVidaAESExtractorConfig ilaVidaAESExtractorConfig;
    public final VEExtractorConfig veExtractorConfig;

    private Object[] getObjects() {
        return new Object[]{this.veExtractorConfig, this.ilaClip128ExtractorConfig, this.ilaC3300ExtractorConfig, this.ilaClip12830MExtractorConfig, this.commonMobMap, Boolean.valueOf(this.ignoreExtractError), this.ilaFaceExtractorConfig, this.ilaVidaAESExtractorConfig, this.ilaAfterEffectExtractorConfig, this.ilaC3300ExtExtractorConfig, this.ilaC1500ExtractorConfig};
    }

    public final FeatureExtractorConfig copy(VEExtractorConfig veExtractorConfig, ILAClip128ExtractorConfig ilaClip128ExtractorConfig, ILAC3300ExtractorConfig ilaC3300ExtractorConfig, ILAClip12830MExtractorConfig ilaClip12830MExtractorConfig, Map<String, String> commonMobMap, boolean z, ILAFaceExtractorConfig ilaFaceExtractorConfig, ILAVidaAESExtractorConfig ilaVidaAESExtractorConfig, ILAAfterEffectExtractorConfig ilaAfterEffectExtractorConfig, ILAC3300ExtExtractorConfig ilaC3300ExtExtractorConfig, ILAC1500ExtractorConfig ilaC1500ExtractorConfig) {
        Intrinsics.checkNotNullParameter(veExtractorConfig, "veExtractorConfig");
        Intrinsics.checkNotNullParameter(ilaClip128ExtractorConfig, "ilaClip128ExtractorConfig");
        Intrinsics.checkNotNullParameter(ilaC3300ExtractorConfig, "ilaC3300ExtractorConfig");
        Intrinsics.checkNotNullParameter(ilaClip12830MExtractorConfig, "ilaClip12830MExtractorConfig");
        Intrinsics.checkNotNullParameter(commonMobMap, "commonMobMap");
        Intrinsics.checkNotNullParameter(ilaFaceExtractorConfig, "ilaFaceExtractorConfig");
        Intrinsics.checkNotNullParameter(ilaVidaAESExtractorConfig, "ilaVidaAESExtractorConfig");
        Intrinsics.checkNotNullParameter(ilaAfterEffectExtractorConfig, "ilaAfterEffectExtractorConfig");
        Intrinsics.checkNotNullParameter(ilaC3300ExtExtractorConfig, "ilaC3300ExtExtractorConfig");
        Intrinsics.checkNotNullParameter(ilaC1500ExtractorConfig, "ilaC1500ExtractorConfig");
        return new FeatureExtractorConfig(veExtractorConfig, ilaClip128ExtractorConfig, ilaC3300ExtractorConfig, ilaClip12830MExtractorConfig, commonMobMap, z, ilaFaceExtractorConfig, ilaVidaAESExtractorConfig, ilaAfterEffectExtractorConfig, ilaC3300ExtExtractorConfig, ilaC1500ExtractorConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FeatureExtractorConfig) {
            return CheckNpe.checkEqual(((FeatureExtractorConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FeatureExtractorConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final Map<String, String> getCommonMobMap() {
        return this.commonMobMap;
    }

    public final boolean getIgnoreExtractError() {
        return this.ignoreExtractError;
    }

    public final ILAAfterEffectExtractorConfig getIlaAfterEffectExtractorConfig() {
        return this.ilaAfterEffectExtractorConfig;
    }

    public final ILAC1500ExtractorConfig getIlaC1500ExtractorConfig() {
        return this.ilaC1500ExtractorConfig;
    }

    public final ILAC3300ExtExtractorConfig getIlaC3300ExtExtractorConfig() {
        return this.ilaC3300ExtExtractorConfig;
    }

    public final ILAC3300ExtractorConfig getIlaC3300ExtractorConfig() {
        return this.ilaC3300ExtractorConfig;
    }

    public final ILAClip12830MExtractorConfig getIlaClip12830MExtractorConfig() {
        return this.ilaClip12830MExtractorConfig;
    }

    public final ILAClip128ExtractorConfig getIlaClip128ExtractorConfig() {
        return this.ilaClip128ExtractorConfig;
    }

    public final ILAFaceExtractorConfig getIlaFaceExtractorConfig() {
        return this.ilaFaceExtractorConfig;
    }

    public final ILAVidaAESExtractorConfig getIlaVidaAESExtractorConfig() {
        return this.ilaVidaAESExtractorConfig;
    }

    public final VEExtractorConfig getVeExtractorConfig() {
        return this.veExtractorConfig;
    }

    public FeatureExtractorConfig() {
        this(new VEExtractorConfig(true, 50, TuplesKt.to(540, 960), false, false, false), new ILAClip128ExtractorConfig(false, true), new ILAC3300ExtractorConfig(false, true), new ILAClip12830MExtractorConfig(false, true), MapsKt__MapsKt.emptyMap(), false, new ILAFaceExtractorConfig(false, true), new ILAVidaAESExtractorConfig(false, true), new ILAAfterEffectExtractorConfig(false, true), new ILAC3300ExtExtractorConfig(false, true), new ILAC1500ExtractorConfig(false, true));
    }

    public FeatureExtractorConfig(VEExtractorConfig veExtractorConfig, ILAClip128ExtractorConfig ilaClip128ExtractorConfig, ILAC3300ExtractorConfig ilaC3300ExtractorConfig, ILAClip12830MExtractorConfig ilaClip12830MExtractorConfig, Map<String, String> commonMobMap, boolean z, ILAFaceExtractorConfig ilaFaceExtractorConfig, ILAVidaAESExtractorConfig ilaVidaAESExtractorConfig, ILAAfterEffectExtractorConfig ilaAfterEffectExtractorConfig, ILAC3300ExtExtractorConfig ilaC3300ExtExtractorConfig, ILAC1500ExtractorConfig ilaC1500ExtractorConfig) {
        Intrinsics.checkNotNullParameter(veExtractorConfig, "veExtractorConfig");
        Intrinsics.checkNotNullParameter(ilaClip128ExtractorConfig, "ilaClip128ExtractorConfig");
        Intrinsics.checkNotNullParameter(ilaC3300ExtractorConfig, "ilaC3300ExtractorConfig");
        Intrinsics.checkNotNullParameter(ilaClip12830MExtractorConfig, "ilaClip12830MExtractorConfig");
        Intrinsics.checkNotNullParameter(commonMobMap, "commonMobMap");
        Intrinsics.checkNotNullParameter(ilaFaceExtractorConfig, "ilaFaceExtractorConfig");
        Intrinsics.checkNotNullParameter(ilaVidaAESExtractorConfig, "ilaVidaAESExtractorConfig");
        Intrinsics.checkNotNullParameter(ilaAfterEffectExtractorConfig, "ilaAfterEffectExtractorConfig");
        Intrinsics.checkNotNullParameter(ilaC3300ExtExtractorConfig, "ilaC3300ExtExtractorConfig");
        Intrinsics.checkNotNullParameter(ilaC1500ExtractorConfig, "ilaC1500ExtractorConfig");
        this.veExtractorConfig = veExtractorConfig;
        this.ilaClip128ExtractorConfig = ilaClip128ExtractorConfig;
        this.ilaC3300ExtractorConfig = ilaC3300ExtractorConfig;
        this.ilaClip12830MExtractorConfig = ilaClip12830MExtractorConfig;
        this.commonMobMap = commonMobMap;
        this.ignoreExtractError = z;
        this.ilaFaceExtractorConfig = ilaFaceExtractorConfig;
        this.ilaVidaAESExtractorConfig = ilaVidaAESExtractorConfig;
        this.ilaAfterEffectExtractorConfig = ilaAfterEffectExtractorConfig;
        this.ilaC3300ExtExtractorConfig = ilaC3300ExtExtractorConfig;
        this.ilaC1500ExtractorConfig = ilaC1500ExtractorConfig;
    }
}
