package com.ss.android.ugc.aweme.account.service;

import X.AbstractC799030VFy;
import X.C0V0J;
import X.C0VLQ;
import X.C400101aG;
import X.C795230V1i;
import X.C801500VPl;
import X.InterfaceC793790UyE;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.utils.AccountCommonKeva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class VcdService implements InterfaceC793790UyE {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy((VcdService$passportApi$2) new Function0<C0V0J>() { // from class: com.ss.android.ugc.aweme.account.service.VcdService$passportApi$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C0V0J invoke() {
            AccountProxyService.get().tryInit();
            return BDAccountDelegate.createBDAccountApi(AppContextManager.INSTANCE.getApplicationContext());
        }
    });

    static {
        new Object() { // from class: X.0VLR
        };
    }

    public final boolean LIZIZ() {
        AccountCommonKeva.LIZ.getClass();
        if (!((Boolean) AccountCommonKeva.LIZLLL.LIZIZ(AccountCommonKeva.LIZIZ[0])).booleanValue() || !C795230V1i.LIZ) {
            return false;
        }
        return true;
    }

    public final void LIZJ() {
        AccountCommonKeva.LIZ.getClass();
        AccountCommonKeva.LIZLLL.LIZJ(AccountCommonKeva.LIZIZ[0], Boolean.TRUE);
    }

    public final void LIZ(final Function1<? super C801500VPl, Unit> onSuccess, final Function1<? super Integer, Unit> onFailure) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        AccountProxyService.vcdService().getClass();
        if (!C400101aG.LIZIZ()) {
            onFailure.invoke(-4);
            return;
        }
        Object value = this.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((C0VLQ) value).LIZ(new AbstractC799030VFy() { // from class: X.0VLP
            @Override // X.AbstractC795540V2n
            public final void LJFF(BaseApiResponse baseApiResponse) {
                C810030VjK c810030VjK;
                C799020VFx c799020VFx = (C799020VFx) baseApiResponse;
                if (c799020VFx == null) {
                    onFailure.invoke(-1);
                    return;
                }
                if (!c799020VFx.success) {
                    onFailure.invoke(-2);
                    return;
                }
                if (c799020VFx.LIZ != null && (c810030VjK = c799020VFx.LIZIZ) != null) {
                    Function1<C801500VPl, Unit> function1 = onSuccess;
                    Intrinsics.checkNotNull(c810030VjK, "null cannot be cast to non-null type com.ss.android.account.BDAccountUserEntity");
                    function1.invoke(C0VQS.LIZ(c810030VjK));
                    return;
                }
                onFailure.invoke(-3);
            }

            @Override // X.AbstractC795540V2n
            public final void LIZLLL(BaseApiResponse baseApiResponse, int i) {
                onFailure.invoke(Integer.valueOf(i));
            }
        });
    }
}
