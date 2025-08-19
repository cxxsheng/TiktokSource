package com.ss.android.ugc.aweme.horizon.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("AWEPhotosShowBlurhash")
/* loaded from: classes28.dex */
public final class PhotosBlurHashAB {

    @Group(isDefault = true, value = "线上，不优化")
    public static final BlurHashConfig LIZ = new BlurHashConfig(false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(436));

    public static final class BlurHashConfig {

        @SerializedName("calculate_by_blurhash")
        public final boolean calculateByBlurHash;

        @SerializedName("enable")
        public final boolean enable;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.enable), Boolean.valueOf(this.calculateByBlurHash)};
        }

        public final BlurHashConfig copy(boolean z, boolean z2) {
            return new BlurHashConfig(z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof BlurHashConfig) {
                return CheckNpe.checkEqual(((BlurHashConfig) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("PhotosBlurHashAB$BlurHashConfig:%s,%s", getObjects());
        }

        public final boolean getCalculateByBlurHash() {
            return this.calculateByBlurHash;
        }

        public final boolean getEnable() {
            return this.enable;
        }

        public BlurHashConfig() {
            this(false, false);
        }

        public BlurHashConfig(boolean z, boolean z2) {
            this.enable = z;
            this.calculateByBlurHash = z2;
        }
    }
}
