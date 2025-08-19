package com.ss.android.ugc.aweme.face2face.v2.api.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;

/* loaded from: classes24.dex */
public final class InstantShareMessageStruct implements Serializable {

    @SerializedName("share_status")
    public final InstantShareStatusStruct status;

    @SerializedName("sharer")
    public final User user;

    public final InstantShareStatusStruct getStatus() {
        return this.status;
    }

    public final User getUser() {
        return this.user;
    }
}
