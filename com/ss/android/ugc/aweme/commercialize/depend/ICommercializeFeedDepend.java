package com.ss.android.ugc.aweme.commercialize.depend;

import X.C1566350qko;
import X.C1566690qlM;
import X.C21615119bm;
import X.InterfaceC1555710qTe;
import X.InterfaceC1564960qiZ;
import X.InterfaceC714370RtQ;
import X.InterfaceC879330YUu;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes40.dex */
public interface ICommercializeFeedDepend {
    void LIZ(Context context, Throwable th);

    boolean LIZIZ(Context context, Aweme aweme);

    InterfaceC879330YUu LIZJ();

    boolean LIZLLL(Context context, Aweme aweme, C21615119bm c21615119bm, int i, InterfaceC1564960qiZ interfaceC1564960qiZ);

    boolean LJ(String str);

    void LJIIIIZZ(Aweme aweme, String str);

    void LJIIIZ(Aweme aweme);

    void LJIIJ(int i, Function0<Unit> function0);

    boolean LJIIJJI(Context context, Aweme aweme, C21615119bm c21615119bm, int i, String str, InterfaceC1564960qiZ interfaceC1564960qiZ, C1566350qko c1566350qko);

    void LJIIL(Aweme aweme);

    void LJIILIIL(Aweme aweme, String str, Map map);

    void LJIILJJIL(Context context, Aweme aweme, C1566690qlM c1566690qlM);

    Bundle LJIILL(Context context, Aweme aweme);

    InterfaceC1555710qTe LJIILLIIL(Activity activity, InterfaceC714370RtQ interfaceC714370RtQ);

    boolean LJIIZILJ();

    void LJIJ(Aweme aweme, String str);

    Bundle LJIJI(Context context, Aweme aweme, boolean z);

    void LJIJJ(boolean z);

    boolean LJIJJLI();

    int getDesiredTopSpaceHeight();

    Gson getGson();

    boolean isAwesomeSplashAd(Aweme aweme);
}
