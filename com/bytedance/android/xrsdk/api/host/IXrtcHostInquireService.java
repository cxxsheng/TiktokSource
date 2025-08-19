package com.bytedance.android.xrsdk.api.host;

import X.C1817980xIf;
import X.C1824700xTV;
import android.app.Activity;
import android.net.Uri;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes31.dex */
public interface IXrtcHostInquireService {
    boolean LIZJ();

    boolean LIZLLL();

    void LJ(XrEnvChangedCallBack xrEnvChangedCallBack);

    boolean LJFF();

    void LJI(Function1<? super C1824700xTV, Unit> function1);

    boolean LJII();

    Class<? extends Activity> LJIIIIZZ();

    void LJIIIZ();

    Class LJIIJ();

    void LJIIJJI();

    Class<?> LJIIL();

    boolean LJIILIIL();

    Integer LJIILJJIL();

    Uri LJIILL();

    boolean LJIILLIIL();

    boolean LJIIZILJ();

    void LJIJ(String str, String str2, Function2<? super Boolean, ? super String, Unit> function2);

    void LJIJI();

    boolean LJIJJ();

    Boolean LJIJJLI();

    void LJIL(C1817980xIf c1817980xIf);

    C1824700xTV getCurrentUser();

    String getInnerPushEnterFrom();

    boolean isBOEEnable();

    boolean isLogin();

    boolean isTeenModeON();
}
