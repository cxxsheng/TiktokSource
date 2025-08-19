package com.ss.android.ugc.aweme.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;

@ABKey("edit_auto_load_music_use_local_cloud_config")
/* loaded from: classes10.dex */
public final class EditAutoLoadMusicUseLocalCloudConfig {

    @Group(isDefault = true)
    public static final Config LIZ = new Config(false, false, 1.5f, 1.5f, true, true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(5));

    public static final class Config {

        @SerializedName("enable_use_local_feature")
        public final boolean LIZ;

        @SerializedName("enable_use_cloud_feature")
        public final boolean LIZIZ;

        @SerializedName("max_waiting_time_for_local_feature")
        public final float LIZJ;

        @SerializedName("max_waiting_time_for_cloud_feature")
        public final float LIZLLL;

        @SerializedName("use_album_preload")
        public final boolean LJ;

        @SerializedName("preload_for_first_time")
        public final boolean LJFF;

        public final Object[] LIZ() {
            return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Config) {
                return CheckNpe.checkEqual(((Config) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("EditAutoLoadMusicUseLocalCloudConfig$Config:%s,%s,%s,%s,%s,%s", LIZ());
        }

        public final boolean LIZIZ() {
            return this.LJFF;
        }

        public final boolean LIZJ() {
            return this.LJ;
        }

        public final float getMaxWaitingTimeForCloudFeature() {
            return this.LIZLLL;
        }

        public final float getMaxWaitingTimeForLocalFeature() {
            return this.LIZJ;
        }

        public final boolean getUseCloudFeature() {
            return this.LIZIZ;
        }

        public final boolean getUseLocalFeature() {
            return this.LIZ;
        }

        public Config() {
            this(false, false, 1.5f, 1.5f, true, true);
        }

        public Config(boolean z, boolean z2, float f, float f2, boolean z3, boolean z4) {
            this.LIZ = z;
            this.LIZIZ = z2;
            this.LIZJ = f;
            this.LIZLLL = f2;
            this.LJ = z3;
            this.LJFF = z4;
        }
    }

    public static final Config LIZ() {
        return (Config) LIZIZ.getValue();
    }
}
