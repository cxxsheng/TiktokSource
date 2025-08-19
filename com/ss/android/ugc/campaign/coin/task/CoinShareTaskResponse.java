package com.ss.android.ugc.campaign.coin.task;

import X.C1102720eh1;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.campaign.api.coin.bean.CoinReplaceTaskData;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class CoinShareTaskResponse {

    @SerializedName("data")
    public final CoinReplaceTaskData LIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final C1102720eh1 LIZIZ;

    @SerializedName("status_code")
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoinShareTaskResponse)) {
            return false;
        }
        CoinShareTaskResponse coinShareTaskResponse = (CoinShareTaskResponse) obj;
        return Intrinsics.areEqual(this.LIZ, coinShareTaskResponse.LIZ) && Intrinsics.areEqual(this.LIZIZ, coinShareTaskResponse.LIZIZ) && Intrinsics.areEqual(this.LIZJ, coinShareTaskResponse.LIZJ);
    }

    public final int hashCode() {
        CoinReplaceTaskData coinReplaceTaskData = this.LIZ;
        int iHashCode = (coinReplaceTaskData == null ? 0 : coinReplaceTaskData.hashCode()) * 31;
        C1102720eh1 c1102720eh1 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1102720eh1 == null ? 0 : c1102720eh1.hashCode())) * 31;
        Integer num = this.LIZJ;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoinShareTaskResponse(data=");
        sb.append(this.LIZ);
        sb.append(", extra=");
        sb.append(this.LIZIZ);
        sb.append(", statusCode=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final CoinReplaceTaskData getData() {
        return this.LIZ;
    }

    public CoinShareTaskResponse() {
        this(new CoinReplaceTaskData(null, null, null, null, null, null, null, NitaOptAB.OPEN_ALL, null), new C1102720eh1(null, false), 0);
    }

    public CoinShareTaskResponse(CoinReplaceTaskData coinReplaceTaskData, C1102720eh1 c1102720eh1, Integer num) {
        this.LIZ = coinReplaceTaskData;
        this.LIZIZ = c1102720eh1;
        this.LIZJ = num;
    }
}
