package com.ss.android.ugc.aweme.publish;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes11.dex */
public final class PublishPagePreLoadCoverConfig {

    @SerializedName("pre_load_multi_video")
    public final boolean preLoadMultiVideo;

    @SerializedName("pre_load_single_canvas")
    public final boolean preLoadSingleCanvas;

    @SerializedName("pre_load_valid_time")
    public final long preLoadValidTime;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.preLoadSingleCanvas), Boolean.valueOf(this.preLoadMultiVideo), Long.valueOf(this.preLoadValidTime)};
    }

    public final PublishPagePreLoadCoverConfig copy(boolean z, boolean z2, long j) {
        return new PublishPagePreLoadCoverConfig(z, z2, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PublishPagePreLoadCoverConfig) {
            return CheckNpe.checkEqual(((PublishPagePreLoadCoverConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PublishPagePreLoadCoverConfig:%s,%s,%s", getObjects());
    }

    public final boolean getPreLoadMultiVideo() {
        return this.preLoadMultiVideo;
    }

    public final boolean getPreLoadSingleCanvas() {
        return this.preLoadSingleCanvas;
    }

    public final long getPreLoadValidTime() {
        return this.preLoadValidTime;
    }

    public PublishPagePreLoadCoverConfig() {
        this(true, true, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    }

    public PublishPagePreLoadCoverConfig(boolean z, boolean z2, long j) {
        this.preLoadSingleCanvas = z;
        this.preLoadMultiVideo = z2;
        this.preLoadValidTime = j;
    }
}
