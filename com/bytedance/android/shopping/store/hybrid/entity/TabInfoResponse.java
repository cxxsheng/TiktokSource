package com.bytedance.android.shopping.store.hybrid.entity;

import X.C01NM;
import X.C372001Pv;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes7.dex */
public final class TabInfoResponse extends CommerceBaseResponse {

    @SerializedName("component_brief_list")
    public final List<C01NM> componentBriefList;

    @SerializedName("isv_info")
    public final C372001Pv isvInfo;

    public final List<C01NM> getComponentBriefList() {
        return this.componentBriefList;
    }

    public final C372001Pv getIsvInfo() {
        return this.isvInfo;
    }
}
