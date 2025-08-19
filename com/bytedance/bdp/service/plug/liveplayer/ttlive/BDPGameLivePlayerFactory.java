package com.bytedance.bdp.service.plug.liveplayer.ttlive;

import X.C1810760x71;
import android.content.Context;
import com.byted.mgl.merge.service.api.liveplayer.IGameTTLivePlayer;
import com.bytedance.bdp.service.plug.liveplayer.ttlive.network.LivePlayerNetworkClient;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class BDPGameLivePlayerFactory {
    public static final Companion Companion = new Companion();

    public static final class Companion {
        public final IGameTTLivePlayer createDefault(Context applicationContext) {
            Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
            C1810760x71 c1810760x71 = new C1810760x71(applicationContext);
            c1810760x71.LIZJ = new LivePlayerNetworkClient();
            c1810760x71.LJ.append(4, 1);
            c1810760x71.LJ.append(11, 30);
            c1810760x71.LJ.append(10, 5000);
            c1810760x71.LJ.append(37, 5);
            c1810760x71.LJ.append(38, 1);
            c1810760x71.LJ.append(54, 1);
            return new BDPGameLivePlayer(c1810760x71);
        }
    }
}
