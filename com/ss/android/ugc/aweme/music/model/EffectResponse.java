package com.ss.android.ugc.aweme.music.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class EffectResponse {

    @SerializedName("body")
    public final InterestEffectResponse body;

    @SerializedName("status")
    public final int status;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.status), this.body};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EffectResponse) {
            return CheckNpe.checkEqual(((EffectResponse) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EffectResponse:%s,%s", LIZIZ());
    }

    public final InterestEffectResponse LIZ() {
        return this.body;
    }

    public final int LIZJ() {
        return this.status;
    }

    public EffectResponse(int i, InterestEffectResponse body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.status = i;
        this.body = body;
    }
}
