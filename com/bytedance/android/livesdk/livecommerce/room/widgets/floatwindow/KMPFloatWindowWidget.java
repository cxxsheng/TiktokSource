package com.bytedance.android.livesdk.livecommerce.room.widgets.floatwindow;

import X.C2346411GmK;
import X.C623660ORl;
import X.C624760OVr;
import X.C624810OVw;
import X.InterfaceC2344371Gj2;
import X.InterfaceC2408281J9j;
import X.InterfaceC623690ORo;
import Y.AConsumerS101S0100000_14;
import android.content.Context;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class KMPFloatWindowWidget implements InterfaceC2408281J9j, InterfaceC623690ORo {
    public final C2346411GmK a;
    public final InterfaceC623690ORo b;
    public final FloatWindowView c;

    @Override // X.InterfaceC623690ORo
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        return this.b.add(disposable);
    }

    @Override // X.InterfaceC623690ORo
    public final void clearDisposable() {
        this.b.clearDisposable();
    }

    @Override // X.InterfaceC623690ORo
    public final void remove(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.b.remove(disposable);
    }

    @Override // X.InterfaceC2408281J9j
    public final void onDestroy() {
        clearDisposable();
    }

    @Override // X.InterfaceC2408281J9j
    public final void load() {
        Disposable disposableSubscribe = this.a.jl1().onValueChanged().subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 204), 28));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C623660ORl.LIZ(disposableSubscribe, this);
        C624760OVr value = this.a.jl1().getValue();
        if (value != null) {
            this.c.LJIIZILJ(value);
        }
    }

    public KMPFloatWindowWidget(Context context, C2346411GmK ecContext, InterfaceC2344371Gj2 iLiveRoomViewHandler) {
        C624810OVw c624810OVw = new C624810OVw();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ecContext, "ecContext");
        Intrinsics.checkNotNullParameter(iLiveRoomViewHandler, "iLiveRoomViewHandler");
        this.a = ecContext;
        this.b = c624810OVw;
        this.c = new FloatWindowView(context, ecContext, iLiveRoomViewHandler, c624810OVw);
    }
}
