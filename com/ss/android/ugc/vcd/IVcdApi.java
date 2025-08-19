package com.ss.android.ugc.vcd;

import X.C808400Vgh;
import X.C808420Vgj;
import X.C808440Vgl;
import X.C808490Vgq;
import X.C808680Vh9;
import X.InterfaceC808540Vgv;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.vcd.guide.VcdRelationDialog;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes13.dex */
public interface IVcdApi {
    public static final C808490Vgq LIZ = C808490Vgq.LIZ;

    void LIZ(Activity activity, C808420Vgj c808420Vgj, Function1<? super C808680Vh9, Unit> function1);

    boolean LIZIZ();

    void LIZJ(C808440Vgl c808440Vgl);

    void LIZLLL(Context context, InterfaceC808540Vgv interfaceC808540Vgv);

    void LJ(Context context);

    void LJFF(InterfaceC808540Vgv interfaceC808540Vgv, String str, List list, boolean z);

    VcdRelationDialog LJI(FragmentActivity fragmentActivity, C808420Vgj c808420Vgj, Function1 function1);

    void LJII(Activity activity, C808420Vgj c808420Vgj, C808400Vgh c808400Vgh, Function1<? super C808680Vh9, Unit> function1);

    void LJIIIIZZ(Activity activity, C808400Vgh c808400Vgh, String str, Function1<? super C808680Vh9, Unit> function1);

    void LJIIIZ(int i, Function1<? super C808400Vgh, Unit> function1);

    void LJIIJ(int i, Function1<? super C808400Vgh, Unit> function1);

    void reportGuide(int i);
}
