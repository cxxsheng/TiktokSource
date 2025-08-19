package com.ss.android.ugc.aweme.payment.api;

import X.C1692790u2k;
import X.C1692860u2r;
import X.C1693290u3Y;
import X.C1695330u6q;
import X.C1CZ5;
import X.InterfaceC1685090tqK;
import android.app.Activity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.utils.PaymentStatusMonitorHelper;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes28.dex */
public interface IPaymentService {
    void LIZ(Aweme aweme);

    void LIZIZ(C1692860u2r c1692860u2r);

    void LIZJ(Aweme aweme);

    void LJ();

    void LJFF(C1692790u2k c1692790u2k);

    InterfaceC1685090tqK LJI(String str, String str2);

    boolean LJII(Object obj);

    void LJIIIZ(C1693290u3Y c1693290u3Y, C1CZ5 c1cz5, Map map, Function1 function1);

    void LJIIJ(C1692790u2k c1692790u2k);

    boolean LJIIJJI(Aweme aweme, String str, Function2 function2);

    PaymentStatusMonitorHelper LJIIL(Activity activity, C1695330u6q c1695330u6q, String str, Map map);

    InterfaceC1685090tqK LJIILIIL(C1693290u3Y c1693290u3Y);
}
