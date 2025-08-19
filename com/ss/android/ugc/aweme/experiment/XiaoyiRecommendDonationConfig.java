package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("xiaoyi_donation_recommend_config")
/* loaded from: classes36.dex */
public final class XiaoyiRecommendDonationConfig {

    @Group(isDefault = true, value = "recommend_donation_config")
    public static final RecommendConfig LIZ = new RecommendConfig(21600000, 1, 8);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(333));

    public static final class RecommendConfig {
        public final long interval;
        public final int itemNumber;
        public final int pullType;

        private Object[] getObjects() {
            return new Object[]{Long.valueOf(this.interval), Integer.valueOf(this.itemNumber), Integer.valueOf(this.pullType)};
        }

        public final RecommendConfig copy(long j, int i, int i2) {
            return new RecommendConfig(j, i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof RecommendConfig) {
                return CheckNpe.checkEqual(((RecommendConfig) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("XiaoyiRecommendDonationConfig$RecommendConfig:%s,%s,%s", getObjects());
        }

        public final long getInterval() {
            return this.interval;
        }

        public final int getItemNumber() {
            return this.itemNumber;
        }

        public final int getPullType() {
            return this.pullType;
        }

        public RecommendConfig() {
            this(21600000L, 1, 8);
        }

        public RecommendConfig(long j, int i, int i2) {
            this.interval = j;
            this.itemNumber = i;
            this.pullType = i2;
        }
    }
}
