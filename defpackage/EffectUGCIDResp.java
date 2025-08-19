package defpackage;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class EffectUGCIDResp implements Serializable {

    @SerializedName("message")
    public final String message;

    @SerializedName("status_code")
    public final int status_code;

    @SerializedName("ugc_id")
    public final String ugc_id;

    public final EffectUGCIDResp copy(int i, String str, String str2) {
        return new EffectUGCIDResp(i, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EffectUGCIDResp)) {
            return false;
        }
        EffectUGCIDResp effectUGCIDResp = (EffectUGCIDResp) obj;
        return this.status_code == effectUGCIDResp.status_code && Intrinsics.areEqual(this.message, effectUGCIDResp.message) && Intrinsics.areEqual(this.ugc_id, effectUGCIDResp.ugc_id);
    }

    public int hashCode() {
        int i = this.status_code * 31;
        String str = this.message;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.ugc_id;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectUGCIDResp(status_code=");
        sb.append(this.status_code);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", ugc_id=");
        sb.append(this.ugc_id);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getMessage() {
        return this.message;
    }

    public final int getStatus_code() {
        return this.status_code;
    }

    public final String getUgc_id() {
        return this.ugc_id;
    }

    public EffectUGCIDResp() {
        this(0, null, null);
    }

    public EffectUGCIDResp(int i, String str, String str2) {
        this.status_code = i;
        this.message = str;
        this.ugc_id = str2;
    }
}
