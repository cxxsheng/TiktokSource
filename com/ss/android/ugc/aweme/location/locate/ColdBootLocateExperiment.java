package com.ss.android.ugc.aweme.location.locate;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("location_try_to_locate_after_cold_boot")
/* loaded from: classes21.dex */
public final class ColdBootLocateExperiment {

    @Group(isDefault = true, value = "默认配置（线上）")
    public static final Config LIZ = new Config();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1291));

    public static final class Config {

        @SerializedName("is_enable")
        public final boolean isEnable;

        @SerializedName("need_locate_earlier")
        public final boolean needLocateEarlier;

        public final boolean getNeedLocateEarlier() {
            return this.needLocateEarlier;
        }

        public final boolean isEnable() {
            return this.isEnable;
        }
    }
}
