package com.ss.android.ugc.aweme.shortvideo;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class UploadCustomizedPropConfig extends ModelChecker {

    @SerializedName("authorization2")
    public STSAuthConfig a;

    @SerializedName("fileHostName")
    public String b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UploadCustomizedPropConfig)) {
            return false;
        }
        UploadCustomizedPropConfig uploadCustomizedPropConfig = (UploadCustomizedPropConfig) obj;
        return Intrinsics.areEqual(this.a, uploadCustomizedPropConfig.a) && Intrinsics.areEqual(this.b, uploadCustomizedPropConfig.b);
    }

    public final int hashCode() {
        STSAuthConfig sTSAuthConfig = this.a;
        int iHashCode = (sTSAuthConfig == null ? 0 : sTSAuthConfig.hashCode()) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadCustomizedPropConfig(authorization2=");
        sb.append(this.a);
        sb.append(", fileHostName=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final STSAuthConfig LJJLIIIJLJLI() {
        return this.a;
    }

    public final String LJJLIIIJLLLLLLLZ() {
        return this.b;
    }

    public UploadCustomizedPropConfig() {
        this(null, null);
    }

    public UploadCustomizedPropConfig(STSAuthConfig sTSAuthConfig, String str) {
        this.a = sTSAuthConfig;
        this.b = str;
    }
}
