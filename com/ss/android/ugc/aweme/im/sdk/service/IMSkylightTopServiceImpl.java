package com.ss.android.ugc.aweme.im.sdk.service;

import X.C1107190eoE;
import X.C1850840y9f;
import X.C1861890yRU;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.IIMSkylightTopService;
import com.ss.android.ugc.aweme.im.service.experiment.ABImGlobalPlaneExp;
import com.ss.android.ugc.aweme.im.topwindow.data.GlobalPlaneTopWindowManager;
import com.ss.android.ugc.aweme.im.topwindow.view.GlobalPlaneTopWindow;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class IMSkylightTopServiceImpl implements IIMSkylightTopService {
    public static volatile IMSkylightTopServiceImpl LIZ;

    public static IMSkylightTopServiceImpl LJIIJ() {
        if (LIZ == null) {
            synchronized (IMSkylightTopServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new IMSkylightTopServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMSkylightTopService
    public final void LIZJ() {
        C1850840y9f.LIZIZ = null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMSkylightTopService
    public final boolean LIZ() {
        GlobalPlaneTopWindowManager globalPlaneTopWindowManager = GlobalPlaneTopWindowManager.a;
        return GlobalPlaneTopWindowManager.f;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMSkylightTopService
    public final boolean LIZIZ() {
        GlobalPlaneTopWindowManager globalPlaneTopWindowManager = GlobalPlaneTopWindowManager.a;
        return GlobalPlaneTopWindowManager.g;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMSkylightTopService
    public final int LJFF() {
        GlobalPlaneTopWindowManager globalPlaneTopWindowManager = GlobalPlaneTopWindowManager.a;
        return GlobalPlaneTopWindowManager.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMSkylightTopService
    public final String LJII() {
        String str = C1850840y9f.LIZ;
        if (str == null) {
            return "click_message_tab";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMSkylightTopService
    public final String getEnterFrom() {
        String str = C1850840y9f.LIZIZ;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMSkylightTopService
    public final void LJIIIIZZ() {
        if (ABImGlobalPlaneExp.LJ(-1)) {
            GlobalPlaneTopWindowManager globalPlaneTopWindowManager = GlobalPlaneTopWindowManager.a;
            GlobalPlaneTopWindowManager.e.postValue(new Pair<>("click_tab", Boolean.FALSE));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMSkylightTopService
    public final boolean LIZLLL(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return C1861890yRU.LJII(activity);
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMSkylightTopService
    public final Object LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new GlobalPlaneTopWindow(context);
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMSkylightTopService
    public final boolean LJI(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return PlatformAbility.LIZIZ.getFamiliarTab().LLIIL(activity);
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMSkylightTopService
    public final void LJIIIZ(C1107190eoE listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        GlobalPlaneTopWindowManager globalPlaneTopWindowManager = GlobalPlaneTopWindowManager.a;
        ((ArrayList) GlobalPlaneTopWindowManager.h).add(listener);
    }
}
