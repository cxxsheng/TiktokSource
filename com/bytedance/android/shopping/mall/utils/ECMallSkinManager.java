package com.bytedance.android.shopping.mall.utils;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.shopping.api.mall.IECNativeHomeHost;
import com.bytedance.android.shopping.mall.homepage.component.ECFMiddleware;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECMallSkinManager {
    public final ECFMiddleware LIZ;
    public final List<Function1<Boolean, Unit>> LIZIZ;
    public String LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    public final MutableLiveData<Boolean> LIZIZ() {
        return (MutableLiveData) this.LIZLLL.getValue();
    }

    public final boolean LIZ() {
        IHybridHostService iHybridHostServiceObtainECHostService;
        if (((Boolean) this.LJ.getValue()).booleanValue()) {
            if (!Intrinsics.areEqual(this.LIZ.LJIIJ(), "popup_mall_homepage")) {
                Boolean value = LIZIZ().getValue();
                if (value != null || ((iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService()) != null && (value = Boolean.valueOf(iHybridHostServiceObtainECHostService.getStorageTheme(this.LIZ.LJIIJ()))) != null)) {
                    return value.booleanValue();
                }
                return false;
            }
            return false;
        }
        IECNativeHomeHost iECNativeHomeHost = this.LIZ.LIZJ;
        if (iECNativeHomeHost != null) {
            return iECNativeHomeHost.gD();
        }
        return false;
    }

    public ECMallSkinManager(ECFMiddleware middleware) {
        Intrinsics.checkNotNullParameter(middleware, "middleware");
        this.LIZ = middleware;
        this.LIZIZ = new ArrayList();
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(81));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(371));
    }
}
