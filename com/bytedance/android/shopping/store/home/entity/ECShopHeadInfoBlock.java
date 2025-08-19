package com.bytedance.android.shopping.store.home.entity;

import X.C0NXQ;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

/* loaded from: classes7.dex */
public final class ECShopHeadInfoBlock extends CommerceBaseResponse {
    public transient C0NXQ a;

    @SerializedName("block")
    public Blcok block;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> extra;

    @SerializedName("perf_log_extra")
    public Map<String, String> perfLogExtra;

    public final Blcok getBlock() {
        return this.block;
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final C0NXQ getHeaderInfoBlockVO() {
        return this.a;
    }

    public final Map<String, String> getPerfLogExtra() {
        return this.perfLogExtra;
    }

    public final void setBlock(Blcok blcok) {
        this.block = blcok;
    }

    public final void setExtra(Map<String, String> map) {
        this.extra = map;
    }

    public final void setHeaderInfoBlockVO(C0NXQ c0nxq) {
        this.a = c0nxq;
    }

    public final void setPerfLogExtra(Map<String, String> map) {
        this.perfLogExtra = map;
    }
}
