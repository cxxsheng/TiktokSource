package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@ABKey("xiaoyi_donation_often_watch_config")
/* loaded from: classes33.dex */
public final class XiaoyiOftenWatchDonationConfig {

    @Group(isDefault = true, value = "often_watch_donation_config")
    public static final OftenWatchConfig LIZ = new OftenWatchConfig(21600000, false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(224));

    public static final class OftenWatchConfig {
        public final boolean enableLoadUpdate;
        public final boolean enableUpdate;
        public final long interval;

        private Object[] getObjects() {
            return new Object[]{Long.valueOf(this.interval), Boolean.valueOf(this.enableLoadUpdate), Boolean.valueOf(this.enableUpdate)};
        }

        public final OftenWatchConfig copy(long j, boolean z, boolean z2) {
            return new OftenWatchConfig(j, z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof OftenWatchConfig) {
                return CheckNpe.checkEqual(((OftenWatchConfig) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("XiaoyiOftenWatchDonationConfig$OftenWatchConfig:%s,%s,%s", getObjects());
        }

        public final boolean getEnableLoadUpdate() {
            return this.enableLoadUpdate;
        }

        public final boolean getEnableUpdate() {
            return this.enableUpdate;
        }

        public final long getInterval() {
            return this.interval;
        }

        public OftenWatchConfig() {
            this(21600000L, false, false);
        }

        public OftenWatchConfig(long j, boolean z, boolean z2) {
            this.interval = j;
            this.enableLoadUpdate = z;
            this.enableUpdate = z2;
        }
    }
}
