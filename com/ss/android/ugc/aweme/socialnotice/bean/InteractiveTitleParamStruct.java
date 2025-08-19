package com.ss.android.ugc.aweme.socialnotice.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes40.dex */
public final class InteractiveTitleParamStruct implements Serializable {

    @SerializedName("index")
    public int index;

    @SerializedName("name")
    public String name;

    @SerializedName("need_truncation")
    public boolean needTruncation;

    @SerializedName("sec_name")
    public String secName;

    public final int getIndex() {
        return this.index;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean getNeedTruncation() {
        return this.needTruncation;
    }

    public final String getSecName() {
        return this.secName;
    }

    public final void setIndex(int i) {
        this.index = i;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setNeedTruncation(boolean z) {
        this.needTruncation = z;
    }

    public final void setSecName(String str) {
        this.secName = str;
    }
}
