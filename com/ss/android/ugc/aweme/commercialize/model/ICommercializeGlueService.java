package com.ss.android.ugc.aweme.commercialize.model;

import X.C146D;
import X.C1554520qRj;
import X.C1570370qrI;
import X.C19PI;
import X.C21401218iN;
import X.InterfaceC21402018iV;
import X.InterfaceC944310aZW;
import android.app.Application;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentCore;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueOpenService;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.AdRouterTask;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.NationalTask;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: classes40.dex */
public interface ICommercializeGlueService {
    boolean LIZ(Aweme aweme);

    boolean LIZIZ(Context context, String str);

    boolean LIZJ();

    AdRouterTask LIZLLL(C1554520qRj c1554520qRj, Context context);

    void LJ(String str, String str2, String str3, String str4, Map map, Map map2);

    C21401218iN LJFF(FragmentActivity fragmentActivity, Object obj, Fragment fragment, Fragment fragment2, InterfaceC21402018iV interfaceC21402018iV);

    void LJI(NationalTask nationalTask, Challenge challenge);

    C1570370qrI LJII();

    C19PI LJIIIIZZ();

    boolean LJIIIZ();

    void LJIIJ();

    boolean LJIIJJI();

    AdFeedComponentCore LJIIL();

    boolean LJIILIIL(Aweme aweme);

    boolean LJIILJJIL(FragmentManager fragmentManager);

    boolean LJIILL(Aweme aweme);

    List<Aweme> LJIILLIIL(Fragment fragment);

    boolean LJIIZILJ(Fragment fragment, Aweme aweme);

    boolean LJIJ(Aweme aweme);

    void LJIJI(int i, Context context);

    CommercializeGlueOpenService LJIJJ();

    void LJIJJLI();

    HashMap<InterfaceC944310aZW, Function1<C146D, BaseAdFeedComponent>> LJIL();

    boolean LJJ(Aweme aweme);

    Gson LJJI();

    void init(Application application);

    boolean openAdWebUrl(Context context, String str, String str2);
}
