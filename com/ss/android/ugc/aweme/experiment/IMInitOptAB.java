package com.ss.android.ugc.aweme.experiment;

import X.C1238820iEX;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

@ABKey("im_init_opt_ab")
/* loaded from: classes21.dex */
public final class IMInitOptAB {

    @Group(isDefault = true, value = "默认")
    public static final C1238820iEX LIZ = new C1238820iEX();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(686));

    @JvmStatic
    public static final void LIZIZ() {
        ABManager aBManager = ABManager.getInstance();
        C1238820iEX c1238820iEX = LIZ;
        Object valueSafely = aBManager.getValueSafely(true, "im_init_opt_ab", 31744, C1238820iEX.class, c1238820iEX);
        if (valueSafely == null) {
            valueSafely = c1238820iEX;
        }
        if (Intrinsics.areEqual(c1238820iEX, valueSafely)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("im_init_opt_repo", 0).clear();
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("im_init_opt_repo", 0).storeString("config", GsonProtectorUtils.toJson(GsonUtil.getGson(), valueSafely));
        }
    }

    @JvmStatic
    public static final long LIZ(String scene) {
        Long l;
        Intrinsics.checkNotNullParameter(scene, "scene");
        HashMap<String, Long> mapLIZ = ((C1238820iEX) LIZIZ.getValue()).LIZ();
        if (mapLIZ != null && (l = mapLIZ.get(scene)) != null) {
            return l.longValue();
        }
        return 0L;
    }
}
