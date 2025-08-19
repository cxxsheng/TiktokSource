package com.ss.android.ugc.aweme.usercenter.model;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public class FamiliarConfidenceIdlModel extends BaseIdlModel {

    @SerializedName("relation_type")
    public Integer relationType = 2;

    @SerializedName("uid")
    public String uid;

    public static /* synthetic */ void getRelationType$annotations() {
    }

    public final Integer getRelationType() {
        return this.relationType;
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

    public final void setRelationType(Integer num) {
        this.relationType = num;
    }

    public final void setUid(String str) {
        this.uid = str;
    }

    public final void copyFrom(FamiliarConfidenceIdlModel from) {
        Intrinsics.checkNotNullParameter(from, "from");
        String str = from.uid;
        if (str == null) {
            str = "";
        }
        this.uid = str;
        this.relationType = from.relationType;
    }
}
