package com.ss.android.ugc.aweme.storage.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.framework.storage.entity.LocalBasicUser;
import java.io.Serializable;

/* loaded from: classes33.dex */
public final class LocalUserBasicStruct implements Serializable {

    @SerializedName("op_type")
    public final int operationType = -1;

    @SerializedName("user")
    public final LocalBasicUser user;

    public final int getOperationType() {
        return this.operationType;
    }

    public final LocalBasicUser getUser() {
        return this.user;
    }
}
