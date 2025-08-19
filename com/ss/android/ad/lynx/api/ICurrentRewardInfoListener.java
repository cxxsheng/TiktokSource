package com.ss.android.ad.lynx.api;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public interface ICurrentRewardInfoListener {

    public static final class CurrentRewardInfoResult {
        public final Integer LIZ = null;
        public final String LIZIZ = "金币";
        public final String LIZJ = null;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CurrentRewardInfoResult)) {
                return false;
            }
            CurrentRewardInfoResult currentRewardInfoResult = (CurrentRewardInfoResult) obj;
            return Intrinsics.areEqual(this.LIZ, currentRewardInfoResult.LIZ) && Intrinsics.areEqual(this.LIZIZ, currentRewardInfoResult.LIZIZ) && Intrinsics.areEqual(this.LIZJ, currentRewardInfoResult.LIZJ);
        }

        public final int hashCode() {
            Integer num = this.LIZ;
            int iHashCode = (((num == null ? 0 : num.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
            String str = this.LIZJ;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CurrentRewardInfoResult(amount=");
            sb.append(this.LIZ);
            sb.append(", unit=");
            sb.append(this.LIZIZ);
            sb.append(", stayTitle=");
            sb.append(this.LIZJ);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Integer getAmount() {
            return this.LIZ;
        }

        public final String getStayTitle() {
            return this.LIZJ;
        }

        public final String getUnit() {
            return this.LIZIZ;
        }
    }
}
