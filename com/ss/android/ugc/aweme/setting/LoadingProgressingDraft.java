package com.ss.android.ugc.aweme.setting;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class LoadingProgressingDraft {

    @SerializedName("enable")
    public final boolean enable;

    @SerializedName("progress")
    public final int progress;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable), Integer.valueOf(this.progress)};
    }

    public final LoadingProgressingDraft copy(boolean z, int i) {
        return new LoadingProgressingDraft(z, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LoadingProgressingDraft) {
            return CheckNpe.checkEqual(((LoadingProgressingDraft) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LoadingProgressingDraft:%s,%s", getObjects());
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getProgress() {
        return this.progress;
    }

    public LoadingProgressingDraft() {
        this(false, 20);
    }

    public LoadingProgressingDraft(boolean z, int i) {
        this.enable = z;
        this.progress = i;
    }
}
