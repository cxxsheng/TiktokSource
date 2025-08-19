package com.ss.android.ugc.aweme.horizon.experiment;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class HorizonRefactorOptimize {

    @SerializedName("optimize_bind")
    public final boolean optimizeBind;

    @SerializedName("optimize_event_log")
    public final boolean optimizeEventLog;

    @SerializedName("optimize_horizon_inflate")
    public final boolean optimizeHorizonInflate;

    @SerializedName("optimize_image")
    public final boolean optimizeImage;

    @SerializedName("optimize_index_inflate")
    public final boolean optimizeIndexInflate;

    @SerializedName("optimize_player")
    public final boolean optimizePlayer;

    @SerializedName("optimize_sticker")
    public final boolean optimizeSticker;

    @SerializedName("optimize_sticker_bind")
    public final boolean optimizeStickerBind;

    public HorizonRefactorOptimize() {
        this(true, true, true, false, true, true, true, true);
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8 = 1231;
        if (this.optimizePlayer) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i9 = i * 31;
        if (this.optimizeImage) {
            i2 = 1231;
        } else {
            i2 = 1237;
        }
        int i10 = (i9 + i2) * 31;
        if (this.optimizeSticker) {
            i3 = 1231;
        } else {
            i3 = 1237;
        }
        int i11 = (i10 + i3) * 31;
        if (this.optimizeBind) {
            i4 = 1231;
        } else {
            i4 = 1237;
        }
        int i12 = (i11 + i4) * 31;
        if (this.optimizeStickerBind) {
            i5 = 1231;
        } else {
            i5 = 1237;
        }
        int i13 = (i12 + i5) * 31;
        if (this.optimizeEventLog) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        int i14 = (i13 + i6) * 31;
        if (this.optimizeHorizonInflate) {
            i7 = 1231;
        } else {
            i7 = 1237;
        }
        int i15 = (i14 + i7) * 31;
        if (!this.optimizeIndexInflate) {
            i8 = 1237;
        }
        return i15 + i8;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(HorizonRefactorOptimize.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.horizon.experiment.HorizonRefactorOptimize");
        HorizonRefactorOptimize horizonRefactorOptimize = (HorizonRefactorOptimize) obj;
        if (this.optimizePlayer == horizonRefactorOptimize.optimizePlayer && this.optimizeImage == horizonRefactorOptimize.optimizeImage && this.optimizeSticker == horizonRefactorOptimize.optimizeSticker && this.optimizeBind == horizonRefactorOptimize.optimizeBind && this.optimizeStickerBind == horizonRefactorOptimize.optimizeStickerBind && this.optimizeEventLog == horizonRefactorOptimize.optimizeEventLog && this.optimizeHorizonInflate == horizonRefactorOptimize.optimizeHorizonInflate && this.optimizeIndexInflate == horizonRefactorOptimize.optimizeIndexInflate) {
            return true;
        }
        return false;
    }

    public HorizonRefactorOptimize(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        this.optimizePlayer = z;
        this.optimizeImage = z2;
        this.optimizeSticker = z3;
        this.optimizeBind = z4;
        this.optimizeStickerBind = z5;
        this.optimizeEventLog = z6;
        this.optimizeHorizonInflate = z7;
        this.optimizeIndexInflate = z8;
    }
}
