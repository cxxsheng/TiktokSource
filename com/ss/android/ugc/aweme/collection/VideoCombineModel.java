package com.ss.android.ugc.aweme.collection;

import X.C02Q4;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.requestcombine.model.BaseCombineMode;

/* loaded from: classes.dex */
public final class VideoCombineModel extends BaseCombineMode {

    @SerializedName("body")
    public C02Q4 mediumList;

    public final C02Q4 getMediumList() {
        return this.mediumList;
    }

    public final void setMediumList(C02Q4 c02q4) {
        this.mediumList = c02q4;
    }

    public VideoCombineModel(C02Q4 c02q4) {
        this.mediumList = c02q4;
    }
}
