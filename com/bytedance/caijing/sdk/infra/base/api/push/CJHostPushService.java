package com.bytedance.caijing.sdk.infra.base.api.push;

import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public interface CJHostPushService extends ICJService {

    public static final class DefaultImpls {
        public static Boolean isConnected(CJHostPushService cJHostPushService) {
            return null;
        }

        public static void registerOnWsStatusChangedListener(CJHostPushService cJHostPushService, IWsStatusChangedListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
        }

        public static void unregisterOnWsStatusChangedListener(CJHostPushService cJHostPushService, IWsStatusChangedListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
        }
    }

    public interface IWsStatusChangedListener {
        void onWsStatusChanged(WsStatus wsStatus);
    }

    Boolean isConnected();

    void registerOnWsStatusChangedListener(IWsStatusChangedListener iWsStatusChangedListener);

    void unregisterOnWsStatusChangedListener(IWsStatusChangedListener iWsStatusChangedListener);
}
