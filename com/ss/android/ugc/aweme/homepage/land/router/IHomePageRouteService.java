package com.ss.android.ugc.aweme.homepage.land.router;

import X.C1BRG;
import X.C1BSI;
import X.C20199513u2;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import java.util.List;
import kotlin.Deprecated;

/* loaded from: classes42.dex */
public interface IHomePageRouteService {
    List<IRouteListener> LIZ();

    Class<? extends C1BSI> LIZIZ();

    boolean LIZJ();

    C20199513u2 LIZLLL();

    C1BRG LJ(FragmentActivity fragmentActivity);

    void LJFF(LifecycleOwner lifecycleOwner, IRouteListener iRouteListener);

    void LJI(boolean z);

    void LJII(String str, C20199513u2 c20199513u2);

    @Deprecated(message = "use @addRouteListener(LifecycleOwner, IRouteListener)")
    void addRouteListener(IRouteListener iRouteListener);

    Bundle getRouteParams();

    void removeRouteListener(IRouteListener iRouteListener);
}
