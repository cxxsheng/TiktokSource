package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@ABKey("tool_single_creation_fix_anr")
/* loaded from: classes12.dex */
public final class ToolSingleCreationFixAnr {

    @Group(isDefault = true)
    public static final Config LIZ = new Config(false, false, false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(792));

    public static final class Config {

        @SerializedName("fix_bundle_store_anr")
        public final boolean fixBundleStoreAnr;

        @SerializedName("fix_effect_black_list")
        public final boolean fixEffectBlackList;

        @SerializedName("fix_template_fetch_category_anr")
        public final boolean fixTemplateFetchCategoryAnr;

        @SerializedName("fix_template_log_anr")
        public final boolean fixTemplateLogAnr;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.fixEffectBlackList), Boolean.valueOf(this.fixBundleStoreAnr), Boolean.valueOf(this.fixTemplateLogAnr), Boolean.valueOf(this.fixTemplateFetchCategoryAnr)};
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
            return CheckNpe.toStringFormat("ToolSingleCreationFixAnr$Config:%s,%s,%s,%s", getObjects());
        }

        public final boolean getFixBundleStoreAnr() {
            return this.fixBundleStoreAnr;
        }

        public final boolean getFixEffectBlackList() {
            return this.fixEffectBlackList;
        }

        public final boolean getFixTemplateFetchCategoryAnr() {
            return this.fixTemplateFetchCategoryAnr;
        }

        public final boolean getFixTemplateLogAnr() {
            return this.fixTemplateLogAnr;
        }

        public Config() {
            this(false, false, false, false);
        }

        public Config(boolean z, boolean z2, boolean z3, boolean z4) {
            this.fixEffectBlackList = z;
            this.fixBundleStoreAnr = z2;
            this.fixTemplateLogAnr = z3;
            this.fixTemplateFetchCategoryAnr = z4;
        }
    }
}
