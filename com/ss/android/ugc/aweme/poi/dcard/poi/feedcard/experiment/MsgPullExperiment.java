package com.ss.android.ugc.aweme.poi.dcard.poi.feedcard.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("nearby_reaching_poi_msg_pull_experiment")
/* loaded from: classes17.dex */
public final class MsgPullExperiment {

    @Group(isDefault = true, value = "默认配置")
    public static final Config LIZ = new Config(false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(796));

    public static final class Config {

        @SerializedName("check_byte_sync_init")
        public final boolean checkByteSyncInit;

        @SerializedName("is_enable")
        public final boolean isEnable;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.isEnable), Boolean.valueOf(this.checkByteSyncInit)};
        }

        public final Config copy(boolean z, boolean z2) {
            return new Config(z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Config) {
                return CheckNpe.checkEqual(((Config) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("MsgPullExperiment$Config:%s,%s", getObjects());
        }

        public final boolean getCheckByteSyncInit() {
            return this.checkByteSyncInit;
        }

        public final boolean isEnable() {
            return this.isEnable;
        }

        public Config() {
            this(false, false);
        }

        public Config(boolean z, boolean z2) {
            this.isEnable = z;
            this.checkByteSyncInit = z2;
        }
    }
}
