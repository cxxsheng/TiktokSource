package com.ss.android.ugc.aweme.ad.feed.detailfeed;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class ClientExtraModel implements Serializable {

    @SerializedName("enable_organic_content")
    public final boolean enableOrganicContent;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.enableOrganicContent)};
    }

    public final ClientExtraModel copy(boolean z) {
        return new ClientExtraModel(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ClientExtraModel) {
            return CheckNpe.checkEqual(((ClientExtraModel) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ClientExtraModel:%s", LIZ());
    }

    public final boolean getEnableOrganicContent() {
        return this.enableOrganicContent;
    }

    public ClientExtraModel() {
        this(false);
    }

    public ClientExtraModel(boolean z) {
        this.enableOrganicContent = z;
    }
}
