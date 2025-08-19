package com.bytedance.ies.xelement;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class XElementInitializerLite {
    public static final Companion Companion = new Companion();
    public static final Lazy<XElementInitializerLite> instance$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(182));
    public XElementConfigLite localConfig;

    public static final class Companion {
        public final XElementInitializerLite getInstance() {
            return XElementInitializerLite.instance$delegate.getValue();
        }
    }

    public final XElementConfigLite getConfig() {
        XElementConfigLite xElementConfigLite = this.localConfig;
        if (xElementConfigLite == null) {
            Intrinsics.throwUninitializedPropertyAccessException("localConfig");
            return null;
        }
        return xElementConfigLite;
    }

    public final void setConfig(XElementConfigLite value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.localConfig = value;
    }
}
