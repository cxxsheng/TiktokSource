package com.ss.android.ugc.aweme.api;

import X.AnonymousClass0352;
import X.C12GR;
import X.C1307640k1X;
import X.C8253034e;
import X.C8254034f;
import X.C985003mP;
import X.InterfaceC1271790j5i;
import X.InterfaceC19820012Zv;
import X.InterfaceC19822512aK;
import X.InterfaceC320650Caq;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import java.util.HashMap;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes35.dex */
public interface IHomepageService {
    boolean LIZ();

    int LIZIZ();

    boolean LIZJ();

    InterfaceC19822512aK LIZLLL();

    boolean LJ();

    C12GR LJFF();

    InterfaceC1271790j5i LJI();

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

    void LJIJI(boolean z);

    void LJIJJ();

    boolean LJIJJLI();

    @Deprecated(message = "SplashAdTaskExp 全量后无需再用此变量")
    boolean LJIL(FragmentActivity fragmentActivity);

    boolean LJJ();

    boolean LJJI();

    void LJJIFFI(boolean z);

    String LJJII(FragmentActivity fragmentActivity);

    C8254034f LJJIII();

    @Deprecated(message = "SplashAdTaskExp 全量后无需再用此变量")
    void LJJIIJ(FragmentActivity fragmentActivity, boolean z);

    boolean LJJIIJZLJL();

    InterfaceC19820012Zv LJJIIZ();

    boolean LJJIIZI();

    AnonymousClass0352 LJJIJ();

    boolean LJJIJIIJI();

    C985003mP LJJIJIIJIL();

    void LJJIJIL(boolean z);

    void LJJIJL(Activity activity);

    String LJJIJLIJ();

    void LJJIL();

    void LJJIZ(Function0<Unit> function0);

    @Deprecated(message = "PopView已经全量，HomeDialogManager 不再运行", replaceWith = @ReplaceWith(expression = "https://bytedance.feishu.cn/docs/doccn3PzIP2NGrKSnCxpLn0XHEg#EaJvP2", imports = {}))
    void LJJJ(boolean z);

    C8253034e LJJJI();

    void LJJJIL(FragmentActivity fragmentActivity);

    void LJJJJ();

    void LJJJJI(FragmentActivity fragmentActivity);

    void LJJJJIZL();

    String[] V();

    boolean isHomeDialogTriggerEnable(FragmentActivity fragmentActivity);

    void openGuestMode();

    LiveData<Boolean> videoRecordFragmentState();
}
