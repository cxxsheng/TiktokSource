package com.ss.android.newmedia.eplatform.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commerce.model.CommerceBaseResponse;

/* loaded from: classes13.dex */
public final class EPlatformSafetyResponse extends CommerceBaseResponse {

    @SerializedName("risk")
    public boolean a;

    @SerializedName("risk_level")
    public int b;

    public final boolean LIZ() {
        return this.a;
    }

    public final int LIZIZ() {
        return this.b;
    }
}
