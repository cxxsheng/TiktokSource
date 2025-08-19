package com.minigame.merge.miniapp.cloudminigame.base;

import X.C0JFJ;
import X.C0JFL;
import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public interface IBatManManger {
    void LIZ();

    boolean LIZIZ(Context context);

    void LIZJ();

    void LIZLLL(boolean z);

    boolean LJ(BdpAppContext bdpAppContext, MiniAppFileDao miniAppFileDao);

    boolean LJFF();

    void LJI();

    List<C0JFJ> LJII();

    String LJIIIIZZ();

    void LJIIIZ(String[] strArr, CloudFileType cloudFileType, Function1<? super ArrayList<String>, Unit> function1, Function2<? super String, ? super Integer, Unit> function2);

    void LJIIJ(XPlayState xPlayState);

    boolean LJIIJJI();

    void LJIIL(ViewGroup viewGroup);

    void LJIILIIL(BdpAppContext bdpAppContext);

    void LJIILJJIL(Uri uri, Function0 function0, Function1 function1);

    boolean LJIILL();

    void LJIILLIIL(String str);

    boolean LJIIZILJ();

    void LJIJ();

    void LJIJI(String str, Map<String, ? extends Object> map);

    void LJIJJ(BdpAppContext bdpAppContext, MiniAppFileDao miniAppFileDao, ViewGroup viewGroup, int i, C0JFL c0jfl);

    void LJIJJLI(boolean z);

    void doPause();

    void doResume();

    void muteAudio(boolean z);

    void onDestroy();

    void onPause();

    void onResume();

    void play();

    void sendMessage(String str);

    void switchResolution(int i);
}
