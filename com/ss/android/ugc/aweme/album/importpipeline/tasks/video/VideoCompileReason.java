package com.ss.android.ugc.aweme.album.importpipeline.tasks.video;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class VideoCompileReason implements Serializable {

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final String newPath;

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public final int reason;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.reason), this.newPath};
    }

    public final VideoCompileReason copy(int i, String newPath) {
        Intrinsics.checkNotNullParameter(newPath, "newPath");
        return new VideoCompileReason(i, newPath);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VideoCompileReason) {
            return CheckNpe.checkEqual(((VideoCompileReason) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("VideoCompileReason:%s,%s", LIZ());
    }

    public final String getNewPath() {
        return this.newPath;
    }

    public final int getReason() {
        return this.reason;
    }

    public VideoCompileReason(int i, String newPath) {
        Intrinsics.checkNotNullParameter(newPath, "newPath");
        this.reason = i;
        this.newPath = newPath;
    }
}
