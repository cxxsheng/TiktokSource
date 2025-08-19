package com.bytedance.android.shopping.verse.api.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes.dex */
public final class MockEnums implements Serializable {

    @SerializedName("innerArray")
    public List<MockEnumItem> innerArray;

    public final List<MockEnumItem> getInnerArray() {
        return this.innerArray;
    }

    public final void setInnerArray(List<MockEnumItem> list) {
        this.innerArray = list;
    }
}
