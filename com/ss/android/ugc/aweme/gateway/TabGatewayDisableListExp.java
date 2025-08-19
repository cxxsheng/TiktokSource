package com.ss.android.ugc.aweme.gateway;

import X.C02NZ;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("hp_tab_switch_disable_list")
/* loaded from: classes.dex */
public final class TabGatewayDisableListExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((TabGatewayDisableListExp$value$2) new Function0<List<? extends Map<?, ?>>>() { // from class: com.ss.android.ugc.aweme.gateway.TabGatewayDisableListExp$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends Map<?, ?>> invoke() {
            ABManager aBManager = ABManager.getInstance();
            Lazy lazy = TabGatewayDisableListExp.LIZ;
            C02NZ c02nz = (C02NZ) aBManager.getValueSafely(true, "hp_tab_switch_disable_list", 31744, C02NZ.class, null);
            if (c02nz != null) {
                return c02nz.LIZ();
            }
            return null;
        }
    });
}
