package com.ss.android.ugc.aweme.usercenter.model;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public class MateIdlModel extends BaseIdlModel {

    @SerializedName("status")
    public int status = 3;

    @SerializedName("uid")
    public String uid;

    public final int getStatus() {
        return this.status;
    }

    public final String getUid() {
        return this.uid;
    }

    @Override // com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel
    public String getPrimaryKey() {
        String str = this.uid;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final void setUid(String str) {
        this.uid = str;
    }

    public final void copyFrom(MateIdlModel from) {
        Intrinsics.checkNotNullParameter(from, "from");
        String str = from.uid;
        if (str == null) {
            str = "";
        }
        this.uid = str;
        this.status = from.status;
    }
}
