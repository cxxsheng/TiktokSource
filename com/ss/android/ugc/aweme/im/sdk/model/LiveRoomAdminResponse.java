package com.ss.android.ugc.aweme.im.sdk.model;

import X.C375830Ehe;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes45.dex */
public final class LiveRoomAdminResponse implements Serializable {

    @SerializedName("data")
    public List<C375830Ehe> data;

    public final List<C375830Ehe> getData() {
        return this.data;
    }

    public final void setData(List<C375830Ehe> list) {
        this.data = list;
    }
}
