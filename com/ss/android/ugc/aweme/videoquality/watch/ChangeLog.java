package com.ss.android.ugc.aweme.videoquality.watch;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.tools.biz.render.RenderChangeFrom;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ChangeLog implements Serializable {

    @SerializedName("action")
    public final RenderChangeFrom action;

    @SerializedName("asset_id")
    public final String assetId;

    @SerializedName("contents")
    public final String contents;

    @SerializedName("pack_uuid")
    public final String packUuid;

    @SerializedName("timestamp")
    public final long timestamp;

    @SerializedName("type")
    public final ChangeLogType type;

    public final Object[] LIZ() {
        return new Object[]{this.assetId, this.packUuid, Long.valueOf(this.timestamp), this.action, this.type, this.contents};
    }

    public final ChangeLog copy(String assetId, String packUuid, long j, RenderChangeFrom action, ChangeLogType type, String contents) {
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(contents, "contents");
        return new ChangeLog(assetId, packUuid, j, action, type, contents);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ChangeLog) {
            return CheckNpe.checkEqual(((ChangeLog) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ChangeLog:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final RenderChangeFrom getAction() {
        return this.action;
    }

    public final String getAssetId() {
        return this.assetId;
    }

    public final String getContents() {
        return this.contents;
    }

    public final String getPackUuid() {
        return this.packUuid;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final ChangeLogType getType() {
        return this.type;
    }

    public ChangeLog(String assetId, String packUuid, long j, RenderChangeFrom action, ChangeLogType type, String contents) {
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(contents, "contents");
        this.assetId = assetId;
        this.packUuid = packUuid;
        this.timestamp = j;
        this.action = action;
        this.type = type;
        this.contents = contents;
    }
}
