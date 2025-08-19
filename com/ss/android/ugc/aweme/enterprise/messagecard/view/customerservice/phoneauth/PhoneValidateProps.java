package com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.phoneauth;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class PhoneValidateProps implements Serializable {

    @SerializedName("timeout")
    public final Long timeout;

    @SerializedName("timeout_text")
    public final String timeoutText;

    @SerializedName("timeout_toast")
    public final String timeoutToast;

    public final PhoneValidateProps copy(Long l, String str, String str2) {
        return new PhoneValidateProps(l, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PhoneValidateProps)) {
            return false;
        }
        PhoneValidateProps phoneValidateProps = (PhoneValidateProps) obj;
        return Intrinsics.areEqual(this.timeout, phoneValidateProps.timeout) && Intrinsics.areEqual(this.timeoutToast, phoneValidateProps.timeoutToast) && Intrinsics.areEqual(this.timeoutText, phoneValidateProps.timeoutText);
    }

    public int hashCode() {
        Long l = this.timeout;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.timeoutToast;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.timeoutText;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PhoneValidateProps(timeout=");
        sb.append(this.timeout);
        sb.append(", timeoutToast=");
        sb.append(this.timeoutToast);
        sb.append(", timeoutText=");
        sb.append(this.timeoutText);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getTimeout() {
        return this.timeout;
    }

    public final String getTimeoutText() {
        return this.timeoutText;
    }

    public final String getTimeoutToast() {
        return this.timeoutToast;
    }

    public PhoneValidateProps() {
        this(null, null, null);
    }

    public PhoneValidateProps(Long l, String str, String str2) {
        this.timeout = l;
        this.timeoutToast = str;
        this.timeoutText = str2;
    }
}
