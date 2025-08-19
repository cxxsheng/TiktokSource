package com.bytedance.ies.ugc.aweme.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

@ABKey("flow_page_back_gesture_config")
/* loaded from: classes28.dex */
public final class FlowPageBackGestureConfig {

    @Group(isDefault = true)
    public static final EnableCondition[] LIZ = new EnableCondition[0];
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(16));

    public static final class EnableCondition {

        @SerializedName("enter_from")
        public final String enterFrom;

        @SerializedName("enter_method")
        public final String enterMethod;

        public final String getEnterFrom() {
            return this.enterFrom;
        }

        public final String getEnterMethod() {
            return this.enterMethod;
        }

        public EnableCondition(String enterFrom, String enterMethod) {
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            this.enterFrom = enterFrom;
            this.enterMethod = enterMethod;
        }
    }

    public static boolean LIZ(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        for (EnableCondition enableCondition : (EnableCondition[]) LIZIZ.getValue()) {
            if (Intrinsics.areEqual(enableCondition.getEnterFrom(), str) && Intrinsics.areEqual(enableCondition.getEnterMethod(), str2)) {
                return true;
            }
        }
        return false;
    }
}
