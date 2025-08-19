package com.bytedance.bdp.appbase.service.protocol.media;

import X.C1795140whp;
import X.InterfaceC1795150whq;
import X.InterfaceC1795250wi0;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.service.protocol.media.entity.BdpAudioResult;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public abstract class StreamAudioService extends ContextService<BdpAppContext> {
    public static final C1795140whp Companion = new Object() { // from class: X.0whp
    };

    public abstract void createAudioInstance(InterfaceC1795150whq<Integer> interfaceC1795150whq);

    public abstract void destroyAudioInstance(int i, InterfaceC1795250wi0 interfaceC1795250wi0);

    public abstract BdpAudioResult getAudioState(int i);

    public abstract void onEnterBackground();

    public abstract void onEnterForeground();

    public abstract void operateAudio(int i, String str, InterfaceC1795250wi0 interfaceC1795250wi0, Object... objArr);

    public abstract void releaseAllPlayers();

    public abstract void setAudioState(SandboxJsonObject sandboxJsonObject, InterfaceC1795250wi0 interfaceC1795250wi0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StreamAudioService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
