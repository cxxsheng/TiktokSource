package com.ss.android.ugc.aweme.account.service.flavor;

import X.C0VCI;
import X.C0VDN;
import X.C0VEK;
import X.C0VES;
import X.C0VL1;
import android.content.Context;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes13.dex */
public interface IAccountFlavorService {
    boolean LIZ();

    String LIZIZ(String str);

    boolean LIZJ();

    String LIZLLL(String str);

    List<C0VL1> LJ();

    void LJFF(DuxButton duxButton, int i);

    boolean LJI();

    DmtDialog.Builder LJII(Function1 function1, BaseAccountFlowFragment baseAccountFlowFragment, String str);

    C0VDN LJIIIIZZ(Context context);

    C0VES LJIIIZ(Context context);

    boolean LJIIJ();

    boolean LJIIJJI();

    boolean LJIIL();

    List<C0VCI> LJIILIIL(Context context);

    void LJIILJJIL(Context context);

    void LJIILL(C0VEK c0vek, Function0<Unit> function0);

    boolean isCurrentAppCallOnAdapted();
}
