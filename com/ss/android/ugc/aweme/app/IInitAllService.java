package com.ss.android.ugc.aweme.app;

import X.C1268980j1B;
import X.C2249181Ctt;
import X.InterfaceC1513470pNW;
import X.InterfaceC1515020pQ1;
import android.app.Application;
import android.content.Context;
import com.bytedance.ies.android.rifle.initializer.RifleBuilder;
import com.bytedance.ies.android.rifle.initializer.bridge.EventType;
import com.bytedance.router.RoutesConfig;
import com.ss.android.ugc.aweme.app.application.callback.DefaultActivityLifecycleCallbacks;
import com.ss.android.ugc.aweme.app.router.RouterOpenService;
import com.ss.android.ugc.aweme.commercialize.depend.CommerceChallengeDependImpl;
import com.ss.android.ugc.aweme.growth.UgDataSdkRequest;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.legoImp.task.InitCloudMessageTask;
import com.ss.android.ugc.aweme.legoImp.task.RegisterLifecycleTask;
import java.util.List;
import kotlin.Pair;

/* loaded from: classes21.dex */
public interface IInitAllService {
    RifleBuilder LIZ();

    RouterOpenService LIZIZ();

    CommerceChallengeDependImpl LIZJ();

    DefaultActivityLifecycleCallbacks LIZLLL();

    void LJ(Context context);

    void LJFF(Application application);

    RegisterLifecycleTask LJI();

    void LJII();

    C2249181Ctt LJIIIIZZ();

    void LJIIIZ();

    LegoTask LJIIJ();

    void LJIIJJI(Application application);

    void LJIIL();

    UgDataSdkRequest LJIILIIL();

    void LJIILJJIL(Application application);

    void LJIILL();

    void LJIILLIIL(Application application);

    void LJIIZILJ(Application application);

    List<Pair<EventType, InterfaceC1515020pQ1<InterfaceC1513470pNW>>> LJIJ();

    void LJIJI();

    InitCloudMessageTask LJIJJ();

    void LJIJJLI();

    void LJIL();

    RoutesConfig getRoutesConfig();

    C1268980j1B getSupportPluginCallback();
}
