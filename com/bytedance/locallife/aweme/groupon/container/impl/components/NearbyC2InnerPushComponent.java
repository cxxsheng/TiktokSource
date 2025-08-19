package com.bytedance.locallife.aweme.groupon.container.impl.components;

import X.AbstractC981210bX2;
import X.C1009730cH2;
import X.C507180Jo1;
import X.C976230bP0;
import X.C977960bRn;
import X.C978310bSM;
import X.C978320bSN;
import X.C978570bSm;
import X.C978920bTL;
import X.C979490bUG;
import X.C980830bWQ;
import X.C981220bX3;
import X.InterfaceC973680bKt;
import X.InterfaceC978330bSO;
import X.InterfaceC980940bWb;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.bizmodule.common.innerpush.model.GrouponInnerPushStruct;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2InnerPushComponent extends AbstractC981210bX2 {
    public final C1009730cH2 i;
    public Disposable j;

    public final void LJIL() {
        C979490bUG.LIZ(new C978570bSm("inner_push", "common_inner_push", false), this.e);
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onDestroy() {
        Disposable disposable;
        Disposable disposable2 = this.j;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.j) != null) {
            disposable.dispose();
        }
        this.i.LJIIIZ();
    }

    public final boolean LJIIZILJ() {
        if (!C980830bWQ.LIZJ(this.e) && !this.g) {
            return false;
        }
        InterfaceC978330bSO interfaceC978330bSO = (InterfaceC978330bSO) this.b.nM(InterfaceC978330bSO.class);
        if (interfaceC978330bSO != null && interfaceC978330bSO.Go0()) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onCreate() {
        MutableLiveData<Map<String, Object>> mutableLiveData;
        MutableLiveData<C978310bSM> mutableLiveData2;
        if (C978920bTL.LIZJ(this.c)) {
            C977960bRn c977960bRnLIZ = C976230bP0.LIZ(this.c);
            if (c977960bRnLIZ != null && (mutableLiveData2 = c977960bRnLIZ.k) != null) {
                mutableLiveData2.observe(this.c, new C507180Jo1(new ALambdaS907S0100000_23(this, 126)));
            }
            C977960bRn c977960bRnLIZ2 = C976230bP0.LIZ(this.c);
            if (c977960bRnLIZ2 != null && (mutableLiveData = c977960bRnLIZ2.l) != null) {
                mutableLiveData.observe(this.c, new C507180Jo1(new ALambdaS907S0100000_23(this, 128)));
            }
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void LIZIZ(C981220bX3 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.LIZIZ(params);
        this.i.LJIIIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2InnerPushComponent(InterfaceC973680bKt nearbyC2Context, InterfaceC980940bWb pageAbility) {
        super(nearbyC2Context, pageAbility);
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        this.i = new C1009730cH2();
    }

    public final void LJIJ(C978310bSM c978310bSM, GrouponInnerPushStruct grouponInnerPushStruct, String str) {
        C978320bSN.LIZ(this.e, c978310bSM.LIZIZ, "click", grouponInnerPushStruct.getModuleType(), str);
    }

    public final boolean LJIJJLI(C978310bSM c978310bSM, GrouponInnerPushStruct grouponInnerPushStruct, String str) {
        C978320bSN.LIZIZ(this.e, c978310bSM.LIZIZ, "click", grouponInnerPushStruct.getModuleType(), null);
        if (str != null && str.length() != 0) {
            return false;
        }
        LJIJ(c978310bSM, grouponInnerPushStruct, "half_data_empty");
        return true;
    }
}
