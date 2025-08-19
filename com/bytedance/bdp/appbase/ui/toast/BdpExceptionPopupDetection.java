package com.bytedance.bdp.appbase.ui.toast;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;

/* loaded from: classes35.dex */
public final class BdpExceptionPopupDetection {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(204));

    public enum ExceptionModelType {
        MODAL("modal"),
        TOAST("toast");

        public final String type;

        public final String getType() {
            return this.type;
        }

        ExceptionModelType(String str) {
            this.type = str;
        }
    }
}
