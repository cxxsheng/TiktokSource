package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.scan.model;

import com.ss.android.ugc.aweme.services.external.ScanResultCrop;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ScanStickerBizData {
    public final ScanResultCrop crop;
    public final String label;
    public final String srcImage;
    public final String tosId;

    private Object[] getObjects() {
        return new Object[]{this.label, this.tosId, this.srcImage, this.crop};
    }

    public final ScanStickerBizData copy(String label, String tosId, String srcImage, ScanResultCrop crop) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(tosId, "tosId");
        Intrinsics.checkNotNullParameter(srcImage, "srcImage");
        Intrinsics.checkNotNullParameter(crop, "crop");
        return new ScanStickerBizData(label, tosId, srcImage, crop);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ScanStickerBizData) {
            return CheckNpe.checkEqual(((ScanStickerBizData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ScanStickerBizData:%s,%s,%s,%s", getObjects());
    }

    public final ScanResultCrop getCrop() {
        return this.crop;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getSrcImage() {
        return this.srcImage;
    }

    public final String getTosId() {
        return this.tosId;
    }

    public ScanStickerBizData(String label, String tosId, String srcImage, ScanResultCrop crop) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(tosId, "tosId");
        Intrinsics.checkNotNullParameter(srcImage, "srcImage");
        Intrinsics.checkNotNullParameter(crop, "crop");
        this.label = label;
        this.tosId = tosId;
        this.srcImage = srcImage;
        this.crop = crop;
    }
}
