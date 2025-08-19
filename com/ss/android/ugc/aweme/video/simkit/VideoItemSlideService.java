package com.ss.android.ugc.aweme.video.simkit;

import X.C134L;
import X.C14PL;
import X.C14PM;
import com.coremedia.iso.boxes.FreeSpaceBox;
import com.ss.android.ugc.aweme.player.sdk.api.IVideoItemSlideService;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class VideoItemSlideService implements IVideoItemSlideService {
    public C14PL mode;

    private final SlideConfig getConfig(String str, boolean z) {
        String first;
        Object objLIZ;
        VideoSmartSlideConfig videoSmartSlideConfig;
        Map<String, SlideConfig> notPreRenderConfig;
        C14PL c14pm;
        if (this.mode == null) {
            VideoSmartSlideConfig videoSmartSlideConfig2 = VideoSlideConfigOpt.LIZ;
            if (videoSmartSlideConfig2 == null) {
                return null;
            }
            String mode = videoSmartSlideConfig2.getMode();
            if (mode != null && mode.length() != 0) {
                if (Intrinsics.areEqual(videoSmartSlideConfig2.getMode(), "fast_or_slow")) {
                    c14pm = new C14PL() { // from class: X.14PQ
                        @Override // X.C14PL
                        public final String LIZ(Object obj) {
                            return String.valueOf(obj);
                        }
                    };
                } else if (Intrinsics.areEqual(videoSmartSlideConfig2.getMode(), "stay_time")) {
                    final float threshold = videoSmartSlideConfig2.getThreshold();
                    c14pm = new C14PM(threshold) { // from class: X.14PO
                    };
                } else if (Intrinsics.areEqual(videoSmartSlideConfig2.getMode(), FreeSpaceBox.TYPE)) {
                    final float threshold2 = videoSmartSlideConfig2.getThreshold();
                    c14pm = new C14PM(threshold2) { // from class: X.14PN
                    };
                } else {
                    c14pm = new C14PM(videoSmartSlideConfig2.getThreshold(), videoSmartSlideConfig2.getMode());
                }
            } else {
                c14pm = new C14PL() { // from class: X.14PP
                    @Override // X.C14PL
                    public final /* bridge */ /* synthetic */ String LIZ(Object obj) {
                        return null;
                    }
                };
            }
            this.mode = c14pm;
        }
        C14PL c14pl = this.mode;
        if (c14pl == null || str == null) {
            return null;
        }
        Pair<String, ? extends Object> pair = C14PL.LIZIZ;
        if (pair != null) {
            first = pair.getFirst();
        } else {
            first = null;
        }
        if (!Intrinsics.areEqual(first, str) || (objLIZ = pair.getSecond()) == null) {
            objLIZ = C134L.LIZ(c14pl.LIZ, str, 4);
            C14PL.LIZIZ = new Pair<>(str, objLIZ);
        }
        String strLIZ = c14pl.LIZ(objLIZ);
        if (strLIZ == null || (videoSmartSlideConfig = VideoSlideConfigOpt.LIZ) == null) {
            return null;
        }
        if (z) {
            notPreRenderConfig = videoSmartSlideConfig.getPreRenderConfig();
        } else {
            notPreRenderConfig = videoSmartSlideConfig.getNotPreRenderConfig();
        }
        if (notPreRenderConfig == null) {
            return null;
        }
        return notPreRenderConfig.get(strLIZ);
    }

    private final <T extends Comparable<? super T>> T tryGetMinValue(Boolean bool, T t2, T t3) {
        if (t3 == null) {
            return t2;
        }
        if (!Intrinsics.areEqual(bool, Boolean.TRUE) || t2.compareTo(t3) > 0) {
            return t3;
        }
        return t2;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IVideoItemSlideService
    public Long getFlingMaxDuration(String str, boolean z, long j) {
        Boolean boolValueOf;
        MinValueConfig minValueConfig;
        VideoSmartSlideConfig videoSmartSlideConfig = VideoSlideConfigOpt.LIZ;
        Long lValueOf = null;
        if (videoSmartSlideConfig != null && (minValueConfig = videoSmartSlideConfig.getMinValueConfig()) != null) {
            boolValueOf = Boolean.valueOf(minValueConfig.getFlingMaxDuration());
        } else {
            boolValueOf = null;
        }
        SlideConfig config = getConfig(str, z);
        if (config != null) {
            lValueOf = Long.valueOf(config.getFlingMaxDuration());
        }
        return (Long) tryGetMinValue(boolValueOf, Long.valueOf(j), lValueOf);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IVideoItemSlideService
    public int getFlingMinDistance(String str, boolean z, int i) {
        Boolean boolValueOf;
        float flingMinDistance;
        MinValueConfig minValueConfig;
        VideoSmartSlideConfig videoSmartSlideConfig = VideoSlideConfigOpt.LIZ;
        if (videoSmartSlideConfig != null && (minValueConfig = videoSmartSlideConfig.getMinValueConfig()) != null) {
            boolValueOf = Boolean.valueOf(minValueConfig.getFlingMinDistance());
        } else {
            boolValueOf = null;
        }
        SlideConfig config = getConfig(str, z);
        if (config != null) {
            flingMinDistance = config.getFlingMinDistance();
        } else {
            flingMinDistance = 1.0f;
        }
        return ((Number) tryGetMinValue(boolValueOf, Integer.valueOf(i), Integer.valueOf((int) (flingMinDistance * i)))).intValue();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IVideoItemSlideService
    public int getFlingMinVelocity(String str, boolean z, int i) {
        Boolean boolValueOf;
        MinValueConfig minValueConfig;
        VideoSmartSlideConfig videoSmartSlideConfig = VideoSlideConfigOpt.LIZ;
        Integer numValueOf = null;
        if (videoSmartSlideConfig != null && (minValueConfig = videoSmartSlideConfig.getMinValueConfig()) != null) {
            boolValueOf = Boolean.valueOf(minValueConfig.getFlingMinVelocity());
        } else {
            boolValueOf = null;
        }
        SlideConfig config = getConfig(str, z);
        if (config != null) {
            numValueOf = Integer.valueOf(config.getFlingMinVelocity());
        }
        return ((Number) tryGetMinValue(boolValueOf, Integer.valueOf(i), numValueOf)).intValue();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IVideoItemSlideService
    public float getNextSlideDistance(String str, boolean z, float f) {
        Boolean boolValueOf;
        MinValueConfig minValueConfig;
        VideoSmartSlideConfig videoSmartSlideConfig = VideoSlideConfigOpt.LIZ;
        Float fValueOf = null;
        if (videoSmartSlideConfig != null && (minValueConfig = videoSmartSlideConfig.getMinValueConfig()) != null) {
            boolValueOf = Boolean.valueOf(minValueConfig.getNextSlideDistance());
        } else {
            boolValueOf = null;
        }
        SlideConfig config = getConfig(str, z);
        if (config != null) {
            fValueOf = Float.valueOf(config.getNextSlideDistance());
        }
        return ((Number) tryGetMinValue(boolValueOf, Float.valueOf(f), fValueOf)).floatValue();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IVideoItemSlideService
    public float getPreSlideDistance(String str, boolean z, float f) {
        Boolean boolValueOf;
        MinValueConfig minValueConfig;
        VideoSmartSlideConfig videoSmartSlideConfig = VideoSlideConfigOpt.LIZ;
        Float fValueOf = null;
        if (videoSmartSlideConfig != null && (minValueConfig = videoSmartSlideConfig.getMinValueConfig()) != null) {
            boolValueOf = Boolean.valueOf(minValueConfig.getPreSlideDistance());
        } else {
            boolValueOf = null;
        }
        SlideConfig config = getConfig(str, z);
        if (config != null) {
            fValueOf = Float.valueOf(config.getPreSlideDistance());
        }
        return ((Number) tryGetMinValue(boolValueOf, Float.valueOf(f), fValueOf)).floatValue();
    }
}
