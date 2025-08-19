package com.ss.android.ugc.aweme.feed.multi_device_resume.network;

import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.frontier.ws.WsServiceManager;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MultiDeviceResumeLongConnClient {
    public Function0<Unit> LIZ;
    public WsDataReceiveListener LIZIZ;
    public final Lazy LIZJ = FeedDescExternalKt.LIZLLL(AFLambdaS346S0000000_48.get$arr$(164));
    public final Lazy LIZLLL = FeedDescExternalKt.LIZLLL(new ALambdaS870S0100000_39(this, 498));
    public final Lazy LJ = FeedDescExternalKt.LIZLLL(new ALambdaS879S0100000_48(this, 124));

    public static void LIZ(byte[] payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        WsChannelMsg.Builder builderCreate = WsChannelMsg.Builder.create(1239108);
        builderCreate.setService(33554576);
        builderCreate.setMethod(1);
        builderCreate.setPayload(payload);
        WsServiceManager.INSTANCE.getWsChannelBridgeService().sendMsg(builderCreate.build());
    }
}
