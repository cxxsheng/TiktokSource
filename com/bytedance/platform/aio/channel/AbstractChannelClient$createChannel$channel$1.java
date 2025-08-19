package com.bytedance.platform.aio.channel;

import com.bytedance.platform.aio.channel.AbstractChannelClient;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public /* synthetic */ class AbstractChannelClient$createChannel$channel$1 extends FunctionReferenceImpl implements Function1<AbstractChannelClient<T, R>.a, Unit> {
    public AbstractChannelClient$createChannel$channel$1(Object obj) {
        super(1, obj, AbstractChannelClient.class, "onChannelClosed", "onChannelClosed(Lcom/bytedance/platform/aio/channel/AbstractChannelClient$AbstractChannelImpl;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
        invoke((AbstractChannelClient.a) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(AbstractChannelClient<T, R>.a p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        AbstractChannelClient abstractChannelClient = (AbstractChannelClient) this.receiver;
        abstractChannelClient.LIZJ.remove(p0.LIZIZ);
        abstractChannelClient.LIZ(p0.LIZIZ);
    }
}
