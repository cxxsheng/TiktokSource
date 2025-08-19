package com.ss.android.ugc.aweme.commerce.sdk.mall.service;

import X.C01ZB;
import X.C0VYM;
import X.C385001Uv;
import android.webkit.ValueCallback;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.util.ECHybridCookieManager;
import com.ss.android.ugc.aweme.commerce.service.mall.IECMallBootService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ECMallBootService implements IECMallBootService {
    public static volatile ECMallBootService LJI;
    public volatile Boolean LIZIZ;
    public volatile Boolean LIZLLL;
    public volatile boolean LJFF;
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((ECMallBootService$isLoginStateOptEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.service.ECMallBootService$isLoginStateOptEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = C01ZB.LIZ;
            boolean z2 = true;
            if ((!C01ZB.LIZJ || C385001Uv.LJ("ab_repo_cold_boot").LIZJ(2, "ec_mall_legou_login_state_opt", "com/ss/android/ugc/aweme/commerce/sdk/ab/ECMallLegouLoginStateOpt", "ExpGroup1") <= 0) && !C385001Uv.LJ("ab_repo_cold_boot").LIZ("ec_hybrid_login_state_ensure_opt", "com/ss/android/ugc/aweme/commerce/sdk/ab/ECHybridLoginStateEnsureOpt", "ExpGroup1", false)) {
                z2 = false;
            }
            return Boolean.valueOf(z2);
        }
    });
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy((ECMallBootService$isNetworkParamsEnsureOptEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.service.ECMallBootService$isNetworkParamsEnsureOptEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZ("ec_hybrid_network_params_ensure_opt", "com/ss/android/ugc/aweme/commerce/sdk/ab/ECHybridNetworkParamsEnsureOpt", "ExpGroup1", false));
        }
    });

    public static ECMallBootService LJII() {
        if (LJI == null) {
            synchronized (ECMallBootService.class) {
                if (LJI == null) {
                    LJI = new ECMallBootService();
                }
            }
        }
        return LJI;
    }

    public static IECMallBootService LJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IECMallBootService.class, false);
        if (serviceFromMap != null) {
            return (IECMallBootService) serviceFromMap;
        }
        return LJII();
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.mall.IECMallBootService
    public final boolean LIZ() {
        Boolean bool;
        if (((Boolean) this.LIZJ.getValue()).booleanValue() && (bool = this.LIZIZ) != null) {
            return bool.booleanValue();
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.mall.IECMallBootService
    public final boolean LIZIZ() {
        if (((Boolean) this.LJ.getValue()).booleanValue()) {
            Boolean bool = this.LIZLLL;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.mall.IECMallBootService
    public final void LIZLLL() {
        if (!((Boolean) this.LIZJ.getValue()).booleanValue()) {
            this.LIZIZ = Boolean.TRUE;
            return;
        }
        if (this.LJFF) {
            return;
        }
        this.LJFF = true;
        if (this.LIZIZ == null) {
            this.LIZIZ = Boolean.FALSE;
        }
        final IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
        if (iAccountServiceLIZLLL != null) {
            iAccountServiceLIZLLL.addTokenInitListener(new C0VYM() { // from class: X.0WAP
                @Override // X.C0VYM
                public final void onInitComplete() {
                    this.LIZ.LIZIZ = Boolean.TRUE;
                    iAccountServiceLIZLLL.removeTokenInitListener(this);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.mall.IECMallBootService
    public final void LJFF(String str) {
        if (str != null) {
            ECHybridCookieManager.INSTANCE.put(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.mall.IECMallBootService
    public final void LJ(Object obj) {
        boolean z;
        if (!((Boolean) this.LJ.getValue()).booleanValue()) {
            this.LIZLLL = Boolean.TRUE;
            return;
        }
        if (this.LIZLLL == null || Intrinsics.areEqual(this.LIZLLL, Boolean.FALSE)) {
            if (obj != null) {
                z = true;
            } else {
                z = false;
            }
            this.LIZLLL = Boolean.valueOf(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.mall.IECMallBootService
    public final boolean LIZJ(String str, String str2, ValueCallback<Boolean> valueCallback) {
        return ECHybridCookieManager.INSTANCE.handleCookie(str, str2, valueCallback);
    }
}
