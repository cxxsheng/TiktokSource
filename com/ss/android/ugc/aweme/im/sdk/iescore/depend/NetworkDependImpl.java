package com.ss.android.ugc.aweme.im.sdk.iescore.depend;

import X.C1297560jlH;
import X.C1740710vI2;
import X.C1745310vPS;
import X.C1865490yXI;
import X.C20438514rU;
import X.InterfaceC1735820vA9;
import X.InterfaceC1865560yXP;
import com.bytedance.ies.im.core.api.net.NetworkState;
import com.bytedance.ies.im.core.api.net.NetworkType;
import com.bytedance.ies.im.core.core.TokenManager$doFetchTask$3;
import com.ss.android.ugc.aweme.im.sdk.iescore.api.PlatformApi;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes31.dex */
public final class NetworkDependImpl implements InterfaceC1735820vA9 {
    public static final NetworkDependImpl LIZ;
    public static final Lazy LIZIZ;

    public final boolean LIZJ() {
        return NetworkUtils.isNetworkAvailable(C1740710vI2.LIZJ());
    }

    static {
        NetworkDependImpl networkDependImpl = new NetworkDependImpl();
        LIZ = networkDependImpl;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(548));
        EventBusWrapper.register(networkDependImpl);
    }

    public final void LIZ(InterfaceC1865560yXP callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((CopyOnWriteArraySet) LIZIZ.getValue()).add(callback);
    }

    public final void LJ(InterfaceC1865560yXP callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((CopyOnWriteArraySet) LIZIZ.getValue()).remove(callback);
    }

    @Subscribe
    public final void onNetworkEvent(C1297560jlH event) {
        NetworkState networkState;
        NetworkType networkType;
        Intrinsics.checkNotNullParameter(event, "event");
        if (NetworkUtils.isNetworkAvailable(C1740710vI2.LIZJ())) {
            networkState = NetworkState.CONNECTED;
        } else {
            networkState = NetworkState.DISCONNECTED;
        }
        int i = event.LIZ;
        if (i != 1) {
            if (i != 2) {
                networkType = NetworkType.UNKNOWN;
            } else {
                networkType = NetworkType.WIFI;
            }
        } else {
            networkType = NetworkType.MOBILE;
        }
        Iterator it = ((CopyOnWriteArraySet) LIZIZ.getValue()).iterator();
        while (it.hasNext()) {
            ((InterfaceC1865560yXP) it.next()).LIZLLL(new C1865490yXI(networkState, networkType));
        }
    }

    public final void LIZLLL(C20438514rU request, C1745310vPS callback) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        PlatformApi.LIZ.LIZLLL(request, callback);
    }

    public final void LIZIZ(boolean z, C1745310vPS callback, TokenManager$doFetchTask$3 provider) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(provider, "provider");
        PlatformApi.LIZ.LIZJ(z, callback, provider);
    }
}
