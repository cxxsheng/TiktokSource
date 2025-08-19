package com.ss.android.ugc.aweme.miniapp_impl.address;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.miniapp_api.model.AddressInfo;
import java.util.List;

/* loaded from: classes36.dex */
public class AddressListResponse extends BaseResponse {

    @SerializedName("address_info")
    public List<AddressInfo> a;

    @SerializedName("cursor")
    public int b;

    @SerializedName("has_more")
    public boolean c;

    public final List<AddressInfo> LJJLIIIJLJLI() {
        return this.a;
    }

    public final int getCursor() {
        return this.b;
    }

    public final boolean isHasMore() {
        return this.c;
    }
}
