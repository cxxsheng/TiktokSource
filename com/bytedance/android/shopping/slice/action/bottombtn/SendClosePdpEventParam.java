package com.bytedance.android.shopping.slice.action.bottombtn;

import X.C328030Cmk;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SendClosePdpEventParam implements Serializable {
    public static final C328030Cmk Companion = new Object() { // from class: X.0Cmk
    };

    @SerializedName("lynx_url")
    public final String lynxUrl;

    public final SendClosePdpEventParam copy(String str) {
        return new SendClosePdpEventParam(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SendClosePdpEventParam) && Intrinsics.areEqual(this.lynxUrl, ((SendClosePdpEventParam) obj).lynxUrl);
    }

    public int hashCode() {
        String str = this.lynxUrl;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SendClosePdpEventParam(lynxUrl=");
        sb.append(this.lynxUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getLynxUrl() {
        return this.lynxUrl;
    }

    public SendClosePdpEventParam() {
        this(null);
    }

    public SendClosePdpEventParam(String str) {
        this.lynxUrl = str;
    }
}
