package com.bytedance.badger.e;

import X.C20305114Qk;
import X.C2353401Gxb;
import X.C465240I6d;
import X.InterfaceC465250I6e;
import com.bytedance.badger.monitor.TriggerStage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes48.dex */
public final class c extends Lambda implements Function1 {
    public final /* synthetic */ TriggerStage a;
    public final /* synthetic */ C20305114Qk b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(TriggerStage triggerStage, C20305114Qk c20305114Qk) {
        super(1);
        this.a = triggerStage;
        this.b = c20305114Qk;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        Throwable th = (Throwable) obj;
        InterfaceC465250I6e interfaceC465250I6e = C465240I6d.LIZ;
        if (interfaceC465250I6e != null) {
            interfaceC465250I6e.e("BadgerNetworkHandler", "sendFollowUpRequest - failed to send follow-up request", th);
        }
        C2353401Gxb.LIZ(this.a, 0, 0L, th, this.b);
        return Unit.INSTANCE;
    }
}
