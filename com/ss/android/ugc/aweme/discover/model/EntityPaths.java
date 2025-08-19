package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.DcmInfo;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class EntityPaths implements Serializable {
    public static final Companion Companion = new Companion();

    @SerializedName("dcm_info")
    public final DcmInfo dcmInfo;

    public static final class Companion {
    }

    public final DcmInfo getDcmInfo() {
        return this.dcmInfo;
    }
}
