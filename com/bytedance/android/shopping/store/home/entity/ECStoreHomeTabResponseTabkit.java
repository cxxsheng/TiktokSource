package com.bytedance.android.shopping.store.home.entity;

import X.C0NO0;
import X.C603490Ney;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: classes7.dex */
public final class ECStoreHomeTabResponseTabkit extends CommerceBaseResponse {
    public transient C0NO0 a;

    @SerializedName("log_extra")
    public Map<String, String> logExtra;

    @SerializedName("perf_log_extra")
    public Map<String, String> perfLogExtra;

    @SerializedName("tabkit_response")
    public C603490Ney tabkitResponse;

    public final Map<String, String> getLogExtra() {
        return this.logExtra;
    }

    public final Map<String, String> getPerfLogExtra() {
        return this.perfLogExtra;
    }

    public final C0NO0 getTabDataWrapper() {
        return this.a;
    }

    public final C603490Ney getTabkitResponse() {
        return this.tabkitResponse;
    }

    public final void setLogExtra(Map<String, String> map) {
        this.logExtra = map;
    }

    public final void setPerfLogExtra(Map<String, String> map) {
        this.perfLogExtra = map;
    }

    public final void setTabDataWrapper(C0NO0 c0no0) {
        this.a = c0no0;
    }

    public final void setTabkitResponse(C603490Ney c603490Ney) {
        this.tabkitResponse = c603490Ney;
    }
}
