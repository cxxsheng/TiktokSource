package com.bytedance.android.livesdk.revenue.pushstream;

import X.AbstractC1487160oh5;
import X.AbstractC643800P6x;
import X.C630730Oho;
import X.C630860Oi1;
import X.InterfaceC20946216rB;
import X.InterfaceC20989816yD;
import X.InterfaceC637920OtP;
import X.InterfaceC639450Ovs;
import com.ss.avframework.livestreamv2.core.LiveCore;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class RevLiveStreamImpl extends AbstractC1487160oh5<InterfaceC639450Ovs> implements InterfaceC20946216rB {
    public final Lazy b;

    @Override // X.InterfaceC20946216rB
    public final C630860Oi1 LJII() {
        return (C630860Oi1) getLiveCore();
    }

    @Override // X.InterfaceC20946216rB
    public final void LJIILJJIL() {
        ((InterfaceC637920OtP) this.a).LJIILJJIL();
    }

    @Override // X.InterfaceC20946216rB
    public final InterfaceC20989816yD getLiveCore() {
        LiveCore liveCore = ((InterfaceC637920OtP) this.a).getLiveCore();
        if (liveCore != null) {
            return new C630860Oi1(liveCore);
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RevLiveStreamImpl(InterfaceC639450Ovs liveStream) {
        super(liveStream);
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(209));
    }

    @Override // X.InterfaceC20946216rB
    public final void LJFF(AbstractC643800P6x listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C630730Oho c630730Oho = new C630730Oho(listener);
        ((InterfaceC637920OtP) this.a).U(c630730Oho);
        ((Map) this.b.getValue()).put(listener, c630730Oho);
    }

    @Override // X.InterfaceC20946216rB
    public final void LJIIIIZZ(AbstractC643800P6x listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C630730Oho c630730Oho = (C630730Oho) ((Map) this.b.getValue()).get(listener);
        if (c630730Oho == null) {
            return;
        }
        ((InterfaceC637920OtP) this.a).p(c630730Oho);
        ((Map) this.b.getValue()).remove(listener);
    }
}
