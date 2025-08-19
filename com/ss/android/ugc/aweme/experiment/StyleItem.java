package com.ss.android.ugc.aweme.experiment;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes5.dex */
public final class StyleItem implements Serializable {

    @SerializedName("index")
    public final Integer iType = 0;

    @SerializedName("needParams")
    public final Integer[] needParams;

    public final Integer getIType() {
        return this.iType;
    }

    public final Integer[] getNeedParams() {
        return this.needParams;
    }
}
