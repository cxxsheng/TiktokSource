package com.bytedance.android.shopping.infeed.data.idl;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes38.dex */
public final class InFeedProductPackData implements Serializable {

    @SerializedName("elements")
    public final InFeedProductPackDataElements elements;

    public final InFeedProductPackDataElements getElements() {
        return this.elements;
    }

    public InFeedProductPackData() {
        this(null);
    }

    public InFeedProductPackData(InFeedProductPackDataElements inFeedProductPackDataElements) {
        this.elements = inFeedProductPackDataElements;
    }
}
