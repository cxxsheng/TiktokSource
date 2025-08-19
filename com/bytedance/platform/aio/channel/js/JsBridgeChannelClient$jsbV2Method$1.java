package com.bytedance.platform.aio.channel.js;

import X.C21136417gl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public /* synthetic */ class JsBridgeChannelClient$jsbV2Method$1 extends FunctionReferenceImpl implements Function1<C21136417gl, Unit> {
    public JsBridgeChannelClient$jsbV2Method$1(Object obj) {
        super(1, obj, JsBridgeChannelClient.class, "onMessageV2", "onMessageV2(Lcom/bytedance/platform/aio/channel/js/model/Message;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C21136417gl c21136417gl) {
        invoke2(c21136417gl);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C21136417gl p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        JsBridgeChannelClient jsBridgeChannelClient = (JsBridgeChannelClient) this.receiver;
        jsBridgeChannelClient.getClass();
        jsBridgeChannelClient.LJI(p0, true);
    }
}
