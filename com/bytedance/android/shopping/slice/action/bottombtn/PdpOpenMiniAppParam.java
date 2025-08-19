package com.bytedance.android.shopping.slice.action.bottombtn;

import X.C328010Cmi;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PdpOpenMiniAppParam implements Serializable {
    public static final C328010Cmi Companion = new Object() { // from class: X.0Cmi
    };

    @SerializedName("small_app_url")
    public final String smallAppUrl;

    public final PdpOpenMiniAppParam copy(String str) {
        return new PdpOpenMiniAppParam(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PdpOpenMiniAppParam) && Intrinsics.areEqual(this.smallAppUrl, ((PdpOpenMiniAppParam) obj).smallAppUrl);
    }

    public int hashCode() {
        String str = this.smallAppUrl;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PdpOpenMiniAppParam(smallAppUrl=");
        sb.append(this.smallAppUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getSmallAppUrl() {
        return this.smallAppUrl;
    }

    public PdpOpenMiniAppParam() {
        this(null);
    }

    public PdpOpenMiniAppParam(String str) {
        this.smallAppUrl = str;
    }
}
