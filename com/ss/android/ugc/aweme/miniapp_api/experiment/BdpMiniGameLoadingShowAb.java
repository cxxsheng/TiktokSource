package com.ss.android.ugc.aweme.miniapp_api.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("mp_loading_show_switch")
/* loaded from: classes13.dex */
public final class BdpMiniGameLoadingShowAb {
    public static final BdpMiniGameLoadingShowAb INSTANCE = new BdpMiniGameLoadingShowAb();

    @Group(isDefault = true, value = "default")
    public static final Config DEFAULT = new Config(false, false);
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS317S0000000_19.get$arr$(769));

    @JvmStatic
    public static /* synthetic */ void getValue$annotations() {
    }

    public static final class Config {

        @SerializedName("loading_close_switch")
        public final boolean closeSwitch;

        @SerializedName("loading_morePage_switch")
        public final boolean morePageSwitch;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.morePageSwitch), Boolean.valueOf(this.closeSwitch)};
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
            return CheckNpe.toStringFormat("BdpMiniGameLoadingShowAb$Config:%s,%s", getObjects());
        }

        public final boolean getCloseSwitch() {
            return this.closeSwitch;
        }

        public final boolean getMorePageSwitch() {
            return this.morePageSwitch;
        }

        public Config() {
            this(false, false);
        }

        public Config(boolean z, boolean z2) {
            this.morePageSwitch = z;
            this.closeSwitch = z2;
        }
    }

    public static final Config getValue() {
        return (Config) value$delegate.getValue();
    }
}
