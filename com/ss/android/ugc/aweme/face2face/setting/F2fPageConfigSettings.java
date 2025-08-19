package com.ss.android.ugc.aweme.face2face.setting;

import X.C1376950lpK;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;

@SettingsKey("f2f_page_config")
/* loaded from: classes24.dex */
public final class F2fPageConfigSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(276));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(277));

    public static C1376950lpK LIZ() {
        C1376950lpK c1376950lpK = (C1376950lpK) LIZ.getValue();
        if (c1376950lpK == null) {
            return (C1376950lpK) LIZIZ.getValue();
        }
        return c1376950lpK;
    }
}
