package com.ss.android.ugc.aweme.horizon.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@ABKey("PhotosOptByReviewAB")
/* loaded from: classes18.dex */
public final class PhotosOptByReviewAB {

    @Group(isDefault = true, value = "线上，不优化")
    public static final Config LIZ = new Config(false, false, false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(471));

    public static final class Config {

        @SerializedName("desc_line_opt")
        public final boolean descLineOpt;

        @SerializedName("flow_page_collect_opt")
        public final boolean flowPageCollectOpt;

        @SerializedName("flow_page_out_anim")
        public final boolean flowPageOutAnim;

        @SerializedName("retry_bitmap_opt")
        public final boolean retryBitmapOpt;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.descLineOpt), Boolean.valueOf(this.retryBitmapOpt), Boolean.valueOf(this.flowPageCollectOpt), Boolean.valueOf(this.flowPageOutAnim)};
        }

        public final Config copy(boolean z, boolean z2, boolean z3, boolean z4) {
            return new Config(z, z2, z3, z4);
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
            return CheckNpe.toStringFormat("PhotosOptByReviewAB$Config:%s,%s,%s,%s", getObjects());
        }

        public final boolean getDescLineOpt() {
            return this.descLineOpt;
        }

        public final boolean getFlowPageCollectOpt() {
            return this.flowPageCollectOpt;
        }

        public final boolean getFlowPageOutAnim() {
            return this.flowPageOutAnim;
        }

        public final boolean getRetryBitmapOpt() {
            return this.retryBitmapOpt;
        }

        public Config() {
            this(false, false, false, false);
        }

        public Config(boolean z, boolean z2, boolean z3, boolean z4) {
            this.descLineOpt = z;
            this.retryBitmapOpt = z2;
            this.flowPageCollectOpt = z3;
            this.flowPageOutAnim = z4;
        }
    }

    public static Config LIZ() {
        return (Config) LIZIZ.getValue();
    }
}
