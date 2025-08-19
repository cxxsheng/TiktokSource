package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business;

import X.C0ME3;
import X.C1229680hzn;
import X.C1229730hzs;
import X.C1B8J;
import X.C2207471BLa;
import X.C2207481BLb;
import X.C2207501BLd;
import X.InterfaceC1231840i3H;
import Y.AObjectS182S0100000_46;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2AcViewModel;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2EntryReturnStrongExp;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes42.dex */
public final class C2RecommendEntryArchComponent extends C1B8J implements InterfaceC1231840i3H {
    public CountDownTimer b;
    public Disposable c;
    public final AObjectS182S0100000_46 d = new AObjectS182S0100000_46(this, 31);
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 292));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 293));

    @Override // X.InterfaceC1231840i3H
    public final void LJIIIIZZ(Integer num) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void LJIIJ(Integer num) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageResume(boolean z) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageStop(boolean z) {
    }

    public final C2AcViewModel LJJIIZI() {
        return (C2AcViewModel) this.e.getValue();
    }

    public final void LJJIJ() {
        MutableLiveData<String> mutableLiveData;
        Keva keva = C2207481BLb.LIZ;
        if (C2207481BLb.LJIIIIZZ()) {
            C2207471BLa c2207471BLa = C2207471BLa.LIZ;
            long jCurrentTimeMillis = System.currentTimeMillis();
            c2207471BLa.getClass();
            C2207471BLa.LIZ(jCurrentTimeMillis);
        }
        if (C2EntryReturnStrongExp.LIZ()) {
            C2207501BLd.LIZ.getClass();
            C2207501BLd.LIZJ();
        }
        C2207481BLb.LIZIZ = true;
        C2207481BLb.LJII(System.currentTimeMillis());
        C2207481BLb.LIZ(false);
        C2AcViewModel c2AcViewModelLJJIIZI = LJJIIZI();
        if (c2AcViewModelLJJIIZI != null && (mutableLiveData = c2AcViewModelLJJIIZI.q) != null) {
            IMExtKt.setValueSafely(mutableLiveData, "");
        }
    }

    public final void LJJIIJZLJL(int i) {
        boolean z;
        C2AcViewModel c2AcViewModelLJJIIZI = LJJIIZI();
        boolean z2 = false;
        if (c2AcViewModelLJJIIZI != null) {
            z = c2AcViewModelLJJIIZI.f8791t;
        } else {
            z = false;
        }
        C2AcViewModel c2AcViewModelLJJIIZI2 = LJJIIZI();
        if (c2AcViewModelLJJIIZI2 != null) {
            z2 = c2AcViewModelLJJIIZI2.u;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkIfShouldRecode: clickSignal=");
        sb.append(z);
        sb.append(", timeSignal=");
        sb.append(z2);
        sb.append(", strategy=");
        sb.append(i);
        ALog.i("entry_weak", StringBuilderCache.release(sb));
        if (i != 1) {
            if (i != 2) {
                if (i == 3 && z && z2) {
                    LJJIJ();
                    return;
                }
                return;
            }
            if (!z2) {
                return;
            }
            LJJIJ();
            return;
        }
        if (!z) {
            return;
        }
        LJJIJ();
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C1229730hzs.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, BalanceExecutionNormalLow.ID));
        C0ME3 c0me3LJIILIIL2 = LJIILIIL();
        c0me3LJIILIIL2.WE0(Reflection.getOrCreateKotlinClass(C1229680hzn.class), c0me3LJIILIIL2.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 161));
    }
}
