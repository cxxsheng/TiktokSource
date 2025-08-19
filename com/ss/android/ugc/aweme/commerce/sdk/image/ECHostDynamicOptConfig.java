package com.ss.android.ugc.aweme.commerce.sdk.image;

import X.InterfaceC1884030z1C;
import com.bytedance.ies.abmock.ABManager;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class ECHostDynamicOptConfig implements InterfaceC1884030z1C {
    public static final ECHostDynamicOptConfig LIZ = new ECHostDynamicOptConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ECHostDynamicOptConfig$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.image.ECHostDynamicOptConfig$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            if (ABManager.getInstance().getIntValue(true, "ec_image_multi_hosts_opt_enable", 31744, 0) != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });

    @Override // X.InterfaceC1884030z1C
    public final Map<String, String> LIZIZ() {
        ECHostDynamicOptService.a.getClass();
        return ECHostDynamicOptService.d;
    }

    @Override // X.InterfaceC1884030z1C
    public final Map<String, String[]> LIZJ() {
        ECHostDynamicOptService.a.getClass();
        return ECHostDynamicOptService.c;
    }

    @Override // X.InterfaceC1884030z1C
    public final boolean getEnable() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    @Override // X.InterfaceC1884030z1C
    public final String LIZ(String domain) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        ECHostDynamicOptService.a.getClass();
        return ECHostDynamicOptService.LIZJ(domain);
    }
}
