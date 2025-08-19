package com.ss.android.ugc.aweme.service;

import X.C12GR;
import X.C1307640k1X;
import X.C1BNM;
import X.InterfaceC1271790j5i;
import X.InterfaceC19822512aK;
import X.InterfaceC320650Caq;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.fragment.app.Fragment;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.ss.android.ugc.aweme.homepage.config.IHomePageUIConfigProcessor;
import com.ss.android.ugc.aweme.homepage.ui.view.dot.processer.IDotSizeProcessor;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;

/* loaded from: classes44.dex */
public interface IHomeStructCommonService {
    boolean LIZ();

    int LIZIZ();

    boolean LIZJ();

    InterfaceC19822512aK LIZLLL();

    boolean LJ();

    C12GR LJFF();

    InterfaceC1271790j5i LJI();

    boolean LJII(Fragment fragment);

    InterfaceC320650Caq LJIIIIZZ();

    void LJIIIZ(String str, boolean z, Function1 function1);

    boolean LJIIJ();

    void LJIIJJI(int i, String str, Function1 function1);

    InterfaceC19822512aK LJIIL();

    boolean LJIILIIL();

    void LJIILJJIL(C1307640k1X c1307640k1X);

    Drawable LJIILL(int i, HashMap<String, Bitmap> map);

    InterfaceC1271790j5i LJIILLIIL();

    boolean LJIIZILJ();

    boolean LJIJ();

    String LJIJI(String str);

    Object LJIJJ(C1BNM c1bnm);

    IDotSizeProcessor LJIJJLI();

    int LJIL();

    boolean LJJ(IHomePageUIConfigProcessor iHomePageUIConfigProcessor);

    void LJJI();

    boolean LJJIFFI();

    boolean LJJII();

    void LJJIII();

    AbsGlobalNitaView LJJIIJ(int i, String str);

    void e0(DuxBadgeView duxBadgeView, String str);
}
