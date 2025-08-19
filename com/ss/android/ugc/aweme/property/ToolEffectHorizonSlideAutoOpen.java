package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

@ABKey("tool_effect_horizon_slide_auto_open")
/* loaded from: classes9.dex */
public final class ToolEffectHorizonSlideAutoOpen {

    @Group(isDefault = true, value = "默认：线上")
    public static final Config LIZ = new Config(false, CollectionsKt__CollectionsKt.emptyList());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(368));

    public static final class Config {

        @SerializedName("enable")
        public final boolean enable;

        @SerializedName("shootway_list")
        public final List<String> shootWayList;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.enable), this.shootWayList};
        }

        public final Config copy(boolean z, List<String> shootWayList) {
            Intrinsics.checkNotNullParameter(shootWayList, "shootWayList");
            return new Config(z, shootWayList);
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
            return CheckNpe.toStringFormat("ToolEffectHorizonSlideAutoOpen$Config:%s,%s", getObjects());
        }

        public final boolean getEnable() {
            return this.enable;
        }

        public final List<String> getShootWayList() {
            return this.shootWayList;
        }

        public Config() {
            this(false, CollectionsKt__CollectionsKt.emptyList());
        }

        public Config(boolean z, List<String> shootWayList) {
            Intrinsics.checkNotNullParameter(shootWayList, "shootWayList");
            this.enable = z;
            this.shootWayList = shootWayList;
        }
    }
}
