package com.ss.android.ugc.aweme.nonetopt;

import X.C1155380g3x;
import X.C1155400g3z;
import X.C1234050i6q;
import X.C780970UdY;
import X.C980360bVf;
import X.InterfaceC773030UDy;
import X.RunnableC1234040i6p;
import Y.ACListenerS62S0100000_25;
import android.view.View;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.netdetector.fetchfeed.NoNetDetectHelper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.network.observer.NetworkState;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class FeedNetworkStateManager implements InterfaceC773030UDy {
    public static volatile NetworkState LIZIZ;
    public static C1155380g3x LIZJ;
    public static volatile C980360bVf LJFF;
    public static final long LJI;
    public static final FeedNetworkStateManager LIZ = new FeedNetworkStateManager();
    public static WeakReference<Runnable> LIZLLL = new WeakReference<>(null);
    public static WeakReference<Runnable> LJ = new WeakReference<>(null);

    public static boolean LJ() {
        return NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext());
    }

    public static boolean LIZ() {
        Boolean boolValueOf = Boolean.valueOf(NoNetDetectHelper.LIZ.get());
        Intrinsics.checkNotNullExpressionValue(boolValueOf, "isAnyFeedSuccessOrigin(...)");
        return boolValueOf.booleanValue();
    }

    public static void LIZIZ() {
        if (!C1155400g3z.LIZ()) {
            return;
        }
        LIZIZ = null;
        C980360bVf c980360bVf = LJFF;
        if (c980360bVf != null) {
            c980360bVf.LIZ();
        }
        LJFF = null;
        C1234050i6q.LIZ.getClass();
        ThreadUtils.runOnUiThread(RunnableC1234040i6p.a);
    }

    public static void LIZJ() {
        if (C1155400g3z.LIZ() && LJFF == null) {
            C980360bVf c980360bVf = new C980360bVf();
            c980360bVf.LIZIZ(LJI, AFLambdaS385S0000000_27.get$arr$(88));
            LJFF = c980360bVf;
        }
    }

    public static String LIZLLL() {
        if (!LJ()) {
            return "network_closed";
        }
        if (LIZIZ == NetworkState.NO_NETWORK) {
            return "network_poor";
        }
        return "";
    }

    static {
        long longValue = (ABManager.getInstance().getLongValue(true, "no_network_detect_timeout", 31744, -6L) * 1000) + C780970UdY.LIZ().LJ();
        if (longValue <= 0) {
            longValue = 30000;
        }
        LJI = longValue;
    }

    public static void LJI() {
        if (!LJ()) {
            C1234050i6q.LIZ.getClass();
            C1234050i6q.LIZ();
        } else if (LIZIZ == NetworkState.NO_NETWORK) {
            C1234050i6q.LIZ.getClass();
            C1234050i6q.LIZ();
        } else {
            C1234050i6q.LIZ.getClass();
            ThreadUtils.runOnUiThread(RunnableC1234040i6p.a);
        }
    }

    public static ACListenerS62S0100000_25 LJFF(View.OnClickListener originListener) {
        Intrinsics.checkNotNullParameter(originListener, "originListener");
        return new ACListenerS62S0100000_25(originListener, 40);
    }
}
