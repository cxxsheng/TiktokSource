package com.ss.android.ugc.gamora.editor.v2.sticker.delegate;

import X.C689040Qtf;
import X.InterfaceC1921570zzk;
import X.InterfaceC680210QfQ;
import X.InterfaceC739580Ssz;
import X.InterfaceC739630St4;
import android.graphics.PointF;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ShareStoryDelegateAPI implements InterfaceC739580Ssz, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final Lazy b;

    @Override // X.InterfaceC739580Ssz
    public final C689040Qtf<String> LIZ() {
        return null;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC739580Ssz
    public final InterfaceC739630St4 lf() {
        return (InterfaceC739630St4) this.b.getValue();
    }

    @Override // X.InterfaceC739580Ssz
    public final PointF ec(PointF normalized) {
        Intrinsics.checkNotNullParameter(normalized, "normalized");
        return null;
    }

    public ShareStoryDelegateAPI(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1140));
    }

    @Override // X.InterfaceC739580Ssz
    public final void H0(InterfaceC1921570zzk performer) {
        Intrinsics.checkNotNullParameter(performer, "performer");
        InterfaceC739630St4 interfaceC739630St4 = (InterfaceC739630St4) this.b.getValue();
        if (interfaceC739630St4 != null) {
            interfaceC739630St4.H0(performer);
        }
    }
}
