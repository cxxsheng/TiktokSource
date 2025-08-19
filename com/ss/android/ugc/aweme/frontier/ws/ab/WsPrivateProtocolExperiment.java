package com.ss.android.ugc.aweme.frontier.ws.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@ABKey("ws_private_protocol")
/* loaded from: classes44.dex */
public final class WsPrivateProtocolExperiment {
    public static final WsPrivateProtocolExperiment INSTANCE = new WsPrivateProtocolExperiment();
    public static final String DEFAULT_PRIVATE_PROTOCOL_URL = "wss://frontier4-pp.amemv.com/";

    @Group(isDefault = true, value = "对照组")
    public static final WsPrivateProtocolConfig DEFAULT = new WsPrivateProtocolConfig(false, false, 0, 60000, DEFAULT_PRIVATE_PROTOCOL_URL);
    public static final Lazy config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(186));

    public final WsPrivateProtocolConfig getDEFAULT() {
        return DEFAULT;
    }

    @JvmStatic
    public static final String getPrivateProtocolUrl() {
        String privateProtocolUrl = INSTANCE.getConfig().getPrivateProtocolUrl();
        if (privateProtocolUrl == null) {
            return DEFAULT_PRIVATE_PROTOCOL_URL;
        }
        return privateProtocolUrl;
    }

    @JvmStatic
    public static final int getTransportMode() {
        return INSTANCE.getConfig().getTransportMode();
    }

    @JvmStatic
    public static final long getTtnetTimeoutMillis() {
        return INSTANCE.getConfig().getTtnetTimeoutMillis();
    }

    @JvmStatic
    public static final boolean isEnableNewFrontierAccess() {
        return INSTANCE.getConfig().getEnableNewFrontierAccess();
    }

    @JvmStatic
    public static final boolean isEnablePrivateProtocol() {
        return INSTANCE.getConfig().getEnablePrivateProtocol();
    }

    public final WsPrivateProtocolConfig getConfig() {
        return (WsPrivateProtocolConfig) config$delegate.getValue();
    }

    @JvmStatic
    public static final WsPrivateProtocolConfig getWsPrivateProtocolConfig() {
        try {
            return (WsPrivateProtocolConfig) ABManager.getInstance().getValue(true, "ws_private_protocol", 31744, WsPrivateProtocolConfig.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fro.ws.ab.wsp", "gwspripro21con", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
