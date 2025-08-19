package com.ss.android.ugc.aweme.experiment;

import com.bytedance.keva.Keva;
import com.ss.android.portrait.api.PortraitCenterService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;

/* loaded from: classes47.dex */
public final class Dex2oatPortraitConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(317));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(91));

    public static void LIZ(PortraitCenterService portraitCenterService, String str) {
        String str2 = (String) ArraysKt___ArraysKt.getOrNull((Object[]) LIZIZ.getValue(), 0);
        if (str2 == null) {
            str2 = "client.dex2oat_portrait_static";
        }
        ((Keva) LIZ.getValue()).storeInt(str, PortraitCenterService.LJIIIIZZ(portraitCenterService, str2, str, -1, null, 24));
    }
}
