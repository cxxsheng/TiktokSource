package com.ss.android.ugc.aweme.search.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class WebFeedbackResponse implements Serializable {

    @SerializedName("message")
    public final String message;

    @SerializedName("status_code")
    public final int status_code;

    public final Object[] LIZ() {
        return new Object[]{this.message, Integer.valueOf(this.status_code)};
    }

    public final WebFeedbackResponse copy(String message, int i) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new WebFeedbackResponse(message, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof WebFeedbackResponse) {
            return CheckNpe.checkEqual(((WebFeedbackResponse) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("WebFeedbackResponse:%s,%s", LIZ());
    }

    public final String getMessage() {
        return this.message;
    }

    public final int getStatus_code() {
        return this.status_code;
    }

    public WebFeedbackResponse(String message, int i) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.message = message;
        this.status_code = i;
    }
}
