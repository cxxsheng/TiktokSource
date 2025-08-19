package com.ss.android.ugc.awemepushapi.dynamic;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes23.dex */
public final class PushDynamicRelationInfo implements Serializable {

    @SerializedName("relation_id")
    public Integer relationId = 0;

    @SerializedName("value")
    public ArrayList<Integer> value = new ArrayList<>();

    public final Integer getRelationId() {
        return this.relationId;
    }

    public final ArrayList<Integer> getValue() {
        return this.value;
    }

    public final void setRelationId(Integer num) {
        this.relationId = num;
    }

    public final void setValue(ArrayList<Integer> arrayList) {
        this.value = arrayList;
    }
}
