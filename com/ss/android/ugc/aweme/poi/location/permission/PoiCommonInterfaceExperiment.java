package com.ss.android.ugc.aweme.poi.location.permission;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

@ABKey("poi_use_location_permission_common_interface")
/* loaded from: classes33.dex */
public final class PoiCommonInterfaceExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(492));

    @Group(isDefault = true, value = "v1（对照组，线上版）")
    public static final AbParams LIZIZ = new AbParams(Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE);

    public static final class AbParams implements Serializable {

        @SerializedName("enable")
        public final Boolean enable;

        @SerializedName("use_bottom_bar")
        public final Boolean useBottomBar;

        @SerializedName("use_bottom_dialog")
        public final Boolean useBottomDialog;

        @SerializedName("use_embedded_tip")
        public final Boolean useEmbeddedTip;

        public final AbParams copy(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4) {
            return new AbParams(bool, bool2, bool3, bool4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AbParams)) {
                return false;
            }
            AbParams abParams = (AbParams) obj;
            return Intrinsics.areEqual(this.enable, abParams.enable) && Intrinsics.areEqual(this.useBottomDialog, abParams.useBottomDialog) && Intrinsics.areEqual(this.useEmbeddedTip, abParams.useEmbeddedTip) && Intrinsics.areEqual(this.useBottomBar, abParams.useBottomBar);
        }

        public int hashCode() {
            Boolean bool = this.enable;
            int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            Boolean bool2 = this.useBottomDialog;
            int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            Boolean bool3 = this.useEmbeddedTip;
            int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
            Boolean bool4 = this.useBottomBar;
            return iHashCode3 + (bool4 != null ? bool4.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AbParams(enable=");
            sb.append(this.enable);
            sb.append(", useBottomDialog=");
            sb.append(this.useBottomDialog);
            sb.append(", useEmbeddedTip=");
            sb.append(this.useEmbeddedTip);
            sb.append(", useBottomBar=");
            sb.append(this.useBottomBar);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Boolean getEnable() {
            return this.enable;
        }

        public final Boolean getUseBottomBar() {
            return this.useBottomBar;
        }

        public final Boolean getUseBottomDialog() {
            return this.useBottomDialog;
        }

        public final Boolean getUseEmbeddedTip() {
            return this.useEmbeddedTip;
        }

        public AbParams() {
            this(Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE);
        }

        public AbParams(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4) {
            this.enable = bool;
            this.useBottomDialog = bool2;
            this.useEmbeddedTip = bool3;
            this.useBottomBar = bool4;
        }
    }

    public static boolean LIZ() {
        AbParams abParams = (AbParams) LIZ.getValue();
        if (abParams != null) {
            return Intrinsics.areEqual(abParams.getEnable(), Boolean.TRUE);
        }
        return false;
    }

    public static boolean LIZIZ() {
        AbParams abParams;
        if (!LIZ() || (abParams = (AbParams) LIZ.getValue()) == null || !Intrinsics.areEqual(abParams.getUseBottomDialog(), Boolean.TRUE)) {
            return false;
        }
        return true;
    }
}
