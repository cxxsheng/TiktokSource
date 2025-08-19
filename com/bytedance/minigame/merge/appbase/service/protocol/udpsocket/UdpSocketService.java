package com.bytedance.minigame.merge.appbase.service.protocol.udpsocket;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public abstract class UdpSocketService extends ContextService<BdpAppContext> {
    public abstract int bind(String str, Integer num);

    public abstract void close(String str);

    public abstract void connect(String str, String str2, int i);

    public abstract String create();

    public abstract void send(String str, String str2, int i, boolean z, String str3);

    public abstract void send(String str, String str2, int i, boolean z, byte[] bArr, Long l, Long l2);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UdpSocketService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
