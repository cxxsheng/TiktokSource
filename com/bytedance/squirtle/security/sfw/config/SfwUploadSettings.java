package com.bytedance.squirtle.security.sfw.config;

import X.C1235350i8w;
import X.C1239070iEw;
import X.InterfaceC1239080iEx;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class SfwUploadSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(281));

    public static C1235350i8w LIZ() {
        InterfaceC1239080iEx interfaceC1239080iEx = C1239070iEw.LIZ;
        C1235350i8w c1235350i8w = (C1235350i8w) C1239070iEw.LIZIZ(C1235350i8w.class, "sfw_upload_config");
        if (c1235350i8w == null) {
            return (C1235350i8w) LIZ.getValue();
        }
        return c1235350i8w;
    }
}
