package com.ss.android.ugc.aweme.account.service;

import X.C02YY;
import X.C0VIV;
import X.InterfaceC2358611HEi;
import X.InterfaceC2358681HEp;
import X.InterfaceC799770VIu;
import android.os.Bundle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class TelecomCarrierService implements C02YY {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(322));
    public C0VIV LIZIZ;

    public final String LIZIZ() {
        return ((InterfaceC799770VIu) this.LIZ.getValue()).getCarrier();
    }

    public final void LIZ(final InterfaceC2358611HEi callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZIZ = new C0VIV(callback) { // from class: X.1HEh
            public InterfaceC2358611HEi LIZ;

            {
                this.LIZ = callback;
            }

            @Override // X.C0VIV
            public final void LJ(C0V1C c0v1c) {
                String str;
                String str2;
                InterfaceC2358611HEi interfaceC2358611HEi = this.LIZ;
                if (interfaceC2358611HEi != null) {
                    if (c0v1c != null) {
                        str = c0v1c.LIZJ;
                        str2 = c0v1c.LIZLLL;
                    } else {
                        str = null;
                        str2 = null;
                    }
                    interfaceC2358611HEi.onResult("", "", "", str, str2);
                }
                this.LIZ = null;
            }

            @Override // X.C0VIV
            public final void LIZ(Bundle bundle) {
                String string;
                String string2;
                String string3;
                InterfaceC2358611HEi interfaceC2358611HEi = this.LIZ;
                if (interfaceC2358611HEi != null) {
                    if (bundle != null) {
                        string = bundle.getString("access_token");
                        string2 = bundle.getString("carrier_from");
                        string3 = bundle.getString("carrier_app_id");
                    } else {
                        string = null;
                        string2 = null;
                        string3 = null;
                    }
                    interfaceC2358611HEi.onResult(string, string2, string3, "0", "");
                }
                this.LIZ = null;
            }
        };
        ((InterfaceC799770VIu) this.LIZ.getValue()).LJ(this.LIZIZ);
    }

    public final void LIZJ(final InterfaceC2358681HEp callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZIZ = new C0VIV(callback) { // from class: X.1HEm
            public InterfaceC2358681HEp LIZ;

            {
                this.LIZ = callback;
            }

            @Override // X.C0VIV
            public final void LIZ(Bundle bundle) {
                String string;
                InterfaceC2358681HEp interfaceC2358681HEp = this.LIZ;
                if (interfaceC2358681HEp != null) {
                    if (bundle != null) {
                        string = bundle.getString("security_phone");
                    } else {
                        string = null;
                    }
                    interfaceC2358681HEp.onResult(string, "0", "");
                }
                this.LIZ = null;
            }

            @Override // X.C0VIV
            public final void LJ(C0V1C c0v1c) {
                String str;
                String str2;
                InterfaceC2358681HEp interfaceC2358681HEp = this.LIZ;
                if (interfaceC2358681HEp != null) {
                    if (c0v1c != null) {
                        str = c0v1c.LIZJ;
                        str2 = c0v1c.LIZLLL;
                    } else {
                        str = null;
                        str2 = null;
                    }
                    interfaceC2358681HEp.onResult("", str, str2);
                }
                this.LIZ = null;
            }
        };
        ((InterfaceC799770VIu) this.LIZ.getValue()).LJI(this.LIZIZ);
    }
}
