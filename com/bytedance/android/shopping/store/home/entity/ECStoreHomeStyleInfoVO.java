package com.bytedance.android.shopping.store.home.entity;

import X.C0NYQ;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ECStoreHomeStyleInfoVO implements Serializable {

    @SerializedName("decoration_style")
    public C0NYQ decorationStyleDTO;

    public final C0NYQ getDecorationStyleDTO() {
        return this.decorationStyleDTO;
    }

    public final void setDecorationStyleDTO(C0NYQ c0nyq) {
        this.decorationStyleDTO = c0nyq;
    }
}
