package com.ss.android.ugc.aweme.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;

@ABKey("edit_auto_load_music_use_recom_config")
/* loaded from: classes10.dex */
public final class EditAutoLoadMusicUseRecomConfig {
    public static final EditAutoLoadMusicUseRecomConfig LIZ = new EditAutoLoadMusicUseRecomConfig();

    @Group(isDefault = true)
    public static final Config LIZIZ = new Config(false, false, false, false, false, 2.0f, false, 0.0f);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(6));

    public static final class Config {

        @SerializedName("enable_use_recom")
        public final boolean LIZ;

        @SerializedName("enable_use_recom_for_single_photo")
        public final boolean LIZIZ;

        @SerializedName("enable_use_recom_for_multi_photos")
        public final boolean LIZJ;

        @SerializedName("enable_use_recom_for_photo_and_video_mix")
        public final boolean LIZLLL;

        @SerializedName("should_set_max_waiting_time_for_frame_extract")
        public final boolean LJ;

        @SerializedName("max_waiting_time_for_frame_extract")
        public final float LJFF;

        @SerializedName("should_preload_music_without_recom")
        public final boolean LJI;

        @SerializedName("max_waiting_time_for_preload_music")
        public final float LJII;

        public final Object[] LIZ() {
            return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Float.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Float.valueOf(this.LJII)};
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
            return CheckNpe.toStringFormat("EditAutoLoadMusicUseRecomConfig$Config:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
        }

        public final boolean getEnable() {
            return this.LIZ;
        }

        public final boolean getEnableMultiImage() {
            return this.LIZJ;
        }

        public final boolean getEnablePhotoAndVideoMix() {
            return this.LIZLLL;
        }

        public final boolean getEnableSingleImage() {
            return this.LIZIZ;
        }

        public final float getMaxWaitingTimeForFrameExtract() {
            return this.LJFF;
        }

        public final float getMaxWaitingTimeForPreloadMusic() {
            return this.LJII;
        }

        public final boolean getShouldPreloadMusicWithoutRecom() {
            return this.LJI;
        }

        public final boolean getShouldSetMaxWaitingTimeForFrameExtract() {
            return this.LJ;
        }

        public Config() {
            this(false, false, false, false, false, 2.0f, false, 0.0f);
        }

        public Config(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, float f, boolean z6, float f2) {
            this.LIZ = z;
            this.LIZIZ = z2;
            this.LIZJ = z3;
            this.LIZLLL = z4;
            this.LJ = z5;
            this.LJFF = f;
            this.LJI = z6;
            this.LJII = f2;
        }
    }

    public static final Config getValue() {
        return (Config) LIZJ.getValue();
    }
}
