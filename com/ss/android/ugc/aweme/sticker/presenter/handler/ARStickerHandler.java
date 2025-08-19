package com.ss.android.ugc.aweme.sticker.presenter.handler;

import X.C0RP1;
import X.C0RQ2;
import X.C0RQX;
import X.C1HRN;
import X.C689040Qtf;
import X.C700330RSi;
import X.InterfaceC699570RPk;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ARStickerHandler extends C0RQ2 implements ByteXGenericLifecycleObserver {
    public final Context b;
    public final LifecycleOwner c;
    public final C689040Qtf<Boolean> d;
    public final InterfaceC699570RPk e;
    public final C0RP1 f;
    public final int g;
    public final Lazy h;

    public ARStickerHandler() {
        throw null;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.C0RQ2
    public final void LJ() {
        this.e.LJIIJJI(false);
    }

    @Override // X.C0RQ2
    public final boolean LIZLLL(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
        return C0RQX.LJIIL(session.LIZ);
    }

    @Override // X.C0RQ2
    public final void LIZJ(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.e.LJIIJJI(true);
        this.e.LJIIIZ();
    }

    @Override // X.C0RQ2
    public final void LJFF(StickerHandleResponse result, C700330RSi session) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(session, "session");
        this.f.LIZJ((C1HRN) this.h.getValue(), false);
    }

    public ARStickerHandler(Context context, LifecycleOwner lifecycleOwner, C689040Qtf nativeInitLiveData, InterfaceC699570RPk processor, C0RP1 sensorHolder, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        i = (i2 & 32) != 0 ? 5000 : i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(nativeInitLiveData, "nativeInitLiveData");
        Intrinsics.checkNotNullParameter(processor, "processor");
        Intrinsics.checkNotNullParameter(sensorHolder, "sensorHolder");
        this.b = context;
        this.c = lifecycleOwner;
        this.d = nativeInitLiveData;
        this.e = processor;
        this.f = sensorHolder;
        this.g = i;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 842));
    }
}
