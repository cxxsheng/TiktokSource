package com.bytedance.android.livesdk.livecommerce.network.response;

import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECEditCartResponse extends ECApiData implements Serializable {

    @SerializedName("data")
    public final ECEditCartData editCartData;

    public final ECEditCartResponse copy(ECEditCartData eCEditCartData) {
        return new ECEditCartResponse(eCEditCartData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ECEditCartResponse) && Intrinsics.areEqual(this.editCartData, ((ECEditCartResponse) obj).editCartData);
    }

    public int hashCode() {
        ECEditCartData eCEditCartData = this.editCartData;
        if (eCEditCartData == null) {
            return 0;
        }
        return eCEditCartData.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECEditCartResponse(editCartData=");
        sb.append(this.editCartData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECEditCartData getEditCartData() {
        return this.editCartData;
    }

    public ECEditCartResponse() {
        this(null);
    }

    public ECEditCartResponse(ECEditCartData eCEditCartData) {
        this.editCartData = eCEditCartData;
    }
}
