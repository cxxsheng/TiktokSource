package com.ss.android.ugc.aweme.closefriends.service;

import X.C0LZO;
import X.C14GB;
import X.C500980Je1;
import X.InterfaceC1149720fup;
import X.InterfaceC1402580mUf;
import X.InterfaceC1403940mWr;
import X.InterfaceC1406370mam;
import X.InterfaceC1653120t0l;
import X.InterfaceC1683750toA;
import X.InterfaceC1774060w9p;
import X.InterfaceC1853260yDZ;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.closefriends.moment3.container.route.MomentFeedPageParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.ugc.aweme.ImageUrlStruct;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes50.dex */
public interface IMomentService {
    String LIZ(Aweme aweme);

    boolean LIZIZ(Aweme aweme);

    boolean LIZJ();

    Activity LIZLLL();

    boolean LJ(Aweme aweme);

    boolean LJFF();

    List<IInterceptor> LJI();

    MomentFeedPageParam LJII();

    boolean LJIIIIZZ();

    boolean LJIIIZ(Aweme aweme);

    boolean LJIIJ();

    boolean LJIIJJI(QModel qModel);

    boolean LJIIL();

    Observable<Integer> LJIILIIL(Bitmap bitmap);

    InterfaceC1774060w9p LJIILJJIL(Context context);

    void LJIILL(Aweme aweme, String str, String str2, String str3, Long l, String str4);

    boolean LJIILLIIL(Aweme aweme);

    Object LJIIZILJ();

    boolean LJIJ();

    List<Aweme> LJIJI(C500980Je1 c500980Je1);

    InterfaceC1406370mam LJIJJ(FragmentManager fragmentManager, int i, List list, Function0 function0, List list2, String str, Function1 function1, Function1 function12);

    boolean LJIJJLI();

    QUIModule LJIL();

    InterfaceC1653120t0l LJJ();

    boolean LJJI();

    boolean LJJIFFI();

    InterfaceC1402580mUf LJJII();

    boolean LJJIII(Aweme aweme, String str);

    boolean LJJIIJ(Aweme aweme);

    Aweme LJJIIJZLJL();

    QUIModule LJJIIZ();

    IInterceptor LJJIIZI();

    boolean LJJIJ(Aweme aweme);

    C0LZO LJJIJIIJI(Activity activity);

    float LJJIJIIJIL();

    Pair<Integer, Integer> LJJIJIL(String str);

    QPresenter LJJIJL();

    boolean LJJIJLIJ(Aweme aweme);

    String LJJIL();

    InterfaceC1403940mWr LJJIZ();

    ImageUrlStruct LJJJ(Aweme aweme, Integer num, Boolean bool);

    InterfaceC1853260yDZ LJJJI();

    InterfaceC1683750toA LJJJIL(Fragment fragment, Fragment fragment2, String str);

    boolean LJJJJ(Aweme aweme);

    boolean LJJJJI(String str);

    boolean LJJJJIZL();

    String LJJJJJ();

    boolean LJJJJJL(Aweme aweme, RemoteImageView remoteImageView, C14GB c14gb, int i);

    void LJJJJL(boolean z);

    boolean LJJJJLI(Activity activity);

    InterfaceC1149720fup LJJJJLL();

    boolean LJJJJZ(Activity activity);

    boolean LJJJJZI(Aweme aweme);

    String appendUrlParamForMomentMemory(String str, String str2, String str3);

    Map<String, String> getDefaultMapForMoment();

    String replaceBrand(String str, Map<String, String> map);
}
