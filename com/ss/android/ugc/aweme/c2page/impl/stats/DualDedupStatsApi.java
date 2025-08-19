package com.ss.android.ugc.aweme.c2page.impl.stats;

import X.C08HU;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public interface DualDedupStatsApi {
    public static final Companion LIZ = Companion.LIZ;

    @POST("/aweme/v2/dual/dedup/stats/")
    Call<BaseResponse> uploadDualDedupInfo(@Body C08HU c08hu);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<DualDedupStatsApi> LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS342S0000000_44.get$arr$(256));

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [X.08HU] */
        public static BaseResponse LIZ(final int i, final List dualDedupList) {
            Intrinsics.checkNotNullParameter(dualDedupList, "dualDedupList");
            DualDedupStatsApi value = LIZIZ.getValue();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            BaseResponse baseResponseBody = value.uploadDualDedupInfo(new Object(i, dualDedupList, jCurrentTimeMillis) { // from class: X.08HU

                @SerializedName("tab_type")
                public final int LIZ;

                @SerializedName("dual_dedup_infos")
                public final List<C0ERE> LIZIZ;

                @SerializedName("action_time")
                public final long LIZJ;

                public final Object[] LIZ() {
                    return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Long.valueOf(this.LIZJ)};
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj instanceof C08HU) {
                        return CheckNpe.checkEqual(((C08HU) obj).LIZ(), LIZ());
                    }
                    return false;
                }

                public final int hashCode() {
                    return Objects.hash(LIZ());
                }

                public final String toString() {
                    return CheckNpe.toStringFormat("DualDedupStatsBody:%s,%s,%s", LIZ());
                }

                {
                    Intrinsics.checkNotNullParameter(dualDedupList, "dualDedupList");
                    this.LIZ = i;
                    this.LIZIZ = dualDedupList;
                    this.LIZJ = jCurrentTimeMillis;
                }
            }).execute().body();
            Intrinsics.checkNotNullExpressionValue(baseResponseBody, "body(...)");
            return baseResponseBody;
        }
    }
}
