package com.ss.ugc.live.sdk.msg.unify.config;

import X.InterfaceC19867912he;
import android.net.Uri;
import com.ss.ugc.live.sdk.message.interfaces.ILogger;
import com.ss.ugc.live.sdk.message.interfaces.IMonitor;
import com.ss.ugc.live.sdk.msg.unify.network.IUnifyWSClient;
import java.util.Map;

/* loaded from: classes44.dex */
public interface UnifyMessageConfig {
    Map<String, String> LIZIZ();

    IUnifyWSClient LIZJ();

    void LIZLLL();

    InterfaceC19867912he LJ();

    Uri LJFF();

    Uri LJI();

    ILogger logger();

    IMonitor monitor();

    Uri wsPrivateProtocolUri();
}
