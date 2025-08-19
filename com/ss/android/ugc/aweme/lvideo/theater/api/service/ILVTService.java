package com.ss.android.ugc.aweme.lvideo.theater.api.service;

import X.C09JB;
import X.C09JE;
import X.C10CB;
import X.C10CC;
import X.C10CD;
import X.C10D6;
import X.InterfaceC2392009It;
import X.InterfaceC853900XUz;
import X.InterfaceC880270YYk;
import X.InterfaceC942030aVq;
import X.InterfaceC943460aY9;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.lynx.tasm.behavior.Behavior;
import com.ss.android.ugc.aweme.longervideo.landscape.home.activity.LandscapeFeedActivity;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.RecommendVideoScene;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes33.dex */
public interface ILVTService {
    public static final /* synthetic */ int LIZ = 0;

    InterfaceC2392009It LIZ(Fragment fragment, RecommendVideoScene recommendVideoScene, Function1<? super String, Unit> function1);

    List<Behavior> LIZIZ();

    @Deprecated(message = "不能使用该方法，是迁移期间的跳转转化方法")
    void LIZJ(Context context, C10D6 c10d6);

    Object LIZLLL();

    String LJ();

    C10CB LJFF(Fragment fragment);

    Class<?> LJI();

    C09JB LJII(Fragment fragment);

    void LJIIIIZZ(InterfaceC943460aY9 interfaceC943460aY9, InterfaceC942030aVq interfaceC942030aVq);

    Fragment LJIIIZ(String str, String str2, String str3);

    Fragment LJIIJ(Fragment fragment, String str);

    InterfaceC943460aY9 LJIIJJI(Object obj, FrameLayout frameLayout);

    Fragment LJIIL();

    InterfaceC853900XUz LJIILIIL();

    C10CD LJIILJJIL(C10CD c10cd, boolean z);

    Lazy LJIILL(LandscapeFeedActivity landscapeFeedActivity);

    boolean LJIILLIIL();

    Lazy<InterfaceC880270YYk> LJIIZILJ(Fragment fragment);

    C10CC LJIJ(Fragment fragment);

    Fragment LJIJI(String str);

    boolean LJIJJ();

    void LJIJJLI(FragmentActivity fragmentActivity, String str, String str2);

    C09JE LJIL();

    Fragment LJJ(String str, String str2, String str3);
}
