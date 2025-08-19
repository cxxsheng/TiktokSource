package com.ss.android.ugc.aweme.poi.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class PoiShareEnhanceParam implements Serializable {

    @SerializedName("share_flip_trigger_time")
    public long ShareFlipTriggerTime;

    @SerializedName("share_enhance_method")
    public int shareEnhanceMethod;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.shareEnhanceMethod), Long.valueOf(this.ShareFlipTriggerTime)};
    }

    public final PoiShareEnhanceParam copy(int i, long j) {
        return new PoiShareEnhanceParam(i, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PoiShareEnhanceParam) {
            return CheckNpe.checkEqual(((PoiShareEnhanceParam) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PoiShareEnhanceParam:%s,%s", LIZ());
    }

    public final int getShareEnhanceMethod() {
        return this.shareEnhanceMethod;
    }

    public final long getShareFlipTriggerTime() {
        return this.ShareFlipTriggerTime;
    }

    public PoiShareEnhanceParam() {
        this(0, 0L);
    }

    public final void setShareEnhanceMethod(int i) {
        this.shareEnhanceMethod = i;
    }

    public final void setShareFlipTriggerTime(long j) {
        this.ShareFlipTriggerTime = j;
    }

    public PoiShareEnhanceParam(int i, long j) {
        this.shareEnhanceMethod = i;
        this.ShareFlipTriggerTime = j;
    }
}
