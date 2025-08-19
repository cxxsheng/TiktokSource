package com.ss.android.ugc.aweme.frontier.ws;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class WsConnectManager {
    public static final WsConnectManager INSTANCE = new WsConnectManager();

    public final void connect(String source, List<String> list) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (list == null) {
            list = WsUrlHelper.getWsUrlList();
        }
        WsChannelBridge.Companion.get().open(list, source);
    }
}
