package com.ss.android.ugc.aweme.publish;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes11.dex */
public final class PublishPageWaitCoverTimeConfig {

    @SerializedName("publish")
    public final long publish;

    @SerializedName("save_draft")
    public final long saveDraft;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.saveDraft), Long.valueOf(this.publish)};
    }

    public final PublishPageWaitCoverTimeConfig copy(long j, long j2) {
        return new PublishPageWaitCoverTimeConfig(j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PublishPageWaitCoverTimeConfig) {
            return CheckNpe.checkEqual(((PublishPageWaitCoverTimeConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PublishPageWaitCoverTimeConfig:%s,%s", getObjects());
    }

    public final long getPublish() {
        return this.publish;
    }

    public final long getSaveDraft() {
        return this.saveDraft;
    }

    public PublishPageWaitCoverTimeConfig() {
        this(1500L, 1500L);
    }

    public PublishPageWaitCoverTimeConfig(long j, long j2) {
        this.saveDraft = j;
        this.publish = j2;
    }
}
