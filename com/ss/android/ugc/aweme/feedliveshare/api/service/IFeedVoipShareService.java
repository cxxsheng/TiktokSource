package com.ss.android.ugc.aweme.feedliveshare.api.service;

import X.AnonymousClass1495;
import X.AnonymousClass1496;
import X.AnonymousClass1498;
import X.C10LS;
import X.C148R;
import X.C148W;
import X.C149C;
import X.C1815400xEV;
import X.C1817020xH7;
import X.C778490UYy;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.router.interceptor.IInterceptor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes36.dex */
public interface IFeedVoipShareService {
    void LIZ(Function0 function0, boolean z);

    void LIZIZ(String str);

    void LIZJ(boolean z);

    void LIZLLL();

    boolean LJ();

    void LJFF(C1815400xEV c1815400xEV);

    C148R LJI(Bundle bundle);

    void LJII(boolean z);

    void LJIIIIZZ();

    void LJIIIZ(C149C c149c);

    void LJIIJ(C778490UYy c778490UYy);

    void LJIIJJI();

    void LJIIL(AnonymousClass1498 anonymousClass1498);

    void LJIILIIL(Function1 function1, String str, Integer num);

    void LJIILJJIL(C1817020xH7 c1817020xH7);

    AnonymousClass1496 LJIILL();

    AnonymousClass1495 LJIILLIIL(String str, boolean z, boolean z2);

    void LJIIZILJ(C10LS c10ls, Function1<Object, Unit> function1);

    Fragment LJIJ();

    IInterceptor LJIJI();

    void LJIJJ(Integer num, Integer num2, String str, Function1 function1, boolean z);

    C148W getMessageService();

    void onSlidingChangeEvent();
}
