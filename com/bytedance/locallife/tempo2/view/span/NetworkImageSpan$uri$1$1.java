package com.bytedance.locallife.tempo2.view.span;

import X.C1872490yia;
import X.C438730H2e;
import android.graphics.Bitmap;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes32.dex */
public /* synthetic */ class NetworkImageSpan$uri$1$1 extends FunctionReferenceImpl implements Function1<Bitmap, Unit> {
    public NetworkImageSpan$uri$1$1(Object obj) {
        super(1, obj, C1872490yia.class, "action", "action(Landroid/graphics/Bitmap;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
        invoke2(bitmap);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Bitmap bitmap) {
        C1872490yia c1872490yia = (C1872490yia) this.receiver;
        NetworkImageSpan networkImageSpan = c1872490yia.LIZIZ.get();
        if (networkImageSpan != null && c1872490yia.LIZ == networkImageSpan.k.get()) {
            TransmitHandler transmitHandler = C438730H2e.LIZ;
            C438730H2e.LIZ(new ALambdaS562S0200000_37(networkImageSpan, bitmap, 92));
        }
    }
}
