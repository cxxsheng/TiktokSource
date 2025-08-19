package com.ss.android.ugc.aweme.face2face.v2.api.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes6.dex */
public final class InstantShareStatusStruct implements Serializable {

    @SerializedName("obj_id")
    public final String objId;

    @SerializedName("obj_type")
    public final int objType;

    @SerializedName("share_id")
    public final String shareId;

    @SerializedName("share_timestamp")
    public final long shareTimestamp;

    @SerializedName("status")
    public final int status;

    public final String getObjId() {
        return this.objId;
    }

    public final int getObjType() {
        return this.objType;
    }

    public final String getShareId() {
        return this.shareId;
    }

    public final long getShareTimestamp() {
        return this.shareTimestamp;
    }

    public final int getStatus() {
        return this.status;
    }
}
