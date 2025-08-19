package com.bytedance.android.livesdkapi.depend.model.live;

import X.C923480a1v;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ECPreviewExtendAreaExtra implements Serializable {

    @SerializedName("ecom")
    public final C923480a1v ecom;

    public final ECPreviewExtendAreaExtra copy(C923480a1v c923480a1v) {
        return new ECPreviewExtendAreaExtra(c923480a1v);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ECPreviewExtendAreaExtra) && Intrinsics.areEqual(this.ecom, ((ECPreviewExtendAreaExtra) obj).ecom);
    }

    public int hashCode() {
        C923480a1v c923480a1v = this.ecom;
        if (c923480a1v == null) {
            return 0;
        }
        return c923480a1v.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECPreviewExtendAreaExtra(ecom=");
        sb.append(this.ecom);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C923480a1v getEcom() {
        return this.ecom;
    }

    public ECPreviewExtendAreaExtra() {
        this(null);
    }

    public ECPreviewExtendAreaExtra(C923480a1v c923480a1v) {
        this.ecom = c923480a1v;
    }
}
