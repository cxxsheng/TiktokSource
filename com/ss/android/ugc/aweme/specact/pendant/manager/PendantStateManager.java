package com.ss.android.ugc.aweme.specact.pendant.manager;

import X.AbstractC2310721FQd;
import X.C1FQF;
import X.C1FQT;
import X.C2310741FQf;
import X.C2310751FQg;
import X.C2310761FQh;
import X.C2310771FQi;
import X.InterfaceC2310731FQe;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.specact.pendant.manager.PendantStateManager;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class PendantStateManager {
    public final boolean LIZ;
    public final MutableLiveData<InterfaceC2310731FQe> LIZIZ;
    public boolean LIZJ;
    public final C1FQT LIZLLL;
    public final Function1<Long, Unit> LJ;

    public final AbstractC2310721FQd LIZ(InterfaceC2310731FQe interfaceC2310731FQe) {
        if (interfaceC2310731FQe instanceof C2310751FQg) {
            final long j = ((AbstractC2310721FQd) interfaceC2310731FQe).LIZIZ;
            AbstractC2310721FQd abstractC2310721FQd = new AbstractC2310721FQd(j) { // from class: X.1FQg
                @Override // X.AbstractC2310721FQd, X.InterfaceC2310731FQe
                public final int state() {
                    return 1;
                }
            };
            abstractC2310721FQd.LIZ = this.LIZJ;
            return abstractC2310721FQd;
        }
        if (interfaceC2310731FQe instanceof C2310741FQf) {
            C2310741FQf c2310741FQf = new C2310741FQf();
            c2310741FQf.LIZ = this.LIZJ;
            return c2310741FQf;
        }
        if (interfaceC2310731FQe instanceof C2310761FQh) {
            C2310761FQh c2310761FQh = new C2310761FQh();
            c2310761FQh.LIZ = this.LIZJ;
            return c2310761FQh;
        }
        C2310771FQi c2310771FQi = new C2310771FQi();
        c2310771FQi.LIZ = this.LIZJ;
        return c2310771FQi;
    }

    public PendantStateManager(boolean z) {
        AbstractC2310721FQd c2310761FQh;
        this.LIZ = z;
        MutableLiveData<InterfaceC2310731FQe> mutableLiveData = new MutableLiveData<>();
        this.LIZIZ = mutableLiveData;
        this.LIZLLL = new C1FQT() { // from class: X.1FQU
            @Override // X.C1FQT
            public final void LIZ() {
            }

            @Override // X.C1FQT
            public final void LIZLLL(Aweme aweme) {
            }

            @Override // X.C1FQT
            public final void LIZIZ() {
                PendantStateManager pendantStateManager = this.a;
                pendantStateManager.LIZJ = true;
                MutableLiveData<InterfaceC2310731FQe> mutableLiveData2 = pendantStateManager.LIZIZ;
                InterfaceC2310731FQe value = mutableLiveData2.getValue();
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.ss.android.ugc.aweme.specact.pendant.IPendantState");
                mutableLiveData2.setValue(pendantStateManager.LIZ(value));
            }

            @Override // X.C1FQT
            public final void LIZJ() {
                PendantStateManager pendantStateManager = this.a;
                pendantStateManager.LIZJ = false;
                MutableLiveData<InterfaceC2310731FQe> mutableLiveData2 = pendantStateManager.LIZIZ;
                InterfaceC2310731FQe value = mutableLiveData2.getValue();
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.ss.android.ugc.aweme.specact.pendant.IPendantState");
                mutableLiveData2.setValue(pendantStateManager.LIZ(value));
            }

            @Override // X.C1FQT
            public final void onFinish() {
                PendantStateManager pendantStateManager = this.a;
                MutableLiveData<InterfaceC2310731FQe> mutableLiveData2 = pendantStateManager.LIZIZ;
                C2310741FQf c2310741FQf = new C2310741FQf();
                c2310741FQf.LIZ = pendantStateManager.LIZJ;
                mutableLiveData2.setValue(c2310741FQf);
            }

            @Override // X.C1FQT
            public final void onTick(long j) {
                this.a.LJ.invoke(Long.valueOf(TimeUnit.MILLISECONDS.toSeconds(j) + 1));
            }
        };
        boolean zIsLogin = AccountProxyService.userService().isLogin();
        if (!z) {
            c2310761FQh = new C2310771FQi();
        } else if (zIsLogin) {
            c2310761FQh = new C2310771FQi();
            c2310761FQh.LIZ = this.LIZJ;
        } else {
            c2310761FQh = new C2310761FQh();
            c2310761FQh.LIZ = this.LIZJ;
        }
        mutableLiveData.setValue(c2310761FQh);
        C1FQF.LJFF().LJIIJ(this.LIZLLL);
        this.LJ = new ALambdaS934S0100000_50(this, 228);
    }
}
