package com.ss.android.ugc.aweme.comment.api.bravo.config;

import com.ss.android.ugc.aweme.experiment.CommentMultiImageCountSetting;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes45.dex */
public final class ImagesPreviewConfig implements Serializable {
    public final int maxCount;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.maxCount)};
    }

    public final ImagesPreviewConfig copy(int i) {
        return new ImagesPreviewConfig(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ImagesPreviewConfig) {
            return CheckNpe.checkEqual(((ImagesPreviewConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ImagesPreviewConfig:%s", LIZ());
    }

    public final int getMaxCount() {
        return this.maxCount;
    }

    public ImagesPreviewConfig() {
        this(CommentMultiImageCountSetting.LIZ());
    }

    public ImagesPreviewConfig(int i) {
        this.maxCount = i;
    }
}
